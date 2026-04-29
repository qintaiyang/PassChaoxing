package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26984k;
import com.google.zxing.C26985l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.Map;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26992a extends AbstractC27009q {

    /* renamed from: d */
    public static final float f101668d = 2.0f;

    /* renamed from: e */
    public static final float f101669e = 1.5f;

    /* renamed from: i */
    public static final int f101673i = 3;

    /* renamed from: a */
    public final StringBuilder f101675a = new StringBuilder(20);

    /* renamed from: b */
    public int[] f101676b = new int[80];

    /* renamed from: c */
    public int f101677c = 0;

    /* renamed from: f */
    public static final String f101670f = "0123456789-$:/.+ABCD";

    /* renamed from: g */
    public static final char[] f101671g = f101670f.toCharArray();

    /* renamed from: h */
    public static final int[] f101672h = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* renamed from: j */
    public static final char[] f101674j = {'A', 'B', 'C', 'D'};

    /* renamed from: h */
    public static boolean m108643h(char[] cArr, char c11) {
        if (cArr != null) {
            for (char c12 : cArr) {
                if (c12 == c11) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: j */
    public final int m108646j() throws NotFoundException {
        for (int i11 = 1; i11 < this.f101677c; i11 += 2) {
            int iM108648l = m108648l(i11);
            if (iM108648l != -1 && m108643h(f101674j, f101671g[iM108648l])) {
                int i12 = 0;
                for (int i13 = i11; i13 < i11 + 7; i13++) {
                    i12 += this.f101676b[i13];
                }
                if (i11 == 1 || this.f101676b[i11 - 1] >= i12 / 2) {
                    return i11;
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: k */
    public final void m108647k(C33701a c33701a) throws NotFoundException {
        int i11 = 0;
        this.f101677c = 0;
        int iM136449m = c33701a.m136449m(0);
        int iM136450n = c33701a.m136450n();
        if (iM136449m >= iM136450n) {
            throw NotFoundException.getNotFoundInstance();
        }
        boolean z11 = true;
        while (iM136449m < iM136450n) {
            if (c33701a.m136446j(iM136449m) != z11) {
                i11++;
            } else {
                m108645i(i11);
                z11 = !z11;
                i11 = 1;
            }
            iM136449m++;
        }
        m108645i(i11);
    }

    @Override // com.google.zxing.oned.AbstractC27009q
    /* renamed from: b */
    public C26984k mo108644b(int i11, C33701a c33701a, Map<DecodeHintType, ?> map) throws NotFoundException {
        int i12;
        Arrays.fill(this.f101676b, 0);
        m108647k(c33701a);
        int iM108646j = m108646j();
        this.f101675a.setLength(0);
        int i13 = iM108646j;
        while (true) {
            int iM108648l = m108648l(i13);
            if (iM108648l == -1) {
                throw NotFoundException.getNotFoundInstance();
            }
            this.f101675a.append((char) iM108648l);
            i12 = i13 + 8;
            if ((this.f101675a.length() > 1 && m108643h(f101674j, f101671g[iM108648l])) || i12 >= this.f101677c) {
                break;
            }
            i13 = i12;
        }
        int i14 = i13 + 7;
        int i15 = this.f101676b[i14];
        int i16 = 0;
        for (int i17 = -8; i17 < -1; i17++) {
            i16 += this.f101676b[i12 + i17];
        }
        if (i12 < this.f101677c && i15 < i16 / 2) {
            throw NotFoundException.getNotFoundInstance();
        }
        m108649m(iM108646j);
        for (int i18 = 0; i18 < this.f101675a.length(); i18++) {
            StringBuilder sb2 = this.f101675a;
            sb2.setCharAt(i18, f101671g[sb2.charAt(i18)]);
        }
        char cCharAt = this.f101675a.charAt(0);
        char[] cArr = f101674j;
        if (!m108643h(cArr, cCharAt)) {
            throw NotFoundException.getNotFoundInstance();
        }
        StringBuilder sb3 = this.f101675a;
        if (!m108643h(cArr, sb3.charAt(sb3.length() - 1))) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (this.f101675a.length() <= 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (map == null || !map.containsKey(DecodeHintType.RETURN_CODABAR_START_END)) {
            StringBuilder sb4 = this.f101675a;
            sb4.deleteCharAt(sb4.length() - 1);
            this.f101675a.deleteCharAt(0);
        }
        int i19 = 0;
        for (int i21 = 0; i21 < iM108646j; i21++) {
            i19 += this.f101676b[i21];
        }
        float f11 = i19;
        while (iM108646j < i14) {
            i19 += this.f101676b[iM108646j];
            iM108646j++;
        }
        float f12 = i11;
        C26984k c26984k = new C26984k(this.f101675a.toString(), null, new C26985l[]{new C26985l(f11, f12), new C26985l(i19, f12)}, BarcodeFormat.CODABAR);
        c26984k.m108616j(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]F0");
        return c26984k;
    }

    /* renamed from: i */
    public final void m108645i(int i11) {
        int[] iArr = this.f101676b;
        int i12 = this.f101677c;
        iArr[i12] = i11;
        int i13 = i12 + 1;
        this.f101677c = i13;
        if (i13 >= iArr.length) {
            int[] iArr2 = new int[i13 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i13);
            this.f101676b = iArr2;
        }
    }

    /* renamed from: l */
    public final int m108648l(int i11) {
        int i12 = i11 + 7;
        if (i12 >= this.f101677c) {
            return -1;
        }
        int[] iArr = this.f101676b;
        int i13 = Integer.MAX_VALUE;
        int i14 = 0;
        int i15 = Integer.MAX_VALUE;
        int i16 = 0;
        for (int i17 = i11; i17 < i12; i17 += 2) {
            int i18 = iArr[i17];
            if (i18 < i15) {
                i15 = i18;
            }
            if (i18 > i16) {
                i16 = i18;
            }
        }
        int i19 = (i15 + i16) / 2;
        int i21 = 0;
        for (int i22 = i11 + 1; i22 < i12; i22 += 2) {
            int i23 = iArr[i22];
            if (i23 < i13) {
                i13 = i23;
            }
            if (i23 > i21) {
                i21 = i23;
            }
        }
        int i24 = (i13 + i21) / 2;
        int i25 = 128;
        int i26 = 0;
        for (int i27 = 0; i27 < 7; i27++) {
            i25 >>= 1;
            if (iArr[i11 + i27] > ((i27 & 1) == 0 ? i19 : i24)) {
                i26 |= i25;
            }
        }
        while (true) {
            int[] iArr2 = f101672h;
            if (i14 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i14] == i26) {
                return i14;
            }
            i14++;
        }
    }

    /* renamed from: m */
    public final void m108649m(int i11) throws NotFoundException {
        int[] iArr = new int[4];
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        int[] iArr2 = new int[4];
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int length = this.f101675a.length() - 1;
        int i12 = i11;
        int i13 = 0;
        while (true) {
            if (i13 > length) {
                break;
            }
            int i14 = f101672h[this.f101675a.charAt(i13)];
            for (int i15 = 6; i15 >= 0; i15--) {
                int i16 = (i15 & 1) + ((i14 & 1) * 2);
                iArr[i16] = iArr[i16] + this.f101676b[i12 + i15];
                iArr2[i16] = iArr2[i16] + 1;
                i14 >>= 1;
            }
            i12 += 8;
            i13++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i17 = 0; i17 < 2; i17++) {
            fArr2[i17] = 0.0f;
            int i18 = i17 + 2;
            int i19 = iArr[i18];
            int i21 = iArr2[i18];
            float f11 = ((iArr[i17] / iArr2[i17]) + (i19 / i21)) / 2.0f;
            fArr2[i18] = f11;
            fArr[i17] = f11;
            fArr[i18] = ((i19 * 2.0f) + 1.5f) / i21;
        }
        int i22 = i11;
        for (int i23 = 0; i23 <= length; i23++) {
            int i24 = f101672h[this.f101675a.charAt(i23)];
            for (int i25 = 6; i25 >= 0; i25--) {
                int i26 = (i25 & 1) + ((i24 & 1) * 2);
                float f12 = this.f101676b[i22 + i25];
                if (f12 < fArr2[i26] || f12 > fArr[i26]) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i24 >>= 1;
            }
            i22 += 8;
        }
    }
}
