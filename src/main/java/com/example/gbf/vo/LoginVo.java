package com.example.gbf.vo;

import com.example.gbf.validator.IsMobile;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class LoginVo {
    @NotNull
    @IsMobile
    //自定义模板
    private String mobile;

    @NotNull
    @Length(max = 32)
    private String password;
}
