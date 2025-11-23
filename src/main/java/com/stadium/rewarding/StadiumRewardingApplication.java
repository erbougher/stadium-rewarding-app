package com.stadium.rewarding;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import com.stadium.rewarding.config.StadiumConfiguration;

@SpringBootApplication
@EnableConfigurationProperties(StadiumConfiguration.class)
@MapperScan("com.stadium.rewarding.repository.mybatis")
public class StadiumRewardingApplication {
    public static void main(String[] args) {
        SpringApplication.run(StadiumRewardingApplication.class, args);
    }
}