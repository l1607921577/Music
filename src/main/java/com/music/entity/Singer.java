package com.music.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/*
歌手
 */
@TableName("singer")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Singer {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private String introduction;
    private String pic;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;
}
