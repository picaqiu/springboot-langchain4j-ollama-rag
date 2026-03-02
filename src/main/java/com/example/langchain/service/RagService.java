package com.example.langchain.service;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;
import dev.langchain4j.store.embedding.EmbeddingMatch;
import dev.langchain4j.store.embedding.EmbeddingStore;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class RagService {

    private final ChatLanguageModel chatLanguageModel;
    private final EmbeddingModel embeddingModel;
    private final EmbeddingStore<TextSegment> embeddingStore;

    /**
     * 添加文档到向量数据库
     */
    public void addDocument(String content) {
        log.info("添加文档到向量数据库");

        // 创建文档
        Document document = Document.from(content);

        // 分割文档
        DocumentSplitter splitter = DocumentSplitters.recursive(300, 50);
        List<TextSegment> segments = splitter.split(document);

        log.info("文档被分割成 {} 个片段", segments.size());

        // 为每个片段生成嵌入并存储
        for (TextSegment segment : segments) {
            Embedding embedding = embeddingModel.embed(segment).content();
            embeddingStore.add(embedding, segment);
        }

        log.info("文档添加完成");
    }

    /**
     * RAG 查询 - 检索增强生成
     */
    public String query(String question) {
        log.info("RAG 查询: {}", question);

        // 1. 将问题转换为嵌入向量
        Embedding questionEmbedding = embeddingModel.embed(question).content();

        // 2. 从向量数据库中检索相关文档
        List<EmbeddingMatch<TextSegment>> relevantMatches =
            embeddingStore.findRelevant(questionEmbedding, 3);

        // 3. 提取相关文本
        String context = relevantMatches.stream()
                .map(match -> match.embedded().text())
                .collect(Collectors.joining("\n\n"));

        log.info("检索到 {} 个相关片段", relevantMatches.size());

        // 4. 构建提示词模板
        PromptTemplate promptTemplate = PromptTemplate.from(
            "根据以下上下文回答问题。如果上下文中没有相关信息，请说明你不知道。\n\n" +
            "上下文:\n{{context}}\n\n" +
            "问题: {{question}}\n\n" +
            "回答:"
        );

        Map<String, Object> variables = new HashMap<>();
        variables.put("context", context);
        variables.put("question", question);

        Prompt prompt = promptTemplate.apply(variables);

        // 5. 调用大模型生成回答
        String answer = chatLanguageModel.generate(prompt.text());

        log.info("RAG 回答生成完成");
        return answer;
    }

    /**
     * 获取向量数据库中的文档数量
     */
    public int getDocumentCount() {
        // 注意：InMemoryEmbeddingStore 没有直接的 count 方法
        // 这里返回一个估计值
        return 0;
    }
}
