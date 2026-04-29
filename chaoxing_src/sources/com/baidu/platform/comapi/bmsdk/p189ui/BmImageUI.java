package com.baidu.platform.comapi.bmsdk.p189ui;

import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;
import com.baidu.platform.comapi.bmsdk.style.C5152a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmImageUI extends BmBaseUI {
    private static native long nativeCreate();

    private static native boolean nativeSetBmpResId(long j11, int i11);

    private static native boolean nativeSetColor(long j11, int i11);

    private static native boolean nativeSetDrawableResource(long j11, long j12);

    private static native boolean nativeSetMaskResource(long j11, long j12);

    /* renamed from: b */
    public boolean m16232b(BmDrawableResource bmDrawableResource) {
        return bmDrawableResource != null ? nativeSetDrawableResource(this.nativeInstance, bmDrawableResource.getNativeInstance()) : nativeSetDrawableResource(this.nativeInstance, 0L);
    }

    /* renamed from: e */
    public boolean m16233e(int i11) {
        return nativeSetColor(this.nativeInstance, C5152a.m16216a(i11));
    }

    public BmImageUI() {
        super(34, nativeCreate());
    }
}
