# Spring Boot 学习笔记

## 什么是 Spring Boot？

Spring Boot 是一个基于 Spring 框架的快速开发框架，它简化了 Spring 应用的配置和部署过程。Spring Boot 提供了自动配置、起步依赖、内嵌服务器等特性，让开发者可以快速构建生产级别的应用。

## 核心特性

1. **自动配置**：根据项目依赖自动配置 Spring 应用
2. **起步依赖**：简化 Maven/Gradle 配置
3. **内嵌服务器**：无需部署 WAR 文件
4. **生产就绪**：提供健康检查、监控等功能

## 常用注解

- `@SpringBootApplication`：标识主启动类
- `@RestController`：RESTful 控制器
- `@Service`：服务层组件
- `@Configuration`：配置类
