package com.fanzhou.loader;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Result<T> implements Serializable {
    public static final int ERRORCODE_1 = -1;
    public static final int STATUS_ERROR = 0;
    public static final int STATUS_SUCCESS = 1;
    public static final String SUCCESS = "success";
    private String _from;
    private T data;
    private int errorCode;
    private String message;
    private String rawData;
    private int result;
    private int status;

    public T getData() {
        return this.data;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getMessage() {
        return this.message;
    }

    public String getRawData() {
        return this.rawData;
    }

    public int getResult() {
        return this.result;
    }

    public int getStatus() {
        return this.status;
    }

    public String get_from() {
        return this._from;
    }

    public void setData(T data) {
        this.data = data;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setRawData(String rawData) {
        this.rawData = rawData;
    }

    public void setResult(int pResult) {
        this.result = pResult;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void set_from(String _from) {
        this._from = _from;
    }

    public String toString() {
        return "Result{rawData='" + this.rawData + "', data=" + this.data + ", status=" + this.status + ", message='" + this.message + "', errorCode=" + this.errorCode + ", result=" + this.result + ", _from='" + this._from + "'}";
    }
}
