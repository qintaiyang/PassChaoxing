package com.google.zxing.qrcode.encoder;

import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.C27061g;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import p501d1.InterfaceC32369r;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.qrcode.encoder.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27075e {

    /* renamed from: a */
    public static final int[][] f101955a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* renamed from: b */
    public static final int[][] f101956b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* renamed from: c */
    public static final int[][] f101957c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, 138, -1}, new int[]{6, 30, 58, 86, 114, InterfaceC32369r.f125250w0, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, InterfaceC32369r.f125147H0}, new int[]{6, 28, 54, 80, 106, InterfaceC32369r.f125242t0, InterfaceC32369r.f125155L0}, new int[]{6, 32, 58, 84, 110, InterfaceC32369r.f125245u0, 162}, new int[]{6, 26, 54, 82, 110, 138, InterfaceC32369r.f125171T0}, new int[]{6, 30, 58, 86, 114, InterfaceC32369r.f125250w0, InterfaceC32369r.f125177W0}};

    /* renamed from: d */
    public static final int[][] f101958d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    /* renamed from: e */
    public static final int f101959e = 7973;

    /* renamed from: f */
    public static final int f101960f = 1335;

    /* renamed from: g */
    public static final int f101961g = 21522;

    /* renamed from: c */
    public static void m109032c(C27072b c27072b) {
        c27072b.m108990a((byte) -1);
    }

    /* renamed from: g */
    public static void m109036g(int i11, int i12, C27072b c27072b) throws WriterException {
        for (int i13 = 0; i13 < 8; i13++) {
            int i14 = i11 + i13;
            if (!m109044o(c27072b.m108991b(i14, i12))) {
                throw new WriterException();
            }
            c27072b.m108996g(i14, i12, 0);
        }
    }

    /* renamed from: h */
    public static void m109037h(int i11, int i12, C27072b c27072b) {
        for (int i13 = 0; i13 < 5; i13++) {
            int[] iArr = f101956b[i13];
            for (int i14 = 0; i14 < 5; i14++) {
                c27072b.m108996g(i11 + i14, i12 + i13, iArr[i14]);
            }
        }
    }

    /* renamed from: i */
    public static void m109038i(int i11, int i12, C27072b c27072b) {
        for (int i13 = 0; i13 < 7; i13++) {
            int[] iArr = f101955a[i13];
            for (int i14 = 0; i14 < 7; i14++) {
                c27072b.m108996g(i11 + i14, i12 + i13, iArr[i14]);
            }
        }
    }

    /* renamed from: m */
    public static void m109042m(int i11, int i12, C27072b c27072b) throws WriterException {
        for (int i13 = 0; i13 < 7; i13++) {
            int i14 = i12 + i13;
            if (!m109044o(c27072b.m108991b(i11, i14))) {
                throw new WriterException();
            }
            c27072b.m108996g(i11, i14, 0);
        }
    }

    /* renamed from: o */
    public static boolean m109044o(int i11) {
        return i11 == -1;
    }

    /* renamed from: b */
    public static int m109031b(int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iM109043n = m109043n(i12);
        int iM109043n2 = i11 << (iM109043n - 1);
        while (m109043n(iM109043n2) >= iM109043n) {
            iM109043n2 ^= i12 << (m109043n(iM109043n2) - iM109043n);
        }
        return iM109043n2;
    }

    /* renamed from: j */
    public static void m109039j(C27072b c27072b) throws WriterException {
        int length = f101955a[0].length;
        m109038i(0, 0, c27072b);
        m109038i(c27072b.m108994e() - length, 0, c27072b);
        m109038i(0, c27072b.m108994e() - length, c27072b);
        m109036g(0, 7, c27072b);
        m109036g(c27072b.m108994e() - 8, 7, c27072b);
        m109036g(0, c27072b.m108994e() - 8, c27072b);
        m109042m(7, 0, c27072b);
        m109042m(c27072b.m108993d() - 8, 0, c27072b);
        m109042m(7, c27072b.m108993d() - 7, c27072b);
    }

    /* renamed from: k */
    public static void m109040k(C27072b c27072b) {
        int i11 = 8;
        while (i11 < c27072b.m108994e() - 8) {
            int i12 = i11 + 1;
            int i13 = i12 % 2;
            if (m109044o(c27072b.m108991b(i11, 6))) {
                c27072b.m108996g(i11, 6, i13);
            }
            if (m109044o(c27072b.m108991b(6, i11))) {
                c27072b.m108996g(6, i11, i13);
            }
            i11 = i12;
        }
    }

    /* renamed from: l */
    public static void m109041l(ErrorCorrectionLevel errorCorrectionLevel, int i11, C27072b c27072b) throws WriterException {
        int iM108993d;
        C33701a c33701a = new C33701a();
        m109045p(errorCorrectionLevel, i11, c33701a);
        for (int i12 = 0; i12 < c33701a.m136450n(); i12++) {
            boolean zM136446j = c33701a.m136446j((c33701a.m136450n() - 1) - i12);
            int[] iArr = f101958d[i12];
            c27072b.m108997h(iArr[0], iArr[1], zM136446j);
            int iM108994e = 8;
            if (i12 < 8) {
                iM108994e = (c27072b.m108994e() - i12) - 1;
                iM108993d = 8;
            } else {
                iM108993d = (c27072b.m108993d() - 7) + (i12 - 8);
            }
            c27072b.m108997h(iM108994e, iM108993d, zM136446j);
        }
    }

    /* renamed from: a */
    public static void m109030a(C33701a c33701a, ErrorCorrectionLevel errorCorrectionLevel, C27061g c27061g, int i11, C27072b c27072b) throws WriterException {
        m109032c(c27072b);
        m109033d(c27061g, c27072b);
        m109041l(errorCorrectionLevel, i11, c27072b);
        m109048s(c27061g, c27072b);
        m109035f(c33701a, i11, c27072b);
    }

    /* renamed from: d */
    public static void m109033d(C27061g c27061g, C27072b c27072b) throws WriterException {
        m109039j(c27072b);
        m109034e(c27072b);
        m109047r(c27061g, c27072b);
        m109040k(c27072b);
    }

    /* renamed from: e */
    public static void m109034e(C27072b c27072b) throws WriterException {
        if (c27072b.m108991b(8, c27072b.m108993d() - 8) != 0) {
            c27072b.m108996g(8, c27072b.m108993d() - 8, 1);
            return;
        }
        throw new WriterException();
    }

    /* renamed from: f */
    public static void m109035f(C33701a c33701a, int i11, C27072b c27072b) throws WriterException {
        boolean zM136446j;
        int iM108994e = c27072b.m108994e() - 1;
        int iM108993d = c27072b.m108993d() - 1;
        int i12 = 0;
        int i13 = -1;
        while (iM108994e > 0) {
            if (iM108994e == 6) {
                iM108994e--;
            }
            while (iM108993d >= 0 && iM108993d < c27072b.m108993d()) {
                for (int i14 = 0; i14 < 2; i14++) {
                    int i15 = iM108994e - i14;
                    if (m109044o(c27072b.m108991b(i15, iM108993d))) {
                        if (i12 < c33701a.m136450n()) {
                            zM136446j = c33701a.m136446j(i12);
                            i12++;
                        } else {
                            zM136446j = false;
                        }
                        if (i11 != -1 && C27074d.m109027f(i11, i15, iM108993d)) {
                            zM136446j = !zM136446j;
                        }
                        c27072b.m108997h(i15, iM108993d, zM136446j);
                    }
                }
                iM108993d += i13;
            }
            i13 = -i13;
            iM108993d += i13;
            iM108994e -= 2;
        }
        if (i12 == c33701a.m136450n()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i12 + '/' + c33701a.m136450n());
    }

    /* renamed from: n */
    public static int m109043n(int i11) {
        return 32 - Integer.numberOfLeadingZeros(i11);
    }

    /* renamed from: p */
    public static void m109045p(ErrorCorrectionLevel errorCorrectionLevel, int i11, C33701a c33701a) throws WriterException {
        if (C27076f.m109049f(i11)) {
            int bits = (errorCorrectionLevel.getBits() << 3) | i11;
            c33701a.m136441c(bits, 5);
            c33701a.m136441c(m109031b(bits, f101960f), 10);
            C33701a c33701a2 = new C33701a();
            c33701a2.m136441c(21522, 15);
            c33701a.m136458w(c33701a2);
            if (c33701a.m136450n() == 15) {
                return;
            }
            throw new WriterException("should not happen but we got: " + c33701a.m136450n());
        }
        throw new WriterException("Invalid mask pattern");
    }

    /* renamed from: q */
    public static void m109046q(C27061g c27061g, C33701a c33701a) throws WriterException {
        c33701a.m136441c(c27061g.m108900j(), 6);
        c33701a.m136441c(m109031b(c27061g.m108900j(), f101959e), 12);
        if (c33701a.m136450n() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + c33701a.m136450n());
    }

    /* renamed from: r */
    public static void m109047r(C27061g c27061g, C27072b c27072b) {
        if (c27061g.m108900j() >= 2) {
            int[] iArr = f101957c[c27061g.m108900j() - 1];
            for (int i11 : iArr) {
                if (i11 >= 0) {
                    for (int i12 : iArr) {
                        if (i12 >= 0 && m109044o(c27072b.m108991b(i12, i11))) {
                            m109037h(i12 - 2, i11 - 2, c27072b);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: s */
    public static void m109048s(C27061g c27061g, C27072b c27072b) throws WriterException {
        if (c27061g.m108900j() >= 7) {
            C33701a c33701a = new C33701a();
            m109046q(c27061g, c33701a);
            int i11 = 17;
            for (int i12 = 0; i12 < 6; i12++) {
                for (int i13 = 0; i13 < 3; i13++) {
                    boolean zM136446j = c33701a.m136446j(i11);
                    i11--;
                    c27072b.m108997h(i12, (c27072b.m108993d() - 11) + i13, zM136446j);
                    c27072b.m108997h((c27072b.m108993d() - 11) + i13, i12, zM136446j);
                }
            }
        }
    }
}
