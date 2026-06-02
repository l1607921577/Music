package com.music.request;

import lombok.Data;
import org.springframework.util.StringUtils;

/*
评论请求
 */
@Data
public class CommentRequest {
    private Integer id;
    private Integer userId;
    private Integer songId;
    private String content;
    public String validate() {
        // 1. 用户ID不能为空
        if (userId == null) {
            return "用户ID不能为空";
        }

        // 2. 歌曲ID不能为空（如果支持歌单评论,二选一逻辑）
        if (songId == null) {
            return "歌曲ID不能为空";
        }

        // 3. 评论内容不能为空且不能全是空格
        if (isBlank(content)) {
            return "评论内容不能为空";
        }

        return null;
    }
    /**
     * 字符串空值判断工具
     */
    private boolean isBlank(String value) {
        return !StringUtils.hasText(value);
    }
}