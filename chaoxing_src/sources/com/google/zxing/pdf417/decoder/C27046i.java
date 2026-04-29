package com.google.zxing.pdf417.decoder;

import com.google.zxing.C26985l;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Formatter;
import p637hx.C33702b;
import p637hx.C33704d;
import p665ix.C34986a;
import p970tx.C40385a;
import sx.C40104a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.pdf417.decoder.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27046i {

    /* renamed from: a */
    public static final int f101863a = 2;

    /* renamed from: b */
    public static final int f101864b = 3;

    /* renamed from: c */
    public static final int f101865c = 512;

    /* renamed from: d */
    public static final C40385a f101866d = new C40385a();

    /* renamed from: a */
    public static C27040c m108836a(C27044g c27044g) throws NotFoundException {
        int[] iArrM108827j;
        if (c27044g == null || (iArrM108827j = c27044g.m108827j()) == null) {
            return null;
        }
        int iM108851p = m108851p(iArrM108827j);
        int i11 = 0;
        int i12 = 0;
        for (int i13 : iArrM108827j) {
            i12 += iM108851p - i13;
            if (i13 > 0) {
                break;
            }
        }
        C27041d[] c27041dArrM108821d = c27044g.m108821d();
        for (int i14 = 0; i12 > 0 && c27041dArrM108821d[i14] == null; i14++) {
            i12--;
        }
        for (int length = iArrM108827j.length - 1; length >= 0; length--) {
            int i15 = iArrM108827j[length];
            i11 += iM108851p - i15;
            if (i15 > 0) {
                break;
            }
        }
        for (int length2 = c27041dArrM108821d.length - 1; i11 > 0 && c27041dArrM108821d[length2] == null; length2--) {
            i11--;
        }
        return c27044g.m108818a().m108782a(i12, i11, c27044g.m108828k());
    }

    /* renamed from: b */
    public static void m108837b(C27042e c27042e, C27039b[][] c27039bArr) throws NotFoundException {
        C27039b c27039b = c27039bArr[0][1];
        int[] iArrM108779b = c27039b.m108779b();
        int iM108810j = (c27042e.m108810j() * c27042e.m108812l()) - m108853r(c27042e.m108811k());
        if (iArrM108779b.length == 0) {
            if (iM108810j < 1 || iM108810j > 928) {
                throw NotFoundException.getNotFoundInstance();
            }
            c27039b.m108780c(iM108810j);
            return;
        }
        if (iArrM108779b[0] == iM108810j || iM108810j < 1 || iM108810j > 928) {
            return;
        }
        c27039b.m108780c(iM108810j);
    }

    /* renamed from: h */
    public static C33704d m108843h(int i11, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) throws ChecksumException, FormatException {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i12 = 100;
        while (true) {
            int i13 = i12 - 1;
            if (i12 <= 0) {
                throw ChecksumException.getChecksumInstance();
            }
            for (int i14 = 0; i14 < length; i14++) {
                iArr[iArr3[i14]] = iArr4[i14][iArr5[i14]];
            }
            try {
                return m108845j(iArr, i11, iArr2);
            } catch (ChecksumException unused) {
                if (length == 0) {
                    throw ChecksumException.getChecksumInstance();
                }
                int i15 = 0;
                while (true) {
                    if (i15 >= length) {
                        break;
                    }
                    int i16 = iArr5[i15];
                    if (i16 < iArr4[i15].length - 1) {
                        iArr5[i15] = i16 + 1;
                        break;
                    }
                    iArr5[i15] = 0;
                    if (i15 == length - 1) {
                        throw ChecksumException.getChecksumInstance();
                    }
                    i15++;
                }
                i12 = i13;
            }
        }
    }

    /* renamed from: j */
    public static C33704d m108845j(int[] iArr, int i11, int[] iArr2) throws ChecksumException, FormatException {
        if (iArr.length == 0) {
            throw FormatException.getFormatInstance();
        }
        int i12 = 1 << (i11 + 1);
        int iM108840e = m108840e(iArr, iArr2, i12);
        m108859x(iArr, i12);
        C33704d c33704dM108767b = DecodedBitStreamParser.m108767b(iArr, String.valueOf(i11));
        c33704dM108767b.m136501n(Integer.valueOf(iM108840e));
        c33704dM108767b.m136500m(Integer.valueOf(iArr2.length));
        return c33704dM108767b;
    }

    /* renamed from: l */
    public static C27038a m108847l(C27044g c27044g, C27044g c27044g2) {
        C27038a c27038aM108826i;
        C27038a c27038aM108826i2;
        if (c27044g == null || (c27038aM108826i = c27044g.m108826i()) == null) {
            if (c27044g2 == null) {
                return null;
            }
            return c27044g2.m108826i();
        }
        if (c27044g2 == null || (c27038aM108826i2 = c27044g2.m108826i()) == null || c27038aM108826i.m108773a() == c27038aM108826i2.m108773a() || c27038aM108826i.m108774b() == c27038aM108826i2.m108774b() || c27038aM108826i.m108775c() == c27038aM108826i2.m108775c()) {
            return c27038aM108826i;
        }
        return null;
    }

    /* renamed from: o */
    public static int m108850o(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    /* renamed from: p */
    public static int m108851p(int[] iArr) {
        int iMax = -1;
        for (int i11 : iArr) {
            iMax = Math.max(iMax, i11);
        }
        return iMax;
    }

    /* renamed from: r */
    public static int m108853r(int i11) {
        return 2 << i11;
    }

    /* renamed from: v */
    public static C27042e m108857v(C27044g c27044g, C27044g c27044g2) throws NotFoundException {
        C27038a c27038aM108847l;
        if ((c27044g == null && c27044g2 == null) || (c27038aM108847l = m108847l(c27044g, c27044g2)) == null) {
            return null;
        }
        return new C27042e(c27038aM108847l, C27040c.m108781j(m108836a(c27044g), m108836a(c27044g2)));
    }

    /* renamed from: x */
    public static void m108859x(int[] iArr, int i11) throws FormatException {
        if (iArr.length < 4) {
            throw FormatException.getFormatInstance();
        }
        int i12 = iArr[0];
        if (i12 > iArr.length) {
            throw FormatException.getFormatInstance();
        }
        if (i12 == 0) {
            if (i11 >= iArr.length) {
                throw FormatException.getFormatInstance();
            }
            iArr[0] = iArr.length - i11;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0022, code lost:
    
        r0 = -r0;
        r8 = !r8;
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0011  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m108838c(C33702b c33702b, int i11, int i12, boolean z11, int i13, int i14) {
        int i15 = z11 ? -1 : 1;
        int i16 = 0;
        int i17 = i13;
        while (i16 < 2) {
            while (true) {
                if (z11) {
                    if (i17 >= i11) {
                        if (z11 == c33702b.m136467f(i17, i14)) {
                            if (Math.abs(i13 - i17) > 2) {
                                return i13;
                            }
                            i17 += i15;
                        }
                    }
                } else if (i17 < i12) {
                }
            }
        }
        return i17;
    }

    /* renamed from: d */
    public static boolean m108839d(int i11, int i12, int i13) {
        return i12 + (-2) <= i11 && i11 <= i13 + 2;
    }

    /* renamed from: e */
    public static int m108840e(int[] iArr, int[] iArr2, int i11) throws ChecksumException {
        if ((iArr2 == null || iArr2.length <= (i11 / 2) + 3) && i11 >= 0 && i11 <= 512) {
            return f101866d.m164001a(iArr, i11, iArr2);
        }
        throw ChecksumException.getChecksumInstance();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f1 A[SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C33704d m108844i(C33702b c33702b, C26985l c26985l, C26985l c26985l2, C26985l c26985l3, C26985l c26985l4, int i11, int i12) throws NotFoundException, ChecksumException, FormatException {
        C27044g c27044gM108854s;
        C27040c c27040c;
        C27042e c27042eM108857v;
        C27043f c27043f;
        C27041d c27041dM108846k;
        C27044g c27044g = null;
        C27040c c27040c2 = new C27040c(c33702b, c26985l, c26985l2, c26985l3, c26985l4);
        C27044g c27044gM108854s2 = null;
        boolean z11 = true;
        while (true) {
            c27044gM108854s = c26985l != null ? m108854s(c33702b, c27040c2, c26985l, true, i11, i12) : c27044g;
            if (c26985l3 != null) {
                c27044gM108854s2 = m108854s(c33702b, c27040c2, c26985l3, false, i11, i12);
            }
            c27040c = c27040c2;
            c27042eM108857v = m108857v(c27044gM108854s, c27044gM108854s2);
            if (c27042eM108857v == null) {
                throw NotFoundException.getNotFoundInstance();
            }
            c27040c2 = c27042eM108857v.m108813m();
            if (!z11 || c27040c2 == null || (c27040c2.m108788g() >= c27040c.m108788g() && c27040c2.m108786e() <= c27040c.m108786e())) {
                break;
            }
            c27044g = c27044gM108854s;
            z11 = false;
        }
        c27042eM108857v.m108816p(c27040c);
        int iM108810j = c27042eM108857v.m108810j() + 1;
        c27042eM108857v.m108817q(0, c27044gM108854s);
        c27042eM108857v.m108817q(iM108810j, c27044gM108854s2);
        boolean z12 = c27044gM108854s != null;
        int i13 = i11;
        int i14 = i12;
        for (int i15 = 1; i15 <= iM108810j; i15++) {
            int i16 = z12 ? i15 : iM108810j - i15;
            if (c27042eM108857v.m108814n(i16) == null) {
                C27043f c27044g2 = (i16 == 0 || i16 == iM108810j) ? new C27044g(c27040c, i16 == 0) : new C27043f(c27040c);
                c27042eM108857v.m108817q(i16, c27044g2);
                int i17 = -1;
                int iMin = i13;
                int iMax = i14;
                int iM108788g = c27040c.m108788g();
                int i18 = -1;
                while (iM108788g <= c27040c.m108786e()) {
                    int iM108855t = m108855t(c27042eM108857v, i16, iM108788g, z12);
                    if (iM108855t >= 0 && iM108855t <= c27040c.m108785d()) {
                        int i19 = iM108855t;
                        c27043f = c27044g2;
                        c27041dM108846k = m108846k(c33702b, c27040c.m108787f(), c27040c.m108785d(), z12, i19, iM108788g, iMin, iMax);
                        if (c27041dM108846k == null) {
                        }
                    } else if (i18 == i17) {
                        c27043f = c27044g2;
                    } else {
                        iM108855t = i18;
                        int i192 = iM108855t;
                        c27043f = c27044g2;
                        c27041dM108846k = m108846k(c33702b, c27040c.m108787f(), c27040c.m108785d(), z12, i192, iM108788g, iMin, iMax);
                        if (c27041dM108846k == null) {
                            c27043f.m108823f(iM108788g, c27041dM108846k);
                            iMin = Math.min(iMin, c27041dM108846k.m108796f());
                            iMax = Math.max(iMax, c27041dM108846k.m108796f());
                            i18 = i192;
                        }
                    }
                    iM108788g++;
                    c27044g2 = c27043f;
                    i17 = -1;
                }
                i13 = iMin;
                i14 = iMax;
            }
        }
        return m108842g(c27042eM108857v);
    }

    /* renamed from: m */
    public static int[] m108848m(int i11) {
        int[] iArr = new int[8];
        int i12 = 0;
        int i13 = 7;
        while (true) {
            int i14 = i11 & 1;
            if (i14 != i12) {
                i13--;
                if (i13 < 0) {
                    return iArr;
                }
                i12 = i14;
            }
            iArr[i13] = iArr[i13] + 1;
            i11 >>= 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int[] m108852q(C33702b c33702b, int i11, int i12, boolean z11, int i13, int i14) {
        int[] iArr = new int[8];
        int i15 = z11 ? 1 : -1;
        int i16 = 0;
        boolean z12 = z11;
        while (true) {
            if (!z11) {
                if (i13 < i11) {
                    break;
                }
            } else {
                if (i13 >= i12) {
                    break;
                }
                if (i16 >= 8) {
                    break;
                }
                if (c33702b.m136467f(i13, i14) == z12) {
                    iArr[i16] = iArr[i16] + 1;
                    i13 += i15;
                } else {
                    i16++;
                    z12 = !z12;
                }
            }
        }
        if (i16 != 8) {
            if (z11) {
                i11 = i12;
            }
            if (i13 != i11 || i16 != 7) {
                return null;
            }
        }
        return iArr;
    }

    /* renamed from: s */
    public static C27044g m108854s(C33702b c33702b, C27040c c27040c, C26985l c26985l, boolean z11, int i11, int i12) {
        C27044g c27044g = new C27044g(c27040c, z11);
        int i13 = 0;
        while (i13 < 2) {
            int i14 = i13 == 0 ? 1 : -1;
            int iM108620c = (int) c26985l.m108620c();
            for (int iM108621d = (int) c26985l.m108621d(); iM108621d <= c27040c.m108786e() && iM108621d >= c27040c.m108788g(); iM108621d += i14) {
                C27041d c27041dM108846k = m108846k(c33702b, 0, c33702b.m136474o(), z11, iM108620c, iM108621d, i11, i12);
                if (c27041dM108846k != null) {
                    c27044g.m108823f(iM108621d, c27041dM108846k);
                    iM108620c = z11 ? c27041dM108846k.m108794d() : c27041dM108846k.m108792b();
                }
            }
            i13++;
        }
        return c27044g;
    }

    /* renamed from: t */
    public static int m108855t(C27042e c27042e, int i11, int i12, boolean z11) {
        int i13 = z11 ? 1 : -1;
        int i14 = i11 - i13;
        C27041d c27041dM108819b = m108856u(c27042e, i14) ? c27042e.m108814n(i14).m108819b(i12) : null;
        if (c27041dM108819b != null) {
            return z11 ? c27041dM108819b.m108792b() : c27041dM108819b.m108794d();
        }
        C27041d c27041dM108820c = c27042e.m108814n(i11).m108820c(i12);
        if (c27041dM108820c != null) {
            return z11 ? c27041dM108820c.m108794d() : c27041dM108820c.m108792b();
        }
        if (m108856u(c27042e, i14)) {
            c27041dM108820c = c27042e.m108814n(i14).m108820c(i12);
        }
        if (c27041dM108820c != null) {
            return z11 ? c27041dM108820c.m108792b() : c27041dM108820c.m108794d();
        }
        int i15 = 0;
        while (true) {
            i11 -= i13;
            if (!m108856u(c27042e, i11)) {
                C27040c c27040cM108813m = c27042e.m108813m();
                return z11 ? c27040cM108813m.m108787f() : c27040cM108813m.m108785d();
            }
            for (C27041d c27041d : c27042e.m108814n(i11).m108821d()) {
                if (c27041d != null) {
                    return (z11 ? c27041d.m108792b() : c27041d.m108794d()) + (i13 * i15 * (c27041d.m108792b() - c27041d.m108794d()));
                }
            }
            i15++;
        }
    }

    /* renamed from: u */
    public static boolean m108856u(C27042e c27042e, int i11) {
        return i11 >= 0 && i11 <= c27042e.m108810j() + 1;
    }

    /* renamed from: w */
    public static String m108858w(C27039b[][] c27039bArr) {
        Formatter formatter = new Formatter();
        for (int i11 = 0; i11 < c27039bArr.length; i11++) {
            try {
                formatter.format("Row %2d: ", Integer.valueOf(i11));
                int i12 = 0;
                while (true) {
                    C27039b[] c27039bArr2 = c27039bArr[i11];
                    if (i12 < c27039bArr2.length) {
                        C27039b c27039b = c27039bArr2[i12];
                        if (c27039b.m108779b().length == 0) {
                            formatter.format("        ", null);
                        } else {
                            formatter.format("%4d(%2d)", Integer.valueOf(c27039b.m108779b()[0]), c27039b.m108778a(c27039b.m108779b()[0]));
                        }
                        i12++;
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        formatter.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }

    /* renamed from: f */
    public static C27039b[][] m108841f(C27042e c27042e) {
        int iM108793c;
        C27039b[][] c27039bArr = (C27039b[][]) Array.newInstance((Class<?>) C27039b.class, c27042e.m108812l(), c27042e.m108810j() + 2);
        for (C27039b[] c27039bArr2 : c27039bArr) {
            int i11 = 0;
            while (true) {
                if (i11 < c27039bArr2.length) {
                    c27039bArr2[i11] = new C27039b();
                    i11++;
                }
            }
        }
        int i12 = 0;
        for (C27043f c27043f : c27042e.m108815o()) {
            if (c27043f != null) {
                for (C27041d c27041d : c27043f.m108821d()) {
                    if (c27041d != null && (iM108793c = c27041d.m108793c()) >= 0 && iM108793c < c27039bArr.length) {
                        c27039bArr[iM108793c][i12].m108780c(c27041d.m108795e());
                    }
                }
            }
            i12++;
        }
        return c27039bArr;
    }

    /* renamed from: g */
    public static C33704d m108842g(C27042e c27042e) throws NotFoundException, ChecksumException, FormatException {
        C27039b[][] c27039bArrM108841f = m108841f(c27042e);
        m108837b(c27042e, c27039bArrM108841f);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[c27042e.m108812l() * c27042e.m108810j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i11 = 0; i11 < c27042e.m108812l(); i11++) {
            int i12 = 0;
            while (i12 < c27042e.m108810j()) {
                int i13 = i12 + 1;
                int[] iArrM108779b = c27039bArrM108841f[i11][i13].m108779b();
                int iM108810j = (c27042e.m108810j() * i11) + i12;
                if (iArrM108779b.length == 0) {
                    arrayList.add(Integer.valueOf(iM108810j));
                } else if (iArrM108779b.length == 1) {
                    iArr[iM108810j] = iArrM108779b[0];
                } else {
                    arrayList3.add(Integer.valueOf(iM108810j));
                    arrayList2.add(iArrM108779b);
                }
                i12 = i13;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i14 = 0; i14 < size; i14++) {
            iArr2[i14] = (int[]) arrayList2.get(i14);
        }
        return m108843h(c27042e.m108811k(), iArr, C40104a.m163036c(arrayList), C40104a.m163036c(arrayList3), iArr2);
    }

    /* renamed from: k */
    public static C27041d m108846k(C33702b c33702b, int i11, int i12, boolean z11, int i13, int i14, int i15, int i16) {
        int i17;
        int iM108834d;
        int iM163035b;
        int iM108838c = m108838c(c33702b, i11, i12, z11, i13, i14);
        int[] iArrM108852q = m108852q(c33702b, i11, i12, z11, iM108838c, i14);
        if (iArrM108852q == null) {
            return null;
        }
        int iM138945d = C34986a.m138945d(iArrM108852q);
        if (z11) {
            i17 = iM108838c + iM138945d;
        } else {
            for (int i18 = 0; i18 < iArrM108852q.length / 2; i18++) {
                int i19 = iArrM108852q[i18];
                iArrM108852q[i18] = iArrM108852q[(iArrM108852q.length - 1) - i18];
                iArrM108852q[(iArrM108852q.length - 1) - i18] = i19;
            }
            iM108838c -= iM138945d;
            i17 = iM108838c;
        }
        if (!m108839d(iM138945d, i15, i16) || (iM163035b = C40104a.m163035b((iM108834d = C27045h.m108834d(iArrM108852q)))) == -1) {
            return null;
        }
        return new C27041d(iM108838c, i17, m108849n(iM108834d), iM163035b);
    }

    /* renamed from: n */
    public static int m108849n(int i11) {
        return m108850o(m108848m(i11));
    }
}
