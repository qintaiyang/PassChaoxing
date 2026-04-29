package com.baidu.platform.comapi.bmsdk;

import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BmDrawItem extends BmObject {

    /* renamed from: a */
    protected int f14627a;

    /* renamed from: b */
    protected float f14628b;

    /* renamed from: c */
    protected String f14629c;

    /* renamed from: d */
    short f14630d;

    /* renamed from: e */
    private int f14631e;

    /* renamed from: f */
    private int f14632f;

    /* renamed from: g */
    long f14633g;

    /* renamed from: h */
    protected BmAnimation f14634h;

    private BmDrawItem() {
        super(2, 0L);
        this.f14627a = 1;
        this.f14628b = 1.0f;
        this.f14629c = "";
        this.f14631e = 4;
        this.f14632f = 22;
        this.f14633g = -1L;
        this.f14634h = null;
    }

    private static native boolean nativeSetAnimation(long j11, long j12);

    private static native boolean nativeSetClickable(long j11, boolean z11);

    private static native boolean nativeSetHoleClickable(long j11, boolean z11);

    private static native boolean nativeSetOpacity(long j11, float f11);

    private static native boolean nativeSetShowLevel(long j11, int i11, int i12);

    private static native boolean nativeSetVisibility(long j11, int i11);

    /* renamed from: a */
    public long m16107a() {
        return this.f14633g;
    }

    /* renamed from: b */
    public short m16115b() {
        return this.f14630d;
    }

    /* renamed from: a */
    public void m16108a(long j11) {
        this.f14633g = j11;
    }

    /* renamed from: b */
    public boolean m16116b(int i11) {
        return nativeSetShowLevel(this.nativeInstance, i11, this.f14632f);
    }

    /* renamed from: c */
    public boolean m16118c(int i11) {
        this.f14627a = i11;
        return nativeSetVisibility(this.nativeInstance, i11);
    }

    /* renamed from: a */
    public void m16109a(short s11) {
        this.f14630d = s11;
    }

    /* renamed from: b */
    public boolean m16117b(boolean z11) {
        return nativeSetHoleClickable(this.nativeInstance, z11);
    }

    /* renamed from: a */
    public boolean m16112a(int i11, int i12) {
        this.f14631e = i11;
        this.f14632f = i12;
        return nativeSetShowLevel(this.nativeInstance, i11, i12);
    }

    /* renamed from: a */
    public boolean m16111a(int i11) {
        return nativeSetShowLevel(this.nativeInstance, this.f14631e, i11);
    }

    /* renamed from: a */
    public boolean m16110a(float f11) {
        this.f14628b = f11;
        return nativeSetOpacity(this.nativeInstance, f11);
    }

    public BmDrawItem(int i11, long j11) {
        super(i11, j11);
        this.f14627a = 1;
        this.f14628b = 1.0f;
        this.f14629c = "";
        this.f14631e = 4;
        this.f14632f = 22;
        this.f14633g = -1L;
        this.f14634h = null;
    }

    /* renamed from: a */
    public boolean m16114a(boolean z11) {
        return nativeSetClickable(this.nativeInstance, z11);
    }

    /* renamed from: a */
    public boolean m16113a(BmAnimation bmAnimation) {
        this.f14634h = bmAnimation;
        return nativeSetAnimation(this.nativeInstance, bmAnimation == null ? 0L : bmAnimation.getNativeInstance());
    }
}
