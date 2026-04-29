package com.huawei.hms.scankit.p319p;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import p637hx.C33715o;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.r1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27744r1 {

    /* renamed from: a */
    private static final char[] f104628a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* renamed from: a */
    public static C27789w1 m111942a(byte[] bArr, C27592b8 c27592b8, EnumC27587b3 enumC27587b3, Map<EnumC27685l1, ?> map) throws C27573a {
        int i11;
        int i12;
        C27787w c27787w = new C27787w(bArr);
        StringBuilder sb2 = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        int i13 = -1;
        int i14 = -1;
        int i15 = 0;
        while (true) {
            try {
                int[] iArr = {i15, i13, i14};
                EnumC27774u4 enumC27774u4M112144a = c27787w.m112190a() < 4 ? EnumC27774u4.TERMINATOR : EnumC27774u4.m112144a(c27787w.m112191a(4));
                m111943a(enumC27774u4M112144a, c27787w, sb2, c27592b8, iArr, null, arrayList, map);
                int i16 = iArr[0] == 1 ? 1 : 0;
                i11 = iArr[1];
                i12 = iArr[2];
                if (enumC27774u4M112144a == EnumC27774u4.TERMINATOR) {
                    break;
                }
                i15 = i16;
                i13 = i11;
                i14 = i12;
            } catch (IllegalArgumentException unused) {
                throw C27573a.m110993a();
            }
        }
        return new C27789w1(bArr, sb2.toString(), arrayList.isEmpty() ? null : arrayList, enumC27587b3 != null ? enumC27587b3.toString() : null, i11, i12);
    }

    /* renamed from: c */
    private static void m111948c(C27787w c27787w, StringBuilder sb2, int i11) throws C27573a {
        while (i11 >= 3) {
            if (c27787w.m112190a() < 10) {
                throw C27573a.m110993a();
            }
            int iM112191a = c27787w.m112191a(10);
            if (iM112191a >= 1000) {
                throw C27573a.m110993a();
            }
            sb2.append(m111940a(iM112191a / 100));
            sb2.append(m111940a((iM112191a / 10) % 10));
            sb2.append(m111940a(iM112191a % 10));
            i11 -= 3;
        }
        if (i11 == 2) {
            if (c27787w.m112190a() < 7) {
                throw C27573a.m110993a();
            }
            int iM112191a2 = c27787w.m112191a(7);
            if (iM112191a2 >= 100) {
                throw C27573a.m110993a();
            }
            sb2.append(m111940a(iM112191a2 / 10));
            sb2.append(m111940a(iM112191a2 % 10));
            return;
        }
        if (i11 == 1) {
            if (c27787w.m112190a() < 4) {
                throw C27573a.m110993a();
            }
            int iM112191a3 = c27787w.m112191a(4);
            if (iM112191a3 >= 10) {
                throw C27573a.m110993a();
            }
            sb2.append(m111940a(iM112191a3));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.r1$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f104629a;

        static {
            int[] iArr = new int[EnumC27774u4.values().length];
            f104629a = iArr;
            try {
                iArr[EnumC27774u4.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f104629a[EnumC27774u4.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f104629a[EnumC27774u4.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f104629a[EnumC27774u4.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f104629a[EnumC27774u4.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f104629a[EnumC27774u4.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f104629a[EnumC27774u4.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f104629a[EnumC27774u4.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f104629a[EnumC27774u4.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f104629a[EnumC27774u4.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* renamed from: b */
    private static void m111947b(C27787w c27787w, StringBuilder sb2, int i11) throws C27573a {
        if (i11 * 13 > c27787w.m112190a()) {
            throw C27573a.m110993a();
        }
        byte[] bArr = new byte[i11 * 2];
        int i12 = 0;
        while (i11 > 0) {
            int iM112191a = c27787w.m112191a(13);
            int i13 = (iM112191a % 192) | ((iM112191a / 192) << 8);
            int i14 = i13 + (i13 < 7936 ? 33088 : 49472);
            if (C27795w7.m112303a(bArr, i12)) {
                int i15 = i12 + 1;
                if (C27795w7.m112303a(bArr, i15)) {
                    bArr[i12] = (byte) (i14 >> 8);
                    bArr[i15] = (byte) i14;
                    i12 += 2;
                    i11--;
                }
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        try {
            sb2.append(new String(bArr, C33715o.f129070f));
        } catch (UnsupportedEncodingException unused) {
            throw C27573a.m110993a();
        }
    }

    /* renamed from: a */
    private static void m111943a(EnumC27774u4 enumC27774u4, C27787w c27787w, StringBuilder sb2, C27592b8 c27592b8, int[] iArr, EnumC27714o0 enumC27714o0, List<byte[]> list, Map<EnumC27685l1, ?> map) throws C27573a {
        int[] iArr2 = a.f104629a;
        switch (iArr2[enumC27774u4.ordinal()]) {
            case 5:
                return;
            case 6:
            case 7:
                iArr[0] = 1;
                return;
            case 8:
                if (c27787w.m112190a() >= 16) {
                    iArr[1] = c27787w.m112191a(8);
                    iArr[2] = c27787w.m112191a(8);
                    return;
                }
                throw C27573a.m110993a();
            case 9:
                if (EnumC27714o0.m111759a(m111941a(c27787w)) == null) {
                    throw C27573a.m110993a();
                }
                return;
            case 10:
                int iM112191a = c27787w.m112191a(4);
                int iM112191a2 = c27787w.m112191a(enumC27774u4.m112146a(c27592b8));
                if (iM112191a == 1) {
                    m111944a(c27787w, sb2, iM112191a2);
                    return;
                }
                return;
            default:
                int iM112191a3 = c27787w.m112191a(enumC27774u4.m112146a(c27592b8));
                int i11 = iArr2[enumC27774u4.ordinal()];
                if (i11 == 1) {
                    m111948c(c27787w, sb2, iM112191a3);
                    return;
                }
                if (i11 == 2) {
                    m111946a(c27787w, sb2, iM112191a3, iArr[0] == 1);
                    return;
                } else if (i11 == 3) {
                    m111945a(c27787w, sb2, iM112191a3, enumC27714o0, list, map);
                    return;
                } else {
                    if (i11 == 4) {
                        m111947b(c27787w, sb2, iM112191a3);
                        return;
                    }
                    throw C27573a.m110993a();
                }
        }
    }

    /* renamed from: a */
    private static void m111944a(C27787w c27787w, StringBuilder sb2, int i11) throws C27573a {
        if (i11 * 13 <= c27787w.m112190a()) {
            byte[] bArr = new byte[i11 * 2];
            int i12 = 0;
            while (i11 > 0) {
                int iM112191a = c27787w.m112191a(13);
                int i13 = (iM112191a % 96) | ((iM112191a / 96) << 8);
                int i14 = i13 + (i13 < 959 ? 41377 : 42657);
                if (C27795w7.m112303a(bArr, i12)) {
                    int i15 = i12 + 1;
                    if (C27795w7.m112303a(bArr, i15)) {
                        bArr[i12] = (byte) ((i14 >> 8) & 255);
                        bArr[i15] = (byte) (i14 & 255);
                        i12 += 2;
                        i11--;
                    }
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            try {
                sb2.append(new String(bArr, C33715o.f129071g));
                return;
            } catch (UnsupportedEncodingException unused) {
                throw C27573a.m110993a();
            }
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private static void m111945a(C27787w c27787w, StringBuilder sb2, int i11, EnumC27714o0 enumC27714o0, Collection<byte[]> collection, Map<EnumC27685l1, ?> map) throws C27573a {
        String strName;
        if (i11 * 8 <= c27787w.m112190a()) {
            byte[] bArr = new byte[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                bArr[i12] = (byte) c27787w.m112191a(8);
            }
            if (enumC27714o0 == null) {
                strName = C27601c7.m111186a(bArr, map);
            } else {
                strName = enumC27714o0.name();
            }
            try {
                sb2.append(new String(bArr, strName));
                collection.add(bArr);
                return;
            } catch (UnsupportedEncodingException unused) {
                throw C27573a.m110993a();
            }
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private static char m111940a(int i11) throws C27573a {
        char[] cArr = f104628a;
        if (i11 < cArr.length) {
            return cArr[i11];
        }
        throw C27573a.m110993a();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m111946a(C27787w c27787w, StringBuilder sb2, int i11, boolean z11) throws C27573a {
        while (i11 > 1) {
            if (c27787w.m112190a() >= 11) {
                int iM112191a = c27787w.m112191a(11);
                sb2.append(m111940a(iM112191a / 45));
                sb2.append(m111940a(iM112191a % 45));
                i11 -= 2;
            } else {
                throw C27573a.m110993a();
            }
        }
        if (i11 == 1) {
            if (c27787w.m112190a() >= 6) {
                sb2.append(m111940a(c27787w.m112191a(6)));
            } else {
                throw C27573a.m110993a();
            }
        }
        if (z11) {
            for (int length = sb2.length(); length < sb2.length(); length++) {
                if (sb2.charAt(length) == '%') {
                    if (length < sb2.length() - 1) {
                        int i12 = length + 1;
                        if (sb2.charAt(i12) == '%') {
                            sb2.deleteCharAt(i12);
                        } else {
                            sb2.setCharAt(length, C38027b.f140453o);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static int m111941a(C27787w c27787w) throws C27573a {
        int iM112191a = c27787w.m112191a(8);
        if ((iM112191a & 128) == 0) {
            return iM112191a & 127;
        }
        if ((iM112191a & 192) == 128) {
            return c27787w.m112191a(8) | ((iM112191a & 63) << 8);
        }
        if ((iM112191a & 224) == 192) {
            return c27787w.m112191a(16) | ((iM112191a & 31) << 16);
        }
        throw C27573a.m110993a();
    }
}
