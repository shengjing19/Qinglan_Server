package com.qinglan.server.modules.auth.model.vo;

import lombok.Data;

@Data
public class LoginVO {
    private String token;
    private String username;
    private String email;
}