package com.google.zxing.oned;

import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.chaoxing.mobile.resource.ResourceAdapter;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.C26984k;
import com.google.zxing.C26985l;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import io.noties.markwon.ext.latex.C34207e;
import java.util.Arrays;
import java.util.Map;
import org.joda.time.DateTimeConstants;
import p501d1.C32362k;
import p637hx.C33701a;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26996d extends AbstractC27009q {

    /* renamed from: e */
    public static final String f101699e = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%";

    /* renamed from: f */
    public static final int[] f101700f = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, DefaultImageHeaderParser.f16155n, 82, 7, 262, 70, 22, 385, 193, ResourceAdapter.f76802y, 145, 400, 208, 133, 388, C32362k.f125020i, DateTimeConstants.HOURS_PER_WEEK, 162, 138, 42};

    /* renamed from: g */
    public static final int f101701g = 148;

    /* renamed from: a */
    public final boolean f101702a;

    /* renamed from: b */
    public final boolean f101703b;

    /* renamed from: c */
    public final StringBuilder f101704c;

    /* renamed from: d */
    public final int[] f101705d;

    public C26996d() {
        this(false);
    }

    /* renamed from: j */
    public static char m108654j(int i11) throws NotFoundException {
        int i12 = 0;
        while (true) {
            int[] iArr = f101700f;
            if (i12 >= iArr.length) {
                if (i11 == 148) {
                    return '*';
                }
                throw NotFoundException.getNotFoundInstance();
            }
            if (iArr[i12] == i11) {
                return f101699e.charAt(i12);
            }
            i12++;
        }
    }

    /* renamed from: k */
    public static int m108655k(int[] iArr) {
        int length = iArr.length;
        int i11 = 0;
        while (true) {
            int i12 = Integer.MAX_VALUE;
            for (int i13 : iArr) {
                if (i13 < i12 && i13 > i11) {
                    i12 = i13;
                }
            }
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            for (int i17 = 0; i17 < length; i17++) {
                int i18 = iArr[i17];
                if (i18 > i12) {
                    i15 |= 1 << ((length - 1) - i17);
                    i14++;
                    i16 += i18;
                }
            }
            if (i14 == 3) {
                for (int i19 = 0; i19 < length && i14 > 0; i19++) {
                    int i21 = iArr[i19];
                    if (i21 > i12) {
                        i14--;
                        if (i21 * 2 >= i16) {
                            return -1;
                        }
                    }
                }
                return i15;
            }
            if (i14 <= 3) {
                return -1;
            }
            i11 = i12;
        }
    }

    public C26996d(boolean z11) {
        this(z11, false);
    }

    @Override // com.google.zxing.oned.AbstractC27009q
    /* renamed from: b */
    public C26984k mo108644b(int i11, C33701a c33701a, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int[] iArr = this.f101705d;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.f101704c;
        sb2.setLength(0);
        int iM136448l = c33701a.m136448l(m108653i(c33701a, iArr)[1]);
        int iM136450n = c33701a.m136450n();
        while (true) {
            AbstractC27009q.m108682f(c33701a, iM136448l, iArr);
            int iM108655k = m108655k(iArr);
            if (iM108655k < 0) {
                throw NotFoundException.getNotFoundInstance();
            }
            char cM108654j = m108654j(iM108655k);
            sb2.append(cM108654j);
            int i12 = iM136448l;
            for (int i13 : iArr) {
                i12 += i13;
            }
            int iM136448l2 = c33701a.m136448l(i12);
            if (cM108654j == '*') {
                sb2.setLength(sb2.length() - 1);
                int i14 = 0;
                for (int i15 : iArr) {
                    i14 += i15;
                }
                int i16 = (iM136448l2 - iM136448l) - i14;
                if (iM136448l2 != iM136450n && i16 * 2 < i14) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (this.f101702a) {
                    int length = sb2.length() - 1;
                    int iIndexOf = 0;
                    for (int i17 = 0; i17 < length; i17++) {
                        iIndexOf += f101699e.indexOf(this.f101704c.charAt(i17));
                    }
                    if (sb2.charAt(length) != f101699e.charAt(iIndexOf % 43)) {
                        throw ChecksumException.getChecksumInstance();
                    }
                    sb2.setLength(length);
                }
                if (sb2.length() == 0) {
                    throw NotFoundException.getNotFoundInstance();
                }
                float f11 = i11;
                C26984k c26984k = new C26984k(this.f101703b ? m108652h(sb2) : sb2.toString(), null, new C26985l[]{new C26985l((r2[1] + r2[0]) / 2.0f, f11), new C26985l(iM136448l + (i14 / 2.0f), f11)}, BarcodeFormat.CODE_39);
                c26984k.m108616j(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]A0");
                return c26984k;
            }
            iM136448l = iM136448l2;
        }
    }

    public C26996d(boolean z11, boolean z12) {
        this.f101702a = z11;
        this.f101703b = z12;
        this.f101704c = new StringBuilder(20);
        this.f101705d = new int[9];
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m108652h(CharSequence charSequence) throws FormatException {
        int i11;
        char c11;
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i12 = 0;
        while (i12 < length) {
            char cCharAt = charSequence.charAt(i12);
            if (cCharAt != '+' && cCharAt != '$' && cCharAt != '%' && cCharAt != '/') {
                sb2.append(cCharAt);
            } else {
                i12++;
                char cCharAt2 = charSequence.charAt(i12);
                if (cCharAt != '$') {
                    if (cCharAt != '%') {
                        if (cCharAt != '+') {
                            if (cCharAt != '/') {
                                c11 = 0;
                            } else if (cCharAt2 >= 'A' && cCharAt2 <= 'O') {
                                i11 = cCharAt2 - ' ';
                            } else if (cCharAt2 == 'Z') {
                                c11 = ':';
                            } else {
                                throw FormatException.getFormatInstance();
                            }
                            sb2.append(c11);
                        } else if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                            i11 = cCharAt2 + C34207e.f129636e;
                        } else {
                            throw FormatException.getFormatInstance();
                        }
                    } else if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                        i11 = cCharAt2 - '&';
                    } else if (cCharAt2 >= 'F' && cCharAt2 <= 'J') {
                        i11 = cCharAt2 + C38027b.f140444f;
                    } else if (cCharAt2 >= 'K' && cCharAt2 <= 'O') {
                        i11 = cCharAt2 + 16;
                    } else if (cCharAt2 >= 'P' && cCharAt2 <= 'T') {
                        i11 = cCharAt2 + '+';
                    } else {
                        if (cCharAt2 != 'U') {
                            if (cCharAt2 == 'V') {
                                c11 = '@';
                            } else if (cCharAt2 == 'W') {
                                c11 = '`';
                            } else {
                                if (cCharAt2 != 'X' && cCharAt2 != 'Y' && cCharAt2 != 'Z') {
                                    throw FormatException.getFormatInstance();
                                }
                                c11 = 127;
                            }
                        }
                        sb2.append(c11);
                    }
                } else if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                    i11 = cCharAt2 - '@';
                } else {
                    throw FormatException.getFormatInstance();
                }
                c11 = (char) i11;
                sb2.append(c11);
            }
            i12++;
        }
        return sb2.toString();
    }

    /* renamed from: i */
    public static int[] m108653i(C33701a c33701a, int[] iArr) throws NotFoundException {
        int iM136450n = c33701a.m136450n();
        int iM136448l = c33701a.m136448l(0);
        int length = iArr.length;
        int i11 = iM136448l;
        boolean z11 = false;
        int i12 = 0;
        while (iM136448l < iM136450n) {
            if (c33701a.m136446j(iM136448l) != z11) {
                iArr[i12] = iArr[i12] + 1;
            } else {
                if (i12 == length - 1) {
                    if (m108655k(iArr) == 148 && c33701a.m136452p(Math.max(0, i11 - ((iM136448l - i11) / 2)), i11, false)) {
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
