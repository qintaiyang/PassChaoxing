package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.n3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27707n3 {
    /* renamed from: a */
    public static List<List<BarcodeFormat>> m111748a(int i11) {
        int i12 = i11 <= 0 ? 8191 : i11;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        if (i12 > 0) {
            BarcodeFormat[] barcodeFormatArr = {BarcodeFormat.CODE_128, BarcodeFormat.CODE_39, BarcodeFormat.CODE_93, BarcodeFormat.CODABAR, BarcodeFormat.DATA_MATRIX, BarcodeFormat.EAN_13, BarcodeFormat.EAN_8, BarcodeFormat.ITF, BarcodeFormat.QR_CODE, BarcodeFormat.UPC_A, BarcodeFormat.UPC_E, BarcodeFormat.PDF_417, BarcodeFormat.AZTEC, BarcodeFormat.HARMONY_CODE, BarcodeFormat.WXCODE};
            int[] iArr = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048, 4096, 8192, 16384};
            if ((i12 & iArr[8]) != 0) {
                arrayList.add(barcodeFormatArr[8]);
            }
            if ((iArr[11] & i12) != 0) {
                arrayList3.add(barcodeFormatArr[11]);
            }
            int i13 = 0;
            for (int i14 = 15; i13 < i14; i14 = 15) {
                if ((i12 & iArr[i13]) != 0 && i13 != 8 && i13 != 11) {
                    if (i13 == 4) {
                        arrayList5.add(barcodeFormatArr[i13]);
                    } else if (i13 == 12) {
                        arrayList4.add(barcodeFormatArr[i13]);
                    } else if (i13 == 13) {
                        arrayList6.add(barcodeFormatArr[i13]);
                    } else if (i13 == 14) {
                        arrayList7.add(barcodeFormatArr[i13]);
                    } else {
                        arrayList2.add(barcodeFormatArr[i13]);
                    }
                }
                i13++;
            }
        }
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(arrayList);
        arrayList8.add(arrayList2);
        arrayList8.add(arrayList3);
        arrayList8.add(arrayList5);
        arrayList8.add(arrayList4);
        arrayList8.add(arrayList6);
        arrayList8.add(arrayList7);
        return arrayList8;
    }
}
