package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 文件管理对象 sys_file
 *
 * @author ruoyi
 * @date 2026-01-29
 */
public class SysFile extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 文件主键
     */
    private Long fileId;

    /**
     * 原始文件名
     */
    @Excel(name = "原始文件名")
    private String fileName;

    /**
     * 存储路径/访问URL
     */
    @Excel(name = "存储路径/访问URL")
    private String filePath;

    /**
     * 文件大小(字节)
     */
    @Excel(name = "文件大小(字节)")
    private Long fileSize;

    /**
     * 文件扩展名/MIME类型
     */
    @Excel(name = "文件扩展名/MIME类型")
    private String fileType;

    /**
     * 业务分类(如:app,avatar,document)
     */
    @Excel(name = "业务分类(如:app,avatar,document)")
    private String businessType;

    /**
     * 状态(0正常 1停用)
     */
    @Excel(name = "状态(0正常 1停用)")
    private String status;

    public void setFileId(Long fileId) {
        this.fileId = fileId;
    }

    public Long getFileId() {
        return fileId;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public String getFileType() {
        return fileType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("fileId", getFileId())
                .append("fileName", getFileName())
                .append("filePath", getFilePath())
                .append("fileSize", getFileSize())
                .append("fileType", getFileType())
                .append("businessType", getBusinessType())
                .append("status", getStatus())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
