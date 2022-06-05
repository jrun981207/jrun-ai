package com.run.utils;

import com.run.Bo.ImgUploadBo;
import com.run.exception.RunException;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Array;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Blob;
import java.text.SimpleDateFormat;
import java.util.Date;

public class UploadFileUtil {

    public  String upload(MultipartFile file) {
        String path = "";
        //判断文件是否为空
        if (file.isEmpty()) {
            throw new RunException("请选择文件进行上传");
        }
        // 获取文件名
        String fileName = file.getOriginalFilename();
        Path rootPath = Paths.get("upload");
        File rootPathDir = new File(rootPath.toString() + "\\" + new SimpleDateFormat("yyyyMMdd").format(new Date()));
        if (!rootPathDir.exists()) {
            rootPathDir.mkdirs();
        }
        File dest = new File(rootPathDir.getAbsolutePath() + "\\" + fileName);
        System.out.println(dest.getPath());
        try {
            file.transferTo(dest);
            path = dest.getPath();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return path;
    }

    /**
     * 图片上传
     * @param imgUploadBo
     * @return
     */
    public  Object imgUpload(ImgUploadBo imgUploadBo) {
        File rootPathDir = null;
        if (imgUploadBo.getFile() == null) // 图像数据为空
            throw new RunException("文件不能为空");
        try {
            String base64 = StringUtils.substringAfter(imgUploadBo.getFile(),";base64,");
            // Base64解码
            byte[] bytes = Base64.decodeBase64(base64);
            for (int i = 0; i < bytes.length; ++i) {
                if (bytes[i] < 0) {// 调整异常数据
                    bytes[i] += 256;
                }
            }
            Path uploadPath = Paths.get("upload");
            rootPathDir = new File(uploadPath.toString() + File.separator + new SimpleDateFormat("yyyyMMdd").format(new Date()));
            if (!rootPathDir.exists()) {
                rootPathDir.mkdirs();
            }
            File dest = new File(rootPathDir.getAbsolutePath()+File.separator+imgUploadBo.getFilename() );
            // 生成jpeg图片
            OutputStream out = new FileOutputStream(dest.getPath());
            out.write(bytes);
            out.flush();
            out.close();
        } catch (Exception e) {
        }
        return File.separator+rootPathDir+File.separator+imgUploadBo.getFilename();
    }
}
