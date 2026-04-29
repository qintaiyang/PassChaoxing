package com.huawei.hms.scankit.p319p;

import com.google.zxing.qrcode.encoder.C27075e;
import com.huawei.hms.hmsscankit.WriterException;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.t4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27765t4 {

    /* renamed from: a */
    private static final int[][] f104732a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b */
    private static final int[][] f104733b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c */
    private static final int[][] f104734c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, InterfaceC32369r.f125250w0, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, InterfaceC32369r.f125147H0}, new int[]{6, 28, 54, 80, 106, InterfaceC32369r.f125242t0, InterfaceC32369r.f125155L0}, new int[]{6, 32, 58, 84, 110, InterfaceC32369r.f125245u0, 162}, new int[]{6, 26, 54, 82, 110, 138, InterfaceC32369r.f125171T0}, new int[]{6, 30, 58, 86, 114, InterfaceC32369r.f125250w0, InterfaceC32369r.f125177W0}};

    /* renamed from: d */
    private static final int[][] f104735d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* renamed from: a */
    public static void m112081a(C27594c0 c27594c0) {
        c27594c0.m111141a((byte) -1);
    }

    /* renamed from: b */
    private static boolean m112087b(int i11) {
        return i11 == -1;
    }

    /* renamed from: c */
    public static void m112089c(C27592b8 c27592b8, C27594c0 c27594c0) throws WriterException {
        if (c27592b8.m111126f() < 7) {
            return;
        }
        C27742r c27742r = new C27742r();
        m112080a(c27592b8, c27742r);
        int i11 = 17;
        for (int i12 = 0; i12 < 6; i12++) {
            for (int i13 = 0; i13 < 3; i13++) {
                boolean zM111918b = c27742r.m111918b(i11);
                i11--;
                c27594c0.m111143a(i12, (c27594c0.m111145b() - 11) + i13, zM111918b);
                c27594c0.m111143a((c27594c0.m111145b() - 11) + i13, i12, zM111918b);
            }
        }
    }

    /* renamed from: d */
    private static void m112092d(C27594c0 c27594c0) {
        int i11 = 8;
        while (i11 < c27594c0.m111146c() - 8) {
            int i12 = i11 + 1;
            int i13 = i12 % 2;
            if (m112087b(c27594c0.m111140a(i11, 6))) {
                c27594c0.m111142a(i11, 6, i13);
            }
            if (m112087b(c27594c0.m111140a(6, i11))) {
                c27594c0.m111142a(6, i11, i13);
            }
            i11 = i12;
        }
    }

    /* renamed from: a */
    public static void m112083a(C27742r c27742r, EnumC27587b3 enumC27587b3, C27592b8 c27592b8, int i11, C27594c0 c27594c0) throws WriterException {
        m112081a(c27594c0);
        m112079a(c27592b8, c27594c0);
        m112077a(enumC27587b3, i11, c27594c0);
        m112089c(c27592b8, c27594c0);
        m112082a(c27742r, i11, c27594c0);
    }

    /* renamed from: b */
    private static void m112086b(C27594c0 c27594c0) throws WriterException {
        if (c27594c0.m111140a(8, c27594c0.m111145b() - 8) == 0) {
            throw new WriterException();
        }
        c27594c0.m111142a(8, c27594c0.m111145b() - 8, 1);
    }

    /* renamed from: b */
    private static void m112084b(int i11, int i12, C27594c0 c27594c0) {
        for (int i13 = 0; i13 < 5; i13++) {
            int[] iArr = f104733b[i13];
            for (int i14 = 0; i14 < 5; i14++) {
                c27594c0.m111142a(i11 + i14, i12 + i13, iArr[i14]);
            }
        }
    }

    /* renamed from: a */
    public static void m112079a(C27592b8 c27592b8, C27594c0 c27594c0) throws WriterException {
        m112090c(c27594c0);
        m112086b(c27594c0);
        m112085b(c27592b8, c27594c0);
        m112092d(c27594c0);
    }

    /* renamed from: b */
    private static void m112085b(C27592b8 c27592b8, C27594c0 c27594c0) {
        if (c27592b8.m111126f() < 2) {
            return;
        }
        int iM111126f = c27592b8.m111126f() - 1;
        int[][] iArr = f104734c;
        if (iM111126f < iArr.length) {
            int[] iArr2 = iArr[iM111126f];
            for (int i11 : iArr2) {
                if (i11 >= 0) {
                    for (int i12 : iArr2) {
                        if (i12 >= 0 && m112087b(c27594c0.m111140a(i12, i11))) {
                            m112084b(i12 - 2, i11 - 2, c27594c0);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private static void m112088c(int i11, int i12, C27594c0 c27594c0) {
        for (int i13 = 0; i13 < 7; i13++) {
            int[] iArr = f104732a[i13];
            for (int i14 = 0; i14 < 7; i14++) {
                c27594c0.m111142a(i11 + i14, i12 + i13, iArr[i14]);
            }
        }
    }

    /* renamed from: d */
    private static void m112091d(int i11, int i12, C27594c0 c27594c0) throws WriterException {
        for (int i13 = 0; i13 < 7; i13++) {
            int i14 = i12 + i13;
            if (m112087b(c27594c0.m111140a(i11, i14))) {
                c27594c0.m111142a(i11, i14, 0);
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: c */
    private static void m112090c(C27594c0 c27594c0) throws WriterException {
        int length = f104732a[0].length;
        m112088c(0, 0, c27594c0);
        m112088c(c27594c0.m111146c() - length, 0, c27594c0);
        m112088c(0, c27594c0.m111146c() - length, c27594c0);
        m112076a(0, 7, c27594c0);
        m112076a(c27594c0.m111146c() - 8, 7, c27594c0);
        m112076a(0, c27594c0.m111146c() - 8, c27594c0);
        m112091d(7, 0, c27594c0);
        m112091d(c27594c0.m111145b() - 8, 0, c27594c0);
        m112091d(7, c27594c0.m111145b() - 7, c27594c0);
    }

    /* renamed from: a */
    public static void m112077a(EnumC27587b3 enumC27587b3, int i11, C27594c0 c27594c0) throws WriterException {
        C27742r c27742r = new C27742r();
        m112078a(enumC27587b3, i11, c27742r);
        for (int i12 = 0; i12 < c27742r.m111924e(); i12++) {
            boolean zM111918b = c27742r.m111918b((c27742r.m111924e() - 1) - i12);
            int[] iArr = f104735d[i12];
            c27594c0.m111143a(iArr[0], iArr[1], zM111918b);
            if (i12 < 8) {
                c27594c0.m111143a((c27594c0.m111146c() - i12) - 1, 8, zM111918b);
            } else {
                c27594c0.m111143a(8, (c27594c0.m111145b() - 7) + (i12 - 8), zM111918b);
            }
        }
    }

    /* renamed from: a */
    public static void m112082a(C27742r c27742r, int i11, C27594c0 c27594c0) throws WriterException {
        boolean zM111918b;
        int iM111146c = c27594c0.m111146c() - 1;
        int iM111145b = c27594c0.m111145b() - 1;
        int i12 = 0;
        int i13 = -1;
        while (iM111146c > 0) {
            if (iM111146c == 6) {
                iM111146c--;
            }
            while (iM111145b >= 0 && iM111145b < c27594c0.m111145b()) {
                for (int i14 = 0; i14 < 2; i14++) {
                    int i15 = iM111146c - i14;
                    if (m112087b(c27594c0.m111140a(i15, iM111145b))) {
                        if (i12 < c27742r.m111924e()) {
                            zM111918b = c27742r.m111918b(i12);
                            i12++;
                        } else {
                            zM111918b = false;
                        }
                        if (i11 != -1 && C27747r4.m111954a(i11, i15, iM111145b)) {
                            zM111918b = !zM111918b;
                        }
                        c27594c0.m111143a(i15, iM111145b, zM111918b);
                    }
                }
                iM111145b += i13;
            }
            i13 = -i13;
            iM111145b += i13;
            iM111146c -= 2;
        }
        if (i12 == c27742r.m111924e()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i12 + '/' + c27742r.m111924e());
    }

    /* renamed from: a */
    public static int m112074a(int i11) {
        return 32 - Integer.numberOfLeadingZeros(i11);
    }

    /* renamed from: a */
    public static int m112075a(int i11, int i12) {
        if (i12 != 0) {
            int iM112074a = m112074a(i12);
            int iM112074a2 = i11 << (iM112074a - 1);
            while (m112074a(iM112074a2) >= iM112074a) {
                iM112074a2 ^= i12 << (m112074a(iM112074a2) - iM112074a);
            }
            return iM112074a2;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    /* renamed from: a */
    public static void m112078a(EnumC27587b3 enumC27587b3, int i11, C27742r c27742r) throws WriterException {
        if (C27650h6.m111412a(i11)) {
            int iM111083a = (enumC27587b3.m111083a() << 3) | i11;
            c27742r.m111910a(iM111083a, 5);
            c27742r.m111910a(m112075a(iM111083a, C27075e.f101960f), 10);
            C27742r c27742r2 = new C27742r();
            c27742r2.m111910a(21522, 15);
            c27742r.m111917b(c27742r2);
            if (c27742r.m111924e() == 15) {
                return;
            }
            throw new WriterException("should not happen but we got: " + c27742r.m111924e());
        }
        throw new WriterException("Invalid mask pattern");
    }

    /* renamed from: a */
    public static void m112080a(C27592b8 c27592b8, C27742r c27742r) throws WriterException {
        c27742r.m111910a(c27592b8.m111126f(), 6);
        c27742r.m111910a(m112075a(c27592b8.m111126f(), C27075e.f101959e), 12);
        if (c27742r.m111924e() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + c27742r.m111924e());
    }

    /* renamed from: a */
    private static void m112076a(int i11, int i12, C27594c0 c27594c0) throws WriterException {
        for (int i13 = 0; i13 < 8; i13++) {
            int i14 = i11 + i13;
            if (m112087b(c27594c0.m111140a(i14, i12))) {
                c27594c0.m111142a(i14, i12, 0);
            } else {
                throw new WriterException();
            }
        }
    }
}
