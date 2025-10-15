package com.learningtogether.controller;

import com.learningtogether.ai.AiService;
import com.learningtogether.domain.Note;
import com.learningtogether.service.NoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/notes")
public class NoteController {
    private final NoteService noteService;
    private final AiService aiService;

    public NoteController(NoteService noteService, AiService aiService){ this.noteService = noteService; this.aiService = aiService; }

    @PostMapping("/upload")
    public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file, @RequestParam(value="title", required=false) String title, Principal principal) throws Exception {
        return ResponseEntity.ok(noteService.saveFileNote(file, title, principal));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id){ return ResponseEntity.ok(noteService.getNote(id)); }

    @PostMapping("/summarize/{id}")
    public ResponseEntity<?> summarize(@PathVariable Long id){
        Note n = noteService.getNote(id);
        String summary = aiService.summarizeText(n.getContent() == null ? n.getFilePath() : n.getContent());
        return ResponseEntity.ok(Map.of("summary", summary));
    }

    @PostMapping("/quiz/{id}")
    public ResponseEntity<?> quiz(@PathVariable Long id){
        Note n = noteService.getNote(id);
        String quiz = aiService.generateQuiz(n.getContent() == null ? n.getFilePath() : n.getContent());
        return ResponseEntity.ok(Map.of("quiz", quiz));
    }
}
