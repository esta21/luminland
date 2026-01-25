package com.devin.luminland.service;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 媒体文件同步服务
 * 负责处理照片数量同步的逻辑，包括比对文件夹和同步删除功能
 */
public class MediaSyncService {
    
    /**
     * 比对两个文件夹中的照片数量
     * @param sourceDir 源文件夹（如 JPG 文件夹）
     * @param targetDir 目标文件夹（如 CR3 文件夹）
     * @return 比对结果
     */
    public Map<String, Object> compareFolders(File sourceDir, File targetDir) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            // 检查文件夹是否存在
            if (!sourceDir.exists() || !sourceDir.isDirectory()) {
                result.put("success", false);
                result.put("message", "源文件夹不存在或不是目录");
                return result;
            }
            
            if (!targetDir.exists() || !targetDir.isDirectory()) {
                result.put("success", false);
                result.put("message", "目标文件夹不存在或不是目录");
                return result;
            }
            
            // 获取源文件夹和目标文件夹中的文件
            List<File> sourceFiles = getMediaFiles(sourceDir);
            List<File> targetFiles = getMediaFiles(targetDir);
            
            // 提取文件名（不含扩展名）用于比对
            Map<String, File> sourceFileMap = new HashMap<>();
            for (File file : sourceFiles) {
                String fileNameWithoutExt = getFileNameWithoutExtension(file);
                sourceFileMap.put(fileNameWithoutExt, file);
            }
            
            Map<String, File> targetFileMap = new HashMap<>();
            for (File file : targetFiles) {
                String fileNameWithoutExt = getFileNameWithoutExtension(file);
                targetFileMap.put(fileNameWithoutExt, file);
            }
            
            // 计算统计信息
            int sourceCount = sourceFiles.size();
            int targetCount = targetFiles.size();
            
            // 找出目标文件夹中多余的文件（在源文件夹中不存在的文件）
            List<File> extraFiles = new ArrayList<>();
            for (Map.Entry<String, File> entry : targetFileMap.entrySet()) {
                String fileName = entry.getKey();
                if (!sourceFileMap.containsKey(fileName)) {
                    extraFiles.add(entry.getValue());
                }
            }
            
            // 找出同名文件
            List<String> commonFiles = new ArrayList<>();
            for (String fileName : sourceFileMap.keySet()) {
                if (targetFileMap.containsKey(fileName)) {
                    commonFiles.add(fileName);
                }
            }
            
            // 构建结果
            result.put("success", true);
            result.put("sourceCount", sourceCount);
            result.put("targetCount", targetCount);
            result.put("commonCount", commonFiles.size());
            result.put("extraCount", extraFiles.size());
            result.put("commonFiles", commonFiles);
            result.put("extraFiles", convertFilesToMapList(extraFiles));
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "比对失败: " + e.getMessage());
        }
        
        return result;
    }
    
    /**
     * 同步删除目标文件夹中多余的文件（将文件移至回收站）
     * @param extraFiles 多余文件列表
     * @return 删除结果
     */
    public Map<String, Object> syncDelete(List<File> extraFiles) {
        Map<String, Object> result = new HashMap<>();
        
        try {
            int deletedCount = 0;
            List<String> deletedFiles = new ArrayList<>();
            
            // 创建回收站文件夹
            File recycleBin = createRecycleBin();
            
            for (File file : extraFiles) {
                if (file.exists()) {
                    // 构建回收站中的文件路径
                    String originalPath = file.getAbsolutePath();
                    String relativePath = originalPath.replace(File.separator, "_");
                    String timestamp = String.valueOf(System.currentTimeMillis());
                    File recycleFile = new File(recycleBin, timestamp + "_" + relativePath);
                    
                    // 确保回收站目录结构存在
                    if (!recycleFile.getParentFile().exists()) {
                        recycleFile.getParentFile().mkdirs();
                    }
                    
                    // 将文件移动到回收站
                    if (file.renameTo(recycleFile)) {
                        deletedCount++;
                        deletedFiles.add(file.getName());
                    }
                }
            }
            
            result.put("success", true);
            result.put("deletedCount", deletedCount);
            result.put("deletedFiles", deletedFiles);
            result.put("message", "成功删除 " + deletedCount + " 个多余文件，文件已移至回收站");
            result.put("recycleBinPath", recycleBin.getAbsolutePath());
            
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "删除失败: " + e.getMessage());
        }
        
        return result;
    }
    
    /**
     * 创建回收站文件夹
     * @return 回收站文件夹
     */
    private File createRecycleBin() {
        // 在用户主目录下创建回收站文件夹
        String userHome = System.getProperty("user.home");
        File recycleBin = new File(userHome, ".luminland/recycle_bin");
        
        if (!recycleBin.exists()) {
            recycleBin.mkdirs();
        }
        
        return recycleBin;
    }
    
    /**
     * 获取文件夹中的媒体文件
     * @param dir 文件夹
     * @return 媒体文件列表
     */
    private List<File> getMediaFiles(File dir) {
        List<File> mediaFiles = new ArrayList<>();
        
        File[] files = dir.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    mediaFiles.add(file);
                }
            }
        }
        
        return mediaFiles;
    }
    
    /**
     * 获取文件名（不含扩展名）
     * @param file 文件
     * @return 文件名（不含扩展名）
     */
    private String getFileNameWithoutExtension(File file) {
        String fileName = file.getName();
        int dotIndex = fileName.lastIndexOf('.');
        if (dotIndex > 0) {
            return fileName.substring(0, dotIndex);
        }
        return fileName;
    }
    
    /**
     * 将文件列表转换为 Map 列表（用于 JSON 响应）
     * @param files 文件列表
     * @return Map 列表
     */
    private List<Map<String, Object>> convertFilesToMapList(List<File> files) {
        List<Map<String, Object>> fileMaps = new ArrayList<>();
        
        for (File file : files) {
            Map<String, Object> fileMap = new HashMap<>();
            fileMap.put("name", file.getName());
            fileMap.put("path", file.getAbsolutePath());
            fileMap.put("size", file.length());
            fileMaps.add(fileMap);
        }
        
        return fileMaps;
    }
}