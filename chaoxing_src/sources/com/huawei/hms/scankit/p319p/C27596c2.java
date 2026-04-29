package com.huawei.hms.scankit.p319p;

import io.noties.markwon.ext.latex.C34207e;
import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.c2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27596c2 {

    /* renamed from: g */
    private static final int[] f103959g = {3808, 476, 2107, 1799};

    /* renamed from: a */
    private final C27751s f103960a;

    /* renamed from: b */
    private boolean f103961b;

    /* renamed from: c */
    private int f103962c;

    /* renamed from: d */
    private int f103963d;

    /* renamed from: e */
    private int f103964e;

    /* renamed from: f */
    private int f103965f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.c2$a */
    public static final class a {

        /* renamed from: a */
        private final int f103966a;

        /* renamed from: b */
        private final int f103967b;

        /* renamed from: a */
        public int m111171a() {
            return this.f103966a;
        }

        /* renamed from: b */
        public int m111172b() {
            return this.f103967b;
        }

        /* renamed from: c */
        public C27776u6 m111173c() {
            return new C27776u6(this.f103966a, this.f103967b);
        }

        public String toString() {
            return "<" + this.f103966a + C34207e.f129636e + this.f103967b + C36700v0.f136562f;
        }

        public a(int i11, int i12) {
            this.f103966a = i11;
            this.f103967b = i12;
        }
    }

    /* renamed from: b */
    private a m111165b() {
        C27776u6 c27776u6M111173c;
        C27776u6 c27776u6;
        C27776u6 c27776u62;
        C27776u6 c27776u63;
        C27776u6 c27776u6M111173c2;
        C27776u6 c27776u6M111173c3;
        C27776u6 c27776u6M111173c4;
        C27776u6 c27776u6M111173c5;
        try {
            C27776u6[] c27776u6ArrM111584a = new C27672j8(this.f103960a).m111584a();
            c27776u62 = c27776u6ArrM111584a[0];
            c27776u63 = c27776u6ArrM111584a[1];
            c27776u6 = c27776u6ArrM111584a[2];
            c27776u6M111173c = c27776u6ArrM111584a[3];
        } catch (C27573a unused) {
            int iM111984e = this.f103960a.m111984e() / 2;
            int iM111981c = this.f103960a.m111981c() / 2;
            int i11 = iM111984e + 7;
            int i12 = iM111981c - 7;
            C27776u6 c27776u6M111173c6 = m111156a(new a(i11, i12), false, 1, -1).m111173c();
            int i13 = iM111981c + 7;
            C27776u6 c27776u6M111173c7 = m111156a(new a(i11, i13), false, 1, 1).m111173c();
            int i14 = iM111984e - 7;
            C27776u6 c27776u6M111173c8 = m111156a(new a(i14, i13), false, -1, 1).m111173c();
            c27776u6M111173c = m111156a(new a(i14, i12), false, -1, -1).m111173c();
            c27776u6 = c27776u6M111173c8;
            c27776u62 = c27776u6M111173c6;
            c27776u63 = c27776u6M111173c7;
        }
        int iM112009a = C27756s4.m112009a((((c27776u62.m112153b() + c27776u6M111173c.m112153b()) + c27776u63.m112153b()) + c27776u6.m112153b()) / 4.0f);
        int iM112009a2 = C27756s4.m112009a((((c27776u62.m112154c() + c27776u6M111173c.m112154c()) + c27776u63.m112154c()) + c27776u6.m112154c()) / 4.0f);
        try {
            C27776u6[] c27776u6ArrM111584a2 = new C27672j8(this.f103960a, 15, iM112009a, iM112009a2).m111584a();
            c27776u6M111173c2 = c27776u6ArrM111584a2[0];
            c27776u6M111173c3 = c27776u6ArrM111584a2[1];
            c27776u6M111173c4 = c27776u6ArrM111584a2[2];
            c27776u6M111173c5 = c27776u6ArrM111584a2[3];
        } catch (C27573a unused2) {
            int i15 = iM112009a + 7;
            int i16 = iM112009a2 - 7;
            c27776u6M111173c2 = m111156a(new a(i15, i16), false, 1, -1).m111173c();
            int i17 = iM112009a2 + 7;
            c27776u6M111173c3 = m111156a(new a(i15, i17), false, 1, 1).m111173c();
            int i18 = iM112009a - 7;
            c27776u6M111173c4 = m111156a(new a(i18, i17), false, -1, 1).m111173c();
            c27776u6M111173c5 = m111156a(new a(i18, i16), false, -1, -1).m111173c();
        }
        return new a(C27756s4.m112009a((((c27776u6M111173c2.m112153b() + c27776u6M111173c5.m112153b()) + c27776u6M111173c3.m112153b()) + c27776u6M111173c4.m112153b()) / 4.0f), C27756s4.m112009a((((c27776u6M111173c2.m112154c() + c27776u6M111173c5.m112154c()) + c27776u6M111173c3.m112154c()) + c27776u6M111173c4.m112154c()) / 4.0f));
    }

    /* renamed from: a */
    public C27633g m111168a(boolean z11) throws C27573a {
        C27776u6[] c27776u6ArrM111162a = m111162a(m111165b());
        if (z11) {
            C27776u6 c27776u6 = c27776u6ArrM111162a[0];
            c27776u6ArrM111162a[0] = c27776u6ArrM111162a[2];
            c27776u6ArrM111162a[2] = c27776u6;
        }
        m111158a(c27776u6ArrM111162a);
        C27751s c27751s = this.f103960a;
        int i11 = this.f103965f;
        return new C27633g(m111157a(c27751s, c27776u6ArrM111162a[i11 % 4], c27776u6ArrM111162a[(i11 + 1) % 4], c27776u6ArrM111162a[(i11 + 2) % 4], c27776u6ArrM111162a[(i11 + 3) % 4]), m111167b(c27776u6ArrM111162a), this.f103961b, this.f103963d, this.f103962c);
    }

    public C27596c2(C27751s c27751s) {
        this.f103960a = c27751s;
    }

    /* renamed from: a */
    private void m111158a(C27776u6[] c27776u6Arr) throws C27573a {
        long j11;
        long j12;
        if (m111161a(c27776u6Arr[0]) && m111161a(c27776u6Arr[1]) && m111161a(c27776u6Arr[2]) && m111161a(c27776u6Arr[3])) {
            int i11 = this.f103964e * 2;
            int[] iArr = {m111154a(c27776u6Arr[0], c27776u6Arr[1], i11), m111154a(c27776u6Arr[1], c27776u6Arr[2], i11), m111154a(c27776u6Arr[2], c27776u6Arr[3], i11), m111154a(c27776u6Arr[3], c27776u6Arr[0], i11)};
            this.f103965f = m111155a(iArr, i11);
            long j13 = 0;
            for (int i12 = 0; i12 < 4; i12++) {
                int i13 = iArr[(this.f103965f + i12) % 4];
                if (this.f103961b) {
                    j11 = j13 << 7;
                    j12 = (i13 >> 1) & 127;
                } else {
                    j11 = j13 << 10;
                    j12 = ((i13 >> 2) & 992) + ((i13 >> 1) & 31);
                }
                j13 = j11 + j12;
            }
            int iM111153a = m111153a(j13, this.f103961b);
            if (this.f103961b) {
                this.f103962c = (iM111153a >> 6) + 1;
                this.f103963d = (iM111153a & 63) + 1;
                return;
            } else {
                this.f103962c = (iM111153a >> 11) + 1;
                this.f103963d = (iM111153a & 2047) + 1;
                return;
            }
        }
        throw C27573a.m110993a();
    }

    /* renamed from: b */
    private C27776u6[] m111167b(C27776u6[] c27776u6Arr) {
        return m111163a(c27776u6Arr, this.f103964e * 2, m111152a());
    }

    /* renamed from: b */
    private boolean m111166b(a aVar, a aVar2, a aVar3, a aVar4) {
        a aVar5 = new a(aVar.m111171a() - 3, aVar.m111172b() + 3);
        a aVar6 = new a(aVar2.m111171a() - 3, aVar2.m111172b() - 3);
        a aVar7 = new a(aVar3.m111171a() + 3, aVar3.m111172b() - 3);
        a aVar8 = new a(aVar4.m111171a() + 3, aVar4.m111172b() + 3);
        int iM111164b = m111164b(aVar8, aVar5);
        return iM111164b != 0 && m111164b(aVar5, aVar6) == iM111164b && m111164b(aVar6, aVar7) == iM111164b && m111164b(aVar7, aVar8) == iM111164b;
    }

    /* renamed from: a */
    private static int m111155a(int[] iArr, int i11) throws C27573a {
        int i12 = 0;
        for (int i13 : iArr) {
            i12 = (i12 << 3) + ((i13 >> (i11 - 2)) << 1) + (i13 & 1);
        }
        int i14 = ((i12 & 1) << 11) + (i12 >> 1);
        for (int i15 = 0; i15 < 4; i15++) {
            if (Integer.bitCount(f103959g[i15] ^ i14) <= 2) {
                return i15;
            }
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private static int m111153a(long j11, boolean z11) throws C27573a {
        int i11;
        int i12;
        if (z11) {
            i11 = 7;
            i12 = 2;
        } else {
            i11 = 10;
            i12 = 4;
        }
        int i13 = i11 - i12;
        int[] iArr = new int[i11];
        for (int i14 = i11 - 1; i14 >= 0; i14--) {
            iArr[i14] = ((int) j11) & 15;
            j11 >>= 4;
        }
        try {
            new C27730p6(C27717o3.f104548k).m111856a(iArr, i13);
            int i15 = 0;
            for (int i16 = 0; i16 < i12; i16++) {
                i15 = (i15 << 4) + iArr[i16];
            }
            return i15;
        } catch (C27573a unused) {
            throw C27573a.m110993a();
        }
    }

    /* renamed from: b */
    private int m111164b(a aVar, a aVar2) {
        float fM111150a = m111150a(aVar, aVar2);
        float fM111171a = (aVar2.m111171a() - aVar.m111171a()) / fM111150a;
        float fM111172b = (aVar2.m111172b() - aVar.m111172b()) / fM111150a;
        float fM111171a2 = aVar.m111171a();
        float fM111172b2 = aVar.m111172b();
        boolean zM111980b = this.f103960a.m111980b(aVar.m111171a(), aVar.m111172b());
        int iCeil = (int) Math.ceil(fM111150a);
        int i11 = 0;
        for (int i12 = 0; i12 < iCeil; i12++) {
            fM111171a2 += fM111171a;
            fM111172b2 += fM111172b;
            if (this.f103960a.m111980b(C27756s4.m112009a(fM111171a2), C27756s4.m112009a(fM111172b2)) != zM111980b) {
                i11++;
            }
        }
        float f11 = i11 / fM111150a;
        if (f11 <= 0.1f || f11 >= 0.9f) {
            return (f11 <= 0.1f) == zM111980b ? 1 : -1;
        }
        return 0;
    }

    /* renamed from: a */
    private C27776u6[] m111162a(a aVar) throws C27573a {
        char c11;
        int i11;
        int i12 = 1;
        this.f103964e = 1;
        a aVar2 = aVar;
        a aVar3 = aVar2;
        a aVar4 = aVar3;
        a aVar5 = aVar4;
        boolean z11 = true;
        while (true) {
            if (this.f103964e >= 9) {
                c11 = 1;
                break;
            }
            a aVarM111156a = m111156a(aVar5, z11, i12, -1);
            a aVarM111156a2 = m111156a(aVar4, z11, i12, i12);
            a aVarM111156a3 = m111156a(aVar3, z11, -1, i12);
            a aVarM111156a4 = m111156a(aVar2, z11, -1, -1);
            if (this.f103964e > 2) {
                c11 = 1;
                double dM111150a = (m111150a(aVarM111156a4, aVarM111156a) * this.f103964e) / (m111150a(aVar2, aVar5) * (this.f103964e + 2));
                if (dM111150a < 0.75d || dM111150a > 1.25d || !m111160a(aVarM111156a, aVarM111156a2, aVarM111156a3, aVarM111156a4) || (!m111166b(aVarM111156a, aVarM111156a2, aVarM111156a3, aVarM111156a4) && ((i11 = this.f103964e) == 5 || i11 == 7))) {
                    break;
                }
            }
            z11 = !z11;
            this.f103964e++;
            aVar2 = aVarM111156a4;
            aVar5 = aVarM111156a;
            aVar4 = aVarM111156a2;
            aVar3 = aVarM111156a3;
            i12 = 1;
        }
        int i13 = this.f103964e;
        if (i13 != 5 && i13 != 7) {
            throw C27573a.m110993a();
        }
        this.f103961b = i13 == 5;
        C27776u6 c27776u6 = new C27776u6(aVar5.m111171a() + 0.5f, aVar5.m111172b() - 0.5f);
        C27776u6 c27776u62 = new C27776u6(aVar4.m111171a() + 0.5f, aVar4.m111172b() + 0.5f);
        C27776u6 c27776u63 = new C27776u6(aVar3.m111171a() - 0.5f, aVar3.m111172b() + 0.5f);
        C27776u6 c27776u64 = new C27776u6(aVar2.m111171a() - 0.5f, aVar2.m111172b() - 0.5f);
        C27776u6[] c27776u6Arr = new C27776u6[4];
        c27776u6Arr[0] = c27776u6;
        c27776u6Arr[c11] = c27776u62;
        c27776u6Arr[2] = c27776u63;
        c27776u6Arr[3] = c27776u64;
        int i14 = this.f103964e * 2;
        return m111163a(c27776u6Arr, i14 - 3, i14);
    }

    /* renamed from: a */
    private C27751s m111157a(C27751s c27751s, C27776u6 c27776u6, C27776u6 c27776u62, C27776u6 c27776u63, C27776u6 c27776u64) throws C27573a {
        AbstractC27755s3 abstractC27755s3M112004a = AbstractC27755s3.m112004a();
        int iM111152a = m111152a();
        float f11 = iM111152a / 2.0f;
        float f12 = this.f103964e;
        float f13 = f11 - f12;
        float f14 = f11 + f12;
        return abstractC27755s3M112004a.mo112005a(c27751s, iM111152a, iM111152a, f13, f13, f14, f13, f14, f14, f13, f14, c27776u6.m112153b(), c27776u6.m112154c(), c27776u62.m112153b(), c27776u62.m112154c(), c27776u63.m112153b(), c27776u63.m112154c(), c27776u64.m112153b(), c27776u64.m112154c());
    }

    /* renamed from: a */
    private int m111154a(C27776u6 c27776u6, C27776u6 c27776u62, int i11) {
        float fM111151a = m111151a(c27776u6, c27776u62);
        float f11 = fM111151a / i11;
        float fM112153b = c27776u6.m112153b();
        float fM112154c = c27776u6.m112154c();
        float fM112153b2 = ((c27776u62.m112153b() - c27776u6.m112153b()) * f11) / fM111151a;
        float fM112154c2 = (f11 * (c27776u62.m112154c() - c27776u6.m112154c())) / fM111151a;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            float f12 = i13;
            if (this.f103960a.m111980b(C27756s4.m112009a((f12 * fM112153b2) + fM112153b), C27756s4.m112009a((f12 * fM112154c2) + fM112154c))) {
                i12 |= 1 << ((i11 - i13) - 1);
            }
        }
        return i12;
    }

    /* renamed from: a */
    private boolean m111160a(a aVar, a aVar2, a aVar3, a aVar4) {
        a aVar5 = new a((int) Math.ceil((((aVar.f103966a + aVar2.f103966a) + aVar3.f103966a) + aVar4.f103966a) / 4.0f), (int) Math.ceil((((aVar.f103967b + aVar2.f103967b) + aVar3.f103967b) + aVar4.f103967b) / 4.0f));
        float fM111150a = m111150a(aVar5, aVar);
        float fM111150a2 = m111150a(aVar5, aVar2);
        float fM111150a3 = m111150a(aVar5, aVar3);
        float fM111150a4 = m111150a(aVar5, aVar4);
        double d11 = fM111150a / fM111150a2;
        if (d11 <= 0.75d || d11 >= 1.25d) {
            return false;
        }
        double d12 = fM111150a / fM111150a3;
        if (d12 <= 0.75d || d12 >= 1.25d) {
            return false;
        }
        double d13 = fM111150a / fM111150a4;
        return d13 > 0.75d && d13 < 1.25d;
    }

    /* renamed from: a */
    private a m111156a(a aVar, boolean z11, int i11, int i12) {
        int iM111171a = aVar.m111171a() + i11;
        int iM111172b = aVar.m111172b();
        while (true) {
            iM111172b += i12;
            if (!m111159a(iM111171a, iM111172b) || this.f103960a.m111980b(iM111171a, iM111172b) != z11) {
                break;
            }
            iM111171a += i11;
        }
        int i13 = iM111171a - i11;
        int i14 = iM111172b - i12;
        while (m111159a(i13, i14) && this.f103960a.m111980b(i13, i14) == z11) {
            i13 += i11;
        }
        int i15 = i13 - i11;
        while (m111159a(i15, i14) && this.f103960a.m111980b(i15, i14) == z11) {
            i14 += i12;
        }
        return new a(i15, i14 - i12);
    }

    /* renamed from: a */
    private static C27776u6[] m111163a(C27776u6[] c27776u6Arr, int i11, int i12) {
        float f11 = i12 / (i11 * 2.0f);
        float fM112153b = c27776u6Arr[0].m112153b() - c27776u6Arr[2].m112153b();
        float fM112154c = c27776u6Arr[0].m112154c() - c27776u6Arr[2].m112154c();
        float fM112153b2 = (c27776u6Arr[0].m112153b() + c27776u6Arr[2].m112153b()) / 2.0f;
        float fM112154c2 = (c27776u6Arr[0].m112154c() + c27776u6Arr[2].m112154c()) / 2.0f;
        float f12 = fM112153b * f11;
        float f13 = fM112154c * f11;
        C27776u6 c27776u6 = new C27776u6(fM112153b2 + f12, fM112154c2 + f13);
        C27776u6 c27776u62 = new C27776u6(fM112153b2 - f12, fM112154c2 - f13);
        float fM112153b3 = c27776u6Arr[1].m112153b() - c27776u6Arr[3].m112153b();
        float fM112154c3 = c27776u6Arr[1].m112154c() - c27776u6Arr[3].m112154c();
        float fM112153b4 = (c27776u6Arr[1].m112153b() + c27776u6Arr[3].m112153b()) / 2.0f;
        float fM112154c4 = (c27776u6Arr[1].m112154c() + c27776u6Arr[3].m112154c()) / 2.0f;
        float f14 = fM112153b3 * f11;
        float f15 = f11 * fM112154c3;
        return new C27776u6[]{c27776u6, new C27776u6(fM112153b4 + f14, fM112154c4 + f15), c27776u62, new C27776u6(fM112153b4 - f14, fM112154c4 - f15)};
    }

    /* renamed from: a */
    private boolean m111159a(int i11, int i12) {
        return i11 >= 0 && i11 < this.f103960a.m111984e() && i12 > 0 && i12 < this.f103960a.m111981c();
    }

    /* renamed from: a */
    private boolean m111161a(C27776u6 c27776u6) {
        return m111159a(C27756s4.m112009a(c27776u6.m112153b()), C27756s4.m112009a(c27776u6.m112154c()));
    }

    /* renamed from: a */
    private static float m111150a(a aVar, a aVar2) {
        return C27756s4.m112008a(aVar.m111171a(), aVar.m111172b(), aVar2.m111171a(), aVar2.m111172b());
    }

    /* renamed from: a */
    private static float m111151a(C27776u6 c27776u6, C27776u6 c27776u62) {
        return C27756s4.m112007a(c27776u6.m112153b(), c27776u6.m112154c(), c27776u62.m112153b(), c27776u62.m112154c());
    }

    /* renamed from: a */
    private int m111152a() {
        if (this.f103961b) {
            return (this.f103962c * 4) + 11;
        }
        int i11 = this.f103962c;
        return i11 <= 4 ? (i11 * 4) + 15 : (i11 * 4) + ((((i11 - 4) / 8) + 1) * 2) + 15;
    }
}
