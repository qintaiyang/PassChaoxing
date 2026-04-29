package com.baidu.platform.comapi.bmsdk.style;

import com.baidu.platform.comapi.bmsdk.BmObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmSurfaceStyle extends BmObject {

    /* renamed from: a */
    private int f14689a;

    /* renamed from: b */
    private int f14690b;

    /* renamed from: c */
    private BmBitmapResource f14691c;

    private static native long nativeCreate();

    private static native boolean nativeSetBitmapResource(long j11, long j12);

    private static native boolean nativeSetBmpResId(long j11, int i11);

    private static native boolean nativeSetColor(long j11, int i11);

    /* renamed from: a */
    public boolean m16202a(int i11) {
        this.f14690b = i11;
        return nativeSetColor(this.nativeInstance, C5152a.m16216a(i11));
    }

    public BmSurfaceStyle() {
        super(53, nativeCreate());
        this.f14689a = 0;
        this.f14690b = 0;
        this.f14691c = null;
    }

    /* renamed from: a */
    public boolean m16203a(BmBitmapResource bmBitmapResource) {
        this.f14691c = bmBitmapResource;
        this.f14689a = 0;
        return nativeSetBitmapResource(this.nativeInstance, bmBitmapResource.getNativeInstance());
    }
}
