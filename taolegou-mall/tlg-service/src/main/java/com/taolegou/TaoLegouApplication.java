package com.taolegou;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.taolegou.mapper")
@SpringBootApplication
public class TaoLegouApplication {
    public static void main(String[] args) {
        SpringApplication.run(TaoLegouApplication.class, args);
    }
}