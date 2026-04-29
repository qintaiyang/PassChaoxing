package com.fanzhou.p294to;

import com.fanzhou.loader.DataParser;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TDataPageOffList<T> {
    private TPageOffList<T> data;
    private String errorMsg;
    private String jsonData;
    private String msg;
    private int result;

    public static Type getType(Class clazz) {
        return DataParser.type(TDataPageOffList.class, clazz);
    }

    public TPageOffList<T> getData() {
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

    public void setData(TPageOffList<T> data) {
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
}
