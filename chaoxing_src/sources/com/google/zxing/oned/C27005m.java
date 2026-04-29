package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26984k;
import com.google.zxing.C26985l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.Map;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27005m extends AbstractC27009q {

    /* renamed from: b */
    public static final float f101719b = 0.38f;

    /* renamed from: c */
    public static final float f101720c = 0.5f;

    /* renamed from: d */
    public static final int f101721d = 3;

    /* renamed from: e */
    public static final int f101722e = 2;

    /* renamed from: f */
    public static final int f101723f = 1;

    /* renamed from: g */
    public static final int[] f101724g = {6, 8, 10, 12, 14};

    /* renamed from: h */
    public static final int[] f101725h = {1, 1, 1, 1};

    /* renamed from: i */
    public static final int[][] f101726i = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* renamed from: j */
    public static final int[][] f101727j = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: a */
    public int f101728a = -1;

    /* renamed from: l */
    public static int[] m108676l(C33701a c33701a, int i11, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int iM136450n = c33701a.m136450n();
        int i12 = i11;
        boolean z11 = false;
        int i13 = 0;
        while (i11 < iM136450n) {
            if (c33701a.m136446j(i11) != z11) {
                iArr2[i13] = iArr2[i13] + 1;
            } else {
                if (i13 != length - 1) {
                    i13++;
                } else {
                    if (AbstractC27009q.m108681e(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i12, i11};
                    }
                    i12 += iArr2[0] + iArr2[1];
                    int i14 = i13 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i14);
                    iArr2[i14] = 0;
                    iArr2[i13] = 0;
                    i13--;
                }
                iArr2[i13] = 1;
                z11 = !z11;
            }
            i11++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: h */
    public static int m108674h(int[] iArr) throws NotFoundException {
        int length = f101727j.length;
        float f11 = 0.38f;
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            float fM108681e = AbstractC27009q.m108681e(iArr, f101727j[i12], 0.5f);
            if (fM108681e < f11) {
                i11 = i12;
                f11 = fM108681e;
            } else if (fM108681e == f11) {
                i11 = -1;
            }
        }
        if (i11 >= 0) {
            return i11 % 10;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: j */
    public static void m108675j(C33701a c33701a, int i11, int i12, StringBuilder sb2) throws NotFoundException {
        int[] iArr = new int[10];
        int[] iArr2 = new int[5];
        int[] iArr3 = new int[5];
        while (i11 < i12) {
            AbstractC27009q.m108682f(c33701a, i11, iArr);
            for (int i13 = 0; i13 < 5; i13++) {
                int i14 = i13 * 2;
                iArr2[i13] = iArr[i14];
                iArr3[i13] = iArr[i14 + 1];
            }
            sb2.append((char) (m108674h(iArr2) + 48));
            sb2.append((char) (m108674h(iArr3) + 48));
            for (int i15 = 0; i15 < 10; i15++) {
                i11 += iArr[i15];
            }
        }
    }

    /* renamed from: n */
    public final void m108680n(C33701a c33701a, int i11) throws NotFoundException {
        int iMin = Math.min(this.f101728a * 10, i11);
        for (int i12 = i11 - 1; iMin > 0 && i12 >= 0 && !c33701a.m136446j(i12); i12--) {
            iMin--;
        }
        if (iMin != 0) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    /* renamed from: m */
    public static int m108677m(C33701a c33701a) throws NotFoundException {
        int iM136450n = c33701a.m136450n();
        int iM136448l = c33701a.m136448l(0);
        if (iM136448l != iM136450n) {
            return iM136448l;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.oned.AbstractC27009q
    /* renamed from: b */
    public C26984k mo108644b(int i11, C33701a c33701a, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        int[] iArr;
        boolean z11;
        int[] iArrM108679k = m108679k(c33701a);
        int[] iArrM108678i = m108678i(c33701a);
        StringBuilder sb2 = new StringBuilder(20);
        m108675j(c33701a, iArrM108679k[1], iArrM108678i[0], sb2);
        String string = sb2.toString();
        if (map != null) {
            iArr = (int[]) map.get(DecodeHintType.ALLOWED_LENGTHS);
        } else {
            iArr = null;
        }
        if (iArr == null) {
            iArr = f101724g;
        }
        int length = string.length();
        int length2 = iArr.length;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i12 < length2) {
                int i14 = iArr[i12];
                if (length == i14) {
                    z11 = true;
                    break;
                }
                if (i14 > i13) {
                    i13 = i14;
                }
                i12++;
            } else {
                z11 = false;
                break;
            }
        }
        if (!z11 && length > i13) {
            z11 = true;
        }
        if (z11) {
            float f11 = i11;
            C26984k c26984k = new C26984k(string, null, new C26985l[]{new C26985l(iArrM108679k[1], f11), new C26985l(iArrM108678i[0], f11)}, BarcodeFormat.ITF);
            c26984k.m108616j(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]I0");
            return c26984k;
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: i */
    public final int[] m108678i(C33701a c33701a) throws NotFoundException {
        int[] iArrM108676l;
        c33701a.m136453r();
        try {
            int iM108677m = m108677m(c33701a);
            try {
                iArrM108676l = m108676l(c33701a, iM108677m, f101726i[0]);
            } catch (NotFoundException unused) {
                iArrM108676l = m108676l(c33701a, iM108677m, f101726i[1]);
            }
            m108680n(c33701a, iArrM108676l[0]);
            int i11 = iArrM108676l[0];
            iArrM108676l[0] = c33701a.m136450n() - iArrM108676l[1];
            iArrM108676l[1] = c33701a.m136450n() - i11;
            return iArrM108676l;
        } finally {
            c33701a.m136453r();
        }
    }

    /* renamed from: k */
    public final int[] m108679k(C33701a c33701a) throws NotFoundException {
        int[] iArrM108676l = m108676l(c33701a, m108677m(c33701a), f101725h);
        int i11 = iArrM108676l[1];
        int i12 = iArrM108676l[0];
        this.f101728a = (i11 - i12) / 4;
        m108680n(c33701a, i12);
        return iArrM108676l;
    }
}
