package com.practo.payload;

import lombok.Data;

@Data
public class JwtDto {
    private String type;
    private String accessToken;
    private String refreshToken;

}
