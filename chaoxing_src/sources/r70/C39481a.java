package r70;

import l70.AbstractC37394d;
import l70.C37396f;
import l70.InterfaceC37401k;
import l70.InterfaceC37403m;
import l70.InterfaceC37404n;
import l70.InterfaceC37405o;
import master.flame.danmaku.controller.C37705b;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import q70.AbstractC39240b;
import q70.InterfaceC39239a;
import r70.C39482b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r70.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C39481a extends AbstractC39240b {

    /* renamed from: d */
    public C37396f f143220d;

    /* renamed from: e */
    public final DanmakuContext f143221e;

    /* renamed from: f */
    public C39482b.g f143222f;

    /* renamed from: h */
    public final C39482b f143224h;

    /* renamed from: i */
    public InterfaceC37401k f143225i;

    /* renamed from: j */
    public InterfaceC39239a.b f143226j;

    /* renamed from: g */
    public final C39482b.g f143223g = new a();

    /* renamed from: k */
    public b f143227k = new b(this, null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: r70.a$a */
    public class a implements C39482b.g {
        public a() {
        }

        @Override // r70.C39482b.g
        /* renamed from: a */
        public boolean mo160278a(AbstractC37394d abstractC37394d, float f11, int i11, boolean z11) {
            if (abstractC37394d.f138010o != 0 || !C39481a.this.f143221e.f139013z.m154943c(abstractC37394d, i11, 0, C39481a.this.f143220d, z11, C39481a.this.f143221e)) {
                return false;
            }
            abstractC37394d.m153628J(false);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: r70.a$b */
    public class b extends InterfaceC37403m.c<AbstractC37394d> {

        /* renamed from: e */
        public AbstractC37394d f143229e;

        /* renamed from: f */
        public InterfaceC37404n f143230f;

        /* renamed from: g */
        public InterfaceC39239a.c f143231g;

        /* renamed from: h */
        public long f143232h;

        public b() {
        }

        public /* synthetic */ b(C39481a c39481a, a aVar) {
            this();
        }

        @Override // l70.InterfaceC37403m.b
        /* renamed from: b */
        public void mo153682b() {
            this.f143231g.f142585e = this.f143229e;
            super.mo153682b();
        }

        @Override // l70.InterfaceC37403m.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public int mo63776a(AbstractC37394d abstractC37394d) {
            AbstractC37394d abstractC37394d2;
            this.f143229e = abstractC37394d;
            if (abstractC37394d.m153653y()) {
                this.f143230f.mo153687c(abstractC37394d);
                return this.f143231g.f142581a ? 2 : 0;
            }
            if (!this.f143231g.f142581a && abstractC37394d.m153648t()) {
                return 0;
            }
            if (abstractC37394d.m153643o()) {
                abstractC37394d2 = abstractC37394d;
            } else {
                C37705b c37705b = C39481a.this.f143221e.f139013z;
                InterfaceC39239a.c cVar = this.f143231g;
                abstractC37394d2 = abstractC37394d;
                c37705b.m154942b(abstractC37394d2, cVar.f142583c, cVar.f142584d, cVar.f142582b, false, C39481a.this.f143221e);
            }
            if (abstractC37394d2.m153630b() >= this.f143232h && (abstractC37394d2.f138010o != 0 || !abstractC37394d2.m153644p())) {
                if (abstractC37394d2.m153646r()) {
                    InterfaceC37405o<?> interfaceC37405oM153633e = abstractC37394d2.m153633e();
                    if (C39481a.this.f143225i != null && (interfaceC37405oM153633e == null || interfaceC37405oM153633e.get() == null)) {
                        C39481a.this.f143225i.mo153669a(abstractC37394d2);
                    }
                    return 1;
                }
                if (abstractC37394d2.mo153642n() == 1) {
                    this.f143231g.f142583c++;
                }
                if (!abstractC37394d2.m153647s()) {
                    abstractC37394d2.mo153620B(this.f143230f, false);
                }
                if (!abstractC37394d2.m153651w()) {
                    abstractC37394d2.m153621C(this.f143230f, false);
                }
                C39481a.this.f143224h.m160282c(abstractC37394d2, this.f143230f, C39481a.this.f143222f);
                if (!abstractC37394d2.mo153652x() || (abstractC37394d2.f137999d == null && abstractC37394d2.mo153632d() > this.f143230f.getHeight())) {
                    return 0;
                }
                int iM153629a = abstractC37394d2.m153629a(this.f143230f);
                if (iM153629a == 1) {
                    this.f143231g.f142598r++;
                } else if (iM153629a == 2) {
                    this.f143231g.f142599s++;
                    if (C39481a.this.f143225i != null) {
                        C39481a.this.f143225i.mo153669a(abstractC37394d2);
                    }
                }
                this.f143231g.m159681a(abstractC37394d2.mo153642n(), 1);
                this.f143231g.m159682b(1);
                this.f143231g.m159683c(abstractC37394d2);
                if (C39481a.this.f143226j != null && abstractC37394d2.f137994K != C39481a.this.f143221e.f139012y.f138036d) {
                    abstractC37394d2.f137994K = C39481a.this.f143221e.f139012y.f138036d;
                    C39481a.this.f143226j.mo155000b(abstractC37394d2);
                }
            }
            return 0;
        }
    }

    @Override // q70.InterfaceC39239a
    /* renamed from: f */
    public void mo159675f() {
        this.f143226j = null;
    }

    @Override // q70.InterfaceC39239a
    /* renamed from: a */
    public void mo159670a(boolean z11) {
        this.f143222f = z11 ? this.f143223g : null;
    }

    @Override // q70.InterfaceC39239a
    /* renamed from: b */
    public void mo159671b(InterfaceC37401k interfaceC37401k) {
        this.f143225i = interfaceC37401k;
    }

    @Override // q70.InterfaceC39239a
    /* renamed from: c */
    public void mo159672c(boolean z11) {
        C39482b c39482b = this.f143224h;
        if (c39482b != null) {
            c39482b.m160280a(z11);
        }
    }

    @Override // q70.InterfaceC39239a
    /* renamed from: d */
    public void mo159673d(InterfaceC37404n interfaceC37404n, InterfaceC37403m interfaceC37403m, long j11, InterfaceC39239a.c cVar) {
        this.f143220d = cVar.f142582b;
        b bVar = this.f143227k;
        bVar.f143230f = interfaceC37404n;
        bVar.f143231g = cVar;
        bVar.f143232h = j11;
        interfaceC37403m.mo153675f(bVar);
    }

    @Override // q70.InterfaceC39239a
    /* renamed from: e */
    public void mo159674e() {
        this.f143224h.m160281b();
    }

    @Override // q70.InterfaceC39239a
    /* renamed from: g */
    public void mo159676g(InterfaceC39239a.b bVar) {
        this.f143226j = bVar;
    }

    @Override // q70.InterfaceC39239a
    public void release() {
        this.f143224h.m160283d();
        this.f143221e.f139013z.m154941a();
    }

    public C39481a(DanmakuContext danmakuContext) {
        this.f143221e = danmakuContext;
        this.f143224h = new C39482b(danmakuContext.m155072r());
    }

    @Override // q70.InterfaceC39239a
    public void clear() {
        mo159674e();
        this.f143221e.f139013z.m154941a();
    }
}
