package com.huawei.hms.scankit.p319p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.p319p.C27592b8;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.w2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27790w2 {

    /* renamed from: a */
    private static final int[] f104832a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* renamed from: a */
    private static int m112206a(C27594c0 c27594c0) {
        return C27747r4.m111952a(c27594c0) + C27747r4.m111957b(c27594c0) + C27747r4.m111958c(c27594c0) + C27747r4.m111959d(c27594c0);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.w2$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f104833a;

        static {
            int[] iArr = new int[EnumC27774u4.values().length];
            f104833a = iArr;
            try {
                iArr[EnumC27774u4.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f104833a[EnumC27774u4.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f104833a[EnumC27774u4.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f104833a[EnumC27774u4.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: b */
    public static void m112226b(CharSequence charSequence, C27742r c27742r) {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length) {
            int iCharAt = charSequence.charAt(i11) - '0';
            int i12 = i11 + 2;
            if (i12 < length) {
                c27742r.m111910a((iCharAt * 100) + ((charSequence.charAt(i11 + 1) - '0') * 10) + (charSequence.charAt(i12) - '0'), 10);
                i11 += 3;
            } else {
                i11++;
                if (i11 < length) {
                    c27742r.m111910a((iCharAt * 10) + (charSequence.charAt(i11) - '0'), 7);
                    i11 = i12;
                } else {
                    c27742r.m111910a(iCharAt, 4);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C27650h6 m112211a(String str, EnumC27587b3 enumC27587b3, Map<EnumC27772u2, ?> map) throws WriterException, UnsupportedEncodingException {
        String string;
        C27592b8 c27592b8M112210a;
        EnumC27714o0 enumC27714o0M111760a;
        boolean z11 = map != null && map.containsKey(EnumC27772u2.CHARACTER_SET);
        if (z11) {
            string = map.get(EnumC27772u2.CHARACTER_SET).toString();
        } else {
            string = "ISO-8859-1";
        }
        EnumC27774u4 enumC27774u4M112213a = m112213a(str, string);
        C27742r c27742r = new C27742r();
        EnumC27774u4 enumC27774u4 = EnumC27774u4.BYTE;
        if (enumC27774u4M112213a == enumC27774u4 && z11 && (enumC27714o0M111760a = EnumC27714o0.m111760a(string)) != null) {
            m112217a(enumC27714o0M111760a, c27742r);
        }
        if (map != null) {
            EnumC27772u2 enumC27772u2 = EnumC27772u2.GS1_FORMAT;
            if (map.containsKey(enumC27772u2) && Boolean.valueOf(map.get(enumC27772u2).toString()).booleanValue()) {
                m112218a(EnumC27774u4.FNC1_FIRST_POSITION, c27742r);
            }
        }
        m112218a(enumC27774u4M112213a, c27742r);
        C27742r c27742r2 = new C27742r();
        m112222a(str, enumC27774u4M112213a, c27742r2, string);
        if (map != null) {
            EnumC27772u2 enumC27772u22 = EnumC27772u2.QR_VERSION;
            if (map.containsKey(enumC27772u22)) {
                c27592b8M112210a = C27592b8.m111120c(Integer.parseInt(map.get(enumC27772u22).toString()));
                if (!m112223a(m112208a(enumC27774u4M112213a, c27742r, c27742r2, c27592b8M112210a), c27592b8M112210a, enumC27587b3)) {
                    throw new WriterException("Data too big for requested version");
                }
            } else {
                c27592b8M112210a = m112210a(enumC27587b3, enumC27774u4M112213a, c27742r, c27742r2);
            }
        }
        C27742r c27742r3 = new C27742r();
        c27742r3.m111912a(c27742r);
        m112215a(enumC27774u4M112213a == enumC27774u4 ? c27742r2.m111925f() : str.length(), c27592b8M112210a, enumC27774u4M112213a, c27742r3);
        c27742r3.m111912a(c27742r2);
        C27592b8.b bVarM111121a = c27592b8M112210a.m111121a(enumC27587b3);
        int iM111125e = c27592b8M112210a.m111125e() - bVarM111121a.m111132d();
        m112216a(iM111125e, c27742r3);
        C27742r c27742rM112212a = m112212a(c27742r3, c27592b8M112210a.m111125e(), iM111125e, bVarM111121a.m111131c());
        C27650h6 c27650h6 = new C27650h6();
        c27650h6.m111414a(enumC27587b3);
        c27650h6.m111417a(enumC27774u4M112213a);
        c27650h6.m111415a(c27592b8M112210a);
        int iM111124d = c27592b8M112210a.m111124d();
        C27594c0 c27594c0 = new C27594c0(iM111124d, iM111124d);
        int iM112207a = m112207a(c27742rM112212a, enumC27587b3, c27592b8M112210a, c27594c0);
        c27650h6.m111418b(iM112207a);
        C27765t4.m112083a(c27742rM112212a, enumC27587b3, c27592b8M112210a, iM112207a, c27594c0);
        c27650h6.m111416a(c27594c0);
        return c27650h6;
    }

    /* renamed from: a */
    private static C27592b8 m112210a(EnumC27587b3 enumC27587b3, EnumC27774u4 enumC27774u4, C27742r c27742r, C27742r c27742r2) throws WriterException {
        return m112209a(m112208a(enumC27774u4, c27742r, c27742r2, m112209a(m112208a(enumC27774u4, c27742r, c27742r2, C27592b8.m111120c(1)), enumC27587b3)), enumC27587b3);
    }

    /* renamed from: a */
    private static int m112208a(EnumC27774u4 enumC27774u4, C27742r c27742r, C27742r c27742r2, C27592b8 c27592b8) {
        return c27742r.m111924e() + enumC27774u4.m112146a(c27592b8) + c27742r2.m111924e();
    }

    /* renamed from: a */
    public static int m112205a(int i11) {
        int[] iArr = f104832a;
        if (i11 < iArr.length) {
            return iArr[i11];
        }
        return -1;
    }

    /* renamed from: a */
    private static EnumC27774u4 m112213a(String str, String str2) {
        if ("Shift_JIS".equals(str2) && m112224a(str)) {
            return EnumC27774u4.KANJI;
        }
        boolean z11 = false;
        boolean z12 = false;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z12 = true;
            } else {
                if (m112205a(cCharAt) == -1) {
                    return EnumC27774u4.BYTE;
                }
                z11 = true;
            }
        }
        if (z11) {
            return EnumC27774u4.ALPHANUMERIC;
        }
        if (z12) {
            return EnumC27774u4.NUMERIC;
        }
        return EnumC27774u4.BYTE;
    }

    /* renamed from: a */
    private static boolean m112224a(String str) throws UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i11 = 0; i11 < length; i11 += 2) {
                int i12 = bytes[i11] & 255;
                if ((i12 < 129 || i12 > 159) && (i12 < 224 || i12 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static int m112207a(C27742r c27742r, EnumC27587b3 enumC27587b3, C27592b8 c27592b8, C27594c0 c27594c0) throws WriterException {
        int i11 = Integer.MAX_VALUE;
        int i12 = -1;
        for (int i13 = 0; i13 < 8; i13++) {
            C27765t4.m112083a(c27742r, enumC27587b3, c27592b8, i13, c27594c0);
            int iM112206a = m112206a(c27594c0);
            if (iM112206a < i11) {
                i12 = i13;
                i11 = iM112206a;
            }
        }
        return i12;
    }

    /* renamed from: a */
    private static C27592b8 m112209a(int i11, EnumC27587b3 enumC27587b3) throws WriterException {
        for (int i12 = 1; i12 <= 40; i12++) {
            C27592b8 c27592b8M111120c = C27592b8.m111120c(i12);
            if (m112223a(i11, c27592b8M111120c, enumC27587b3)) {
                return c27592b8M111120c;
            }
        }
        throw new WriterException("Data too big");
    }

    /* renamed from: a */
    private static boolean m112223a(int i11, C27592b8 c27592b8, EnumC27587b3 enumC27587b3) {
        return c27592b8.m111125e() - c27592b8.m111121a(enumC27587b3).m111132d() >= (i11 + 7) / 8;
    }

    /* renamed from: a */
    public static void m112216a(int i11, C27742r c27742r) throws WriterException {
        int i12 = i11 * 8;
        if (c27742r.m111924e() <= i12) {
            for (int i13 = 0; i13 < 4 && c27742r.m111924e() < i12; i13++) {
                c27742r.m111913a(false);
            }
            int iM111924e = c27742r.m111924e() & 7;
            if (iM111924e > 0) {
                while (iM111924e < 8) {
                    c27742r.m111913a(false);
                    iM111924e++;
                }
            }
            int iM111925f = i11 - c27742r.m111925f();
            for (int i14 = 0; i14 < iM111925f; i14++) {
                c27742r.m111910a((i14 & 1) == 0 ? 236 : 17, 8);
            }
            if (c27742r.m111924e() != i12) {
                throw new WriterException("Bits size does not equal capacity");
            }
            return;
        }
        throw new WriterException("data bits cannot fit in the QR Code" + c27742r.m111924e() + " > " + i12);
    }

    /* renamed from: a */
    public static void m112214a(int i11, int i12, int i13, int i14, int[] iArr, int[] iArr2) throws WriterException {
        if (i14 < i13) {
            int i15 = i11 % i13;
            int i16 = i13 - i15;
            int i17 = i11 / i13;
            int i18 = i17 + 1;
            int i19 = i12 / i13;
            int i21 = i19 + 1;
            int i22 = i17 - i19;
            int i23 = i18 - i21;
            if (i22 != i23) {
                throw new WriterException("EC bytes mismatch");
            }
            if (i13 != i16 + i15) {
                throw new WriterException("RS blocks mismatch");
            }
            if (i11 != ((i19 + i22) * i16) + ((i21 + i23) * i15)) {
                throw new WriterException("Total bytes mismatch");
            }
            if (i14 < i16) {
                iArr[0] = i19;
                iArr2[0] = i22;
                return;
            } else {
                iArr[0] = i21;
                iArr2[0] = i23;
                return;
            }
        }
        throw new WriterException("Block ID too large");
    }

    /* renamed from: a */
    public static C27742r m112212a(C27742r c27742r, int i11, int i12, int i13) throws WriterException {
        if (c27742r.m111925f() == i12) {
            ArrayList arrayList = new ArrayList(i13);
            int i14 = 0;
            int i15 = 0;
            int iMax = 0;
            int iMax2 = 0;
            while (i14 < i13) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                int i16 = i11;
                int i17 = i12;
                int i18 = i13;
                m112214a(i16, i17, i18, i14, iArr, iArr2);
                int i19 = iArr[0];
                byte[] bArr = new byte[i19];
                c27742r.m111911a(i15 * 8, bArr, 0, i19);
                byte[] bArrM112225a = m112225a(bArr, iArr2[0]);
                arrayList.add(new C27805y(bArr, bArrM112225a));
                iMax2 = Math.max(iMax2, i19);
                iMax = Math.max(iMax, bArrM112225a.length);
                i15 += iArr[0];
                i14++;
                i11 = i16;
                i12 = i17;
                i13 = i18;
            }
            int i21 = i11;
            if (i12 == i15) {
                C27742r c27742r2 = new C27742r();
                for (int i22 = 0; i22 < iMax2; i22++) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        byte[] bArrM112385a = ((C27805y) it.next()).m112385a();
                        if (i22 < bArrM112385a.length) {
                            c27742r2.m111910a(bArrM112385a[i22], 8);
                        }
                    }
                }
                for (int i23 = 0; i23 < iMax; i23++) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        byte[] bArrM112386b = ((C27805y) it2.next()).m112386b();
                        if (i23 < bArrM112386b.length) {
                            c27742r2.m111910a(bArrM112386b[i23], 8);
                        }
                    }
                }
                if (i21 == c27742r2.m111925f()) {
                    return c27742r2;
                }
                throw new WriterException("Interleaving error: " + i21 + " and " + c27742r2.m111925f() + " differ.");
            }
            throw new WriterException("Data bytes does not match offset");
        }
        throw new WriterException("Number of bits and data bytes does not match");
    }

    /* renamed from: a */
    public static byte[] m112225a(byte[] bArr, int i11) {
        int length = bArr.length;
        int[] iArr = new int[length + i11];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = bArr[i12] & 255;
        }
        new C27740q6(C27717o3.f104549l).m111894a(iArr, i11);
        byte[] bArr2 = new byte[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            bArr2[i13] = (byte) iArr[length + i13];
        }
        return bArr2;
    }

    /* renamed from: a */
    public static void m112218a(EnumC27774u4 enumC27774u4, C27742r c27742r) {
        c27742r.m111910a(enumC27774u4.m112145a(), 4);
    }

    /* renamed from: a */
    public static void m112215a(int i11, C27592b8 c27592b8, EnumC27774u4 enumC27774u4, C27742r c27742r) throws WriterException {
        int iM112146a = enumC27774u4.m112146a(c27592b8);
        int i12 = 1 << iM112146a;
        if (i11 < i12) {
            c27742r.m111910a(i11, iM112146a);
            return;
        }
        throw new WriterException(i11 + " is bigger than " + (i12 - 1));
    }

    /* renamed from: a */
    public static void m112222a(String str, EnumC27774u4 enumC27774u4, C27742r c27742r, String str2) throws WriterException, UnsupportedEncodingException {
        int i11 = a.f104833a[enumC27774u4.ordinal()];
        if (i11 == 1) {
            m112226b(str, c27742r);
            return;
        }
        if (i11 == 2) {
            m112219a((CharSequence) str, c27742r);
            return;
        }
        if (i11 == 3) {
            m112221a(str, c27742r, str2);
        } else {
            if (i11 == 4) {
                m112220a(str, c27742r);
                return;
            }
            throw new WriterException("Invalid mode: " + enumC27774u4);
        }
    }

    /* renamed from: a */
    public static void m112219a(CharSequence charSequence, C27742r c27742r) throws WriterException {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length) {
            int iM112205a = m112205a(charSequence.charAt(i11));
            if (iM112205a == -1) {
                throw new WriterException();
            }
            int i12 = i11 + 1;
            if (i12 < length) {
                int iM112205a2 = m112205a(charSequence.charAt(i12));
                if (iM112205a2 != -1) {
                    c27742r.m111910a((iM112205a * 45) + iM112205a2, 11);
                    i11 += 2;
                } else {
                    throw new WriterException();
                }
            } else {
                c27742r.m111910a(iM112205a, 6);
                i11 = i12;
            }
        }
    }

    /* renamed from: a */
    public static void m112221a(String str, C27742r c27742r, String str2) throws WriterException, UnsupportedEncodingException {
        try {
            for (byte b11 : str.getBytes(str2)) {
                c27742r.m111910a(b11, 8);
            }
        } catch (UnsupportedEncodingException e11) {
            throw new WriterException(e11);
        }
    }

    /* renamed from: a */
    public static void m112220a(String str, C27742r c27742r) throws WriterException, UnsupportedEncodingException {
        int i11;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            for (int i12 = 0; i12 < length; i12 += 2) {
                int i13 = ((bytes[i12] & 255) << 8) | (bytes[i12 + 1] & 255);
                int i14 = 33088;
                if (i13 >= 33088 && i13 <= 40956) {
                    i11 = i13 - i14;
                } else if (i13 < 57408 || i13 > 60351) {
                    i11 = -1;
                } else {
                    i14 = 49472;
                    i11 = i13 - i14;
                }
                if (i11 != -1) {
                    c27742r.m111910a(((i11 >> 8) * 192) + (i11 & 255), 13);
                } else {
                    throw new WriterException("Invalid byte sequence");
                }
            }
        } catch (UnsupportedEncodingException e11) {
            throw new WriterException(e11);
        }
    }

    /* renamed from: a */
    private static void m112217a(EnumC27714o0 enumC27714o0, C27742r c27742r) {
        c27742r.m111910a(EnumC27774u4.ECI.m112145a(), 4);
        c27742r.m111910a(enumC27714o0.m111761a(), 8);
    }
}
