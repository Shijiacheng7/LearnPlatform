package com.learnplatform.util;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

/**
 * 统一返回结果工具类
 */
@Data
public class ResultUtil {
    private Integer code;
    private String msg;
    private Map<String, Object> data = new HashMap<>();

    private ResultUtil() {
    }

    public static ResultUtil success() {
        ResultUtil result = new ResultUtil();
        result.setCode(200);
        result.setMsg("操作成功");
        return result;
    }

    public static ResultUtil error() {
        ResultUtil result = new ResultUtil();
        result.setCode(400);
        result.setMsg("操作失败");
        return result;
    }

    public static ResultUtil exception(String msg) {
        ResultUtil result = new ResultUtil();
        result.setCode(500);
        result.setMsg(msg);
        return result;
    }

    public ResultUtil data(String key, Object value) {
        this.data.put(key, value);
        return this;
    }

    public ResultUtil msg(String s) {
        this.msg = s;
        return this;
    }
}
