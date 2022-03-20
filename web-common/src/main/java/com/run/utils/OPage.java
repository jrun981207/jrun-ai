package com.run.utils;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.Map;

public class OPage<T> {

    public Page<T> getPage(Map<String,Object> param){
        long current = 1L;
        long size = 20L;
        if (param.get("current") != null) {
            current = Long.parseLong(param.get("current").toString());
        }

        if (param.get("size") != null) {
            size = Long.parseLong(param.get("size").toString());
        }
        return new Page<>(current,size);
    }
}
