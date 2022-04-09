package com.run.service;

import com.run.Bo.LonginBo;
import com.run.Vo.LonginVo;
import com.run.module.sys.entity.SysUser;
import com.run.module.sys.entity.VO.MenuListVo;

import java.util.List;

public interface IAccountService {
    LonginVo login(LonginBo longinBo);

    SysUser info();

    List<MenuListVo> menus();
}
