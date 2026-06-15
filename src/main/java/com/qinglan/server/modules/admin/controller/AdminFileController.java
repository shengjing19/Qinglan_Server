package com.qinglan.server.modules.admin.controller;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.crypto.digest.DigestUtil;
import com.qinglan.server.common.result.Result;
import com.qinglan.server.modules.admin.model.vo.FileUploadVO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/files")
public class AdminFileController {

    // 从 application.yml 读取上传目录
    @Value("${qinglan.upload-dir}")
    private String uploadDir;

    /**
     * 文件上传接口 (图片、exe、zip 均可)
     *  @param folder 前端指定的子目录分类 (如: "apps", "img/App_logo")
     */
    @PostMapping("/upload")
    public Result<FileUploadVO> uploadFile(MultipartFile file,
                                           @RequestParam(required = false, defaultValue = "") String folder,
                                           @RequestParam(required = false, defaultValue = "false") boolean keepOriginalName,
                                           HttpServletRequest request) {
        if (file.isEmpty()) {
            return Result.fail(400, "文件不能为空");
        }

        try {
            // 获取原文件名及后缀 (例如: qinglan_update.zip)
            String originalFilename = FileUtil.getName(file.getOriginalFilename());
            if (originalFilename == null || originalFilename.isBlank()) {
                return Result.fail(400, "文件名不能为空");
            }

            // 获取后缀名并安全处理 null 值
            String rawExtName = FileUtil.extName(originalFilename);
            String extName = rawExtName == null ? "" : rawExtName.toLowerCase();

            // 后缀名白名单！不允许上传 html, js, sh, php, jsp 等危险文件
            List<String> allowExts = Arrays.asList("jpg", "jpeg", "png", "gif", "zip", "rar", "7z", "exe", "apk");
            if (!allowExts.contains(extName)) {
                return Result.fail(403, "安全拦截：不允许上传此类扩展名的文件！");
            }

            // 默认生成防重名的 UUID 文件名,系统更新包可传 keepOriginalName=true 保留原文件名
            String safeOriginalFilename = originalFilename.replace("..", "").replace("\\", "").replace("/", "");
            String saveFileName = keepOriginalName ? safeOriginalFilename : IdUtil.fastSimpleUUID() + "." + extName;

            // 处理分类目录 (防止路径穿越攻击,黑客传 folder=../../../)
            // 将非法路径符替换掉，防止黑客把文件传到不可控的地方
            String safeFolder = folder.replace("..", "").replace("\\", "/");

            // 拼接出最终的绝对存储路径: ./uploads/ + apps/
            File directory = new File(uploadDir, safeFolder);
            if (!directory.exists()) {
                directory.mkdirs(); // 如果多级目录不存在，连环创建
            }

            // 将文件保存到硬盘
            File targetFile = new File(directory, saveFileName);
            file.transferTo(targetFile);

            // 自动计算文件大小 (转为 MB 或 KB)
            String sizeStr = formatFileSize(targetFile.length());

            // 自动计算 MD5 和 SHA256 (Hutool 提供极速流式计算)
            String md5 = DigestUtil.md5Hex(targetFile).toUpperCase();
            String sha256 = DigestUtil.sha256Hex(targetFile).toUpperCase();

            // 拼接下载 URL (包含 folder 路径)
            // 如：/uploads/apps/8a9b.zip 或 /uploads/img/App_logo/1f2e.png
            String downloadUrl = "/uploads/";
            if (!safeFolder.isEmpty()) {
                // 如果 safeFolder 结尾没有 /，手动补上，防止拼接错误
                if (!safeFolder.endsWith("/")) {
                    safeFolder += "/";
                }
                downloadUrl += safeFolder;
            }
            downloadUrl += saveFileName;

            // 组装返回给前端的数据
            FileUploadVO vo = new FileUploadVO();
            vo.setFileName(originalFilename);
            vo.setUrl(downloadUrl);
            vo.setFileSize(sizeStr);
            vo.setMd5(md5);
            vo.setSha256(sha256);

            return Result.success("上传成功", vo);

        } catch (IOException e) {
            e.printStackTrace();
            return Result.fail(500, "文件保存失败: " + e.getMessage());
        }
    }

    /**
     * 内部工具方法：格式化文件大小
     */
    private String formatFileSize(long size) {
        DecimalFormat df = new DecimalFormat("#.00");
        df.setRoundingMode(RoundingMode.HALF_UP);
        if (size < 1024 * 1024) {
            return df.format((double) size / 1024) + " KB";
        } else {
            return df.format((double) size / (1024 * 1024)) + " MB";
        }
    }
}
