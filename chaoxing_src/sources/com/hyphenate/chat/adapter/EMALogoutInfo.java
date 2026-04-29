package com.hyphenate.chat.adapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMALogoutInfo {
    private String deviceExt;
    private String deviceInfo;
    private String errorDesc;

    public String getDeviceExt() {
        return this.deviceExt;
    }

    public String getDeviceInfo() {
        return this.deviceInfo;
    }

    public String getErrorDesc() {
        return this.errorDesc;
    }

    public void setDeviceExt(String str) {
        this.deviceExt = str;
    }

    public void setDeviceInfo(String str) {
        this.deviceInfo = str;
    }

    public void setErrorDesc(String str) {
        this.errorDesc = str;
    }

    public EMALogoutInfo(String str, String str2, String str3) {
        this.errorDesc = str;
        this.deviceInfo = str2;
        this.deviceExt = str3;
    }
}
