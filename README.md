# Spring Boot + LangChain4j + Ollama RAG 学习项目

这是一个用于学习 Spring Boot、LangChain4j、Ollama 本地大模型、RAG（检索增强生成）和向量数据库的完整示例项目。

## 📚 技术栈

- **Java 8**
- **Spring Boot 2.7.18**
- **LangChain4j 0.36.2** - Java 版本的 LangChain
- **Ollama** - 本地大语言模型运行环境
- **All-MiniLM-L6-v2** - 本地嵌入模型
- **InMemory Vector Store** - 内存向量数据库

## ✨ 功能特性

- ✅ Ollama 本地大模型集成
- ✅ 简单对话和上下文对话
- ✅ RAG（检索增强生成）实现
- ✅ 文档分割和向量化
- ✅ 向量相似度搜索
- ✅ 内存向量数据库
- ✅ RESTful API 接口

## 🔧 环境要求

### 必需
- Java 8 或更高版本
- Maven 3.6+
- Ollama（用于运行本地大模型）

### 安装 Ollama

1. 访问 [Ollama 官网](https://ollama.ai/) 下载安装
2. 安装完成后，拉取模型：
```bash
ollama pull llama3.2
```

3. 验证 Ollama 是否运行：
```bash
ollama list
```

## 🚀 快速开始

### 1. 克隆项目
```bash
git clone <your-repo-url>
cd springboot-langchain4j-ollama-rag
```

### 2. 配置文件
编辑 `src/main/resources/application.yml`，根据需要修改配置：
```yaml
ollama:
  base-url: http://localhost:11434  # Ollama 服务地址
  model-name: llama3.2              # 使用的模型名称
  timeout: 300                       # 超时时间（秒）
```

### 3. 构建项目
```bash
mvn clean install
```

### 4. 运行项目
```bash
mvn spring-boot:run
```

项目启动后，访问 http://localhost:8080

## 📖 API 接口文档

### 1. Ollama 对话接口

#### 简单对话
```bash
curl -X POST http://localhost:8080/api/ollama/chat \
  -H "Content-Type: text/plain" \
  -d "你好，请介绍一下自己"
```

#### 带上下文的对话
```bash
curl -X POST "http://localhost:8080/api/ollama/chat-with-context?systemPrompt=你是一个Java专家" \
  -H "Content-Type: text/plain" \
  -d "什么是Spring Boot？"
```

### 2. RAG 接口

#### 添加文档
```bash
curl -X POST http://localhost:8080/api/rag/add-document \
  -H "Content-Type: text/plain" \
  -d "Spring Boot 是一个基于 Spring 框架的快速开发框架，它简化了 Spring 应用的配置和部署过程。"
```

#### RAG 查询
```bash
curl -X POST http://localhost:8080/api/rag/query \
  -H "Content-Type: text/plain" \
  -d "什么是Spring Boot？"
```

### 3. 向量数据库接口

#### 初始化示例数据
```bash
curl -X POST http://localhost:8080/api/vector/init-sample-data
```

#### 添加文本
```bash
curl -X POST http://localhost:8080/api/vector/add \
  -H "Content-Type: text/plain" \
  -d "LangChain4j 是 LangChain 的 Java 实现"
```

#### 向量搜索
```bash
curl -X POST "http://localhost:8080/api/vector/search?maxResults=3" \
  -H "Content-Type: text/plain" \
  -d "Java 开发框架"
```

## 🎓 学习路径

### 1. Ollama 基础
- 查看 `OllamaConfig.java` - 了解如何配置 Ollama 客户端
- 查看 `OllamaService.java` - 学习基本的对话实现
- 测试简单对话和上下文对话接口

### 2. 向量嵌入（Embedding）
- 查看 `EmbeddingConfig.java` - 了解嵌入模型配置
- 查看 `VectorStoreService.java` - 学习文本向量化和相似度搜索
- 测试向量搜索接口，观察相似度分数

### 3. RAG（检索增强生成）
- 查看 `RagService.java` - 理解 RAG 的完整流程：
  - 文档分割
  - 向量化存储
  - 相似度检索
  - 提示词构建
  - 生成回答
- 添加自己的文档并进行查询测试

### 4. 向量数据库
- 当前使用内存向量存储（InMemoryEmbeddingStore）
- 可以扩展为持久化向量数据库：
  - Chroma
  - Milvus
  - Pinecone
  - Weaviate

## 📝 项目结构

```
springboot-langchain4j-ollama-rag/
├── src/main/java/com/example/langchain/
│   ├── LangChainApplication.java          # 主启动类
│   ├── config/
│   │   ├── OllamaConfig.java              # Ollama 配置
│   │   └── EmbeddingConfig.java           # 嵌入模型配置
│   ├── controller/
│   │   ├── OllamaController.java          # Ollama API 控制器
│   │   ├── RagController.java             # RAG API 控制器
│   │   └── VectorStoreController.java     # 向量数据库 API 控制器
│   └── service/
│       ├── OllamaService.java             # Ollama 服务
│       ├── RagService.java                # RAG 服务
│       └── VectorStoreService.java        # 向量数据库服务
├── src/main/resources/
│   └── application.yml                     # 应用配置
└── pom.xml                                 # Maven 配置
```

## 🔍 核心概念

### RAG（Retrieval-Augmented Generation）
RAG 是一种结合信息检索和生成式 AI 的技术：
1. **检索阶段**：从知识库中检索相关文档
2. **增强阶段**：将检索到的文档作为上下文
3. **生成阶段**：基于上下文生成准确的回答

### 向量嵌入（Embedding）
将文本转换为高维向量表示，语义相似的文本会有相似的向量。

### 向量数据库
专门用于存储和检索高维向量的数据库，支持高效的相似度搜索。

## ❓ 常见问题

### 1. Ollama 连接失败
- 确保 Ollama 服务正在运行：`ollama serve`
- 检查端口是否正确（默认 11434）
- 确认模型已下载：`ollama list`

### 2. 模型响应慢
- 首次加载模型需要时间
- 可以调整 `application.yml` 中的 timeout 配置
- 考虑使用更小的模型（如 llama3.2:1b）

### 3. 内存不足
- 减小文档分割的大小
- 使用更小的嵌入模型
- 考虑使用外部向量数据库

## 📚 参考资源

- [LangChain4j 官方文档](https://docs.langchain4j.dev/)
- [Ollama 官方文档](https://ollama.ai/docs)
- [Spring Boot 官方文档](https://spring.io/projects/spring-boot)
- [RAG 技术介绍](https://www.pinecone.io/learn/retrieval-augmented-generation/)

## 📄 许可证

MIT License

## 🤝 贡献

欢迎提交 Issue 和 Pull Request！
