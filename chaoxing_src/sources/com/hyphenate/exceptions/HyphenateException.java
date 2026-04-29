package com.hyphenate.exceptions;

import com.hyphenate.chat.adapter.EMAError;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HyphenateException extends Exception {
    private static final long serialVersionUID = 1;
    protected String desc;
    protected int errorCode;

    public HyphenateException() {
        this.errorCode = -1;
        this.desc = "";
    }

    public String getDescription() {
        return this.desc;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(int i11) {
        this.errorCode = i11;
    }

    public HyphenateException(String str) {
        super(str);
        this.errorCode = -1;
        this.desc = "";
    }

    public HyphenateException(EMAError eMAError) {
        super(eMAError.errMsg());
        this.errorCode = -1;
        this.desc = "";
        this.errorCode = eMAError.errCode();
        this.desc = eMAError.errMsg();
    }

    public HyphenateException(String str, Throwable th2) {
        super(str);
        this.errorCode = -1;
        this.desc = "";
        super.initCause(th2);
    }

    public HyphenateException(int i11, String str) {
        super(str);
        this.errorCode = i11;
        this.desc = str;
    }
}
