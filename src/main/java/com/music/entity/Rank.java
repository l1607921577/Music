package com.music.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/*
评分/排行
 */
@TableName("rank")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Rank {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private String introduction;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;
}
