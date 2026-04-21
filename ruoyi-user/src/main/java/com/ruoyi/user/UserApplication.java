/**
 * 文件名称: UserApplication.java
 * 作者: Codex
 * 创建日期: 2026-04-09
 * 文件描述: ruoyi-user 模块启动入口，负责装配若依云公共配置与 Mapper 扫描能力。
 */
package com.ruoyi.user;

import com.ruoyi.common.security.annotation.EnableCustomConfig;
import com.ruoyi.common.security.annotation.EnableRyFeignClients;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 会员模块启动类。
 *
 * 职责:
 * 1. 启动 `ruoyi-user` 微服务。
 * 2. 开启若依云公共配置、Feign 支持与 Mapper 扫描。
 */
@EnableCustomConfig
@EnableRyFeignClients
@SpringBootApplication
@MapperScan("com.ruoyi.user.mapper")
public class UserApplication
{
    /**
     * 启动会员模块。
     *
     * @param args 启动参数
     */
    public static void main(String[] args)
    {
        SpringApplication.run(UserApplication.class, args);
    }
}
