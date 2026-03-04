package com.example.gbf.config;

import com.example.gbf.entity.User;

//在线程中存放User数据
public class UserContext {

    private static ThreadLocal<User> userHolder = new ThreadLocal<User>();

    public static void setUser(User user) {
        userHolder.set(user);
    }

    public static User getUser(){
        return userHolder.get();
    }
}
