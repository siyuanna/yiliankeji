package com.ruoyi.web.controller.system;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.Resource;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Anonymous;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.service.ISysConfigService;

/**
 * APP 版本检查接口（与 uni-app 端版本更新逻辑对应）
 *
 * @author ruoyi
 */
@RestController
@RequestMapping("/system/app/version")
public class SysAppVersionController extends BaseController {

    /** 参数配置键：版本号 / 下载地址 / 更新说明 / 是否强制更新 / 包大小 */
    private static final String CONFIG_KEY_VERSION = "app.version";
    private static final String CONFIG_KEY_DOWNLOAD_URL = "app.download.url";
    private static final String CONFIG_KEY_UPDATE_CONTENT = "app.update.content";
    private static final String CONFIG_KEY_FORCE_UPDATE = "app.force.update";
    private static final String CONFIG_KEY_FILE_SIZE = "app.file.size";

    /** 默认更新说明（未配置时使用） */
    private static final String DEFAULT_UPDATE_CONTENT = "新版本优化和修复";
    /** 强制更新参数值 */
    private static final String FORCE_UPDATE_TRUE = "true";
    /** 未配置时的默认文件大小（字节） */
    private static final long DEFAULT_FILE_SIZE = 0L;

    @Resource
    private ISysConfigService configService;

    /**
     * 检查版本更新（GET /system/app/version/check）
     * 返回最新版本号、下载地址、更新说明、是否强制更新、包大小等，供客户端比较并弹窗
     */
    @Anonymous
    @GetMapping("/check")
    public AjaxResult check() {
        return success(buildVersionData());
    }

    /**
     * 获取版本信息（GET /system/app/version/info）
     * 与 /check 返回结构一致，供查询版本信息用
     */
    @Anonymous
    @GetMapping("/info")
    public AjaxResult info() {
        return success(buildVersionData());
    }

    /** 从配置组装版本数据，/check 与 /info 共用 */
    private Map<String, Object> buildVersionData() {
        Map<String, Object> data = new HashMap<>();
        String version = configService.selectConfigByKey(CONFIG_KEY_VERSION);
        String downloadUrl = configService.selectConfigByKey(CONFIG_KEY_DOWNLOAD_URL);
        String updateContent = configService.selectConfigByKey(CONFIG_KEY_UPDATE_CONTENT);
        String forceUpdate = configService.selectConfigByKey(CONFIG_KEY_FORCE_UPDATE);
        String fileSizeStr = configService.selectConfigByKey(CONFIG_KEY_FILE_SIZE);

        data.put("version", StringUtils.hasText(version) ? version : null);
        data.put("downloadUrl", StringUtils.hasText(downloadUrl) ? downloadUrl : null);
        data.put("updateContent", StringUtils.hasText(updateContent) ? updateContent : DEFAULT_UPDATE_CONTENT);
        data.put("forceUpdate", FORCE_UPDATE_TRUE.equalsIgnoreCase(forceUpdate));
        data.put("fileSize", parseFileSize(fileSizeStr));
        return data;
    }

    private static long parseFileSize(String s) {
        if (s == null || s.trim().isEmpty()) {
            return DEFAULT_FILE_SIZE;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return DEFAULT_FILE_SIZE;
        }
    }
}
