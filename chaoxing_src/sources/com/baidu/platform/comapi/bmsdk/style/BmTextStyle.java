package com.baidu.platform.comapi.bmsdk.style;

import com.baidu.platform.comapi.bmsdk.BmObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmTextStyle extends BmObject implements Cloneable {

    /* renamed from: a */
    private int f14692a;

    /* renamed from: b */
    private int f14693b;

    /* renamed from: c */
    private int f14694c;

    /* renamed from: d */
    private int f14695d;

    /* renamed from: e */
    private int f14696e;

    private static native long nativeCreate();

    private static native boolean nativeSetBorderColor(long j11, int i11);

    private static native boolean nativeSetBorderWidth(long j11, int i11);

    private static native boolean nativeSetFontOption(long j11, int i11);

    private static native boolean nativeSetTextColor(long j11, int i11);

    private static native boolean nativeSetTextSize(long j11, int i11);

    /* renamed from: a */
    public boolean m16205a(int i11) {
        this.f14694c = i11;
        return nativeSetBorderColor(this.nativeInstance, C5152a.m16216a(i11));
    }

    /* renamed from: b */
    public boolean m16206b(int i11) {
        this.f14695d = i11;
        return nativeSetBorderWidth(this.nativeInstance, i11);
    }

    /* renamed from: c */
    public boolean m16207c(int i11) {
        this.f14696e = i11;
        return nativeSetFontOption(this.nativeInstance, i11);
    }

    /* renamed from: d */
    public boolean m16208d(int i11) {
        this.f14692a = i11;
        return nativeSetTextColor(this.nativeInstance, C5152a.m16216a(i11));
    }

    /* renamed from: e */
    public boolean m16209e(int i11) {
        this.f14693b = i11;
        return nativeSetTextSize(this.nativeInstance, i11);
    }

    public BmTextStyle() {
        super(54, nativeCreate());
        this.f14692a = -13421773;
        this.f14693b = 22;
        this.f14694c = 0;
        this.f14695d = 0;
        this.f14696e = 0;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BmTextStyle clone() {
        BmTextStyle bmTextStyle = new BmTextStyle();
        bmTextStyle.m16208d(this.f14692a);
        bmTextStyle.m16209e(this.f14693b);
        bmTextStyle.m16205a(this.f14694c);
        bmTextStyle.m16206b(this.f14695d);
        bmTextStyle.m16207c(this.f14696e);
        return bmTextStyle;
    }
}
