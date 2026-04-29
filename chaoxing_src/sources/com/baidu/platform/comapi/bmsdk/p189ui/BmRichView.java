package com.baidu.platform.comapi.bmsdk.p189ui;

import com.baidu.platform.comapi.bmsdk.BmObject;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmRichView extends BmObject {

    /* renamed from: a */
    private int f14717a;

    /* renamed from: b */
    private int f14718b;

    /* renamed from: c */
    private BmAnimation f14719c;

    /* renamed from: d */
    private float f14720d;

    /* renamed from: e */
    private float f14721e;

    /* renamed from: f */
    private float f14722f;

    /* renamed from: g */
    private String f14723g;

    /* renamed from: h */
    private BmBaseUI f14724h;

    private static native boolean nativeAddRichUIOption(long j11, long j12);

    private static native boolean nativeBuildRichViewByString(String str);

    private static native boolean nativeBuildRichViewByTemplete(String str);

    private static native long nativeCreate();

    private static native boolean nativeDelRichUIOption(long j11, long j12);

    private static native boolean nativeSetAnimation(long j11, long j12);

    private static native boolean nativeSetCollisionBehavior(long j11, int i11);

    private static native boolean nativeSetCollisionBorder(long j11, int i11, int i12, int i13, int i14);

    private static native boolean nativeSetCollisionLineTagId(long j11, int i11);

    private static native boolean nativeSetCollisionPriority(long j11, short s11);

    private static native boolean nativeSetDrawFullscreenMaskFlag(long j11, boolean z11);

    private static native boolean nativeSetLocated(long j11, int i11);

    private static native boolean nativeSetOffsetX(long j11, int i11, int i12);

    private static native boolean nativeSetOffsetY(long j11, int i11, int i12);

    private static native boolean nativeSetOpacity(long j11, float f11);

    private static native boolean nativeSetScale(long j11, float f11);

    private static native boolean nativeSetScaleX(long j11, float f11);

    private static native boolean nativeSetScaleY(long j11, float f11);

    private static native boolean nativeSetShowLevel(long j11, int i11, int i12);

    private static native boolean nativeSetView(long j11, long j12);

    private static native boolean nativeSetVisibility(long j11, int i11);

    /* renamed from: a */
    public boolean m16242a(BmBaseUI bmBaseUI) {
        this.f14724h = bmBaseUI;
        return nativeSetView(this.nativeInstance, (bmBaseUI != null ? Long.valueOf(bmBaseUI.getNativeInstance()) : null).longValue());
    }

    /* renamed from: b */
    public boolean m16245b(int i11) {
        this.f14718b = i11;
        return nativeSetLocated(this.nativeInstance, i11);
    }

    /* renamed from: c */
    public boolean m16247c(int i11) {
        this.f14717a = i11;
        return nativeSetVisibility(this.nativeInstance, i11);
    }

    public BmRichView() {
        super(30, nativeCreate());
        this.f14717a = 1;
        this.f14718b = 2;
        this.f14719c = null;
        this.f14720d = 1.0f;
        this.f14721e = 1.0f;
        this.f14722f = 1.0f;
        this.f14723g = "";
        this.f14724h = null;
    }

    /* renamed from: a */
    public BmBaseUI m16237a(long j11) {
        BmBaseUI bmBaseUI = this.f14724h;
        if (bmBaseUI != null) {
            return bmBaseUI.mo16221a(j11);
        }
        return null;
    }

    /* renamed from: b */
    public boolean m16244b(float f11) {
        this.f14721e = f11;
        return nativeSetScaleX(this.nativeInstance, f11);
    }

    /* renamed from: c */
    public boolean m16246c(float f11) {
        this.f14722f = f11;
        return nativeSetScaleY(this.nativeInstance, f11);
    }

    /* renamed from: a */
    public boolean m16240a(int i11, int i12) {
        return nativeSetShowLevel(this.nativeInstance, i11, i12);
    }

    /* renamed from: a */
    public boolean m16239a(int i11) {
        return nativeSetCollisionBehavior(this.nativeInstance, i11);
    }

    /* renamed from: a */
    public boolean m16243a(short s11) {
        return nativeSetCollisionPriority(this.nativeInstance, s11);
    }

    /* renamed from: a */
    public boolean m16241a(BmAnimation bmAnimation) {
        this.f14719c = bmAnimation;
        return nativeSetAnimation(this.nativeInstance, bmAnimation == null ? 0L : bmAnimation.getNativeInstance());
    }

    /* renamed from: a */
    public boolean m16238a(float f11) {
        this.f14721e = f11;
        this.f14722f = f11;
        return nativeSetScale(this.nativeInstance, f11);
    }
}
