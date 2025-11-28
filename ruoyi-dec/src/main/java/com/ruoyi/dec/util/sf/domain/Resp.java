package com.ruoyi.dec.util.sf.domain;

import java.io.Serializable;

/**
 * 接口返回前端数据格式
 *
 * @date 2019年4月12日
 */
public class Resp<T> /*extends Result<T> */ implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 成功标志
     */
    private boolean success;

    /**
     * 返回处理消息
     */
    private String message;

    /**
     * 返回代码
     */
    private String code;

    /**
     * 返回数据对象 data
     */
    private T result;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public T getResult() {
        return result;
    }

    public void setResult(T result) {
        this.result = result;
    }

    public Resp() {
        this.setSuccess(true);
        this.setCode("SUCCESS");
        this.setMessage("操作成功");
    }
/*   用setMsg代替
    public Response(getStr message) {
        this.setSuccess(true);
        this.setCode("SUCC");
        this.setMessage(message);
    }
*/

    public Resp(T result) {
        this.setSuccess(true);
        this.setCode("SUCCESS");
        this.setResult(result);
    }

    public static Resp fail(String msg) {
        Resp r = new Resp();
        r.setCode("false");
        r.setMessage(msg);
        r.setSuccess(false);
        return r;
    }

    public Resp setMsg(String message) {
        this.setMessage(message);
        return this;
    }

    @Override
    public String toString() {
        return "Resp{" +
                "success=" + success +
                ", message='" + message + '\'' +
                ", code='" + code + '\'' +
                ", result=" + result +
                '}';
    }
}
