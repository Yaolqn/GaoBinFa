package com.example.gbf.config;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

//用于方法上，限制访问频率
//登录校验
@Retention(RetentionPolicy.RUNTIME)//运行时
@Target(ElementType.METHOD)//运行与方法上
public @interface AccessLimit {

    int second();
    int maxCount();
    boolean needLogin() default false;
}
