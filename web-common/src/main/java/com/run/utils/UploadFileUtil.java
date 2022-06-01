package com.run.utils;

import com.run.exception.RunException;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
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
}
