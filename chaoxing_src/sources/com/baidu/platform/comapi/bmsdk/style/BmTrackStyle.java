package com.baidu.platform.comapi.bmsdk.style;

import com.baidu.platform.comapi.bmsdk.BmObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmTrackStyle extends BmObject {

    /* renamed from: a */
    private int f14697a;

    /* renamed from: b */
    private int f14698b;

    /* renamed from: c */
    private BmBitmapResource f14699c;

    /* renamed from: d */
    private float f14700d;

    /* renamed from: e */
    private BmBitmapResource f14701e;

    /* renamed from: f */
    private float f14702f;

    /* renamed from: g */
    private int f14703g;

    private static native long nativeCreate();

    private static native boolean nativeSetBitmapResource(long j11, long j12);

    private static native boolean nativeSetColor(long j11, int i11);

    private static native boolean nativeSetOpacity(long j11, float f11);

    private static native boolean nativeSetPaletteBitmapResource(long j11, long j12);

    private static native boolean nativeSetPaletteOpacity(long j11, float f11);

    private static native boolean nativeSetTrackType(long j11, int i11);

    private static native boolean nativeSetWidth(long j11, int i11);

    /* renamed from: a */
    public boolean m16211a(int i11) {
        this.f14698b = i11;
        return nativeSetTrackType(this.nativeInstance, i11);
    }

    /* renamed from: b */
    public boolean m16214b(int i11) {
        this.f14697a = i11;
        return nativeSetWidth(this.nativeInstance, i11);
    }

    public BmTrackStyle() {
        super(61, nativeCreate());
        this.f14697a = 0;
        this.f14698b = 0;
        this.f14699c = null;
        this.f14700d = 0.0f;
        this.f14701e = null;
        this.f14702f = 0.0f;
        this.f14703g = 0;
    }

    /* renamed from: a */
    public boolean m16212a(BmBitmapResource bmBitmapResource) {
        this.f14699c = bmBitmapResource;
        return nativeSetBitmapResource(this.nativeInstance, bmBitmapResource.getNativeInstance());
    }

    /* renamed from: b */
    public boolean m16215b(BmBitmapResource bmBitmapResource) {
        this.f14701e = bmBitmapResource;
        return nativeSetPaletteBitmapResource(this.nativeInstance, bmBitmapResource.getNativeInstance());
    }

    /* renamed from: a */
    public boolean m16210a(float f11) {
        this.f14700d = f11;
        return nativeSetOpacity(this.nativeInstance, f11);
    }

    /* renamed from: b */
    public boolean m16213b(float f11) {
        this.f14702f = f11;
        return nativeSetPaletteOpacity(this.nativeInstance, f11);
    }
}
