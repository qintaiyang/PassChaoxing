package com.google.zxing.oned;

import com.alibaba.fastjson2.C3845b;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26984k;
import com.google.zxing.C26985l;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.p434rd.animation.type.AbstractC29915a;
import io.noties.markwon.ext.latex.C34207e;
import java.util.Arrays;
import java.util.Map;
import p637hx.C33701a;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26998f extends AbstractC27009q {

    /* renamed from: c */
    public static final String f101706c = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*";

    /* renamed from: d */
    public static final char[] f101707d = f101706c.toCharArray();

    /* renamed from: e */
    public static final int[] f101708e;

    /* renamed from: f */
    public static final int f101709f;

    /* renamed from: a */
    public final StringBuilder f101710a = new StringBuilder(20);

    /* renamed from: b */
    public final int[] f101711b = new int[6];

    /* renamed from: l */
    private static char m108661l(int i11) throws NotFoundException {
        int i12 = 0;
        while (true) {
            int[] iArr = f101708e;
            if (i12 >= iArr.length) {
                throw NotFoundException.getNotFoundInstance();
            }
            if (iArr[i12] == i11) {
                return f101707d[i12];
            }
            i12++;
        }
    }

    /* renamed from: m */
    public static int m108662m(int[] iArr) {
        int i11 = 0;
        for (int i12 : iArr) {
            i11 += i12;
        }
        int length = iArr.length;
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14++) {
            int iRound = Math.round((iArr[i14] * 9.0f) / i11);
            if (iRound < 1 || iRound > 4) {
                return -1;
            }
            if ((i14 & 1) == 0) {
                for (int i15 = 0; i15 < iRound; i15++) {
                    i13 = (i13 << 1) | 1;
                }
            } else {
                i13 <<= iRound;
            }
        }
        return i13;
    }

    static {
        int[] iArr = {276, 328, C3845b.f7773x, 322, 296, 292, 290, 336, DefaultImageHeaderParser.f16155n, 266, 424, 420, 418, 404, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, 300, 278, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, AbstractC29915a.f113386d};
        f101708e = iArr;
        f101709f = iArr[47];
    }

    /* renamed from: i */
    public static void m108659i(CharSequence charSequence, int i11, int i12) throws ChecksumException {
        int iIndexOf = 0;
        int i13 = 1;
        for (int i14 = i11 - 1; i14 >= 0; i14--) {
            iIndexOf += f101706c.indexOf(charSequence.charAt(i14)) * i13;
            i13++;
            if (i13 > i12) {
                i13 = 1;
            }
        }
        if (charSequence.charAt(i11) != f101707d[iIndexOf % 47]) {
            throw ChecksumException.getChecksumInstance();
        }
    }

    /* renamed from: h */
    public static void m108658h(CharSequence charSequence) throws ChecksumException {
        int length = charSequence.length();
        m108659i(charSequence, length - 2, 20);
        m108659i(charSequence, length - 1, 15);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m108660j(CharSequence charSequence) throws FormatException {
        int i11;
        char c11;
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i12 = 0;
        while (i12 < length) {
            char cCharAt = charSequence.charAt(i12);
            if (cCharAt >= 'a' && cCharAt <= 'd') {
                if (i12 < length - 1) {
                    i12++;
                    char cCharAt2 = charSequence.charAt(i12);
                    switch (cCharAt) {
                        case 'a':
                            if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                                i11 = cCharAt2 - '@';
                                c11 = (char) i11;
                                sb2.append(c11);
                                break;
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                        case 'b':
                            if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                                i11 = cCharAt2 - '&';
                            } else if (cCharAt2 >= 'F' && cCharAt2 <= 'J') {
                                i11 = cCharAt2 + C38027b.f140444f;
                            } else if (cCharAt2 >= 'K' && cCharAt2 <= 'O') {
                                i11 = cCharAt2 + 16;
                            } else if (cCharAt2 >= 'P' && cCharAt2 <= 'T') {
                                i11 = cCharAt2 + '+';
                            } else {
                                if (cCharAt2 == 'U') {
                                    c11 = 0;
                                } else if (cCharAt2 == 'V') {
                                    c11 = '@';
                                } else if (cCharAt2 == 'W') {
                                    c11 = '`';
                                } else if (cCharAt2 >= 'X' && cCharAt2 <= 'Z') {
                                    c11 = 127;
                                } else {
                                    throw FormatException.getFormatInstance();
                                }
                                sb2.append(c11);
                                break;
                            }
                            c11 = (char) i11;
                            sb2.append(c11);
                            break;
                        case 'c':
                            if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                                i11 = cCharAt2 - ' ';
                                c11 = (char) i11;
                                sb2.append(c11);
                            } else if (cCharAt2 == 'Z') {
                                c11 = ':';
                                sb2.append(c11);
                                break;
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                        case 'd':
                            if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                                i11 = cCharAt2 + C34207e.f129636e;
                                c11 = (char) i11;
                                sb2.append(c11);
                                break;
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                    }
                } else {
                    throw FormatException.getFormatInstance();
                }
            } else {
                sb2.append(cCharAt);
            }
            i12++;
        }
        return sb2.toString();
    }

    @Override // com.google.zxing.oned.AbstractC27009q
    /* renamed from: b */
    public C26984k mo108644b(int i11, C33701a c33701a, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int iM136448l = c33701a.m136448l(m108663k(c33701a)[1]);
        int iM136450n = c33701a.m136450n();
        int[] iArr = this.f101711b;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.f101710a;
        sb2.setLength(0);
        while (true) {
            AbstractC27009q.m108682f(c33701a, iM136448l, iArr);
            int iM108662m = m108662m(iArr);
            if (iM108662m >= 0) {
                char cM108661l = m108661l(iM108662m);
                sb2.append(cM108661l);
                int i12 = iM136448l;
                for (int i13 : iArr) {
                    i12 += i13;
                }
                int iM136448l2 = c33701a.m136448l(i12);
                if (cM108661l == '*') {
                    sb2.deleteCharAt(sb2.length() - 1);
                    int i14 = 0;
                    for (int i15 : iArr) {
                        i14 += i15;
                    }
                    if (iM136448l2 != iM136450n && c33701a.m136446j(iM136448l2)) {
                        if (sb2.length() >= 2) {
                            m108658h(sb2);
                            sb2.setLength(sb2.length() - 2);
                            float f11 = i11;
                            C26984k c26984k = new C26984k(m108660j(sb2), null, new C26985l[]{new C26985l((r14[1] + r14[0]) / 2.0f, f11), new C26985l(iM136448l + (i14 / 2.0f), f11)}, BarcodeFormat.CODE_93);
                            c26984k.m108616j(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]G0");
                            return c26984k;
                        }
                        throw NotFoundException.getNotFoundInstance();
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                iM136448l = iM136448l2;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    /* renamed from: k */
    public final int[] m108663k(C33701a c33701a) throws NotFoundException {
        int iM136450n = c33701a.m136450n();
        int iM136448l = c33701a.m136448l(0);
        Arrays.fill(this.f101711b, 0);
        int[] iArr = this.f101711b;
        int length = iArr.length;
        int i11 = iM136448l;
        boolean z11 = false;
        int i12 = 0;
        while (iM136448l < iM136450n) {
            if (c33701a.m136446j(iM136448l) != z11) {
                iArr[i12] = iArr[i12] + 1;
            } else {
                if (i12 == length - 1) {
                    if (m108662m(iArr) == f101709f) {
                        return new int[]{i11, iM136448l};
                    }
                    i11 += iArr[0] + iArr[1];
                    int i13 = i12 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i13);
                    iArr[i13] = 0;
                    iArr[i12] = 0;
                    i12--;
                } else {
                    i12++;
                }
                iArr[i12] = 1;
                z11 = !z11;
            }
            iM136448l++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
