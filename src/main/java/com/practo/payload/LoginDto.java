package com.practo.payload;

import lombok.Data;

@Data
public class LoginDto {
    private String email;
    private String mobile;
    private String password;
}
