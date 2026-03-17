package com.example.gbf.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * 应用启动完成后在终端打印初始网页地址，便于开发时快速访问。
 * 地址可在 application.yml 中通过 app.welcome-url 修改。
 */
@Component
public class WelcomeUrlPrinter {

    @Value("${app.welcome-url:http://localhost:8080/login/toLogin}")
    private String welcomeUrl;

    @EventListener(ApplicationReadyEvent.class)
    public void printWelcomeUrl() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("  应用已启动，初始访问地址：");
        System.out.println("  " + welcomeUrl);
        System.out.println("  测试用账号：13609734283");
        System.out.println("  密码：123456");
        System.out.println("========================================");
        System.out.println();
    }
}

