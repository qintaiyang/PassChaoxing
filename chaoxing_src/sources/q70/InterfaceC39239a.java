package q70;

import l70.AbstractC37394d;
import l70.C37396f;
import l70.InterfaceC37401k;
import l70.InterfaceC37403m;
import l70.InterfaceC37404n;
import m70.C37691c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q70.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC39239a {

    /* renamed from: a */
    public static final int f142574a = 0;

    /* renamed from: b */
    public static final int f142575b = 1;

    /* renamed from: c */
    public static final int f142576c = 2;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q70.a$a */
    public static class a {

        /* renamed from: a */
        public final float[] f142577a = new float[4];

        /* renamed from: b */
        public int f142578b;

        /* renamed from: c */
        public int f142579c;

        /* renamed from: a */
        public void m159677a() {
            m159679c(this.f142579c, this.f142578b, 0.0f, 0.0f);
        }

        /* renamed from: b */
        public void m159678b() {
            m159679c(0.0f, 0.0f, this.f142579c, this.f142578b);
        }

        /* renamed from: c */
        public void m159679c(float f11, float f12, float f13, float f14) {
            float[] fArr = this.f142577a;
            fArr[0] = f11;
            fArr[1] = f12;
            fArr[2] = f13;
            fArr[3] = f14;
        }

        /* renamed from: d */
        public void m159680d(int i11, int i12) {
            this.f142579c = i11;
            this.f142578b = i12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q70.a$b */
    public interface b {
        /* renamed from: b */
        void mo155000b(AbstractC37394d abstractC37394d);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q70.a$c */
    public static class c {

        /* renamed from: v */
        public static final int f142580v = -1;

        /* renamed from: a */
        public boolean f142581a;

        /* renamed from: c */
        public int f142583c;

        /* renamed from: d */
        public int f142584d;

        /* renamed from: e */
        public AbstractC37394d f142585e;

        /* renamed from: f */
        public int f142586f;

        /* renamed from: g */
        public int f142587g;

        /* renamed from: h */
        public int f142588h;

        /* renamed from: i */
        public int f142589i;

        /* renamed from: j */
        public int f142590j;

        /* renamed from: k */
        public int f142591k;

        /* renamed from: l */
        public int f142592l;

        /* renamed from: m */
        public long f142593m;

        /* renamed from: n */
        public long f142594n;

        /* renamed from: o */
        public long f142595o;

        /* renamed from: p */
        public boolean f142596p;

        /* renamed from: q */
        public long f142597q;

        /* renamed from: r */
        public long f142598r;

        /* renamed from: s */
        public long f142599s;

        /* renamed from: u */
        public boolean f142601u;

        /* renamed from: b */
        public C37396f f142582b = new C37396f();

        /* renamed from: t */
        public InterfaceC37403m f142600t = new C37691c(4);

        /* renamed from: a */
        public int m159681a(int i11, int i12) {
            if (i11 == 1) {
                int i13 = this.f142586f + i12;
                this.f142586f = i13;
                return i13;
            }
            if (i11 == 4) {
                int i14 = this.f142589i + i12;
                this.f142589i = i14;
                return i14;
            }
            if (i11 == 5) {
                int i15 = this.f142588h + i12;
                this.f142588h = i15;
                return i15;
            }
            if (i11 == 6) {
                int i16 = this.f142587g + i12;
                this.f142587g = i16;
                return i16;
            }
            if (i11 != 7) {
                return 0;
            }
            int i17 = this.f142590j + i12;
            this.f142590j = i17;
            return i17;
        }

        /* renamed from: d */
        public InterfaceC37403m m159684d() {
            InterfaceC37403m interfaceC37403m;
            this.f142601u = true;
            synchronized (this) {
                interfaceC37403m = this.f142600t;
                this.f142600t = new C37691c(4);
            }
            this.f142601u = false;
            return interfaceC37403m;
        }

        /* renamed from: b */
        public int m159682b(int i11) {
            int i12 = this.f142591k + i11;
            this.f142591k = i12;
            return i12;
        }

        /* renamed from: c */
        public void m159683c(AbstractC37394d abstractC37394d) {
            if (this.f142601u) {
                return;
            }
            this.f142600t.mo153671b(abstractC37394d);
        }

        /* renamed from: e */
        public void m159685e() {
            this.f142592l = this.f142591k;
            this.f142591k = 0;
            this.f142590j = 0;
            this.f142589i = 0;
            this.f142588h = 0;
            this.f142587g = 0;
            this.f142586f = 0;
            this.f142593m = 0L;
            this.f142595o = 0L;
            this.f142594n = 0L;
            this.f142597q = 0L;
            this.f142596p = false;
            synchronized (this) {
                this.f142600t.clear();
            }
        }

        /* renamed from: f */
        public void m159686f(c cVar) {
            if (cVar == null) {
                return;
            }
            this.f142592l = cVar.f142592l;
            this.f142586f = cVar.f142586f;
            this.f142587g = cVar.f142587g;
            this.f142588h = cVar.f142588h;
            this.f142589i = cVar.f142589i;
            this.f142590j = cVar.f142590j;
            this.f142591k = cVar.f142591k;
            this.f142593m = cVar.f142593m;
            this.f142594n = cVar.f142594n;
            this.f142595o = cVar.f142595o;
            this.f142596p = cVar.f142596p;
            this.f142597q = cVar.f142597q;
            this.f142598r = cVar.f142598r;
            this.f142599s = cVar.f142599s;
        }
    }

    /* renamed from: a */
    void mo159670a(boolean z11);

    /* renamed from: b */
    void mo159671b(InterfaceC37401k interfaceC37401k);

    /* renamed from: c */
    void mo159672c(boolean z11);

    void clear();

    /* renamed from: d */
    void mo159673d(InterfaceC37404n interfaceC37404n, InterfaceC37403m interfaceC37403m, long j11, c cVar);

    /* renamed from: e */
    void mo159674e();

    /* renamed from: f */
    void mo159675f();

    /* renamed from: g */
    void mo159676g(b bVar);

    void release();
}
