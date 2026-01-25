# LuminLand 照片处理工具项目文档

## 项目目的
LuminLand 是一个综合性的照片和视频处理工具，旨在帮助用户扫描、统计和自动分类整理媒体文件。该工具支持多种图像和视频格式，能够根据拍摄日期和文件格式对媒体文件进行智能分类，提供Web界面和命令行双模式操作体验。

## 技术栈
- Java 17
- Spring Boot 3.5.7
- Spring AI 框架
- 阿里云 AI 服务（DashScope、Studio）
- metadata-extractor 库（用于读取EXIF信息）
- Redisson（用于分布式锁）
- Maven（项目构建工具）
- HTML/CSS/JavaScript（前端界面）

## 项目约定

### 代码风格
- 使用标准的Java命名规范，类名采用PascalCase，方法和变量名采用camelCase
- 代码缩进使用4个空格
- 注释使用中文编写，保持简洁明了
- 类和重要方法需要有详细的JavaDoc注释

### 架构模式
- 采用经典的三层架构：Controller层（处理HTTP请求）、Service层（业务逻辑）、Core层（工具类）
- 使用RESTful API设计风格
- Model层定义数据传输对象
- 单一职责原则，每个类只负责特定的功能

### 测试策略
- 为关键业务逻辑编写单元测试
- 对API接口进行集成测试
- 使用Spring Boot Test框架
- 重点测试文件处理逻辑和异常处理

### Git工作流
- 主分支为main，用于发布稳定版本
- 功能开发在feature分支进行
- 分支命名采用feature/功能名称或bugfix/问题描述的格式
- 提交信息使用中文描述，清晰说明变更内容

## 领域上下文
本项目专注于媒体文件处理领域，主要涉及：
- 图像和视频文件的识别与分类
- EXIF元数据的读取和解析
- 文件系统的操作和管理
- 基于AI的图像处理能力
- 按时间（年月）和格式对媒体文件进行分类整理

## 重要约束
- 只处理指定的媒体文件格式（JPG, PNG, CR3, RAW, NEF, ARW, MP4, MOV, AVI, MKV等）
- 保留原始文件的完整性，在移动文件时处理同名文件冲突
- 文件操作需要考虑线程安全，使用分布式锁避免并发问题
- 支持大文件处理，单个文件最大支持100MB
- 需要妥善处理EXIF信息读取失败的情况

## 外部依赖
- 阿里云DashScope API（AI服务）
- metadata-extractor库（EXIF信息读取）
- Redisson（分布式锁实现）
- Spring AI框架（AI集成）
- DeepSeek模型（AI处理）
