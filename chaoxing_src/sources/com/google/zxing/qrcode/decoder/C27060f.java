package com.google.zxing.qrcode.decoder;

import com.google.zxing.C26985l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.qrcode.decoder.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27060f {

    /* renamed from: a */
    public final boolean f101885a;

    /* renamed from: a */
    public void m108889a(C26985l[] c26985lArr) {
        if (!this.f101885a || c26985lArr == null || c26985lArr.length < 3) {
            return;
        }
        C26985l c26985l = c26985lArr[0];
        c26985lArr[0] = c26985lArr[2];
        c26985lArr[2] = c26985l;
    }

    /* renamed from: b */
    public boolean m108890b() {
        return this.f101885a;
    }

    public C27060f(boolean z11) {
        this.f101885a = z11;
    }
}
