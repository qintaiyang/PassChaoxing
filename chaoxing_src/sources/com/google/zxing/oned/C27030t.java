package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.InterfaceC26990n;
import java.util.Map;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27030t implements InterfaceC26990n {

    /* renamed from: a */
    public final C27001i f101779a = new C27001i();

    @Override // com.google.zxing.InterfaceC26990n
    /* renamed from: b */
    public C33702b mo108602b(String str, BarcodeFormat barcodeFormat, int i11, int i12) {
        return mo108601a(str, barcodeFormat, i11, i12, null);
    }

    @Override // com.google.zxing.InterfaceC26990n
    /* renamed from: a */
    public C33702b mo108601a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EncodeHintType, ?> map) {
        if (barcodeFormat != BarcodeFormat.UPC_A) {
            throw new IllegalArgumentException("Can only encode UPC-A, but got " + barcodeFormat);
        }
        return this.f101779a.mo108601a('0' + str, BarcodeFormat.EAN_13, i11, i12, map);
    }
}
