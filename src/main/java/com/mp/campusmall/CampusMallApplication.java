package com.mp.campusmall;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@MapperScan("com.mp.campusmall.mapper")
@ComponentScan(basePackages = {"com.mp.campusmall", "properties"})
@EnableTransactionManagement //开启注解方式的事务管理
public class CampusMallApplication {
    public static void main(String[] args) {
        SpringApplication.run(CampusMallApplication.class, args);
    }

}
