package com.run.module.sys.entity.BO;

import com.baomidou.mybatisplus.annotation.TableField;
import com.run.bean.BeanEntity;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import mybatis.mate.annotation.Algorithm;
import mybatis.mate.annotation.FieldEncrypt;

import java.util.List;


@Getter
@Setter
@ToString
public class UserBO extends BeanEntity {
    private static final long serialVersionUID = 1L;
    /**
     * 用户编码
     */
    private String userCode;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 密码
     */
    @FieldEncrypt(algorithm = Algorithm.MD5_32)
    private String password;

    /**
     * 用户手机号
     */
    private String mobile;

    /**
     * 性别
     */
    private Integer sex;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 失效:0-否-NO;1-是-YES;
     */
    private Long invalid;

    /**
     * 用户角色权限
     */
    private List<Long> roleList;
}
