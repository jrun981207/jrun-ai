package com.run.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class AppConfig {

    @Value("${mybatis-plus.generator-url}")
    public String generatorUrl;

    @Value("${mybatis-plus.generator-name}")
    public String generatorName;

    @Value("${mybatis-plus.generator-password}")
    public String generatorPassword;

    public AppConfig() {
    }
}
