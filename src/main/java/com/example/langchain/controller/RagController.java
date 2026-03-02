package com.example.langchain.controller;

import com.example.langchain.service.RagService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rag")
@RequiredArgsConstructor
public class RagController {

    private final RagService ragService;

    @PostMapping("/add-document")
    public String addDocument(@RequestBody String content) {
        ragService.addDocument(content);
        return "文档添加成功";
    }

    @PostMapping("/query")
    public String query(@RequestBody String question) {
        return ragService.query(question);
    }

    @GetMapping("/count")
    public int getDocumentCount() {
        return ragService.getDocumentCount();
    }
}
