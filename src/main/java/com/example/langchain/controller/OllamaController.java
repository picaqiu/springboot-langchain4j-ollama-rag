package com.example.langchain.controller;

import com.example.langchain.service.OllamaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ollama")
@RequiredArgsConstructor
public class OllamaController {

    private final OllamaService ollamaService;

    @PostMapping("/chat")
    public String chat(@RequestBody String message) {
        return ollamaService.chat(message);
    }

    @PostMapping("/chat-with-context")
    public String chatWithContext(
            @RequestParam String systemPrompt,
            @RequestBody String userMessage) {
        return ollamaService.chatWithContext(systemPrompt, userMessage);
    }
}
