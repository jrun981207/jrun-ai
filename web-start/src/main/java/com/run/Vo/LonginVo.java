package com.run.Vo;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Setter
@Getter
public class LonginVo {

    /**
     * Token信息
     */
    private String token;

    private Map<String, List<Map<String, Object>>> enumList;
}
