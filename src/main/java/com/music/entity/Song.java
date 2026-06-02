package com.music.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/*
歌曲(指某一首)
 */
@TableName("song")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Song {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private Integer singerId;
    private String name;
    private String introduction;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 发行时间
    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;
    private String pic;
    private String lyric;
    private String url;
}
