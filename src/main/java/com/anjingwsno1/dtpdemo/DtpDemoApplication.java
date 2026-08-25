package com.anjingwsno1.dtpdemo;

import org.dromara.dynamictp.core.spring.EnableDynamicTp;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableDynamicTp
@SpringBootApplication
public class DtpDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DtpDemoApplication.class, args);
    }

}
