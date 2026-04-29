package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26984k;
import com.google.zxing.C26985l;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import java.util.Map;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27031u {

    /* renamed from: a */
    public final int[] f101780a = new int[4];

    /* renamed from: b */
    public final StringBuilder f101781b = new StringBuilder();

    /* renamed from: a */
    public final int m108747a(C33701a c33701a, int[] iArr, StringBuilder sb2) throws NotFoundException {
        int[] iArr2 = this.f101780a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM136450n = c33701a.m136450n();
        int iM136449m = iArr[1];
        int i11 = 0;
        for (int i12 = 0; i12 < 2 && iM136449m < iM136450n; i12++) {
            int iM108757j = AbstractC27034x.m108757j(c33701a, iArr2, iM136449m, AbstractC27034x.f101794j);
            sb2.append((char) ((iM108757j % 10) + 48));
            for (int i13 : iArr2) {
                iM136449m += i13;
            }
            if (iM108757j >= 10) {
                i11 |= 1 << (1 - i12);
            }
            if (i12 != 1) {
                iM136449m = c33701a.m136449m(c33701a.m136448l(iM136449m));
            }
        }
        if (sb2.length() != 2) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (Integer.parseInt(sb2.toString()) % 4 == i11) {
            return iM136449m;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    public C26984k m108748b(int i11, C33701a c33701a, int[] iArr) throws NotFoundException {
        StringBuilder sb2 = this.f101781b;
        sb2.setLength(0);
        int iM108747a = m108747a(c33701a, iArr, sb2);
        String string = sb2.toString();
        Map<ResultMetadataType, Object> mapM108746c = m108746c(string);
        float f11 = i11;
        C26984k c26984k = new C26984k(string, null, new C26985l[]{new C26985l((iArr[0] + iArr[1]) / 2.0f, f11), new C26985l(iM108747a, f11)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (mapM108746c != null) {
            c26984k.m108615i(mapM108746c);
        }
        return c26984k;
    }

    /* renamed from: c */
    public static Map<ResultMetadataType, Object> m108746c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put((EnumMap) ResultMetadataType.ISSUE_NUMBER, (ResultMetadataType) Integer.valueOf(str));
        return enumMap;
    }
}
