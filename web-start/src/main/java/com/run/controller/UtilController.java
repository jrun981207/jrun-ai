package com.run.controller;

import com.run.utils.R;
import com.run.utils.UploadFileUtil;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * 工具 前端控制器
 * @author Jrun
 * @since 2022-03-10
 */
@RestController
@RequestMapping("/util/")
public class UtilController {
    @PostMapping("/upload")
    public R upload(@RequestParam MultipartFile file) {
        return R.ok(new UploadFileUtil().upload(file));
    }
}
