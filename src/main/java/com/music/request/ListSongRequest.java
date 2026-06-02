package com.music.request;

import lombok.Data;

@Data
public class ListSongRequest {
    private Integer id;
    private Integer songId;
    private Integer songListId;
    public String validate() {
        if (songId == null) {
            return "歌曲ID不能为空";
        }
        if (songListId == null) {
            return "歌单ID不能为空";
        }
        return null;
    }
}
