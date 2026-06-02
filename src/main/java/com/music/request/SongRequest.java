package com.music.request;

import lombok.Data;

@Data
public class SongRequest {

    /**
     * id
     */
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

    /**
     * 歌曲名称
     */
    private String songName;

    /**
     * 歌曲简介
     */
    private String songIntroduction;

    /**
     *  歌曲封面图片地址
     */
    private String songPic;

    /**
     * 歌曲地址
     */
    private String songUrl;

    /**
     * 歌词
     */
    private String songLyric;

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

        if (isBlank(songName)) {
            return "歌曲名称不能为空";
        }

        if (isBlank(songIntroduction)) {
            return "歌曲简介不能为空";
        }

        if (isBlank(songPic)) {
            return "歌曲封面图片地址不能为空";
        }

        if (isBlank(songUrl)) {
            return "歌曲地址不能为空";
        }

        if (isBlank(songLyric)) {
            return "歌词不能为空";
        }

        return null;
    }

  private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

}
