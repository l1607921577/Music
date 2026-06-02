package com.music.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/*
收藏
 */
@TableName("collect")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Collect {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private Integer userId;
    private Integer songId; // 可为空
    private Integer songListId; // 可为空
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
