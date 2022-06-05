package com.run.Bo;

import lombok.Getter;
import lombok.Setter;
import org.apache.commons.codec.binary.Base64;

/**
 * 图片文件上传
 * @author Jrun
 * @since 2022-03-10
 */
@Getter
@Setter
public class ImgUploadBo {

    /**
     * 文件类型
     */
    private String name;

    /**
     * 文件数据
     */
    private String file;

    /**
     * 文件名称
     */
    private String filename;

}
