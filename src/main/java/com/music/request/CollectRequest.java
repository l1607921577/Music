package com.music.request;

import lombok.Data;

@Data
public class CollectRequest {
    private Integer id;
    private Integer userId;
    private Integer songId;
    private Integer songListId;
    public String validate() {
        if (userId == null) {
            return "用户名称不能为空";
        }

        if (songId == null && songListId == null) {
            return "歌曲ID和歌单ID不能同时为空";
        }

        return null;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }


}
