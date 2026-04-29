package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.InterfaceC26990n;
import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27010r implements InterfaceC26990n {

    /* renamed from: a */
    public static final Pattern f101738a = Pattern.compile("[0-9]+");

    /* renamed from: c */
    public static int m108685c(boolean[] zArr, int i11, int[] iArr, boolean z11) {
        int i12 = 0;
        for (int i13 : iArr) {
            int i14 = 0;
            while (i14 < i13) {
                zArr[i11] = z11;
                i14++;
                i11++;
            }
            i12 += i13;
            z11 = !z11;
        }
        return i12;
    }

    /* renamed from: i */
    public static C33702b m108687i(boolean[] zArr, int i11, int i12, int i13) {
        int length = zArr.length;
        int i14 = i13 + length;
        int iMax = Math.max(i11, i14);
        int iMax2 = Math.max(1, i12);
        int i15 = iMax / i14;
        int i16 = (iMax - (length * i15)) / 2;
        C33702b c33702b = new C33702b(iMax, iMax2);
        int i17 = 0;
        while (i17 < length) {
            if (zArr[i17]) {
                c33702b.m136479v(i16, 0, i15, iMax2);
            }
            i17++;
            i16 += i15;
        }
        return c33702b;
    }

    @Override // com.google.zxing.InterfaceC26990n
    /* renamed from: b */
    public final C33702b mo108602b(String str, BarcodeFormat barcodeFormat, int i11, int i12) {
        return mo108601a(str, barcodeFormat, i11, i12, null);
    }

    /* renamed from: e */
    public abstract boolean[] mo108634e(String str);

    /* renamed from: h */
    public Collection<BarcodeFormat> mo108636h() {
        return null;
    }

    /* renamed from: d */
    public static void m108686d(String str) {
        if (!f101738a.matcher(str).matches()) {
            throw new IllegalArgumentException("Input should only contain digits 0-9");
        }
    }

    /* renamed from: g */
    public int mo108688g() {
        return 10;
    }

    @Override // com.google.zxing.InterfaceC26990n
    /* renamed from: a */
    public C33702b mo108601a(String str, BarcodeFormat barcodeFormat, int i11, int i12, Map<EncodeHintType, ?> map) throws NumberFormatException {
        if (!str.isEmpty()) {
            if (i11 >= 0 && i12 >= 0) {
                Collection<BarcodeFormat> collectionMo108636h = mo108636h();
                if (collectionMo108636h != null && !collectionMo108636h.contains(barcodeFormat)) {
                    throw new IllegalArgumentException("Can only encode " + collectionMo108636h + ", but got " + barcodeFormat);
                }
                int iMo108688g = mo108688g();
                if (map != null) {
                    EncodeHintType encodeHintType = EncodeHintType.MARGIN;
                    if (map.containsKey(encodeHintType)) {
                        iMo108688g = Integer.parseInt(map.get(encodeHintType).toString());
                    }
                }
                return m108687i(mo108635f(str, map), i11, i12, iMo108688g);
            }
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i11 + 'x' + i12);
        }
        throw new IllegalArgumentException("Found empty contents");
    }

    /* renamed from: f */
    public boolean[] mo108635f(String str, Map<EncodeHintType, ?> map) {
        return mo108634e(str);
    }
}
