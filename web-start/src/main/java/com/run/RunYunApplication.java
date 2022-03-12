package com.run;


import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;


@SpringBootApplication
@MapperScan("com.run.**")
@ComponentScan("com.run.*")
public class RunYunApplication {
    public static void main(String[] args) {
        SpringApplication.run(RunYunApplication.class,args);
    }
}
