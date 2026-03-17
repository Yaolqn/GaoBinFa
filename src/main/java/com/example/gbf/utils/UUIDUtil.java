package com.example.gbf.utils;

import java.util.UUID;

// 生成随机字符串工具类
public class UUIDUtil {

    public static String uuid(){
        return UUID.randomUUID().toString().replace("-", "");
    }
}
