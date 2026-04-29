package com.google.zxing.oned;

import androidx.exifinterface.media.ExifInterface;
import com.chaoxing.mobile.group.p230ui.OneKeyOperationActivity;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class Code128Writer extends AbstractC27010r {

    /* renamed from: b */
    public static final int f101638b = 103;

    /* renamed from: c */
    public static final int f101639c = 104;

    /* renamed from: d */
    public static final int f101640d = 105;

    /* renamed from: e */
    public static final int f101641e = 101;

    /* renamed from: f */
    public static final int f101642f = 100;

    /* renamed from: g */
    public static final int f101643g = 99;

    /* renamed from: h */
    public static final int f101644h = 106;

    /* renamed from: i */
    public static final char f101645i = 241;

    /* renamed from: j */
    public static final char f101646j = 242;

    /* renamed from: k */
    public static final char f101647k = 243;

    /* renamed from: l */
    public static final char f101648l = 244;

    /* renamed from: m */
    public static final int f101649m = 102;

    /* renamed from: n */
    public static final int f101650n = 97;

    /* renamed from: o */
    public static final int f101651o = 96;

    /* renamed from: p */
    public static final int f101652p = 101;

    /* renamed from: q */
    public static final int f101653q = 100;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum CType {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class MinimalEncoder {

        /* renamed from: c */
        public static final String f101654c = " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fÿ";

        /* renamed from: d */
        public static final String f101655d = " !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007fÿ";

        /* renamed from: e */
        public static final int f101656e = 98;

        /* renamed from: f */
        public static final /* synthetic */ boolean f101657f = false;

        /* renamed from: a */
        public int[][] f101658a;

        /* renamed from: b */
        public Latch[][] f101659b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum Charset {
            A,
            B,
            C,
            NONE
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum Latch {
            A,
            B,
            C,
            SHIFT,
            NONE
        }

        public MinimalEncoder() {
        }

        public /* synthetic */ MinimalEncoder(C26991a c26991a) {
            this();
        }

        /* renamed from: b */
        public static void m108638b(Collection<int[]> collection, int i11, int[] iArr, int[] iArr2, int i12) {
            collection.add(C26995c.f101683a[i11]);
            if (i12 != 0) {
                iArr2[0] = iArr2[0] + 1;
            }
            iArr[0] = iArr[0] + (i11 * iArr2[0]);
        }

        /* renamed from: f */
        public static boolean m108639f(char c11) {
            return c11 >= '0' && c11 <= '9';
        }

        /* renamed from: d */
        public final int m108641d(CharSequence charSequence, Charset charset, int i11) {
            int iM108641d;
            int iM108641d2;
            int i12 = this.f101658a[charset.ordinal()][i11];
            if (i12 > 0) {
                return i12;
            }
            Latch latch = Latch.NONE;
            int i13 = i11 + 1;
            boolean z11 = i13 >= charSequence.length();
            Charset[] charsetArr = {Charset.A, Charset.B};
            int i14 = Integer.MAX_VALUE;
            for (int i15 = 0; i15 <= 1; i15++) {
                if (m108640c(charSequence, charsetArr[i15], i11)) {
                    Latch latchValueOf = Latch.NONE;
                    Charset charset2 = charsetArr[i15];
                    if (charset != charset2) {
                        latchValueOf = Latch.valueOf(charset2.toString());
                        iM108641d2 = 2;
                    } else {
                        iM108641d2 = 1;
                    }
                    if (!z11) {
                        iM108641d2 += m108641d(charSequence, charsetArr[i15], i13);
                    }
                    if (iM108641d2 < i14) {
                        latch = latchValueOf;
                        i14 = iM108641d2;
                    }
                    if (charset == charsetArr[(i15 + 1) % 2]) {
                        Latch latch2 = Latch.SHIFT;
                        int iM108641d3 = !z11 ? m108641d(charSequence, charset, i13) + 2 : 2;
                        if (iM108641d3 < i14) {
                            latch = latch2;
                            i14 = iM108641d3;
                        }
                    }
                }
            }
            Charset charset3 = Charset.C;
            if (m108640c(charSequence, charset3, i11)) {
                Latch latch3 = Latch.NONE;
                if (charset != charset3) {
                    latch3 = Latch.C;
                    iM108641d = 2;
                } else {
                    iM108641d = 1;
                }
                int i16 = (charSequence.charAt(i11) != 241 ? 2 : 1) + i11;
                if (i16 < charSequence.length()) {
                    iM108641d += m108641d(charSequence, charset3, i16);
                }
                if (iM108641d < i14) {
                    latch = latch3;
                    i14 = iM108641d;
                }
            }
            if (i14 != Integer.MAX_VALUE) {
                this.f101658a[charset.ordinal()][i11] = i14;
                this.f101659b[charset.ordinal()][i11] = latch;
                return i14;
            }
            throw new IllegalArgumentException("Bad character in input: ASCII value=" + ((int) charSequence.charAt(i11)));
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00c2  */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean[] m108642e(String str) {
            Charset charset;
            this.f101658a = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 4, str.length());
            this.f101659b = (Latch[][]) Array.newInstance((Class<?>) Latch.class, 4, str.length());
            Charset charset2 = Charset.NONE;
            m108641d(str, charset2, 0);
            ArrayList arrayList = new ArrayList();
            int[] iArr = {0};
            int[] iArr2 = {1};
            int length = str.length();
            int i11 = 0;
            while (i11 < length) {
                Latch latch = this.f101659b[charset2.ordinal()][i11];
                int i12 = C26991a.f101666a[latch.ordinal()];
                int iCharAt = 101;
                if (i12 == 1) {
                    charset = Charset.A;
                    m108638b(arrayList, i11 == 0 ? 103 : 101, iArr, iArr2, i11);
                } else if (i12 == 2) {
                    charset = Charset.B;
                    m108638b(arrayList, i11 == 0 ? 104 : 100, iArr, iArr2, i11);
                } else if (i12 != 3) {
                    if (i12 == 4) {
                        m108638b(arrayList, 98, iArr, iArr2, i11);
                    }
                    if (charset2 == Charset.C) {
                        switch (str.charAt(i11)) {
                            case 241:
                                iCharAt = 102;
                                break;
                            case OneKeyOperationActivity.f53343q /* 242 */:
                                iCharAt = 97;
                                break;
                            case 243:
                                iCharAt = 96;
                                break;
                            case IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE /* 244 */:
                                if ((charset2 != Charset.A || latch == Latch.SHIFT) && (charset2 != Charset.B || latch != Latch.SHIFT)) {
                                    iCharAt = 100;
                                    break;
                                }
                                break;
                            default:
                                iCharAt = str.charAt(i11) - ' ';
                                break;
                        }
                        if (((charset2 == Charset.A && latch != Latch.SHIFT) || (charset2 == Charset.B && latch == Latch.SHIFT)) && iCharAt < 0) {
                            iCharAt += 96;
                        }
                        m108638b(arrayList, iCharAt, iArr, iArr2, i11);
                    } else if (str.charAt(i11) == 241) {
                        m108638b(arrayList, 102, iArr, iArr2, i11);
                    } else {
                        m108638b(arrayList, Integer.parseInt(str.substring(i11, i11 + 2)), iArr, iArr2, i11);
                        int i13 = i11 + 1;
                        if (i13 < length) {
                            i11 = i13;
                        }
                    }
                    i11++;
                } else {
                    charset = Charset.C;
                    m108638b(arrayList, i11 == 0 ? 105 : 99, iArr, iArr2, i11);
                }
                charset2 = charset;
                if (charset2 == Charset.C) {
                }
                i11++;
            }
            this.f101658a = null;
            this.f101659b = null;
            return Code128Writer.m108633n(arrayList, iArr[0]);
        }

        /* renamed from: c */
        public final boolean m108640c(CharSequence charSequence, Charset charset, int i11) {
            int i12;
            char cCharAt = charSequence.charAt(i11);
            int i13 = C26991a.f101667b[charset.ordinal()];
            if (i13 != 1) {
                if (i13 != 2) {
                    if (i13 != 3) {
                        return false;
                    }
                    if (cCharAt != 241 && ((i12 = i11 + 1) >= charSequence.length() || !m108639f(cCharAt) || !m108639f(charSequence.charAt(i12)))) {
                        return false;
                    }
                    return true;
                }
                if (cCharAt != 241 && cCharAt != 242 && cCharAt != 243 && cCharAt != 244 && f101655d.indexOf(cCharAt) < 0) {
                    return false;
                }
                return true;
            }
            if (cCharAt != 241 && cCharAt != 242 && cCharAt != 243 && cCharAt != 244 && f101654c.indexOf(cCharAt) < 0) {
                return false;
            }
            return true;
        }
    }

    @Override // com.google.zxing.oned.AbstractC27010r
    /* renamed from: e */
    public boolean[] mo108634e(String str) {
        return mo108635f(str, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.oned.Code128Writer$a */
    public static /* synthetic */ class C26991a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101666a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f101667b;

        static {
            int[] iArr = new int[MinimalEncoder.Charset.values().length];
            f101667b = iArr;
            try {
                iArr[MinimalEncoder.Charset.A.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f101667b[MinimalEncoder.Charset.B.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f101667b[MinimalEncoder.Charset.C.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[MinimalEncoder.Latch.values().length];
            f101666a = iArr2;
            try {
                iArr2[MinimalEncoder.Latch.A.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f101666a[MinimalEncoder.Latch.B.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f101666a[MinimalEncoder.Latch.C.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f101666a[MinimalEncoder.Latch.SHIFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: n */
    public static boolean[] m108633n(Collection<int[]> collection, int i11) {
        int[][] iArr = C26995c.f101683a;
        collection.add(iArr[i11 % 103]);
        collection.add(iArr[106]);
        int iM108685c = 0;
        int i12 = 0;
        for (int[] iArr2 : collection) {
            for (int i13 : iArr2) {
                i12 += i13;
            }
        }
        boolean[] zArr = new boolean[i12];
        Iterator<int[]> it = collection.iterator();
        while (it.hasNext()) {
            iM108685c += AbstractC27010r.m108685c(zArr, iM108685c, it.next(), true);
        }
        return zArr;
    }

    @Override // com.google.zxing.oned.AbstractC27010r
    /* renamed from: h */
    public Collection<BarcodeFormat> mo108636h() {
        return Collections.singleton(BarcodeFormat.CODE_128);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m108629j(String str, Map<EncodeHintType, ?> map) {
        int length = str.length();
        char c11 = 1;
        if (length >= 1 && length <= 80) {
            int i11 = -1;
            if (map != null) {
                EncodeHintType encodeHintType = EncodeHintType.FORCE_CODE_SET;
                if (map.containsKey(encodeHintType)) {
                    String string = map.get(encodeHintType).toString();
                    string.getClass();
                    switch (string.hashCode()) {
                        case 65:
                            if (!string.equals(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS)) {
                                c11 = 65535;
                                break;
                            } else {
                                c11 = 0;
                                break;
                            }
                        case 66:
                            if (!string.equals(NBSSpanMetricUnit.Byte)) {
                            }
                            break;
                        case 67:
                            if (string.equals("C")) {
                                c11 = 2;
                                break;
                            }
                            break;
                    }
                    switch (c11) {
                        case 0:
                            i11 = 101;
                            break;
                        case 1:
                            i11 = 100;
                            break;
                        case 2:
                            i11 = 99;
                            break;
                        default:
                            throw new IllegalArgumentException("Unsupported code set hint: " + string);
                    }
                }
            }
            for (int i12 = 0; i12 < length; i12++) {
                char cCharAt = str.charAt(i12);
                switch (cCharAt) {
                    case 241:
                    case OneKeyOperationActivity.f53343q /* 242 */:
                    case 243:
                    case IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE /* 244 */:
                        break;
                    default:
                        if (cCharAt > 127) {
                            throw new IllegalArgumentException("Bad character in input: ASCII value=" + ((int) cCharAt));
                        }
                        break;
                }
                switch (i11) {
                    case 99:
                        if (cCharAt < '0' || ((cCharAt > '9' && cCharAt <= 127) || cCharAt == 242 || cCharAt == 243 || cCharAt == 244)) {
                            throw new IllegalArgumentException("Bad character in input for forced code set C: ASCII value=" + ((int) cCharAt));
                        }
                        break;
                        break;
                    case 100:
                        if (cCharAt <= ' ') {
                            throw new IllegalArgumentException("Bad character in input for forced code set B: ASCII value=" + ((int) cCharAt));
                        }
                        break;
                    case 101:
                        if (cCharAt > '_' && cCharAt <= 127) {
                            throw new IllegalArgumentException("Bad character in input for forced code set A: ASCII value=" + ((int) cCharAt));
                        }
                        break;
                        break;
                }
            }
            return i11;
        }
        throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got " + length);
    }

    /* renamed from: k */
    public static int m108630k(CharSequence charSequence, int i11, int i12) {
        CType cTypeM108632m;
        CType cTypeM108632m2;
        char cCharAt;
        CType cTypeM108632m3 = m108632m(charSequence, i11);
        CType cType = CType.ONE_DIGIT;
        if (cTypeM108632m3 == cType) {
            if (i12 == 101) {
                return 101;
            }
            return 100;
        }
        CType cType2 = CType.UNCODABLE;
        if (cTypeM108632m3 == cType2) {
            if (i11 < charSequence.length() && ((cCharAt = charSequence.charAt(i11)) < ' ' || (i12 == 101 && (cCharAt < '`' || (cCharAt >= 241 && cCharAt <= 244))))) {
                return 101;
            }
            return 100;
        }
        if (i12 == 101 && cTypeM108632m3 == CType.FNC_1) {
            return 101;
        }
        if (i12 == 99) {
            return 99;
        }
        if (i12 == 100) {
            CType cType3 = CType.FNC_1;
            if (cTypeM108632m3 == cType3 || (cTypeM108632m = m108632m(charSequence, i11 + 2)) == cType2 || cTypeM108632m == cType) {
                return 100;
            }
            if (cTypeM108632m == cType3) {
                if (m108632m(charSequence, i11 + 3) != CType.TWO_DIGITS) {
                    return 100;
                }
                return 99;
            }
            int i13 = i11 + 4;
            while (true) {
                cTypeM108632m2 = m108632m(charSequence, i13);
                if (cTypeM108632m2 != CType.TWO_DIGITS) {
                    break;
                }
                i13 += 2;
            }
            if (cTypeM108632m2 == CType.ONE_DIGIT) {
                return 100;
            }
            return 99;
        }
        if (cTypeM108632m3 == CType.FNC_1) {
            cTypeM108632m3 = m108632m(charSequence, i11 + 1);
        }
        if (cTypeM108632m3 != CType.TWO_DIGITS) {
            return 100;
        }
        return 99;
    }

    /* renamed from: l */
    public static boolean[] m108631l(String str, int i11) throws NumberFormatException {
        int iM108630k;
        int length = str.length();
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1;
        while (i12 < length) {
            if (i11 == -1) {
                iM108630k = m108630k(str, i12, i14);
            } else {
                iM108630k = i11;
            }
            int iCharAt = 100;
            if (iM108630k == i14) {
                switch (str.charAt(i12)) {
                    case 241:
                        iCharAt = 102;
                        break;
                    case OneKeyOperationActivity.f53343q /* 242 */:
                        iCharAt = 97;
                        break;
                    case 243:
                        iCharAt = 96;
                        break;
                    case IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE /* 244 */:
                        if (i14 == 101) {
                            iCharAt = 101;
                            break;
                        }
                        break;
                    default:
                        if (i14 != 100) {
                            if (i14 != 101) {
                                int i16 = i12 + 1;
                                if (i16 != length) {
                                    iCharAt = Integer.parseInt(str.substring(i12, i12 + 2));
                                    i12 = i16;
                                    break;
                                } else {
                                    throw new IllegalArgumentException("Bad number of characters for digit only encoding.");
                                }
                            } else {
                                char cCharAt = str.charAt(i12);
                                iCharAt = cCharAt - ' ';
                                if (iCharAt < 0) {
                                    iCharAt = cCharAt + '@';
                                    break;
                                }
                            }
                        } else {
                            iCharAt = str.charAt(i12) - ' ';
                            break;
                        }
                        break;
                }
                i12++;
            } else {
                if (i14 == 0) {
                    if (iM108630k != 100) {
                        if (iM108630k != 101) {
                            iCharAt = 105;
                        } else {
                            iCharAt = 103;
                        }
                    } else {
                        iCharAt = 104;
                    }
                } else {
                    iCharAt = iM108630k;
                }
                i14 = iM108630k;
            }
            arrayList.add(C26995c.f101683a[iCharAt]);
            i13 += iCharAt * i15;
            if (i12 != 0) {
                i15++;
            }
        }
        return m108633n(arrayList, i13);
    }

    /* renamed from: m */
    public static CType m108632m(CharSequence charSequence, int i11) {
        int length = charSequence.length();
        if (i11 >= length) {
            return CType.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i11);
        if (cCharAt == 241) {
            return CType.FNC_1;
        }
        if (cCharAt >= '0' && cCharAt <= '9') {
            int i12 = i11 + 1;
            if (i12 >= length) {
                return CType.ONE_DIGIT;
            }
            char cCharAt2 = charSequence.charAt(i12);
            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                return CType.TWO_DIGITS;
            }
            return CType.ONE_DIGIT;
        }
        return CType.UNCODABLE;
    }

    @Override // com.google.zxing.oned.AbstractC27010r
    /* renamed from: f */
    public boolean[] mo108635f(String str, Map<EncodeHintType, ?> map) {
        int iM108629j = m108629j(str, map);
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.CODE128_COMPACT;
            if (map.containsKey(encodeHintType) && Boolean.parseBoolean(map.get(encodeHintType).toString())) {
                return new MinimalEncoder(null).m108642e(str);
            }
        }
        return m108631l(str, iM108629j);
    }
}
