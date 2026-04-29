package com.baidu.platform.comapi.bmsdk.p189ui;

import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmLabelUI extends BmBaseUI {

    /* renamed from: g */
    private String f14715g;

    /* renamed from: h */
    private BmTextStyle f14716h;

    private static native long nativeCreate();

    private static native boolean nativeSetMaxLines(long j11, int i11);

    private static native boolean nativeSetMinLines(long j11, int i11);

    private static native boolean nativeSetStyle(long j11, long j12);

    private static native boolean nativeSetText(long j11, String str);

    /* renamed from: a */
    public boolean m16235a(String str) {
        this.f14715g = str;
        return nativeSetText(this.nativeInstance, str);
    }

    /* renamed from: e */
    public boolean m16236e(int i11) {
        if (i11 <= 0) {
            return false;
        }
        return nativeSetMaxLines(this.nativeInstance, i11);
    }

    public BmLabelUI() {
        super(33, nativeCreate());
        this.f14715g = "";
    }

    /* renamed from: a */
    public boolean m16234a(BmTextStyle bmTextStyle) {
        this.f14716h = bmTextStyle;
        if (bmTextStyle != null) {
            return nativeSetStyle(this.nativeInstance, bmTextStyle.getNativeInstance());
        }
        return nativeSetStyle(this.nativeInstance, 0L);
    }
}
