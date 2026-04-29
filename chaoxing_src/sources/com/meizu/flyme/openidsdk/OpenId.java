package com.meizu.flyme.openidsdk;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class OpenId {
    public int code;
    public long expiredTime;
    public String type;
    public String value;

    public native boolean isValid();

    public native void setDataExpired();

    public native void updateCode(int i11);

    public native void updateExpiredTime(long j11);

    public native void updateValue(String str);

    public OpenId(String str) {
        this.type = str;
    }
}
