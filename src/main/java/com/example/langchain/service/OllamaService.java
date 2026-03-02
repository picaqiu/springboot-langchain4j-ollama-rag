package com.example.langchain.service;

import dev.langchain4j.model.chat.ChatLanguageModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class OllamaService {

    private final ChatLanguageModel chatLanguageModel;

    /**
     * 简单的对话示例
     */
    public String chat(String message) {
        log.info("发送消息到 Ollama: {}", message);
        String response = chatLanguageModel.generate(message);
        log.info("收到 Ollama 响应: {}", response);
        return response;
    }

    /**
     * 多轮对话示例
     */
    public String chatWithContext(String systemPrompt, String userMessage) {
        String fullPrompt = String.format("System: %s\n\nUser: %s", systemPrompt, userMessage);
        return chatLanguageModel.generate(fullPrompt);
    }
}
