package com.systop.asset.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("com.systop.asset.mapper") // 指定Mapper接口所在的包路径
public class MyBatisConfig {

}