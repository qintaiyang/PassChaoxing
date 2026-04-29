package com.alipay.sdk.app;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.sdk.app.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public enum EnumC4499c {
    SUCCEEDED(9000, "处理成功"),
    FAILED(4000, "系统繁忙，请稍后再试"),
    CANCELED(6001, "用户取消"),
    NETWORK_ERROR(6002, "网络连接异常"),
    PARAMS_ERROR(4001, "参数错误"),
    DOUBLE_REQUEST(5000, "重复请求"),
    PAY_WAITTING(8000, "支付结果确认中");


    /* renamed from: a */
    public int f9718a;

    /* renamed from: b */
    public String f9719b;

    /* renamed from: a */
    public void m12024a(int i11) {
        this.f9718a = i11;
    }

    /* renamed from: b */
    public int m12026b() {
        return this.f9718a;
    }

    /* renamed from: b */
    public static EnumC4499c m12022b(int i11) {
        return i11 != 4001 ? i11 != 5000 ? i11 != 8000 ? i11 != 9000 ? i11 != 6001 ? i11 != 6002 ? FAILED : NETWORK_ERROR : CANCELED : SUCCEEDED : PAY_WAITTING : DOUBLE_REQUEST : PARAMS_ERROR;
    }

    /* renamed from: a */
    public void m12025a(String str) {
        this.f9719b = str;
    }

    EnumC4499c(int i11, String str) {
        this.f9718a = i11;
        this.f9719b = str;
    }

    /* renamed from: a */
    public String m12023a() {
        return this.f9719b;
    }
}
