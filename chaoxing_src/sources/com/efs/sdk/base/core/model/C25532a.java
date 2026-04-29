package com.efs.sdk.base.core.model;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.model.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25532a {

    /* renamed from: a */
    String f97247a;

    /* renamed from: b */
    byte f97248b;

    /* renamed from: c */
    int f97249c = 0;

    /* renamed from: d */
    String f97250d = "none";

    /* renamed from: e */
    int f97251e = 1;

    /* renamed from: f */
    long f97252f = 0;

    /* renamed from: g */
    int f97253g = 1;

    /* renamed from: h */
    String f97254h = "";

    /* renamed from: i */
    String f97255i = "";

    /* renamed from: j */
    long f97256j = 0;

    /* renamed from: k */
    long f97257k = 0;

    public C25532a(String str, byte b11) {
        this.f97248b = (byte) 2;
        this.f97247a = str;
        if (b11 > 0 && 3 >= b11) {
            this.f97248b = b11;
            return;
        }
        throw new IllegalArgumentException("log protocol flag invalid : ".concat(String.valueOf((int) b11)));
    }
}
