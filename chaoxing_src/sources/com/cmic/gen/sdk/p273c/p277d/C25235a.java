package com.cmic.gen.sdk.p273c.p277d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.c.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25235a {

    /* renamed from: a */
    private int f95881a;

    /* renamed from: b */
    private String f95882b;

    /* renamed from: a */
    public int m103131a() {
        return this.f95881a;
    }

    /* renamed from: a */
    public static C25235a m103130a(int i11) {
        switch (i11) {
            case 102102:
                return new C25235a(102102, "网络异常");
            case 102223:
                return new C25235a(102223, "数据解析异常");
            case 102508:
                return new C25235a(102508, "数据网络切换失败");
            case 200025:
                return new C25235a(200025, "登录超时");
            case 200039:
                return new C25235a(200039, "电信取号接口失败");
            case 200050:
                return new C25235a(200050, "EOF异常");
            default:
                return new C25235a(i11, "网络异常");
        }
    }

    /* renamed from: b */
    public String m103132b() {
        return this.f95882b;
    }

    private C25235a(int i11, String str) {
        this.f95881a = i11;
        this.f95882b = str;
    }
}
