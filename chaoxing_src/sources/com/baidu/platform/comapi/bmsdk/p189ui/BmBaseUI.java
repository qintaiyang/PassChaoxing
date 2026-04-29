package com.baidu.platform.comapi.bmsdk.p189ui;

import com.baidu.mapapi.map.bmsdk.p149ui.BaseUI;
import com.baidu.platform.comapi.bmsdk.BmObject;
import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;
import com.baidu.platform.comapi.bmsdk.style.C5152a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BmBaseUI extends BmObject {

    /* renamed from: a */
    private int f14708a;

    /* renamed from: b */
    private String f14709b;

    /* renamed from: c */
    private String f14710c;

    /* renamed from: d */
    private boolean f14711d;

    /* renamed from: e */
    private boolean f14712e;

    /* renamed from: f */
    private BaseUI f14713f;

    private BmBaseUI() {
        super(31, 0L);
        this.f14708a = 1;
        this.f14709b = "";
        this.f14710c = "";
        this.f14711d = false;
        this.f14712e = false;
    }

    private static native boolean nativeSetAlignParent(long j11, int i11);

    private static native boolean nativeSetBackground(long j11, long j12);

    private static native boolean nativeSetBackgroundColor(long j11, int i11);

    private static native boolean nativeSetBackgroundResId(long j11, int i11);

    private static native boolean nativeSetBkColorOfLeft(long j11, int i11);

    private static native boolean nativeSetBkColorOfRight(long j11, int i11);

    private static native boolean nativeSetClickable(long j11, boolean z11);

    private static native boolean nativeSetGravity(long j11, int i11);

    private static native boolean nativeSetHeight(long j11, int i11);

    private static native boolean nativeSetLayoutWeight(long j11, int i11);

    private static native boolean nativeSetMargin(long j11, int i11, int i12, int i13, int i14);

    private static native boolean nativeSetPadding(long j11, int i11, int i12, int i13, int i14);

    private static native boolean nativeSetVisibility(long j11, int i11);

    private static native boolean nativeSetWidth(long j11, int i11);

    /* renamed from: a */
    public void m16222a(BaseUI baseUI) {
        this.f14713f = baseUI;
    }

    /* renamed from: a */
    public BaseUI m16220a() {
        return this.f14713f;
    }

    /* renamed from: b */
    public boolean m16227b(int i11) {
        return nativeSetGravity(this.nativeInstance, i11);
    }

    /* renamed from: c */
    public boolean m16228c(int i11) {
        return nativeSetHeight(this.nativeInstance, i11);
    }

    /* renamed from: d */
    public boolean m16229d(int i11) {
        return nativeSetWidth(this.nativeInstance, i11);
    }

    /* renamed from: a */
    public BmBaseUI mo16221a(long j11) {
        if (this.nativeInstance == j11) {
            return this;
        }
        return null;
    }

    /* renamed from: a */
    public boolean m16225a(BmDrawableResource bmDrawableResource) {
        this.f14711d = bmDrawableResource != null;
        if (bmDrawableResource != null) {
            return nativeSetBackground(this.nativeInstance, bmDrawableResource.getNativeInstance());
        }
        return nativeSetBackground(this.nativeInstance, 0L);
    }

    public BmBaseUI(int i11, long j11) {
        super(i11, j11);
        this.f14708a = 1;
        this.f14709b = "";
        this.f14710c = "";
        this.f14711d = false;
        this.f14712e = false;
    }

    /* renamed from: a */
    public boolean m16223a(int i11) {
        this.f14712e = i11 != 0;
        return nativeSetBackgroundColor(this.nativeInstance, C5152a.m16216a(i11));
    }

    /* renamed from: a */
    public boolean m16224a(int i11, int i12, int i13, int i14) {
        return nativeSetPadding(this.nativeInstance, i11, i12, i13, i14);
    }

    /* renamed from: a */
    public boolean m16226a(boolean z11) {
        return nativeSetClickable(this.nativeInstance, z11);
    }
}
