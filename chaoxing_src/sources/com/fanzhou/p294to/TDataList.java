package com.fanzhou.p294to;

import com.fanzhou.loader.DataParser;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TDataList<T> {
    private TList<T> data;
    private int errorCode;
    private String errorMsg;
    private String json;
    private String jsonData;
    private String msg;
    private int result;
    private boolean status;
    private int total;
    private DeptUnit unit;

    public static Type getType(Class clazz) {
        return DataParser.type(TDataList.class, clazz);
    }

    public TList<T> getData() {
        return this.data;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getJson() {
        return this.json;
    }

    public String getJsonData() {
        return this.jsonData;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public int getTotal() {
        return this.total;
    }

    public DeptUnit getUnit() {
        return this.unit;
    }

    public boolean isStatus() {
        return this.status;
    }

    public void setData(TList<T> data) {
        this.data = data;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setJson(String json) {
        this.json = json;
    }

    public void setJsonData(String jsonData) {
        this.jsonData = jsonData;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public void setUnit(DeptUnit pUnit) {
        this.unit = pUnit;
    }
}
