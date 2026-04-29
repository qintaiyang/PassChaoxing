package com.tencent.open.apireq;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class BaseResp {
    public static final int CODE_ERROR_PARAMS = -2000;
    public static final int CODE_NOT_LOGIN = -2001;
    public static final int CODE_PERMISSION_NOT_GRANTED = -1003;
    public static final int CODE_QQ_LOW_VERSION = -1001;
    public static final int CODE_QQ_NOT_INSTALLED = -1000;
    public static final int CODE_SUCCESS = 0;
    public static final int CODE_UNSUPPORTED_BRANCH = -1002;

    /* renamed from: a */
    private int f115664a = 0;

    /* renamed from: b */
    private String f115665b = "";

    /* renamed from: a */
    public String m123048a(int i11) {
        return "Api call failed.";
    }

    public int getCode() {
        return this.f115664a;
    }

    public String getErrorMsg() {
        return this.f115665b;
    }

    public boolean isSuccess() {
        return this.f115664a == 0;
    }

    public void setCode(int i11) {
        String strM123048a;
        this.f115664a = i11;
        if (i11 == -2001) {
            strM123048a = "Not login.";
        } else if (i11 == -2000) {
            strM123048a = "The given params check failed.";
        } else if (i11 != 0) {
            switch (i11) {
                case -1002:
                    strM123048a = "The QQ branch (e.g. TIM) is not supported";
                    break;
                case -1001:
                    strM123048a = "QQ version is too low.";
                    break;
                case -1000:
                    strM123048a = "QQ is not installed.";
                    break;
                default:
                    strM123048a = m123048a(i11);
                    break;
            }
        } else {
            strM123048a = "";
        }
        setErrorMsg(strM123048a);
    }

    public void setErrorMsg(String str) {
        this.f115665b = str;
    }

    public String toString() {
        return "BaseResp{mCode=" + this.f115664a + ", mErrorMsg='" + this.f115665b + "'}";
    }
}
