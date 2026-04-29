package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.d5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27609d5 {

    /* renamed from: a */
    public List<C27656i2> f104017a = new ArrayList();

    /* renamed from: b */
    private int f104018b = 0;

    /* renamed from: a */
    public void m111233a(boolean z11, byte[] bArr, int i11, int i12, int i13, boolean z12) {
        float[] fArrMultiBarcodeDetect = LoadOpencvJNIUtil.multiBarcodeDetect(bArr, i11, i12, i13, z12);
        if (fArrMultiBarcodeDetect != null) {
            this.f104018b = fArrMultiBarcodeDetect.length / 10;
        } else {
            this.f104018b = 0;
        }
        for (int i14 = 0; i14 < this.f104018b; i14++) {
            int i15 = i14 * 10;
            if (C27795w7.m112304a(fArrMultiBarcodeDetect, i15)) {
                int i16 = i15 + 1;
                if (C27795w7.m112304a(fArrMultiBarcodeDetect, i16)) {
                    int i17 = i15 + 2;
                    if (C27795w7.m112304a(fArrMultiBarcodeDetect, i17)) {
                        int i18 = i15 + 3;
                        if (C27795w7.m112304a(fArrMultiBarcodeDetect, i18)) {
                            int i19 = i15 + 4;
                            if (C27795w7.m112304a(fArrMultiBarcodeDetect, i19)) {
                                int i21 = i15 + 5;
                                if (C27795w7.m112304a(fArrMultiBarcodeDetect, i21)) {
                                    int i22 = i15 + 6;
                                    if (C27795w7.m112304a(fArrMultiBarcodeDetect, i22)) {
                                        int i23 = i15 + 7;
                                        if (C27795w7.m112304a(fArrMultiBarcodeDetect, i23)) {
                                            int i24 = i15 + 8;
                                            if (C27795w7.m112304a(fArrMultiBarcodeDetect, i24)) {
                                                int i25 = i15 + 9;
                                                if (C27795w7.m112304a(fArrMultiBarcodeDetect, i25)) {
                                                    this.f104017a.add(new C27656i2(z11, fArrMultiBarcodeDetect[i15], fArrMultiBarcodeDetect[i16], fArrMultiBarcodeDetect[i17], fArrMultiBarcodeDetect[i18], fArrMultiBarcodeDetect[i19], fArrMultiBarcodeDetect[i21], fArrMultiBarcodeDetect[i22], fArrMultiBarcodeDetect[i23], fArrMultiBarcodeDetect[i24], fArrMultiBarcodeDetect[i25]));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
