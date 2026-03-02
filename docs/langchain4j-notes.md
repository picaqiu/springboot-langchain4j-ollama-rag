# LangChain4j 学习笔记

## 什么是 LangChain4j？

LangChain4j 是 LangChain 的 Java 实现，用于构建基于大语言模型的应用程序。它提供了与各种 LLM 提供商的集成，以及文档加载、向量存储、链式调用等功能。

## 核心组件

1. **Language Models**：与 LLM 交互的接口
2. **Embeddings**：文本向量化
3. **Document Loaders**：加载各种格式的文档
4. **Vector Stores**：向量数据库集成
5. **Chains**：组合多个组件

## 支持的模型

- OpenAI (GPT-3.5, GPT-4)
- Ollama (本地模型)
- Hugging Face
- Azure OpenAI
- Google Vertex AI
