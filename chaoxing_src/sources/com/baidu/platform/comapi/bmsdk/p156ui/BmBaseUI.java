package com.baidu.platform.comapi.bmsdk.p156ui;

import com.baidu.mapapi.map.bmsdk.p116ui.BaseUI;
import com.baidu.platform.comapi.bmsdk.BmObject;
import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;
import com.baidu.platform.comapi.bmsdk.style.C4626a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BmBaseUI extends BmObject {

    /* renamed from: a */
    private int f12981a;

    /* renamed from: b */
    private String f12982b;

    /* renamed from: c */
    private String f12983c;

    /* renamed from: d */
    private boolean f12984d;

    /* renamed from: e */
    private boolean f12985e;

    /* renamed from: f */
    private BaseUI f12986f;

    private BmBaseUI() {
        super(31, 0L);
        this.f12981a = 1;
        this.f12982b = "";
        this.f12983c = "";
        this.f12984d = false;
        this.f12985e = false;
    }

    private static native boolean nativeSetAlignParent(long j9, int i9);

    private static native boolean nativeSetBackground(long j9, long j10);

    private static native boolean nativeSetBackgroundColor(long j9, int i9);

    private static native boolean nativeSetBackgroundResId(long j9, int i9);

    private static native boolean nativeSetBkColorOfLeft(long j9, int i9);

    private static native boolean nativeSetBkColorOfRight(long j9, int i9);

    private static native boolean nativeSetClickable(long j9, boolean z9);

    private static native boolean nativeSetGravity(long j9, int i9);

    private static native boolean nativeSetHeight(long j9, int i9);

    private static native boolean nativeSetLayoutWeight(long j9, int i9);

    private static native boolean nativeSetMargin(long j9, int i9, int i10, int i11, int i12);

    private static native boolean nativeSetPadding(long j9, int i9, int i10, int i11, int i12);

    private static native boolean nativeSetVisibility(long j9, int i9);

    private static native boolean nativeSetWidth(long j9, int i9);

    /* renamed from: a */
    public void m12941a(BaseUI baseUI) {
        this.f12986f = baseUI;
    }

    /* renamed from: a */
    public BaseUI m12939a() {
        return this.f12986f;
    }

    /* renamed from: b */
    public boolean m12946b(int i9) {
        return nativeSetGravity(this.nativeInstance, i9);
    }

    /* renamed from: c */
    public boolean m12947c(int i9) {
        return nativeSetHeight(this.nativeInstance, i9);
    }

    /* renamed from: d */
    public boolean m12948d(int i9) {
        return nativeSetWidth(this.nativeInstance, i9);
    }

    /* renamed from: a */
    public BmBaseUI mo12940a(long j9) {
        if (this.nativeInstance == j9) {
            return this;
        }
        return null;
    }

    /* renamed from: a */
    public boolean m12944a(BmDrawableResource bmDrawableResource) {
        this.f12984d = bmDrawableResource != null;
        if (bmDrawableResource != null) {
            return nativeSetBackground(this.nativeInstance, bmDrawableResource.getNativeInstance());
        }
        return nativeSetBackground(this.nativeInstance, 0L);
    }

    public BmBaseUI(int i9, long j9) {
        super(i9, j9);
        this.f12981a = 1;
        this.f12982b = "";
        this.f12983c = "";
        this.f12984d = false;
        this.f12985e = false;
    }

    /* renamed from: a */
    public boolean m12942a(int i9) {
        this.f12985e = i9 != 0;
        return nativeSetBackgroundColor(this.nativeInstance, C4626a.m12935a(i9));
    }

    /* renamed from: a */
    public boolean m12943a(int i9, int i10, int i11, int i12) {
        return nativeSetPadding(this.nativeInstance, i9, i10, i11, i12);
    }

    /* renamed from: a */
    public boolean m12945a(boolean z9) {
        return nativeSetClickable(this.nativeInstance, z9);
    }
}
