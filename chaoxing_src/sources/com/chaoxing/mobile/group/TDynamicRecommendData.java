package com.chaoxing.mobile.group;

import com.fanzhou.loader.DataParser;
import java.io.Serializable;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TDynamicRecommendData<T> implements Serializable {
    private TDynamicRecommendList<T> data;
    private String errorMsg;
    private String msg;
    private int result;

    public static Type getType(Class clazz) {
        return DataParser.type(TDynamicRecommendData.class, clazz);
    }

    public TDynamicRecommendList<T> getData() {
        return this.data;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(TDynamicRecommendList<T> data) {
        this.data = data;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }
}
