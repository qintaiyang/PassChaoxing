package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26984k;
import com.google.zxing.C26985l;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.InterfaceC26986m;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.Map;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27034x extends AbstractC27009q {

    /* renamed from: d */
    public static final float f101788d = 0.48f;

    /* renamed from: e */
    public static final float f101789e = 0.7f;

    /* renamed from: f */
    public static final int[] f101790f = {1, 1, 1};

    /* renamed from: g */
    public static final int[] f101791g = {1, 1, 1, 1, 1};

    /* renamed from: h */
    public static final int[] f101792h = {1, 1, 1, 1, 1, 1};

    /* renamed from: i */
    public static final int[][] f101793i;

    /* renamed from: j */
    public static final int[][] f101794j;

    /* renamed from: a */
    public final StringBuilder f101795a = new StringBuilder(20);

    /* renamed from: b */
    public final C27033w f101796b = new C27033w();

    /* renamed from: c */
    public final C27004l f101797c = new C27004l();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f101793i = iArr;
        int[][] iArr2 = new int[20][];
        f101794j = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i11 = 10; i11 < 20; i11++) {
            int[] iArr3 = f101793i[i11 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i12 = 0; i12 < iArr3.length; i12++) {
                iArr4[i12] = iArr3[(iArr3.length - i12) - 1];
            }
            f101794j[i11] = iArr4;
        }
    }

    /* renamed from: n */
    public static int[] m108758n(C33701a c33701a, int i11, boolean z11, int[] iArr) throws NotFoundException {
        return m108759o(c33701a, i11, z11, iArr, new int[iArr.length]);
    }

    /* renamed from: k */
    public int[] mo108763k(C33701a c33701a, int i11) throws NotFoundException {
        return m108758n(c33701a, i11, false, f101790f);
    }

    /* renamed from: l */
    public abstract int mo108669l(C33701a c33701a, int[] iArr, StringBuilder sb2) throws NotFoundException;

    /* renamed from: m */
    public C26984k mo108745m(int i11, C33701a c33701a, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int length;
        String strM108673c;
        InterfaceC26986m interfaceC26986m = map == null ? null : (InterfaceC26986m) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        if (interfaceC26986m != null) {
            interfaceC26986m.m108622a(new C26985l((iArr[0] + iArr[1]) / 2.0f, i11));
        }
        StringBuilder sb2 = this.f101795a;
        sb2.setLength(0);
        int iMo108669l = mo108669l(c33701a, iArr, sb2);
        if (interfaceC26986m != null) {
            interfaceC26986m.m108622a(new C26985l(iMo108669l, i11));
        }
        int[] iArrMo108763k = mo108763k(c33701a, iMo108669l);
        if (interfaceC26986m != null) {
            interfaceC26986m.m108622a(new C26985l((iArrMo108763k[0] + iArrMo108763k[1]) / 2.0f, i11));
        }
        int i12 = iArrMo108763k[1];
        int i13 = (i12 - iArrMo108763k[0]) + i12;
        if (i13 >= c33701a.m136450n() || !c33701a.m136452p(i12, i13, false)) {
            throw NotFoundException.getNotFoundInstance();
        }
        String string = sb2.toString();
        if (string.length() < 8) {
            throw FormatException.getFormatInstance();
        }
        if (!mo108762h(string)) {
            throw ChecksumException.getChecksumInstance();
        }
        BarcodeFormat barcodeFormatMo108670q = mo108670q();
        float f11 = i11;
        C26984k c26984k = new C26984k(string, null, new C26985l[]{new C26985l((iArr[1] + iArr[0]) / 2.0f, f11), new C26985l((iArrMo108763k[1] + iArrMo108763k[0]) / 2.0f, f11)}, barcodeFormatMo108670q);
        try {
            C26984k c26984kM108755a = this.f101796b.m108755a(i11, c33701a, iArrMo108763k[1]);
            c26984k.m108616j(ResultMetadataType.UPC_EAN_EXTENSION, c26984kM108755a.m108613g());
            c26984k.m108615i(c26984kM108755a.m108611e());
            c26984k.m108607a(c26984kM108755a.m108612f());
            length = c26984kM108755a.m108613g().length();
        } catch (ReaderException unused) {
            length = 0;
        }
        int[] iArr2 = map != null ? (int[]) map.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS) : null;
        if (iArr2 != null) {
            for (int i14 : iArr2) {
                if (length != i14) {
                }
            }
            throw NotFoundException.getNotFoundInstance();
        }
        if ((barcodeFormatMo108670q == BarcodeFormat.EAN_13 || barcodeFormatMo108670q == BarcodeFormat.UPC_A) && (strM108673c = this.f101797c.m108673c(string)) != null) {
            c26984k.m108616j(ResultMetadataType.POSSIBLE_COUNTRY, strM108673c);
        }
        c26984k.m108616j(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]E" + (barcodeFormatMo108670q == BarcodeFormat.EAN_8 ? 4 : 0));
        return c26984k;
    }

    /* renamed from: q */
    public abstract BarcodeFormat mo108670q();

    /* renamed from: p */
    public static int[] m108760p(C33701a c33701a) throws NotFoundException {
        int[] iArr = new int[f101790f.length];
        int[] iArrM108759o = null;
        boolean zM136452p = false;
        int i11 = 0;
        while (!zM136452p) {
            int[] iArr2 = f101790f;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrM108759o = m108759o(c33701a, i11, false, iArr2, iArr);
            int i12 = iArrM108759o[0];
            int i13 = iArrM108759o[1];
            int i14 = i12 - (i13 - i12);
            if (i14 >= 0) {
                zM136452p = c33701a.m136452p(i14, i12, false);
            }
            i11 = i13;
        }
        return iArrM108759o;
    }

    /* renamed from: i */
    public static boolean m108756i(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i11 = length - 1;
        if (m108761r(charSequence.subSequence(0, i11)) != Character.digit(charSequence.charAt(i11), 10)) {
            return false;
        }
        return true;
    }

    /* renamed from: j */
    public static int m108757j(C33701a c33701a, int[] iArr, int i11, int[][] iArr2) throws NotFoundException {
        AbstractC27009q.m108682f(c33701a, i11, iArr);
        int length = iArr2.length;
        float f11 = 0.48f;
        int i12 = -1;
        for (int i13 = 0; i13 < length; i13++) {
            float fM108681e = AbstractC27009q.m108681e(iArr, iArr2[i13], 0.7f);
            if (fM108681e < f11) {
                i12 = i13;
                f11 = fM108681e;
            }
        }
        if (i12 >= 0) {
            return i12;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: o */
    public static int[] m108759o(C33701a c33701a, int i11, boolean z11, int[] iArr, int[] iArr2) throws NotFoundException {
        int iM136448l;
        int iM136450n = c33701a.m136450n();
        if (z11) {
            iM136448l = c33701a.m136449m(i11);
        } else {
            iM136448l = c33701a.m136448l(i11);
        }
        int length = iArr.length;
        boolean z12 = z11;
        int i12 = 0;
        int i13 = iM136448l;
        while (iM136448l < iM136450n) {
            if (c33701a.m136446j(iM136448l) != z12) {
                iArr2[i12] = iArr2[i12] + 1;
            } else {
                if (i12 == length - 1) {
                    if (AbstractC27009q.m108681e(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i13, iM136448l};
                    }
                    i13 += iArr2[0] + iArr2[1];
                    int i14 = i12 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i14);
                    iArr2[i14] = 0;
                    iArr2[i12] = 0;
                    i12--;
                } else {
                    i12++;
                }
                iArr2[i12] = 1;
                z12 = !z12;
            }
            iM136448l++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: r */
    public static int m108761r(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        int i11 = 0;
        for (int i12 = length - 1; i12 >= 0; i12 -= 2) {
            int iCharAt = charSequence.charAt(i12) - '0';
            if (iCharAt >= 0 && iCharAt <= 9) {
                i11 += iCharAt;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        int i13 = i11 * 3;
        for (int i14 = length - 2; i14 >= 0; i14 -= 2) {
            int iCharAt2 = charSequence.charAt(i14) - '0';
            if (iCharAt2 >= 0 && iCharAt2 <= 9) {
                i13 += iCharAt2;
            } else {
                throw FormatException.getFormatInstance();
            }
        }
        return (1000 - i13) % 10;
    }

    @Override // com.google.zxing.oned.AbstractC27009q
    /* renamed from: b */
    public C26984k mo108644b(int i11, C33701a c33701a, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return mo108745m(i11, c33701a, m108760p(c33701a), map);
    }

    /* renamed from: h */
    public boolean mo108762h(String str) throws FormatException {
        return m108756i(str);
    }
}
