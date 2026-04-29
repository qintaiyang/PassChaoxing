package com.baidu.platform.comapi.map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4659a0 {

    /* renamed from: a */
    private int f13268a;

    /* renamed from: b */
    private int f13269b;

    /* renamed from: c */
    private int f13270c;

    /* renamed from: d */
    private int f13271d;

    /* renamed from: c */
    public static int m13084c(int i9) {
        return ((i9 & 16711680) >> 16) | ((-16777216) & i9) | ((i9 & 255) << 16) | (65280 & i9);
    }

    /* renamed from: a */
    public C4659a0 m13086a(int i9) {
        this.f13268a = i9;
        return this;
    }

    /* renamed from: b */
    public C4659a0 m13088b(int i9) {
        this.f13269b = i9;
        return this;
    }

    /* renamed from: a */
    public int m13085a() {
        return this.f13268a;
    }

    /* renamed from: b */
    public int m13087b() {
        return this.f13270c;
    }

    /* renamed from: c */
    public int m13089c() {
        return this.f13271d;
    }

    /* renamed from: d */
    public int m13090d() {
        return this.f13269b;
    }

    public String toString() {
        return "Style: color:" + Integer.toHexString(this.f13268a) + " width:" + this.f13269b + " fillcolor:" + Integer.toHexString(this.f13270c);
    }
}
