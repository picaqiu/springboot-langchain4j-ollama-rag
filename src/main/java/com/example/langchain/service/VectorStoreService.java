package com.example.langchain.service;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingMatch;
import dev.langchain4j.store.embedding.EmbeddingStore;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class VectorStoreService {

    private final EmbeddingModel embeddingModel;
    private final EmbeddingStore<TextSegment> embeddingStore;

    /**
     * 添加文本到向量数据库
     */
    public void addText(String text) {
        log.info("添加文本到向量数据库: {}", text);
        TextSegment segment = TextSegment.from(text);
        Embedding embedding = embeddingModel.embed(segment).content();
        embeddingStore.add(embedding, segment);
    }

    /**
     * 向量相似度搜索
     */
    public List<String> search(String query, int maxResults) {
        log.info("执行向量搜索: {}, 最大结果数: {}", query, maxResults);

        Embedding queryEmbedding = embeddingModel.embed(query).content();
        List<EmbeddingMatch<TextSegment>> matches = embeddingStore.findRelevant(queryEmbedding, maxResults);

        return matches.stream()
                .map(match -> String.format("相似度: %.4f - %s", match.score(), match.embedded().text()))
                .collect(Collectors.toList());
    }

    /**
     * 初始化示例数据
     */
    public void initSampleData() {
        log.info("初始化示例数据");

        String[] sampleTexts = {
            "Spring Boot 是一个基于 Spring 框架的快速开发框架，简化了 Spring 应用的配置和部署。",
            "LangChain4j 是 LangChain 的 Java 实现，用于构建基于大语言模型的应用程序。",
            "Ollama 是一个本地运行大语言模型的工具，支持 Llama、Mistral 等多种模型。",
            "RAG（检索增强生成）是一种结合信息检索和生成式 AI 的技术，可以提高 AI 回答的准确性。",
            "向量数据库用于存储和检索高维向量，常用于语义搜索和推荐系统。",
            "Embedding 是将文本转换为向量表示的过程，相似的文本会有相似的向量。",
            "Java 8 引入了 Lambda 表达式和 Stream API，极大地提升了代码的简洁性和可读性。",
            "Maven 是 Java 项目的构建和依赖管理工具，通过 pom.xml 文件管理项目配置。"
        };

        for (String text : sampleTexts) {
            addText(text);
        }

        log.info("示例数据初始化完成，共添加 {} 条数据", sampleTexts.length);
    }
}
