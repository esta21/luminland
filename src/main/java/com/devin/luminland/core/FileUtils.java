package com.devin.luminland.core;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * 文件工具类
 * 提供文件操作相关的工具方法
 */
public class FileUtils {

    /**
     * 移动文件到目标目录
     * 如果目标文件已存在，自动添加数字后缀
     */
    public static Path moveFile(File sourceFile, File targetDir) throws Exception {
        Path source = sourceFile.toPath();
        Path target = new File(targetDir, sourceFile.getName()).toPath();

        // 如果目标文件已存在，添加数字后缀
        int counter = 1;
        String baseName = sourceFile.getName();
        String extension = MediaTypeDetector.getFileExtension(sourceFile);

        if (extension != null) {
            String nameWithoutExt = baseName.substring(0, baseName.lastIndexOf('.'));

            while (target.toFile().exists()) {
                String newName = nameWithoutExt + "_" + counter + "." + extension;
                target = new File(targetDir, newName).toPath();
                counter++;
            }
        }

        Files.move(source, target, StandardCopyOption.REPLACE_EXISTING);
        return target;
    }

    /**
     * 复制文件到目标目录
     * 如果目标文件已存在，自动添加数字后缀
     */
    public static Path copyFile(File sourceFile, File targetDir) throws Exception {
        Path source = sourceFile.toPath();
        Path target = new File(targetDir, sourceFile.getName()).toPath();

        // 如果目标文件已存在，添加数字后缀
        int counter = 1;
        String baseName = sourceFile.getName();
        String extension = MediaTypeDetector.getFileExtension(sourceFile);

        if (extension != null) {
            String nameWithoutExt = baseName.substring(0, baseName.lastIndexOf('.'));

            while (target.toFile().exists()) {
                String newName = nameWithoutExt + "_" + counter + "." + extension;
                target = new File(targetDir, newName).toPath();
                counter++;
            }
        }

        Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
        return target;
    }

    /**
     * 递归复制目录及其内容
     */
    public static void copyDirectory(File sourceDir, File targetDir) throws Exception {
        if (!sourceDir.isDirectory()) {
            throw new Exception("源路径不是目录: " + sourceDir.getAbsolutePath());
        }

        if (!targetDir.exists()) {
            ensureDirectoryExists(targetDir);
        }

        File[] files = sourceDir.listFiles();
        if (files == null) {
            return; // 目录为空
        }

        for (File file : files) {
            if (file.isDirectory()) {
                File subDir = new File(targetDir, file.getName());
                copyDirectory(file, subDir);
            } else {
                copyFile(file, targetDir);
            }
        }
    }

    /**
     * 递归删除目录及其所有内容
     */
    public static boolean deleteDirectory(File directory) {
        if (!directory.exists() || !directory.isDirectory()) {
            return true; // 如果目录不存在或不是目录，认为删除成功
        }

        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    deleteDirectory(file); // 递归删除子目录
                } else {
                    file.delete(); // 删除文件
                }
            }
        }

        return directory.delete(); // 最后删除目录本身
    }

    /**
     * 计算目录总大小
     */
    public static long getDirectorySize(File directory) {
        if (!directory.exists() || !directory.isDirectory()) {
            return 0L;
        }

        long size = 0L;
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    size += getDirectorySize(file); // 递归计算子目录大小
                } else {
                    size += file.length(); // 累加文件大小
                }
            }
        }

        return size;
    }

    /**
     * 格式化文件大小
     */
    public static String formatFileSize(long size) {
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.2f KB", size / 1024.0);
        } else if (size < 1024 * 1024 * 1024) {
            return String.format("%.2f MB", size / (1024.0 * 1024.0));
        } else {
            return String.format("%.2f GB", size / (1024.0 * 1024.0 * 1024.0));
        }
    }

    /**
     * 检查文件是否为媒体文件
     */
    public static boolean isMediaFile(File file) {
        return MediaTypeDetector.isMediaFile(file);
    }

    /**
     * 检查文件是否可读
     */
    public static boolean isReadable(File file) {
        return file != null && file.canRead();
    }

    /**
     * 检查文件是否可写
     */
    public static boolean isWritable(File file) {
        return file != null && file.canWrite();
    }

    /**
     * 规范化文件路径，解决相对路径和符号链接
     */
    public static String normalizePath(String path) {
        if (path == null) {
            return null;
        }
        try {
            return Paths.get(path).normalize().toString();
        } catch (Exception e) {
            // 如果规范化失败，返回原路径
            return path;
        }
    }

    /**
     * 获取相对路径
     */
    public static String getRelativePath(String basePath, String fullPath) {
        if (basePath == null || fullPath == null) {
            return fullPath;
        }
        try {
            Path base = Paths.get(basePath).normalize();
            Path full = Paths.get(fullPath).normalize();
            return base.relativize(full).toString();
        } catch (Exception e) {
            // 如果计算相对路径失败，返回原路径
            return fullPath;
        }
    }

    /**
     * 确保目录存在，如果不存在则创建
     */
    public static void ensureDirectoryExists(File directory) throws Exception {
        if (!directory.exists()) {
            directory.mkdirs();
        }
        if (!directory.isDirectory()) {
            throw new Exception("路径不是目录: " + directory.getAbsolutePath());
        }
    }

    /**
     * 创建唯一的临时文件
     */
    public static File createTempFile(String prefix, String suffix, File directory) throws IOException {
        if (prefix == null) {
            prefix = "temp";
        }
        if (suffix == null) {
            suffix = ".tmp";
        }

        return File.createTempFile(prefix, suffix, directory);
    }

    /**
     * 获取可用磁盘空间
     */
    public static long getAvailableSpace(File path) {
        if (path == null) {
            return 0L;
        }

        return path.getFreeSpace();
    }

    /**
     * 检查磁盘是否有足够空间
     */
    public static boolean hasEnoughSpace(File path, long requiredBytes) {
        if (path == null) {
            return false;
        }

        return getAvailableSpace(path) >= requiredBytes;
    }
}
