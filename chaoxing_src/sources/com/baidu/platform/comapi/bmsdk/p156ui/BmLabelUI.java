package com.baidu.platform.comapi.bmsdk.p156ui;

import com.baidu.platform.comapi.bmsdk.style.BmTextStyle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BmLabelUI extends BmBaseUI {

    /* renamed from: g */
    private String f12988g;

    /* renamed from: h */
    private BmTextStyle f12989h;

    private static native long nativeCreate();

    private static native boolean nativeSetMaxLines(long j9, int i9);

    private static native boolean nativeSetMinLines(long j9, int i9);

    private static native boolean nativeSetStyle(long j9, long j10);

    private static native boolean nativeSetText(long j9, String str);

    /* renamed from: a */
    public boolean m12954a(String str) {
        this.f12988g = str;
        return nativeSetText(this.nativeInstance, str);
    }

    /* renamed from: e */
    public boolean m12955e(int i9) {
        if (i9 <= 0) {
            return false;
        }
        return nativeSetMaxLines(this.nativeInstance, i9);
    }

    public BmLabelUI() {
        super(33, nativeCreate());
        this.f12988g = "";
    }

    /* renamed from: a */
    public boolean m12953a(BmTextStyle bmTextStyle) {
        this.f12989h = bmTextStyle;
        if (bmTextStyle != null) {
            return nativeSetStyle(this.nativeInstance, bmTextStyle.getNativeInstance());
        }
        return nativeSetStyle(this.nativeInstance, 0L);
    }
}
