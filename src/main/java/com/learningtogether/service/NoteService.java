package com.learningtogether.service;

import com.learningtogether.domain.Note;
import com.learningtogether.domain.User;
import com.learningtogether.repository.NoteRepository;
import com.learningtogether.repository.UserRepository;
//import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.security.Principal;
import java.util.Optional;

@Service
public class NoteService {
    private final NoteRepository noteRepository;
    private final UserRepository userRepository;
    private final String uploadDir;

    public NoteService(NoteRepository noteRepository, UserRepository userRepository, @Value("${app.upload.dir}") String uploadDir){
        this.noteRepository = noteRepository;
        this.userRepository = userRepository;
        this.uploadDir = uploadDir;
        new File(uploadDir).mkdirs();
    }

    public Note saveFileNote(MultipartFile file, String title, Principal principal) throws IOException {
        String filename = System.currentTimeMillis() + "-" + file.getOriginalFilename();
        File dest = new File(uploadDir, filename);
        file.transferTo(dest);
        Note n = new Note();
        n.setTitle(title == null ? file.getOriginalFilename() : title);
        n.setFilePath(dest.getAbsolutePath());
        n.setContent(""); // extraction can be added
        if (principal != null) {
            // principal name is expected to be user email or id depending on security implementation
            Optional<User> u = userRepository.findByEmail(principal.getName());
            u.ifPresent(n::setCreatedBy);
        }
        return noteRepository.save(n);
    }

    public Note getNote(Long id){ return noteRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found")); }
}
