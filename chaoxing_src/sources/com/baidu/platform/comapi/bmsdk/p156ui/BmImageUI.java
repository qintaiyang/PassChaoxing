package com.baidu.platform.comapi.bmsdk.p156ui;

import com.baidu.platform.comapi.bmsdk.style.BmDrawableResource;
import com.baidu.platform.comapi.bmsdk.style.C4626a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmImageUI extends BmBaseUI {
    private static native long nativeCreate();

    private static native boolean nativeSetBmpResId(long j9, int i9);

    private static native boolean nativeSetColor(long j9, int i9);

    private static native boolean nativeSetDrawableResource(long j9, long j10);

    private static native boolean nativeSetMaskResource(long j9, long j10);

    /* renamed from: b */
    public boolean m12951b(BmDrawableResource bmDrawableResource) {
        return bmDrawableResource != null ? nativeSetDrawableResource(this.nativeInstance, bmDrawableResource.getNativeInstance()) : nativeSetDrawableResource(this.nativeInstance, 0L);
    }

    /* renamed from: e */
    public boolean m12952e(int i9) {
        return nativeSetColor(this.nativeInstance, C4626a.m12935a(i9));
    }

    public BmImageUI() {
        super(34, nativeCreate());
    }
}
