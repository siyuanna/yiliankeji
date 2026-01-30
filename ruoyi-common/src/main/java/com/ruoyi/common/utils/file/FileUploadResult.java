package com.ruoyi.common.utils.file;

import java.io.Serializable;

/**
 * 文件上传结果（策略模式返回）
 *
 * @author ruoyi
 */
public class FileUploadResult implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 原始文件名 */
    private String originalFilename;
    /** 存储文件名（可带路径） */
    private String fileName;
    /** 存储路径/访问路径（相对，如 /profile/upload/xxx） */
    private String filePath;
    /** 文件大小（字节） */
    private Long fileSize;
    /** 文件扩展名/MIME类型 */
    private String fileType;

    public String getOriginalFilename() {
        return originalFilename;
    }

    public void setOriginalFilename(String originalFilename) {
        this.originalFilename = originalFilename;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }
}
