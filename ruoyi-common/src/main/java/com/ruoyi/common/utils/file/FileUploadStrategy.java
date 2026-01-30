package com.ruoyi.common.utils.file;

import org.springframework.web.multipart.MultipartFile;

/**
 * 文件上传策略接口（本地/OSS 等可扩展）
 *
 * @author ruoyi
 */
public interface FileUploadStrategy {

    /**
     * 上传文件
     *
     * @param file         上传文件
     * @param businessType 业务分类（如 app、avatar、document），可用于子目录或存储策略
     * @return 上传结果（路径、大小、类型等）
     * @throws Exception 上传异常
     */
    FileUploadResult upload(MultipartFile file, String businessType) throws Exception;
}
