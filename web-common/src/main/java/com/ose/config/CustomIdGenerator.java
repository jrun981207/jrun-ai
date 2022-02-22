package com.ose.config;

import com.baomidou.mybatisplus.core.incrementer.IdentifierGenerator;

public class CustomIdGenerator implements IdentifierGenerator {

    @Override
    public boolean assignId(Object idValue) {
        return IdentifierGenerator.super.assignId(idValue);
    }

    @Override
    public Number nextId(Object entity) {
        return null;
    }

    @Override
    public String nextUUID(Object entity) {
        return IdentifierGenerator.super.nextUUID(entity);
    }
}
