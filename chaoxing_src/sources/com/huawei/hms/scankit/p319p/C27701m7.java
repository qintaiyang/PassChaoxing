package com.huawei.hms.scankit.p319p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.m7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27701m7 implements InterfaceC27692l8 {

    /* renamed from: a */
    private final C27726p2 f104470a = new C27726p2();

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27692l8
    /* renamed from: a */
    public C27751s mo111183a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EnumC27772u2, ?> map) throws WriterException {
        if (barcodeFormat != BarcodeFormat.UPC_A) {
            throw new IllegalArgumentException("Can only encode UPC-A, but got " + barcodeFormat);
        }
        return this.f104470a.mo111183a('0' + str, BarcodeFormat.EAN_13, i11, i12, map);
    }
}
