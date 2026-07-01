package com.hioas.example.crud;

import com.hioas.framework.crud.EnableDynamicEndpoints;
import io.github.cdimascio.dotenv.Dotenv;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication(scanBasePackages = {"com.hioas.example.crud", "com.hioas.framework"})
@EnableDynamicEndpoints(basePackages="com.hioas.example.crud.endpoint")
@MapperScan("com.hioas.example.crud.mapper")
public class CrudApplication {

    public static void main(String[] args) {
        System.setProperty("user.timezone", "Asia/Shanghai");
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Shanghai"));

        String property = System.getProperty("user.home");
        Dotenv dotenv = Dotenv.configure()
                .directory(property )
                .ignoreIfMissing()
                .load();
        dotenv.entries().forEach(entry -> System.setProperty(entry.getKey(), entry.getValue()));

        SpringApplication.run(CrudApplication.class, args);
    }

}
