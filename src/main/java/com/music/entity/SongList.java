package com.music.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/*
歌单
 */
@TableName("song_list")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SongList {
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
