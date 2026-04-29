package com.fanzhou.p294to;

import android.content.Context;
import com.fanzhou.util.C26119y;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TMsg_New<T> implements Serializable {
    private static final long serialVersionUID = 1918671084948481006L;
    private String errorMsg;
    private long lastGetTime;
    private String mcode;
    private T msg;
    private PagesOffset pagesOffset;
    private int result;

    public static <T> TMsg_New<T> generateErrorResult(Context context, Exception e11, String errorMsg) {
        TMsg_New<T> tMsg_New = new TMsg_New<>();
        tMsg_New.setResult(0);
        if (e11 != null) {
            tMsg_New.setErrorMsg(C26119y.m106894K(context, e11));
            return tMsg_New;
        }
        tMsg_New.setErrorMsg(errorMsg);
        return tMsg_New;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public long getLastGetTime() {
        return this.lastGetTime;
    }

    public String getMcode() {
        return this.mcode;
    }

    public T getMsg() {
        return this.msg;
    }

    public PagesOffset getPagesOffset() {
        return this.pagesOffset;
    }

    public int getResult() {
        return this.result;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setLastGetTime(long lastGetTime) {
        this.lastGetTime = lastGetTime;
    }

    public void setMcode(String mcode) {
        this.mcode = mcode;
    }

    public void setMsg(T msg) {
        this.msg = msg;
    }

    public void setPagesOffset(PagesOffset pPagesOffset) {
        this.pagesOffset = pPagesOffset;
    }

    public void setResult(int result) {
        this.result = result;
    }
}
