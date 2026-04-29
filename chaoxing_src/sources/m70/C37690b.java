package m70;

import java.lang.reflect.Array;
import l70.AbstractC37392b;
import l70.AbstractC37394d;
import l70.C37397g;
import l70.C37398h;
import l70.C37399i;
import l70.C37406p;
import l70.C37407q;
import l70.C37408r;
import l70.InterfaceC37403m;
import l70.InterfaceC37404n;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m70.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37690b {

    /* renamed from: l */
    public static final float f138794l = 539.0f;

    /* renamed from: m */
    public static final float f138795m = 682.0f;

    /* renamed from: n */
    public static final float f138796n = 385.0f;

    /* renamed from: o */
    public static final float f138797o = 438.0f;

    /* renamed from: p */
    public static final long f138798p = 3800;

    /* renamed from: q */
    public static final int f138799q = 25;

    /* renamed from: r */
    public static final long f138800r = 4000;

    /* renamed from: s */
    public static final long f138801s = 9000;

    /* renamed from: f */
    public C37397g f138807f;

    /* renamed from: g */
    public C37397g f138808g;

    /* renamed from: h */
    public C37397g f138809h;

    /* renamed from: j */
    public InterfaceC37404n f138811j;

    /* renamed from: k */
    public DanmakuContext f138812k;

    /* renamed from: a */
    public int f138802a = 0;

    /* renamed from: b */
    public int f138803b = 0;

    /* renamed from: c */
    public float f138804c = 1.0f;

    /* renamed from: d */
    public long f138805d = f138798p;

    /* renamed from: e */
    public long f138806e = f138800r;

    /* renamed from: i */
    public InterfaceC37403m f138810i = new C37691c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m70.b$a */
    public class a extends InterfaceC37403m.c<AbstractC37394d> {

        /* renamed from: e */
        public final /* synthetic */ float f138813e;

        /* renamed from: f */
        public final /* synthetic */ float f138814f;

        @Override // l70.InterfaceC37403m.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public int mo63776a(AbstractC37394d abstractC37394d) {
            C37408r c37408r = (C37408r) abstractC37394d;
            C37690b.this.m154797i(c37408r, c37408r.f138061X, c37408r.f138062Y, c37408r.f138063Z, c37408r.f138064a0, c37408r.f138067d0, c37408r.f138068e0, this.f138813e, this.f138814f);
            C37408r.a[] aVarArr = c37408r.f138079p0;
            if (aVarArr != null && aVarArr.length > 0) {
                int length = aVarArr.length;
                float[][] fArr = (float[][]) Array.newInstance((Class<?>) Float.TYPE, length + 1, 2);
                int i11 = 0;
                while (i11 < length) {
                    fArr[i11] = aVarArr[i11].m153717a();
                    int i12 = i11 + 1;
                    fArr[i12] = aVarArr[i11].m153719c();
                    i11 = i12;
                }
                C37690b.m154790h(c37408r, fArr, this.f138813e, this.f138814f);
            }
            return 0;
        }

        public a(float f11, float f12) {
            this.f138813e = f11;
            this.f138814f = f12;
        }
    }

    /* renamed from: d */
    public AbstractC37394d m154793d(int i11, int i12, int i13, float f11, float f12) {
        return m154792c(i11, i12, i13, f11, f12);
    }

    /* renamed from: k */
    public void m154799k() {
        this.f138811j = null;
        this.f138803b = 0;
        this.f138802a = 0;
        this.f138810i.clear();
        this.f138807f = null;
        this.f138808g = null;
        this.f138809h = null;
        this.f138806e = f138800r;
    }

    /* renamed from: n */
    public final synchronized void m154802n(float f11, float f12) {
        this.f138810i.mo153675f(new a(f11, f12));
    }

    /* renamed from: a */
    public static C37690b m154789a() {
        return new C37690b();
    }

    /* renamed from: b */
    public AbstractC37394d m154791b(int i11) {
        return m154795f(i11, this.f138812k);
    }

    /* renamed from: c */
    public AbstractC37394d m154792c(int i11, float f11, float f12, float f13, float f14) {
        float f15;
        float f16;
        int i12 = this.f138802a;
        int i13 = this.f138803b;
        boolean zM154804p = m154804p(f11, f12, f13);
        C37397g c37397g = this.f138807f;
        if (c37397g == null) {
            C37397g c37397g2 = new C37397g(this.f138805d);
            this.f138807f = c37397g2;
            c37397g2.m153658a(f14);
        } else if (zM154804p) {
            c37397g.m153659b(this.f138805d);
        }
        if (this.f138808g == null) {
            this.f138808g = new C37397g(f138798p);
        }
        if (zM154804p && f11 > 0.0f) {
            m154801m();
            if (i12 <= 0 || i13 <= 0) {
                f15 = 1.0f;
                f16 = 1.0f;
            } else {
                f15 = f11 / i12;
                f16 = f12 / i13;
            }
            if (f12 > 0.0f) {
                m154802n(f15, f16);
            }
        }
        if (i11 == 1) {
            return new C37407q(this.f138807f);
        }
        if (i11 == 4) {
            return new C37398h(this.f138808g);
        }
        if (i11 == 5) {
            return new C37399i(this.f138808g);
        }
        if (i11 == 6) {
            return new C37406p(this.f138807f);
        }
        if (i11 != 7) {
            return null;
        }
        C37408r c37408r = new C37408r();
        this.f138810i.mo153671b(c37408r);
        return c37408r;
    }

    /* renamed from: e */
    public AbstractC37394d m154794e(int i11, InterfaceC37404n interfaceC37404n, float f11, float f12) {
        if (interfaceC37404n == null) {
            return null;
        }
        this.f138811j = interfaceC37404n;
        return m154793d(i11, interfaceC37404n.getWidth(), interfaceC37404n.getHeight(), f11, f12);
    }

    /* renamed from: f */
    public AbstractC37394d m154795f(int i11, DanmakuContext danmakuContext) {
        if (danmakuContext == null) {
            return null;
        }
        this.f138812k = danmakuContext;
        AbstractC37392b abstractC37392bM155064j = danmakuContext.m155064j();
        this.f138811j = abstractC37392bM155064j;
        return m154793d(i11, abstractC37392bM155064j.getWidth(), this.f138811j.getHeight(), this.f138804c, danmakuContext.f138999l);
    }

    /* renamed from: j */
    public void m154798j(DanmakuContext danmakuContext) {
        this.f138812k = danmakuContext;
        this.f138811j = danmakuContext.m155064j();
        m154795f(1, danmakuContext);
    }

    /* renamed from: l */
    public void m154800l(float f11) {
        C37397g c37397g = this.f138807f;
        if (c37397g == null || this.f138808g == null) {
            return;
        }
        c37397g.m153658a(f11);
        m154801m();
    }

    /* renamed from: m */
    public void m154801m() {
        C37397g c37397g = this.f138807f;
        long j11 = c37397g == null ? 0L : c37397g.f138026c;
        C37397g c37397g2 = this.f138808g;
        long j12 = c37397g2 == null ? 0L : c37397g2.f138026c;
        C37397g c37397g3 = this.f138809h;
        long j13 = c37397g3 != null ? c37397g3.f138026c : 0L;
        long jMax = Math.max(j11, j12);
        this.f138806e = jMax;
        long jMax2 = Math.max(jMax, j13);
        this.f138806e = jMax2;
        long jMax3 = Math.max(f138798p, jMax2);
        this.f138806e = jMax3;
        this.f138806e = Math.max(this.f138805d, jMax3);
    }

    /* renamed from: o */
    public final void m154803o(AbstractC37394d abstractC37394d) {
        C37397g c37397g;
        C37397g c37397g2 = this.f138809h;
        if (c37397g2 == null || ((c37397g = abstractC37394d.f138013r) != null && c37397g.f138026c > c37397g2.f138026c)) {
            this.f138809h = abstractC37394d.f138013r;
            m154801m();
        }
    }

    /* renamed from: p */
    public boolean m154804p(float f11, float f12, float f13) {
        int i11 = (int) f11;
        if (this.f138802a == i11 && this.f138803b == ((int) f12) && this.f138804c == f13) {
            return false;
        }
        long j11 = (long) (((f11 * f13) / 682.0f) * 3800.0f);
        this.f138805d = j11;
        long jMin = Math.min(f138801s, j11);
        this.f138805d = jMin;
        this.f138805d = Math.max(f138800r, jMin);
        this.f138802a = i11;
        this.f138803b = (int) f12;
        this.f138804c = f13;
        return true;
    }

    /* renamed from: h */
    public static void m154790h(AbstractC37394d abstractC37394d, float[][] fArr, float f11, float f12) {
        if (abstractC37394d.mo153642n() == 7 && fArr.length != 0 && fArr[0].length == 2) {
            for (float[] fArr2 : fArr) {
                fArr2[0] = fArr2[0] * f11;
                fArr2[1] = fArr2[1] * f12;
            }
            ((C37408r) abstractC37394d).m153714M(fArr);
        }
    }

    /* renamed from: g */
    public void m154796g(AbstractC37394d abstractC37394d, int i11, int i12, long j11) {
        if (abstractC37394d.mo153642n() != 7) {
            return;
        }
        ((C37408r) abstractC37394d).m153713L(i11, i12, j11);
        m154803o(abstractC37394d);
    }

    /* renamed from: i */
    public void m154797i(AbstractC37394d abstractC37394d, float f11, float f12, float f13, float f14, long j11, long j12, float f15, float f16) {
        if (abstractC37394d.mo153642n() != 7) {
            return;
        }
        ((C37408r) abstractC37394d).m153715N(f11 * f15, f12 * f16, f13 * f15, f14 * f16, j11, j12);
        m154803o(abstractC37394d);
    }
}
