package com.example.gbf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 
 * </p>
 *
 * @author Yaolqn
 * @since 2025-09-10
 */
@Data
@TableName("t_user")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID，手机号码
     */
    @TableId("id")
    private Long id;

    @TableField("nickname")
    private String nickname;

    /**
     * MD5加密（MD5（pass明文+固定salt）+salt）
     */
    @TableField("password")
    private String password;

    @TableField("salt")
    private String salt;

    /**
     * 头像
     */
    @TableField("head")
    private String head;

    /**
     * 注册时间
     */
    @TableField("register_date")
    private LocalDateTime registerDate;

    /**
     * 最后一次登录时间
     */
    @TableField("last_login_date")
    private LocalDateTime lastLoginDate;

    /**
     * 登录次数
     */
    @TableField("login_count")
    private Integer loginCount;
}
