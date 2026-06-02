package com.music.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
歌单-歌曲关联
 */
@TableName("list_song")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListSong {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private Integer songId;
    private Integer songListId;
}
