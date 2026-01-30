package com.ruoyi.framework.config;

import java.util.Arrays;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUploadResult;
import com.ruoyi.common.utils.file.FileUploadStrategy;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.common.utils.file.MimeTypeUtils;

/**
 * 本地磁盘文件上传策略（上传到服务器 profile 目录，后期可扩展 OSS 等）
 *
 * @author ruoyi
 */
@Component
public class LocalFileUploadStrategy implements FileUploadStrategy {

    @Override
    public FileUploadResult upload(MultipartFile file, String businessType) throws Exception {
        String baseDir = RuoYiConfig.getUploadPath();
        if (StringUtils.isNotEmpty(businessType)) {
            baseDir = baseDir + "/" + businessType;
        }
        String[] allowedExtension = getAllowedExtension(businessType);
        String pathFileName = FileUploadUtils.upload(baseDir, file, allowedExtension, true);

        FileUploadResult result = new FileUploadResult();
        result.setOriginalFilename(file.getOriginalFilename());
        result.setFileName(FileUtils.getName(pathFileName));
        result.setFilePath(pathFileName);
        result.setFileSize(file.getSize());
        result.setFileType(FileUploadUtils.getExtension(file));
        return result;
    }

    private static String[] getAllowedExtension(String businessType) {
        if ("app".equalsIgnoreCase(businessType)) {
            String[] def = MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION;
            String[] app = MimeTypeUtils.APP_EXTENSION;
            String[] merged = Arrays.copyOf(def, def.length + app.length);
            System.arraycopy(app, 0, merged, def.length, app.length);
            return merged;
        }
        return MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION;
    }
}
