package com.chaoxing.mobile.course.bean;

import com.fanzhou.loader.DataParser;
import com.fanzhou.p294to.DeptUnit;
import com.fanzhou.p294to.TList;
import java.io.Serializable;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TDataList<T> implements Serializable {
    private TList<T> data;
    private String errorMsg;
    private String jsonData;
    private String msg;
    private int result;
    private DeptUnit unit;

    public static Type getType(Class clazz) {
        return DataParser.type(TDataList.class, clazz);
    }

    public TList<T> getData() {
        return this.data;
    }

    public String getErrorMsg() {
        return this.errorMsg;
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

    public DeptUnit getUnit() {
        return this.unit;
    }

    public void setData(TList<T> data) {
        this.data = data;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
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

    public void setUnit(DeptUnit pUnit) {
        this.unit = pUnit;
    }
}
