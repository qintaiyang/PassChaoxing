package com.huawei.secure.android.common.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SecurityCommonException extends Exception {

    /* renamed from: c */
    private static final long f105462c = 1;

    /* renamed from: a */
    private String f105463a;

    /* renamed from: b */
    private String f105464b;

    public SecurityCommonException() {
    }

    public SecurityCommonException(Throwable th2) {
        super(th2);
    }

    public String getMsgDes() {
        return this.f105464b;
    }

    public String getRetCd() {
        return this.f105463a;
    }

    public SecurityCommonException(String str, Throwable th2) {
        super(str, th2);
    }

    public SecurityCommonException(String str) {
        super(str);
        this.f105464b = str;
    }

    public SecurityCommonException(String str, String str2) {
        this.f105463a = str;
        this.f105464b = str2;
    }
}
