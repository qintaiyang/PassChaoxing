package com.huawei.hms.scankit.p319p;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import p637hx.C33715o;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27725p1 {

    /* renamed from: a */
    private static final char[] f104575a = "0123456789abcdefghijklmnopqrstuvwxyz !-./:=?T".toCharArray();

    /* renamed from: b */
    private static final char[] f104576b = "0123456789ABCDEF".toCharArray();

    /* renamed from: a */
    public static C27789w1 m111824a(byte[] bArr, C27582a8 c27582a8, EnumC27597c3 enumC27597c3, Map<EnumC27685l1, ?> map) throws C27573a {
        EnumC27783v4 enumC27783v4M112185a;
        C27787w c27787w = new C27787w(bArr);
        StringBuilder sb2 = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        int i11 = -1;
        EnumC27714o0 enumC27714o0M111823a = null;
        int iM112191a = -1;
        boolean z11 = false;
        do {
            try {
                enumC27783v4M112185a = c27787w.m112190a() < 4 ? EnumC27783v4.TERMINATOR : EnumC27783v4.m112185a(c27787w.m112191a(4));
                switch (a.f104577a[enumC27783v4M112185a.ordinal()]) {
                    case 1:
                        break;
                    case 2:
                    case 3:
                        z11 = true;
                        break;
                    case 4:
                        if (c27787w.m112190a() < 16) {
                            throw C27573a.m110993a();
                        }
                        int iM112191a2 = c27787w.m112191a(8);
                        iM112191a = c27787w.m112191a(8);
                        i11 = iM112191a2;
                        break;
                    case 5:
                        enumC27714o0M111823a = m111823a(c27787w);
                        break;
                    case 6:
                        m111826a(c27582a8, c27787w, sb2, enumC27783v4M112185a);
                        break;
                    default:
                        m111832a(m111825a(c27582a8, map, c27787w, sb2), arrayList, enumC27714o0M111823a, z11, enumC27783v4M112185a);
                        break;
                }
            } catch (IllegalArgumentException unused) {
                throw C27573a.m110993a();
            }
        } while (enumC27783v4M112185a != EnumC27783v4.TERMINATOR);
        String string = sb2.toString();
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        return new C27789w1(bArr, string, arrayList, enumC27597c3 != null ? enumC27597c3.toString() : null, i11, iM112191a);
    }

    /* renamed from: b */
    private static void m111835b(C27787w c27787w, StringBuilder sb2, int i11) throws C27573a {
        if (i11 * 13 > c27787w.m112190a()) {
            throw C27573a.m110993a();
        }
        byte[] bArr = new byte[i11 * 2];
        int i12 = 0;
        while (i11 > 0) {
            int iM112191a = c27787w.m112191a(13);
            int i13 = (iM112191a % 192) | ((iM112191a / 192) << 8);
            int i14 = i13 + (i13 < 7936 ? 33088 : 49472);
            bArr[i12] = (byte) (i14 >> 8);
            bArr[i12 + 1] = (byte) i14;
            i12 += 2;
            i11--;
        }
        try {
            sb2.append(new String(bArr, C33715o.f129070f));
        } catch (UnsupportedEncodingException unused) {
            throw C27573a.m110993a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m111838c(C27787w c27787w, StringBuilder sb2, int i11, boolean z11) throws C27573a {
        while (i11 > 1) {
            if (c27787w.m112190a() < 8) {
                throw C27573a.m110993a();
            }
            int iM112191a = c27787w.m112191a(8);
            sb2.append(m111833b(iM112191a / 16));
            sb2.append(m111833b(iM112191a % 16));
            i11 -= 2;
        }
        if (i11 == 1) {
            if (c27787w.m112190a() < 4) {
                throw C27573a.m110993a();
            }
            sb2.append(m111833b(c27787w.m112191a(4)));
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.p1$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f104577a;

        static {
            int[] iArr = new int[EnumC27783v4.values().length];
            f104577a = iArr;
            try {
                iArr[EnumC27783v4.TERMINATOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f104577a[EnumC27783v4.FNC1_FIRST_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f104577a[EnumC27783v4.FNC1_SECOND_POSITION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f104577a[EnumC27783v4.STRUCTURED_APPEND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f104577a[EnumC27783v4.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f104577a[EnumC27783v4.HANZI.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f104577a[EnumC27783v4.NUMERIC.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f104577a[EnumC27783v4.ALPHANUMERIC.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f104577a[EnumC27783v4.HEXADECIMAL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f104577a[EnumC27783v4.HEXABYTE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f104577a[EnumC27783v4.BYTE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f104577a[EnumC27783v4.KANJI.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* renamed from: b */
    private static char m111833b(int i11) throws C27573a {
        char[] cArr = f104576b;
        if (i11 < cArr.length) {
            return cArr[i11];
        }
        throw C27573a.m110993a();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m111836b(C27787w c27787w, StringBuilder sb2, int i11, boolean z11) throws C27573a {
        while (i11 > 1) {
            if (c27787w.m112190a() >= 8) {
                int iM112191a = c27787w.m112191a(8);
                sb2.append(m111833b(iM112191a / 16));
                sb2.append(m111833b(iM112191a % 16));
                i11 -= 2;
            } else {
                throw C27573a.m110993a();
            }
        }
        if (i11 == 1) {
            if (c27787w.m112190a() >= 4) {
                sb2.append(m111833b(c27787w.m112191a(4)));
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

    /* renamed from: c */
    private static void m111837c(C27787w c27787w, StringBuilder sb2, int i11) throws C27573a {
        while (i11 >= 3) {
            if (c27787w.m112190a() >= 10) {
                int iM112191a = c27787w.m112191a(10);
                if (iM112191a < 1000) {
                    sb2.append(m111822a(iM112191a / 100));
                    sb2.append(m111822a((iM112191a / 10) % 10));
                    sb2.append(m111822a(iM112191a % 10));
                    i11 -= 3;
                } else {
                    throw C27573a.m110993a();
                }
            } else {
                throw C27573a.m110993a();
            }
        }
        if (i11 == 2) {
            if (c27787w.m112190a() >= 7) {
                int iM112191a2 = c27787w.m112191a(7);
                if (iM112191a2 < 100) {
                    sb2.append(m111822a(iM112191a2 / 10));
                    sb2.append(m111822a(iM112191a2 % 10));
                    return;
                }
                throw C27573a.m110993a();
            }
            throw C27573a.m110993a();
        }
        if (i11 == 1) {
            if (c27787w.m112190a() >= 4) {
                int iM112191a3 = c27787w.m112191a(4);
                if (iM112191a3 < 10) {
                    sb2.append(m111822a(iM112191a3));
                    return;
                }
                throw C27573a.m110993a();
            }
            throw C27573a.m110993a();
        }
    }

    /* renamed from: a */
    private static C27815z0 m111825a(C27582a8 c27582a8, Map<EnumC27685l1, ?> map, C27787w c27787w, StringBuilder sb2) {
        return new C27815z0(c27582a8, map, c27787w, sb2);
    }

    /* renamed from: a */
    private static void m111832a(C27815z0 c27815z0, List<byte[]> list, EnumC27714o0 enumC27714o0, boolean z11, EnumC27783v4 enumC27783v4) throws C27573a {
        m111828a(new C27651h7(c27815z0.f104960b, c27815z0.f104961c, c27815z0.f104962d, list), enumC27714o0, z11, enumC27783v4, c27815z0.f104961c.m112191a(enumC27783v4.m112186a(c27815z0.f104959a)));
    }

    /* renamed from: a */
    private static EnumC27714o0 m111823a(C27787w c27787w) throws C27573a {
        EnumC27714o0 enumC27714o0M111759a = EnumC27714o0.m111759a(m111834b(c27787w));
        m111829a(enumC27714o0M111759a);
        return enumC27714o0M111759a;
    }

    /* renamed from: b */
    private static int m111834b(C27787w c27787w) throws C27573a {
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

    /* renamed from: a */
    private static void m111829a(EnumC27714o0 enumC27714o0) throws C27573a {
        if (enumC27714o0 == null) {
            throw C27573a.m110993a();
        }
    }

    /* renamed from: a */
    private static void m111826a(C27582a8 c27582a8, C27787w c27787w, StringBuilder sb2, EnumC27783v4 enumC27783v4) throws C27573a {
        int iM112191a = c27787w.m112191a(4);
        int iM112191a2 = c27787w.m112191a(enumC27783v4.m112186a(c27582a8));
        if (iM112191a == 1) {
            m111830a(c27787w, sb2, iM112191a2);
        }
    }

    /* renamed from: a */
    private static void m111828a(C27651h7 c27651h7, EnumC27714o0 enumC27714o0, boolean z11, EnumC27783v4 enumC27783v4, int i11) throws C27573a {
        switch (a.f104577a[enumC27783v4.ordinal()]) {
            case 7:
                m111837c(c27651h7.f104244b, c27651h7.f104245c, i11);
                return;
            case 8:
                m111831a(c27651h7.f104244b, c27651h7.f104245c, i11, z11);
                return;
            case 9:
                m111838c(c27651h7.f104244b, c27651h7.f104245c, i11, z11);
                return;
            case 10:
                m111836b(c27651h7.f104244b, c27651h7.f104245c, i11, z11);
                return;
            case 11:
                m111827a(new C27584b0(c27651h7.f104244b, c27651h7.f104245c), i11, enumC27714o0, c27651h7.f104246d, c27651h7.f104243a);
                return;
            case 12:
                m111835b(c27651h7.f104244b, c27651h7.f104245c, i11);
                return;
            default:
                throw C27573a.m110993a();
        }
    }

    /* renamed from: a */
    private static void m111830a(C27787w c27787w, StringBuilder sb2, int i11) throws C27573a {
        if (i11 * 13 <= c27787w.m112190a()) {
            byte[] bArr = new byte[i11 * 2];
            int i12 = 0;
            while (i11 > 0) {
                int iM112191a = c27787w.m112191a(13);
                int i13 = (iM112191a % 96) | ((iM112191a / 96) << 8);
                int i14 = i13 + (i13 < 2560 ? 41377 : 42657);
                bArr[i12] = (byte) ((i14 >> 8) & 255);
                bArr[i12 + 1] = (byte) (i14 & 255);
                i12 += 2;
                i11--;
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
    private static void m111827a(C27584b0 c27584b0, int i11, EnumC27714o0 enumC27714o0, Collection<byte[]> collection, Map<EnumC27685l1, ?> map) throws C27573a {
        String strName;
        if (i11 * 8 <= c27584b0.f103897a.m112190a()) {
            byte[] bArr = new byte[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                bArr[i12] = (byte) c27584b0.f103897a.m112191a(8);
            }
            if (enumC27714o0 == null) {
                strName = C27601c7.m111186a(bArr, map);
            } else {
                strName = enumC27714o0.name();
            }
            try {
                c27584b0.f103898b.append(new String(bArr, strName));
                collection.add(bArr);
                return;
            } catch (UnsupportedEncodingException unused) {
                throw C27573a.m110993a();
            }
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private static char m111822a(int i11) throws C27573a {
        char[] cArr = f104575a;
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
    private static void m111831a(C27787w c27787w, StringBuilder sb2, int i11, boolean z11) throws C27573a {
        while (i11 > 1) {
            if (c27787w.m112190a() >= 11) {
                int iM112191a = c27787w.m112191a(11);
                sb2.append(m111822a(iM112191a / 45));
                sb2.append(m111822a(iM112191a % 45));
                i11 -= 2;
            } else {
                throw C27573a.m110993a();
            }
        }
        if (i11 == 1) {
            if (c27787w.m112190a() >= 6) {
                sb2.append(m111822a(c27787w.m112191a(6)));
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
}
