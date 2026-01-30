package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.SysFile;

/**
 * 文件管理Service接口
 * 
 * @author ruoyi
 * @date 2026-01-29
 */
public interface ISysFileService 
{
    /**
     * 查询文件管理
     * 
     * @param fileId 文件管理主键
     * @return 文件管理
     */
    public SysFile selectSysFileByFileId(Long fileId);

    /**
     * 查询文件管理列表
     * 
     * @param sysFile 文件管理
     * @return 文件管理集合
     */
    public List<SysFile> selectSysFileList(SysFile sysFile);

    /**
     * 新增文件管理
     * 
     * @param sysFile 文件管理
     * @return 结果
     */
    public int insertSysFile(SysFile sysFile);

    /**
     * 修改文件管理
     * 
     * @param sysFile 文件管理
     * @return 结果
     */
    public int updateSysFile(SysFile sysFile);

    /**
     * 批量删除文件管理
     * 
     * @param fileIds 需要删除的文件管理主键集合
     * @return 结果
     */
    public int deleteSysFileByFileIds(Long[] fileIds);

    /**
     * 删除文件管理信息
     * 
     * @param fileId 文件管理主键
     * @return 结果
     */
    public int deleteSysFileByFileId(Long fileId);
}
