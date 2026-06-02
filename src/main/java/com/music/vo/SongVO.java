package com.music.vo;

import lombok.Data;
import java.time.LocalDateTime;
@Data
public class SongVO {
    private Integer id;
    private String name;
    private String introduction;
    private String pic;
    private String lyric;
    private String url;
    private String singerName;  // ← 额外加上歌手名
    private LocalDateTime createTime;
}
