package com.ychs;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@MapperScan("com.ychs.web.*.mapper")
@SpringBootApplication
public class YchsBaseWebApplication {
    public static void main(String[] args) {
        SpringApplication.run(YchsBaseWebApplication.class,args);
    }
}
