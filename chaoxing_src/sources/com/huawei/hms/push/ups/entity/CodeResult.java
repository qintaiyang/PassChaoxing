package com.huawei.hms.push.ups.entity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CodeResult {

    /* renamed from: a */
    private int f103604a;

    /* renamed from: b */
    private String f103605b;

    public CodeResult() {
    }

    public CodeResult(int i11) {
        this.f103604a = i11;
    }

    public String getReason() {
        return this.f103605b;
    }

    public int getReturnCode() {
        return this.f103604a;
    }

    public void setReason(String str) {
        this.f103605b = str;
    }

    public void setReturnCode(int i11) {
        this.f103604a = i11;
    }

    public CodeResult(int i11, String str) {
        this.f103604a = i11;
        this.f103605b = str;
    }
}
