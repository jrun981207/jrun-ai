package com.run.service;

import com.run.Bo.LonginBo;
import com.run.Vo.LonginVo;

public interface IAccountService {
    LonginVo login(LonginBo longinBo);
}
