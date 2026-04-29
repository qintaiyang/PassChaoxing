package com.google.zxing.datamatrix.encoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.datamatrix.encoder.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26967c implements InterfaceC26971g {
    /* renamed from: f */
    public static String m108512f(CharSequence charSequence) {
        int iCharAt = (charSequence.charAt(0) * 1600) + (charSequence.charAt(1) * '(') + charSequence.charAt(2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }

    @Override // com.google.zxing.datamatrix.encoder.InterfaceC26971g
    /* renamed from: a */
    public int mo108509a() {
        return 1;
    }

    /* renamed from: d */
    public int mo108515d(char c11, StringBuilder sb2) {
        if (c11 == ' ') {
            sb2.append((char) 3);
            return 1;
        }
        if (c11 >= '0' && c11 <= '9') {
            sb2.append((char) (c11 - ','));
            return 1;
        }
        if (c11 >= 'A' && c11 <= 'Z') {
            sb2.append((char) (c11 - '3'));
            return 1;
        }
        if (c11 < ' ') {
            sb2.append((char) 0);
            sb2.append(c11);
            return 2;
        }
        if (c11 <= '/') {
            sb2.append((char) 1);
            sb2.append((char) (c11 - '!'));
            return 2;
        }
        if (c11 <= '@') {
            sb2.append((char) 1);
            sb2.append((char) (c11 - '+'));
            return 2;
        }
        if (c11 <= '_') {
            sb2.append((char) 1);
            sb2.append((char) (c11 - 'E'));
            return 2;
        }
        if (c11 > 127) {
            sb2.append("\u0001\u001e");
            return mo108515d((char) (c11 - 128), sb2) + 2;
        }
        sb2.append((char) 2);
        sb2.append((char) (c11 - '`'));
        return 2;
    }

    @Override // com.google.zxing.datamatrix.encoder.InterfaceC26971g
    /* renamed from: b */
    public void mo108510b(C26972h c26972h) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (!c26972h.m108545j()) {
                break;
            }
            char cM108539d = c26972h.m108539d();
            c26972h.f101563f++;
            int iMo108515d = mo108515d(cM108539d, sb2);
            int iM108536a = c26972h.m108536a() + ((sb2.length() / 3) * 2);
            c26972h.m108553r(iM108536a);
            int iM108585b = c26972h.m108543h().m108585b() - iM108536a;
            if (!c26972h.m108545j()) {
                StringBuilder sb3 = new StringBuilder();
                if (sb2.length() % 3 == 2 && iM108585b != 2) {
                    iMo108515d = m108514c(c26972h, sb2, sb3, iMo108515d);
                }
                while (sb2.length() % 3 == 1 && (iMo108515d > 3 || iM108585b != 1)) {
                    iMo108515d = m108514c(c26972h, sb2, sb3, iMo108515d);
                }
            } else if (sb2.length() % 3 == 0 && C26974j.m108573p(c26972h.m108540e(), c26972h.f101563f, mo108509a()) != mo108509a()) {
                c26972h.m108551p(0);
                break;
            }
        }
        mo108517g(c26972h, sb2);
    }

    /* renamed from: e */
    public void m108516e(C26972h c26972h) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = c26972h.f101563f;
        int length = 0;
        int iMo108515d = 0;
        while (c26972h.m108545j()) {
            char cM108539d = c26972h.m108539d();
            c26972h.f101563f++;
            iMo108515d = mo108515d(cM108539d, sb2);
            if (sb2.length() % 3 == 0) {
                i11 = c26972h.f101563f;
                length = sb2.length();
            }
        }
        if (length != sb2.length()) {
            int iM108536a = c26972h.m108536a() + ((sb2.length() / 3) * 2) + 1;
            c26972h.m108553r(iM108536a);
            int iM108585b = c26972h.m108543h().m108585b() - iM108536a;
            int length2 = sb2.length() % 3;
            if ((length2 == 2 && iM108585b != 2) || (length2 == 1 && (iMo108515d > 3 || iM108585b != 1))) {
                sb2.setLength(length);
                c26972h.f101563f = i11;
            }
        }
        if (sb2.length() > 0) {
            c26972h.m108554s(C26974j.f101573b);
        }
        mo108517g(c26972h, sb2);
    }

    /* renamed from: h */
    public static void m108513h(C26972h c26972h, StringBuilder sb2) {
        c26972h.m108555t(m108512f(sb2));
        sb2.delete(0, 3);
    }

    /* renamed from: c */
    public final int m108514c(C26972h c26972h, StringBuilder sb2, StringBuilder sb3, int i11) {
        int length = sb2.length();
        sb2.delete(length - i11, length);
        c26972h.f101563f--;
        int iMo108515d = mo108515d(c26972h.m108539d(), sb3);
        c26972h.m108547l();
        return iMo108515d;
    }

    /* renamed from: g */
    public void mo108517g(C26972h c26972h, StringBuilder sb2) {
        int length = (sb2.length() / 3) * 2;
        int length2 = sb2.length() % 3;
        int iM108536a = c26972h.m108536a() + length;
        c26972h.m108553r(iM108536a);
        int iM108585b = c26972h.m108543h().m108585b() - iM108536a;
        if (length2 == 2) {
            sb2.append((char) 0);
            while (sb2.length() >= 3) {
                m108513h(c26972h, sb2);
            }
            if (c26972h.m108545j()) {
                c26972h.m108554s((char) 254);
            }
        } else if (iM108585b == 1 && length2 == 1) {
            while (sb2.length() >= 3) {
                m108513h(c26972h, sb2);
            }
            if (c26972h.m108545j()) {
                c26972h.m108554s((char) 254);
            }
            c26972h.f101563f--;
        } else if (length2 == 0) {
            while (sb2.length() >= 3) {
                m108513h(c26972h, sb2);
            }
            if (iM108585b > 0 || c26972h.m108545j()) {
                c26972h.m108554s((char) 254);
            }
        } else {
            throw new IllegalStateException("Unexpected case. Please report!");
        }
        c26972h.m108551p(0);
    }
}
