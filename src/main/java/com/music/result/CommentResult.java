package com.music.result;

import lombok.Data;

/*
统一返回结果
 */
@Data
public class CommentResult {
    private Integer code;
    private String message;
    private Object data;

    public CommentResult() {}

    public CommentResult(Integer code, String message, Object data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static CommentResult success() {
        return new CommentResult(200, "success", null);
    }

    public static CommentResult success(Object data) {
        return new CommentResult(200, "success", data);
    }

    public static CommentResult error(String message) {
        return new CommentResult(500, message, null);
    }

    public static CommentResult error(Integer code, String message) {
        return new CommentResult(code, message, null);
    }
}
