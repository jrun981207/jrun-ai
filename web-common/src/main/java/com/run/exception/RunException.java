package com.run.exception;

import java.io.Serializable;

/**
 * 自定义异常类
 */
public class RunException extends RuntimeException implements Serializable {

    private static final long serialVersionUID = 1L;
    private String msg;
    private int code = 500;

    public RunException(String msg) {
        super(msg);
        this.msg = msg;
    }

    public RunException(String msg, Throwable e) {
        super(msg, e);
        this.msg = msg;
    }

    public RunException(int code, String msg) {
        super(msg);
        this.msg = msg;
        this.code = code;
    }

    public RunException(String msg, int code, Throwable e) {
        super(msg, e);
        this.msg = msg;
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }
}
