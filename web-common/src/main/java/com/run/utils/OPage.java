package com.run.utils;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.Map;

public class OPage<T> {

    public Page<T> getPage(Map<String,Object> param){
        long current = 1L;
        long size = 20L;
        if (param.get("page") != null) {
            current = Long.parseLong(param.get("page").toString());
        }

        if (param.get("pageSize") != null) {
            size = Long.parseLong(param.get("pageSize").toString());
        }
        return new Page<>(current,size);
    }
}
