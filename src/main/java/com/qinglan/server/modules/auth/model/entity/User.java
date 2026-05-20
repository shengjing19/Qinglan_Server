package com.qinglan.server.modules.auth.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("user") // 对应数据库表名
public class User {
    // 对应库里的 UID 字段，主键自增
    @TableId(value = "UID", type = IdType.AUTO)
    private Integer uid;
    private String username;
    private String password;
    private String useremail;
    private String role;
}