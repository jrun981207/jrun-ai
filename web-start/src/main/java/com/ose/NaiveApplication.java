package com.ose;


import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;


@SpringBootApplication
@MapperScan("com.ose.**")
@ComponentScan(basePackages = {"com.ose","org.n3r"})
public class NaiveApplication {
    public static void main(String[] args) {
        SpringApplication.run(NaiveApplication.class,args);
    }
}
