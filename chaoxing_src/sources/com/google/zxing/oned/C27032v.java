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
/* renamed from: com.google.zxing.oned.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27032v {

    /* renamed from: c */
    public static final int[] f101782c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* renamed from: a */
    public final int[] f101783a = new int[4];

    /* renamed from: b */
    public final StringBuilder f101784b = new StringBuilder();

    /* renamed from: c */
    public static int m108749c(int i11) throws NotFoundException {
        for (int i12 = 0; i12 < 10; i12++) {
            if (i11 == f101782c[i12]) {
                return i12;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m108751e(String str) throws NumberFormatException {
        String str2;
        String strValueOf;
        char c11 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt == '0') {
            str2 = "£";
        } else if (cCharAt != '5') {
            str2 = "";
            if (cCharAt == '9') {
                switch (str.hashCode()) {
                    case 54118329:
                        if (!str.equals("90000")) {
                            c11 = 65535;
                            break;
                        }
                        break;
                    case 54395376:
                        if (str.equals("99990")) {
                            c11 = 1;
                            break;
                        }
                        break;
                    case 54395377:
                        if (str.equals("99991")) {
                            c11 = 2;
                            break;
                        }
                        break;
                }
                switch (c11) {
                    case 0:
                        return null;
                    case 1:
                        return "Used";
                    case 2:
                        return "0.00";
                }
            }
        } else {
            str2 = "$";
        }
        int i11 = Integer.parseInt(str.substring(1));
        String strValueOf2 = String.valueOf(i11 / 100);
        int i12 = i11 % 100;
        if (i12 < 10) {
            strValueOf = "0" + i12;
        } else {
            strValueOf = String.valueOf(i12);
        }
        return str2 + strValueOf2 + '.' + strValueOf;
    }

    /* renamed from: a */
    public final int m108753a(C33701a c33701a, int[] iArr, StringBuilder sb2) throws NotFoundException {
        int[] iArr2 = this.f101783a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM136450n = c33701a.m136450n();
        int iM136449m = iArr[1];
        int i11 = 0;
        for (int i12 = 0; i12 < 5 && iM136449m < iM136450n; i12++) {
            int iM108757j = AbstractC27034x.m108757j(c33701a, iArr2, iM136449m, AbstractC27034x.f101794j);
            sb2.append((char) ((iM108757j % 10) + 48));
            for (int i13 : iArr2) {
                iM136449m += i13;
            }
            if (iM108757j >= 10) {
                i11 |= 1 << (4 - i12);
            }
            if (i12 != 4) {
                iM136449m = c33701a.m136449m(c33701a.m136448l(iM136449m));
            }
        }
        if (sb2.length() != 5) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (m108750d(sb2.toString()) == m108749c(i11)) {
            return iM136449m;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    public C26984k m108754b(int i11, C33701a c33701a, int[] iArr) throws NotFoundException {
        StringBuilder sb2 = this.f101784b;
        sb2.setLength(0);
        int iM108753a = m108753a(c33701a, iArr, sb2);
        String string = sb2.toString();
        Map<ResultMetadataType, Object> mapM108752f = m108752f(string);
        float f11 = i11;
        C26984k c26984k = new C26984k(string, null, new C26985l[]{new C26985l((iArr[0] + iArr[1]) / 2.0f, f11), new C26985l(iM108753a, f11)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (mapM108752f != null) {
            c26984k.m108615i(mapM108752f);
        }
        return c26984k;
    }

    /* renamed from: d */
    public static int m108750d(CharSequence charSequence) {
        int length = charSequence.length();
        int iCharAt = 0;
        for (int i11 = length - 2; i11 >= 0; i11 -= 2) {
            iCharAt += charSequence.charAt(i11) - '0';
        }
        int iCharAt2 = iCharAt * 3;
        for (int i12 = length - 1; i12 >= 0; i12 -= 2) {
            iCharAt2 += charSequence.charAt(i12) - '0';
        }
        return (iCharAt2 * 3) % 10;
    }

    /* renamed from: f */
    public static Map<ResultMetadataType, Object> m108752f(String str) {
        String strM108751e;
        if (str.length() != 5 || (strM108751e = m108751e(str)) == null) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put((EnumMap) ResultMetadataType.SUGGESTED_PRICE, (ResultMetadataType) strM108751e);
        return enumMap;
    }
}
