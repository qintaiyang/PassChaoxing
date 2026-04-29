package com.huawei.hms.scankit.p319p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.k4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27678k4 extends AbstractC27649h5 {

    /* renamed from: a */
    private static final int[] f104389a = {1, 1, 1, 1};

    /* renamed from: b */
    private static final int[] f104390b = {3, 1, 1};

    @Override // com.huawei.hms.scankit.p319p.AbstractC27649h5, com.huawei.hms.scankit.p319p.InterfaceC27692l8
    /* renamed from: a */
    public C27751s mo111183a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EnumC27772u2, ?> map) throws WriterException {
        if (barcodeFormat == BarcodeFormat.ITF) {
            return super.mo111183a(str, barcodeFormat, i11, i12, map);
        }
        throw new IllegalArgumentException("Can only encode ITF, but got " + barcodeFormat);
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27649h5
    /* renamed from: a */
    public boolean[] mo111411a(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("The length of the input should be even");
        }
        if (length <= 80) {
            boolean[] zArr = new boolean[(length * 9) + 9];
            int iM111408a = AbstractC27649h5.m111408a(zArr, 0, f104389a, true);
            for (int i11 = 0; i11 < length; i11 += 2) {
                int iDigit = Character.digit(str.charAt(i11), 10);
                int iDigit2 = Character.digit(str.charAt(i11 + 1), 10);
                int[] iArr = new int[10];
                for (int i12 = 0; i12 < 5; i12++) {
                    int i13 = i12 * 2;
                    int[][] iArr2 = C27668j4.f104344f;
                    iArr[i13] = iArr2[iDigit][i12];
                    iArr[i13 + 1] = iArr2[iDigit2][i12];
                }
                iM111408a += AbstractC27649h5.m111408a(zArr, iM111408a, iArr, true);
            }
            AbstractC27649h5.m111408a(zArr, iM111408a, f104390b, true);
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
    }
}
