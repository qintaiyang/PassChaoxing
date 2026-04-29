package com.baidu.platform.comapi.bmsdk.style;

import com.baidu.platform.comapi.bmsdk.BmObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmLineStyle extends BmObject {

    /* renamed from: a */
    private int f14680a;

    /* renamed from: b */
    private int f14681b;

    /* renamed from: c */
    private int f14682c;

    /* renamed from: d */
    private BmBitmapResource f14683d;

    /* renamed from: e */
    private int f14684e;

    /* renamed from: f */
    private int f14685f;

    /* renamed from: g */
    private int f14686g;

    /* renamed from: h */
    private int f14687h;

    /* renamed from: i */
    private int f14688i;

    private static native long nativeCreate();

    private static native boolean nativeSetBitmapResource(long j11, long j12);

    private static native boolean nativeSetBmpResId(long j11, int i11);

    private static native boolean nativeSetColor(long j11, int i11);

    private static native boolean nativeSetLineResId(long j11, int i11);

    private static native boolean nativeSetLineType(long j11, int i11);

    private static native boolean nativeSetStrokeColor(long j11, int i11);

    private static native boolean nativeSetStrokeWidth(long j11, int i11);

    private static native boolean nativeSetTextureOption(long j11, int i11);

    private static native boolean nativeSetWidth(long j11, int i11);

    /* renamed from: a */
    public boolean m16197a(int i11) {
        this.f14682c = i11;
        return nativeSetColor(this.nativeInstance, C5152a.m16216a(i11));
    }

    /* renamed from: b */
    public boolean m16199b(int i11) {
        this.f14688i = i11;
        return nativeSetLineType(this.nativeInstance, i11);
    }

    /* renamed from: c */
    public boolean m16200c(int i11) {
        this.f14687h = i11;
        return nativeSetTextureOption(this.nativeInstance, i11);
    }

    /* renamed from: d */
    public boolean m16201d(int i11) {
        int i12 = i11 / 2;
        this.f14684e = i12;
        return nativeSetWidth(this.nativeInstance, i12);
    }

    public BmLineStyle() {
        super(51, nativeCreate());
        this.f14680a = 0;
        this.f14681b = 0;
        this.f14682c = 0;
        this.f14683d = null;
        this.f14684e = 0;
        this.f14685f = 0;
        this.f14686g = 0;
        this.f14687h = 0;
        this.f14688i = 0;
    }

    /* renamed from: a */
    public boolean m16198a(BmBitmapResource bmBitmapResource) {
        this.f14683d = bmBitmapResource;
        this.f14681b = 0;
        this.f14680a = 0;
        return nativeSetBitmapResource(this.nativeInstance, bmBitmapResource.getNativeInstance());
    }
}
