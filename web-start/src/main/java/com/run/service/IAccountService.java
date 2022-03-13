package com.run.service;

import com.run.Bo.LonginBo;
import com.run.Vo.LonginVo;
import com.run.Vo.MenuListVo;
import com.run.module.sys.entity.SysUser;

import java.util.List;

public interface IAccountService {
    LonginVo login(LonginBo longinBo);

    SysUser info();

    List<MenuListVo> menus();
}
