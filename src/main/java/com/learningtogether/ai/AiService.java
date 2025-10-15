package com.learningtogether.ai;

import org.springframework.stereotype.Service;

@Service
public class AiService {
    private final AiClient aiClient;
    public AiService(AiClient aiClient){ this.aiClient = aiClient; }

    public String summarizeText(String text){
        String prompt = "Summarize the following text in 5 bullet points:\n\n" + text;
        String raw = aiClient.callChatApi(prompt);
        return raw;
    }

    public String generateQuiz(String text){
        String prompt = "Create 5 multiple choice questions (with options and correct answer) from the text:\n\n" + text;
        String raw = aiClient.callChatApi(prompt);
        return raw;
    }
}
