package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import java.util.Collection;
import java.util.Collections;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27006n extends AbstractC27010r {

    /* renamed from: d */
    public static final int f101731d = 3;

    /* renamed from: e */
    public static final int f101732e = 1;

    /* renamed from: b */
    public static final int[] f101729b = {1, 1, 1, 1};

    /* renamed from: c */
    public static final int[] f101730c = {3, 1, 1};

    /* renamed from: f */
    public static final int[][] f101733f = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    @Override // com.google.zxing.oned.AbstractC27010r
    /* renamed from: h */
    public Collection<BarcodeFormat> mo108636h() {
        return Collections.singleton(BarcodeFormat.ITF);
    }

    @Override // com.google.zxing.oned.AbstractC27010r
    /* renamed from: e */
    public boolean[] mo108634e(String str) {
        int length = str.length();
        if (length % 2 == 0) {
            if (length <= 80) {
                AbstractC27010r.m108686d(str);
                boolean[] zArr = new boolean[(length * 9) + 9];
                int iM108685c = AbstractC27010r.m108685c(zArr, 0, f101729b, true);
                for (int i11 = 0; i11 < length; i11 += 2) {
                    int iDigit = Character.digit(str.charAt(i11), 10);
                    int iDigit2 = Character.digit(str.charAt(i11 + 1), 10);
                    int[] iArr = new int[10];
                    for (int i12 = 0; i12 < 5; i12++) {
                        int i13 = i12 * 2;
                        int[][] iArr2 = f101733f;
                        iArr[i13] = iArr2[iDigit][i12];
                        iArr[i13 + 1] = iArr2[iDigit2][i12];
                    }
                    iM108685c += AbstractC27010r.m108685c(zArr, iM108685c, iArr, true);
                }
                AbstractC27010r.m108685c(zArr, iM108685c, f101730c, true);
                return zArr;
            }
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
        }
        throw new IllegalArgumentException("The length of the input should be even");
    }
}
