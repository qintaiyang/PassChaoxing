package com.baidu.platform.comapi.bmsdk.p156ui;

import com.baidu.platform.comapi.bmsdk.BmObject;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmRichView extends BmObject {

    /* renamed from: a */
    private int f12990a;

    /* renamed from: b */
    private int f12991b;

    /* renamed from: c */
    private BmAnimation f12992c;

    /* renamed from: d */
    private float f12993d;

    /* renamed from: e */
    private float f12994e;

    /* renamed from: f */
    private float f12995f;

    /* renamed from: g */
    private String f12996g;

    /* renamed from: h */
    private BmBaseUI f12997h;

    private static native boolean nativeAddRichUIOption(long j9, long j10);

    private static native boolean nativeBuildRichViewByString(String str);

    private static native boolean nativeBuildRichViewByTemplete(String str);

    private static native long nativeCreate();

    private static native boolean nativeDelRichUIOption(long j9, long j10);

    private static native boolean nativeSetAnimation(long j9, long j10);

    private static native boolean nativeSetCollisionBehavior(long j9, int i9);

    private static native boolean nativeSetCollisionBorder(long j9, int i9, int i10, int i11, int i12);

    private static native boolean nativeSetCollisionLineTagId(long j9, int i9);

    private static native boolean nativeSetCollisionPriority(long j9, short s9);

    private static native boolean nativeSetDrawFullscreenMaskFlag(long j9, boolean z9);

    private static native boolean nativeSetLocated(long j9, int i9);

    private static native boolean nativeSetOffsetX(long j9, int i9, int i10);

    private static native boolean nativeSetOffsetY(long j9, int i9, int i10);

    private static native boolean nativeSetOpacity(long j9, float f10);

    private static native boolean nativeSetScale(long j9, float f10);

    private static native boolean nativeSetScaleX(long j9, float f10);

    private static native boolean nativeSetScaleY(long j9, float f10);

    private static native boolean nativeSetShowLevel(long j9, int i9, int i10);

    private static native boolean nativeSetView(long j9, long j10);

    private static native boolean nativeSetVisibility(long j9, int i9);

    /* renamed from: a */
    public boolean m12961a(BmBaseUI bmBaseUI) {
        this.f12997h = bmBaseUI;
        return nativeSetView(this.nativeInstance, (bmBaseUI != null ? Long.valueOf(bmBaseUI.getNativeInstance()) : null).longValue());
    }

    /* renamed from: b */
    public boolean m12964b(int i9) {
        this.f12991b = i9;
        return nativeSetLocated(this.nativeInstance, i9);
    }

    /* renamed from: c */
    public boolean m12966c(int i9) {
        this.f12990a = i9;
        return nativeSetVisibility(this.nativeInstance, i9);
    }

    public BmRichView() {
        super(30, nativeCreate());
        this.f12990a = 1;
        this.f12991b = 2;
        this.f12992c = null;
        this.f12993d = 1.0f;
        this.f12994e = 1.0f;
        this.f12995f = 1.0f;
        this.f12996g = "";
        this.f12997h = null;
    }

    /* renamed from: a */
    public BmBaseUI m12956a(long j9) {
        BmBaseUI bmBaseUI = this.f12997h;
        if (bmBaseUI != null) {
            return bmBaseUI.mo12940a(j9);
        }
        return null;
    }

    /* renamed from: b */
    public boolean m12963b(float f10) {
        this.f12994e = f10;
        return nativeSetScaleX(this.nativeInstance, f10);
    }

    /* renamed from: c */
    public boolean m12965c(float f10) {
        this.f12995f = f10;
        return nativeSetScaleY(this.nativeInstance, f10);
    }

    /* renamed from: a */
    public boolean m12959a(int i9, int i10) {
        return nativeSetShowLevel(this.nativeInstance, i9, i10);
    }

    /* renamed from: a */
    public boolean m12958a(int i9) {
        return nativeSetCollisionBehavior(this.nativeInstance, i9);
    }

    /* renamed from: a */
    public boolean m12962a(short s9) {
        return nativeSetCollisionPriority(this.nativeInstance, s9);
    }

    /* renamed from: a */
    public boolean m12960a(BmAnimation bmAnimation) {
        this.f12992c = bmAnimation;
        return nativeSetAnimation(this.nativeInstance, bmAnimation == null ? 0L : bmAnimation.getNativeInstance());
    }

    /* renamed from: a */
    public boolean m12957a(float f10) {
        this.f12994e = f10;
        this.f12995f = f10;
        return nativeSetScale(this.nativeInstance, f10);
    }
}
