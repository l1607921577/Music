package com.music.result;

import com.music.enums.ResultEnum;
import lombok.Data;

@Data
public class Result<T> {
     /**
     * 响应是否成功
     */
    private boolean success;

    /**
     * 响应状态码
     */
    private Integer code;

        /**
     * 响应数据
     */
    private T data;

    /**
     * 响应信息
     */
    private String msg;

       public static <T> Result<T> success() {
        Result<T> result = new Result<>();
        result.setSuccess(true);
        result.setCode(ResultEnum.SUCCESS.getCode());
        result.setMsg(ResultEnum.SUCCESS.getMessage());
        return result;
    }

    public static <T> Result<T> success(T data) {
        Result<T> result = success();
        result.setData(data);
        return result;
    }

    public static <T> Result<T> fail() {
        Result<T> result = new Result<>();
        result.setSuccess(false);
        result.setCode(ResultEnum.FAIL.getCode());
        result.setMsg(ResultEnum.FAIL.getMessage());
        return result;
    }

    public static <T> Result<T> fail(String msg) {
        Result<T> result = fail();
        result.setMsg(msg);
        return result;
    }
}
