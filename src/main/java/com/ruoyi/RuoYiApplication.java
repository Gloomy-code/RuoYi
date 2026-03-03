package com.ruoyi;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 若依管理系统启动类
 *
 * @author ruoyi
 */
@SpringBootApplication
@MapperScan("com.ruoyi.mapper")
public class RuoYiApplication {

    public static void main(String[] args) {
        SpringApplication.run(RuoYiApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  若依管理系统启动成功   ლ(´ڡ`ლ)ﾞ");
    }
}
