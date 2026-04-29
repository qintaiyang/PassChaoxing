package r70;

import l70.AbstractC37394d;
import l70.InterfaceC37403m;
import l70.InterfaceC37404n;
import m70.C37691c;
import s70.C40023a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r70.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C39482b {

    /* renamed from: a */
    public e f143234a = null;

    /* renamed from: b */
    public e f143235b = null;

    /* renamed from: c */
    public e f143236c = null;

    /* renamed from: d */
    public e f143237d = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: r70.b$b */
    public static class b extends d {

        /* renamed from: d */
        public a f143238d;

        /* renamed from: e */
        public C37691c f143239e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: r70.b$b$a */
        public class a extends InterfaceC37403m.b<AbstractC37394d, f> {

            /* renamed from: e */
            public InterfaceC37404n f143240e;

            /* renamed from: f */
            public int f143241f = 0;

            /* renamed from: g */
            public AbstractC37394d f143242g = null;

            /* renamed from: h */
            public AbstractC37394d f143243h = null;

            /* renamed from: i */
            public AbstractC37394d f143244i = null;

            /* renamed from: j */
            public boolean f143245j = false;

            /* renamed from: k */
            public float f143246k;

            @Override // l70.InterfaceC37403m.b
            /* renamed from: c */
            public void mo153683c() {
                this.f143241f = 0;
                this.f143243h = null;
                this.f143242g = null;
                this.f143245j = false;
            }

            public a() {
            }

            @Override // l70.InterfaceC37403m.b
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public int mo63776a(AbstractC37394d abstractC37394d) {
                if (b.this.f143249b) {
                    return 1;
                }
                this.f143241f++;
                if (abstractC37394d == this.f143244i) {
                    this.f143242g = null;
                    this.f143245j = false;
                    return 1;
                }
                if (this.f143243h == null) {
                    this.f143243h = abstractC37394d;
                    if (abstractC37394d.mo153632d() != this.f143240e.getHeight()) {
                        return 1;
                    }
                }
                if (this.f143246k < this.f143240e.mo153697m()) {
                    this.f143242g = null;
                    return 1;
                }
                InterfaceC37404n interfaceC37404n = this.f143240e;
                AbstractC37394d abstractC37394d2 = this.f143244i;
                boolean zM162711i = C40023a.m162711i(interfaceC37404n, abstractC37394d, abstractC37394d2, abstractC37394d2.m153634f(), this.f143244i.m153640l().f138022a);
                this.f143245j = zM162711i;
                if (zM162711i) {
                    this.f143246k = (abstractC37394d.mo153641m() - this.f143240e.mo153694j()) - this.f143244i.f138012q;
                    return 0;
                }
                this.f143242g = abstractC37394d;
                return 1;
            }

            @Override // l70.InterfaceC37403m.b
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public f mo153684d() {
                f fVar = new f();
                fVar.f143262a = this.f143241f;
                fVar.f143264c = this.f143243h;
                fVar.f143267f = this.f143242g;
                fVar.f143270i = this.f143245j;
                return fVar;
            }
        }

        public b() {
            super();
            this.f143238d = new a();
            this.f143239e = new C37691c(2);
        }

        @Override // r70.C39482b.c, r70.C39482b.e
        public void clear() {
            this.f143249b = true;
            this.f143239e.clear();
        }

        @Override // r70.C39482b.c, r70.C39482b.e
        /* renamed from: a */
        public void mo160284a(AbstractC37394d abstractC37394d, InterfaceC37404n interfaceC37404n, g gVar) {
            InterfaceC37404n interfaceC37404n2;
            boolean z11;
            boolean z12;
            AbstractC37394d abstractC37394d2;
            int i11;
            if (abstractC37394d.m153649u()) {
                return;
            }
            boolean zMo153652x = abstractC37394d.mo153652x();
            float fMo153641m = zMo153652x ? abstractC37394d.mo153641m() : -1.0f;
            int i12 = 1;
            boolean z13 = false;
            boolean z14 = (zMo153652x || this.f143239e.isEmpty()) ? false : true;
            if (fMo153641m < interfaceC37404n.mo153697m()) {
                fMo153641m = interfaceC37404n.getHeight() - abstractC37394d.f138012q;
            }
            AbstractC37394d abstractC37394d3 = null;
            if (zMo153652x) {
                interfaceC37404n2 = interfaceC37404n;
                i12 = 0;
            } else {
                this.f143249b = false;
                a aVar = this.f143238d;
                aVar.f143246k = fMo153641m;
                aVar.f143240e = interfaceC37404n;
                aVar.f143244i = abstractC37394d;
                this.f143239e.mo153675f(aVar);
                f fVarMo153684d = this.f143238d.mo153684d();
                float f11 = this.f143238d.f143246k;
                if (fVarMo153684d != null) {
                    int i13 = fVarMo153684d.f143262a;
                    abstractC37394d3 = fVarMo153684d.f143264c;
                    AbstractC37394d abstractC37394d4 = fVarMo153684d.f143267f;
                    boolean z15 = fVarMo153684d.f143269h;
                    z12 = fVarMo153684d.f143270i;
                    abstractC37394d2 = abstractC37394d4;
                    z11 = z15;
                    i11 = i13;
                } else {
                    z11 = zMo153652x;
                    z12 = z14;
                    abstractC37394d2 = null;
                    i11 = 0;
                }
                boolean zMo160285b = mo160285b(false, abstractC37394d, interfaceC37404n, f11, abstractC37394d3, null);
                interfaceC37404n2 = interfaceC37404n;
                if (zMo160285b) {
                    z13 = zMo160285b;
                    abstractC37394d3 = abstractC37394d2;
                    z14 = true;
                    fMo153641m = interfaceC37404n2.getHeight() - abstractC37394d.f138012q;
                } else {
                    boolean z16 = f11 >= ((float) interfaceC37404n2.mo153697m()) ? false : z12;
                    if (abstractC37394d2 != null) {
                        z13 = zMo160285b;
                        fMo153641m = f11;
                        z14 = z16;
                        abstractC37394d3 = abstractC37394d2;
                        i12 = i11 - 1;
                    } else {
                        z13 = zMo160285b;
                        fMo153641m = f11;
                        z14 = z16;
                        i12 = i11;
                        zMo153652x = z11;
                        abstractC37394d3 = abstractC37394d2;
                    }
                }
                zMo153652x = z11;
            }
            if (gVar == null || !gVar.mo160278a(abstractC37394d, fMo153641m, i12, z14)) {
                if (z13) {
                    clear();
                }
                abstractC37394d.mo153619A(interfaceC37404n2, abstractC37394d.mo153635g(), fMo153641m);
                if (zMo153652x) {
                    return;
                }
                this.f143239e.mo153670a(abstractC37394d3);
                this.f143239e.mo153671b(abstractC37394d);
            }
        }

        @Override // r70.C39482b.d, r70.C39482b.c
        /* renamed from: b */
        public boolean mo160285b(boolean z11, AbstractC37394d abstractC37394d, InterfaceC37404n interfaceC37404n, float f11, AbstractC37394d abstractC37394d2, AbstractC37394d abstractC37394d3) {
            if (f11 >= interfaceC37404n.mo153697m()) {
                if (abstractC37394d2 == null || abstractC37394d2.mo153632d() == interfaceC37404n.getHeight()) {
                    return false;
                }
                return true;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: r70.b$c */
    public static class c implements e {

        /* renamed from: a */
        public C37691c f143248a;

        /* renamed from: b */
        public boolean f143249b;

        /* renamed from: c */
        public a f143250c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: r70.b$c$a */
        public class a extends InterfaceC37403m.b<AbstractC37394d, f> {

            /* renamed from: e */
            public InterfaceC37404n f143251e;

            /* renamed from: f */
            public int f143252f = 0;

            /* renamed from: g */
            public AbstractC37394d f143253g = null;

            /* renamed from: h */
            public AbstractC37394d f143254h = null;

            /* renamed from: i */
            public AbstractC37394d f143255i = null;

            /* renamed from: j */
            public AbstractC37394d f143256j = null;

            /* renamed from: k */
            public AbstractC37394d f143257k = null;

            /* renamed from: l */
            public boolean f143258l = false;

            /* renamed from: m */
            public boolean f143259m = false;

            /* renamed from: n */
            public boolean f143260n = false;

            @Override // l70.InterfaceC37403m.b
            /* renamed from: c */
            public void mo153683c() {
                this.f143252f = 0;
                this.f143256j = null;
                this.f143255i = null;
                this.f143254h = null;
                this.f143253g = null;
                this.f143260n = false;
                this.f143259m = false;
                this.f143258l = false;
            }

            public a() {
            }

            @Override // l70.InterfaceC37403m.b
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public int mo63776a(AbstractC37394d abstractC37394d) {
                if (c.this.f143249b) {
                    return 1;
                }
                this.f143252f++;
                AbstractC37394d abstractC37394d2 = this.f143257k;
                if (abstractC37394d == abstractC37394d2) {
                    this.f143253g = abstractC37394d;
                    this.f143255i = null;
                    this.f143259m = true;
                    this.f143260n = false;
                    return 1;
                }
                if (this.f143254h == null) {
                    this.f143254h = abstractC37394d;
                }
                if (abstractC37394d2.f138012q + abstractC37394d.mo153641m() > this.f143251e.getHeight()) {
                    this.f143258l = true;
                    return 1;
                }
                AbstractC37394d abstractC37394d3 = this.f143256j;
                if (abstractC37394d3 == null || abstractC37394d3.mo153637i() >= abstractC37394d.mo153637i()) {
                    this.f143256j = abstractC37394d;
                }
                InterfaceC37404n interfaceC37404n = this.f143251e;
                AbstractC37394d abstractC37394d4 = this.f143257k;
                boolean zM162711i = C40023a.m162711i(interfaceC37404n, abstractC37394d, abstractC37394d4, abstractC37394d4.m153634f(), this.f143257k.m153640l().f138022a);
                this.f143260n = zM162711i;
                if (zM162711i) {
                    this.f143255i = abstractC37394d;
                    return 0;
                }
                this.f143253g = abstractC37394d;
                return 1;
            }

            @Override // l70.InterfaceC37403m.b
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public f mo153684d() {
                f fVar = new f();
                fVar.f143262a = this.f143252f;
                fVar.f143264c = this.f143254h;
                fVar.f143263b = this.f143253g;
                fVar.f143265d = this.f143255i;
                fVar.f143266e = this.f143256j;
                fVar.f143268g = this.f143258l;
                fVar.f143269h = this.f143259m;
                fVar.f143270i = this.f143260n;
                return fVar;
            }
        }

        public c() {
            this.f143248a = new C37691c(1);
            this.f143249b = false;
            this.f143250c = new a();
        }

        @Override // r70.C39482b.e
        public void clear() {
            this.f143249b = true;
            this.f143248a.clear();
        }

        @Override // r70.C39482b.e
        /* renamed from: a */
        public void mo160284a(AbstractC37394d abstractC37394d, InterfaceC37404n interfaceC37404n, g gVar) {
            boolean z11;
            boolean z12;
            AbstractC37394d abstractC37394d2;
            AbstractC37394d abstractC37394d3;
            AbstractC37394d abstractC37394d4;
            AbstractC37394d abstractC37394d5;
            int i11;
            boolean z13;
            float fMo153697m;
            boolean z14;
            AbstractC37394d abstractC37394d6;
            boolean z15;
            float fMo153632d;
            boolean z16;
            if (abstractC37394d.m153649u()) {
                return;
            }
            float fMo153697m2 = interfaceC37404n.mo153697m();
            boolean zMo153652x = abstractC37394d.mo153652x();
            int i12 = 1;
            int i13 = 0;
            boolean z17 = (zMo153652x || this.f143248a.isEmpty()) ? false : true;
            int iMo153694j = interfaceC37404n.mo153694j();
            AbstractC37394d abstractC37394d7 = null;
            if (zMo153652x) {
                z11 = false;
            } else {
                this.f143249b = false;
                a aVar = this.f143250c;
                aVar.f143251e = interfaceC37404n;
                aVar.f143257k = abstractC37394d;
                this.f143248a.mo153675f(aVar);
                f fVarMo153684d = this.f143250c.mo153684d();
                if (fVarMo153684d != null) {
                    int i14 = fVarMo153684d.f143262a;
                    abstractC37394d2 = fVarMo153684d.f143263b;
                    AbstractC37394d abstractC37394d8 = fVarMo153684d.f143264c;
                    AbstractC37394d abstractC37394d9 = fVarMo153684d.f143265d;
                    AbstractC37394d abstractC37394d10 = fVarMo153684d.f143266e;
                    boolean z18 = fVarMo153684d.f143268g;
                    boolean z19 = fVarMo153684d.f143269h;
                    z12 = fVarMo153684d.f143270i;
                    i11 = i14;
                    zMo153652x = z19;
                    z13 = z18;
                    abstractC37394d5 = abstractC37394d10;
                    abstractC37394d4 = abstractC37394d9;
                    abstractC37394d3 = abstractC37394d8;
                } else {
                    z12 = z17;
                    abstractC37394d2 = null;
                    abstractC37394d3 = null;
                    abstractC37394d4 = null;
                    abstractC37394d5 = null;
                    i11 = 0;
                    z13 = false;
                }
                if (abstractC37394d2 != null) {
                    fMo153697m = abstractC37394d4 != null ? abstractC37394d4.mo153632d() + iMo153694j : abstractC37394d2.mo153641m();
                    if (abstractC37394d2 != abstractC37394d) {
                        z14 = z12;
                        abstractC37394d6 = abstractC37394d2;
                        fMo153632d = fMo153697m;
                        z16 = true;
                        z15 = false;
                    }
                    float f11 = fMo153697m;
                    z15 = zMo153652x;
                    fMo153632d = f11;
                    abstractC37394d6 = null;
                    z14 = z12;
                    z16 = true;
                } else if (z13 && abstractC37394d5 != null) {
                    abstractC37394d6 = null;
                    fMo153632d = abstractC37394d5.mo153641m();
                    z15 = false;
                    z14 = z12;
                    z16 = false;
                } else if (abstractC37394d4 != null) {
                    z15 = zMo153652x;
                    fMo153632d = abstractC37394d4.mo153632d() + iMo153694j;
                    abstractC37394d6 = null;
                    z16 = true;
                    z14 = false;
                } else if (abstractC37394d3 != null) {
                    fMo153697m = abstractC37394d3.mo153641m();
                    z14 = z12;
                    abstractC37394d6 = abstractC37394d3;
                    fMo153632d = fMo153697m;
                    z16 = true;
                    z15 = false;
                } else {
                    fMo153697m = interfaceC37404n.mo153697m();
                    float f112 = fMo153697m;
                    z15 = zMo153652x;
                    fMo153632d = f112;
                    abstractC37394d6 = null;
                    z14 = z12;
                    z16 = true;
                }
                boolean zMo160285b = z16 ? mo160285b(z13, abstractC37394d, interfaceC37404n, fMo153632d, abstractC37394d3, abstractC37394d4) : false;
                if (zMo160285b) {
                    fMo153632d = interfaceC37404n.mo153697m();
                    z14 = true;
                } else {
                    i12 = abstractC37394d6 != null ? i11 - 1 : i11;
                }
                z11 = zMo160285b;
                fMo153697m2 = fMo153632d;
                i13 = i12;
                if (fMo153632d == interfaceC37404n.mo153697m()) {
                    z17 = z14;
                    abstractC37394d7 = abstractC37394d6;
                    zMo153652x = false;
                } else {
                    z17 = z14;
                    zMo153652x = z15;
                    abstractC37394d7 = abstractC37394d6;
                }
            }
            if (gVar == null || !gVar.mo160278a(abstractC37394d, fMo153697m2, i13, z17)) {
                if (z11) {
                    clear();
                }
                abstractC37394d.mo153619A(interfaceC37404n, abstractC37394d.mo153635g(), fMo153697m2);
                if (zMo153652x) {
                    return;
                }
                this.f143248a.mo153670a(abstractC37394d7);
                this.f143248a.mo153671b(abstractC37394d);
            }
        }

        /* renamed from: b */
        public boolean mo160285b(boolean z11, AbstractC37394d abstractC37394d, InterfaceC37404n interfaceC37404n, float f11, AbstractC37394d abstractC37394d2, AbstractC37394d abstractC37394d3) {
            if (f11 >= interfaceC37404n.mo153697m()) {
                if ((abstractC37394d2 == null || abstractC37394d2.mo153641m() <= 0.0f) && f11 + abstractC37394d.f138012q <= interfaceC37404n.getHeight()) {
                    return false;
                }
                return true;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: r70.b$d */
    public static class d extends c {
        public d() {
            super();
        }

        @Override // r70.C39482b.c
        /* renamed from: b */
        public boolean mo160285b(boolean z11, AbstractC37394d abstractC37394d, InterfaceC37404n interfaceC37404n, float f11, AbstractC37394d abstractC37394d2, AbstractC37394d abstractC37394d3) {
            return f11 + abstractC37394d.f138012q > ((float) interfaceC37404n.getHeight());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: r70.b$e */
    public interface e {
        /* renamed from: a */
        void mo160284a(AbstractC37394d abstractC37394d, InterfaceC37404n interfaceC37404n, g gVar);

        void clear();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: r70.b$f */
    public static class f {

        /* renamed from: a */
        public int f143262a;

        /* renamed from: b */
        public AbstractC37394d f143263b;

        /* renamed from: c */
        public AbstractC37394d f143264c;

        /* renamed from: d */
        public AbstractC37394d f143265d;

        /* renamed from: e */
        public AbstractC37394d f143266e;

        /* renamed from: f */
        public AbstractC37394d f143267f;

        /* renamed from: g */
        public boolean f143268g;

        /* renamed from: h */
        public boolean f143269h;

        /* renamed from: i */
        public boolean f143270i;

        public f() {
            this.f143262a = 0;
            this.f143263b = null;
            this.f143264c = null;
            this.f143265d = null;
            this.f143266e = null;
            this.f143267f = null;
            this.f143268g = false;
            this.f143269h = false;
            this.f143270i = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: r70.b$g */
    public interface g {
        /* renamed from: a */
        boolean mo160278a(AbstractC37394d abstractC37394d, float f11, int i11, boolean z11);
    }

    /* renamed from: a */
    public void m160280a(boolean z11) {
        this.f143234a = z11 ? new b() : new c();
        this.f143235b = z11 ? new b() : new c();
        if (this.f143236c == null) {
            this.f143236c = new d();
        }
        if (this.f143237d == null) {
            this.f143237d = new b();
        }
    }

    /* renamed from: b */
    public void m160281b() {
        e eVar = this.f143234a;
        if (eVar != null) {
            eVar.clear();
        }
        e eVar2 = this.f143235b;
        if (eVar2 != null) {
            eVar2.clear();
        }
        e eVar3 = this.f143236c;
        if (eVar3 != null) {
            eVar3.clear();
        }
        e eVar4 = this.f143237d;
        if (eVar4 != null) {
            eVar4.clear();
        }
    }

    public C39482b(boolean z11) {
        m160280a(z11);
    }

    /* renamed from: c */
    public void m160282c(AbstractC37394d abstractC37394d, InterfaceC37404n interfaceC37404n, g gVar) {
        int iMo153642n = abstractC37394d.mo153642n();
        if (iMo153642n != 1) {
            if (iMo153642n != 4) {
                if (iMo153642n != 5) {
                    if (iMo153642n != 6) {
                        if (iMo153642n != 7) {
                            return;
                        }
                        abstractC37394d.mo153619A(interfaceC37404n, 0.0f, 0.0f);
                        return;
                    }
                    this.f143235b.mo160284a(abstractC37394d, interfaceC37404n, gVar);
                    return;
                }
                this.f143236c.mo160284a(abstractC37394d, interfaceC37404n, gVar);
                return;
            }
            this.f143237d.mo160284a(abstractC37394d, interfaceC37404n, gVar);
            return;
        }
        this.f143234a.mo160284a(abstractC37394d, interfaceC37404n, gVar);
    }

    /* renamed from: d */
    public void m160283d() {
        m160281b();
    }
}
