package com.music.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
/*
管理员
 */
@TableName("admin")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Admin {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String username;
    private String password;
    private String introduction;
    @TableField(fill = FieldFill.INSERT) //增加数据 自动填充
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.UPDATE) //更新数据 自动填充
    private LocalDateTime updateTime;
}
