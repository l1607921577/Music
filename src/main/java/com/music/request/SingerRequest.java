package com.music.request;

import lombok.Data;

@Data
public class SingerRequest {
    private Integer id;

    /**
     * 歌手名称
     */
    private String singerName;

    /**
     * 歌手简介
     */
    private String singerIntroduction;

    /**
     * 歌手头像
     */
    private String singerPic;


    public String validate() {

        if (isBlank(singerName)) {
            return "歌手名称不能为空";
        }

        if (isBlank(singerIntroduction)) {
            return "歌手简介不能为空";
        }

        if (isBlank(singerPic)) {
            return "歌手头像不能为空";
        }
        return null;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}