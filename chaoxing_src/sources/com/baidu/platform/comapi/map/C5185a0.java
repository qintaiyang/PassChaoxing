package com.baidu.platform.comapi.map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.map.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5185a0 {

    /* renamed from: a */
    private int f14995a;

    /* renamed from: b */
    private int f14996b;

    /* renamed from: c */
    private int f14997c;

    /* renamed from: d */
    private int f14998d;

    /* renamed from: c */
    public static int m16365c(int i11) {
        return ((i11 & 16711680) >> 16) | ((-16777216) & i11) | ((i11 & 255) << 16) | (65280 & i11);
    }

    /* renamed from: a */
    public C5185a0 m16367a(int i11) {
        this.f14995a = i11;
        return this;
    }

    /* renamed from: b */
    public C5185a0 m16369b(int i11) {
        this.f14996b = i11;
        return this;
    }

    /* renamed from: a */
    public int m16366a() {
        return this.f14995a;
    }

    /* renamed from: b */
    public int m16368b() {
        return this.f14997c;
    }

    /* renamed from: c */
    public int m16370c() {
        return this.f14998d;
    }

    /* renamed from: d */
    public int m16371d() {
        return this.f14996b;
    }

    public String toString() {
        return "Style: color:" + Integer.toHexString(this.f14995a) + " width:" + this.f14996b + " fillcolor:" + Integer.toHexString(this.f14997c);
    }
}
