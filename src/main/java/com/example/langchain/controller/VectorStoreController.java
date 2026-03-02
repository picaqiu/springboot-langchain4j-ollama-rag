package com.example.langchain.controller;

import com.example.langchain.service.VectorStoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vector")
@RequiredArgsConstructor
public class VectorStoreController {

    private final VectorStoreService vectorStoreService;

    @PostMapping("/add")
    public String addText(@RequestBody String text) {
        vectorStoreService.addText(text);
        return "文本已添加到向量数据库";
    }

    @PostMapping("/search")
    public List<String> search(@RequestBody String query, @RequestParam(defaultValue = "5") int maxResults) {
        return vectorStoreService.search(query, maxResults);
    }

    @PostMapping("/init-sample-data")
    public String initSampleData() {
        vectorStoreService.initSampleData();
        return "示例数据初始化完成";
    }
}
