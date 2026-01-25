# FileUtils 扩展提案

## 提案概述

目前项目中已有一个基础的 [FileUtils](file:///Users/devin/project/luminland/src/main/java/com/devin/luminland/core/FileUtils.java) 类，提供了文件移动、格式化文件大小和目录创建功能。为了增强项目的文件处理能力，需要对 [FileUtils](file:///Users/devin/project/luminland/src/main/java/com/devin/luminland/core/FileUtils.java) 类进行扩展，添加更多实用的文件操作功能。

## 当前状态分析

### 现有功能
- `moveFile`: 移动文件到目标目录，自动处理重名文件
- `formatFileSize`: 格式化文件大小显示
- `ensureDirectoryExists`: 确保目录存在，不存在则创建

### 缺失功能
- 文件复制功能
- 递归删除目录及文件
- 目录大小计算
- 更多文件操作工具方法

## 提案功能列表

### 1. 文件复制功能
```java
/**
 * 复制文件到目标目录
 * 如果目标文件已存在，自动添加数字后缀
 */
public static Path copyFile(File sourceFile, File targetDir) throws Exception

/**
 * 递归复制目录及其内容
 */
public static void copyDirectory(File sourceDir, File targetDir) throws Exception
```

### 2. 目录操作功能
```java
/**
 * 递归删除目录及其所有内容
 */
public static boolean deleteDirectory(File directory)

/**
 * 计算目录总大小
 */
public static long getDirectorySize(File directory)
```

### 3. 文件属性检查
```java
/**
 * 检查文件是否为媒体文件
 */
public static boolean isMediaFile(File file)

/**
 * 检查文件是否可读
 */
public static boolean isReadable(File file)

/**
 * 检查文件是否可写
 */
public static boolean isWritable(File file)
```

### 4. 路径处理功能
```java
/**
 * 规范化文件路径，解决相对路径和符号链接
 */
public static String normalizePath(String path)

/**
 * 获取相对路径
 */
public static String getRelativePath(String basePath, String fullPath)
```

### 5. 文件操作辅助功能
```java
/**
 * 创建唯一的临时文件
 */
public static File createTempFile(String prefix, String suffix, File directory) throws IOException

/**
 * 获取可用磁盘空间
 */
public static long getAvailableSpace(File path)

/**
 * 检查磁盘是否有足够空间
 */
public static boolean hasEnoughSpace(File path, long requiredBytes)
```

## 实现细节

### 安全性考虑
- 所有文件操作应包含适当的异常处理
- 删除操作应验证路径，防止路径遍历攻击
- 复制和移动操作应检查磁盘空间

### 性能优化
- 目录大小计算使用迭代而非递归，避免栈溢出
- 大文件复制使用缓冲区提高效率
- 提供进度回调接口用于长时间操作

### 兼容性
- 与现有 [FileUtils](file:///Users/devin/project/luminland/src/main/java/com/devin/luminland/core/FileUtils.java) 方法保持一致的命名和参数风格
- 不改变现有方法的行为

## 使用场景

### 文件整理功能增强
- 在媒体文件扫描和整理过程中，需要复制文件而不只是移动
- 计算目录大小以预估整理所需时间和空间

### 用户体验改进
- 显示更详细的文件和目录信息
- 验证操作路径的有效性和权限

### 系统稳定性
- 预检查磁盘空间避免操作中途失败
- 提供更安全的文件操作方法

## 实施计划

### 第一阶段：基础功能扩展
- 添加文件复制功能
- 添加目录大小计算
- 添加路径规范化功能

### 第二阶段：高级功能
- 添加磁盘空间检查功能
- 添加安全性验证功能
- 优化现有方法性能

### 第三阶段：测试和完善
- 为新增功能编写单元测试
- 进行集成测试
- 文档更新

## 风险评估

### 潜在风险
- 文件操作错误可能导致数据丢失
- 大目录操作可能消耗大量内存和时间
- 权限问题可能导致操作失败

### 缓解措施
- 所有操作前进行预检查
- 提供操作确认机制
- 实现中断机制允许用户取消耗时操作

## 结论

扩展 [FileUtils](file:///Users/devin/project/luminland/src/main/java/com/devin/luminland/core/FileUtils.java) 类将显著增强项目的文件处理能力，提高代码复用性，并为未来功能扩展奠定基础。建议按计划分阶段实施，优先完成最常用的功能。
