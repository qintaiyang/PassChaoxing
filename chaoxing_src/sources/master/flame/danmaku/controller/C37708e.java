package master.flame.danmaku.controller;

import android.graphics.Canvas;
import l70.AbstractC37392b;
import l70.AbstractC37394d;
import l70.C37396f;
import l70.InterfaceC37403m;
import m70.C37691c;
import master.flame.danmaku.controller.InterfaceC37711h;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import o70.AbstractC38110a;
import q70.InterfaceC39239a;
import r70.C39481a;
import s70.C40025c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: master.flame.danmaku.controller.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37708e implements InterfaceC37711h {

    /* renamed from: x */
    public static final /* synthetic */ boolean f138945x = false;

    /* renamed from: c */
    public final DanmakuContext f138946c;

    /* renamed from: d */
    public final AbstractC37392b f138947d;

    /* renamed from: e */
    public InterfaceC37403m f138948e;

    /* renamed from: f */
    public AbstractC38110a f138949f;

    /* renamed from: g */
    public InterfaceC37711h.a f138950g;

    /* renamed from: h */
    public final InterfaceC39239a f138951h;

    /* renamed from: i */
    public C37396f f138952i;

    /* renamed from: k */
    public boolean f138954k;

    /* renamed from: n */
    public boolean f138957n;

    /* renamed from: o */
    public long f138958o;

    /* renamed from: p */
    public long f138959p;

    /* renamed from: q */
    public int f138960q;

    /* renamed from: r */
    public boolean f138961r;

    /* renamed from: s */
    public AbstractC37394d f138962s;

    /* renamed from: u */
    public InterfaceC37403m f138964u;

    /* renamed from: v */
    public boolean f138965v;

    /* renamed from: j */
    public InterfaceC37403m f138953j = new C37691c(4);

    /* renamed from: l */
    public long f138955l = 0;

    /* renamed from: m */
    public final InterfaceC39239a.c f138956m = new InterfaceC39239a.c();

    /* renamed from: t */
    public C37691c f138963t = new C37691c(4);

    /* renamed from: w */
    public DanmakuContext.InterfaceC37713a f138966w = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.e$a */
    public class a implements DanmakuContext.InterfaceC37713a {
        public a() {
        }

        @Override // master.flame.danmaku.danmaku.model.android.DanmakuContext.InterfaceC37713a
        /* renamed from: a */
        public boolean mo154999a(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object... objArr) {
            return C37708e.this.mo154895t(danmakuContext, danmakuConfigTag, objArr);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.e$b */
    public class b implements InterfaceC39239a.b {
        public b() {
        }

        @Override // q70.InterfaceC39239a.b
        /* renamed from: b */
        public void mo155000b(AbstractC37394d abstractC37394d) {
            InterfaceC37711h.a aVar = C37708e.this.f138950g;
            if (aVar != null) {
                aVar.mo154976b(abstractC37394d);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.e$c */
    public class c extends InterfaceC37403m.c<AbstractC37394d> {
        public c() {
        }

        @Override // l70.InterfaceC37403m.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public int mo63776a(AbstractC37394d abstractC37394d) {
            if (!abstractC37394d.f138021z) {
                return 0;
            }
            C37708e.this.mo154896u(abstractC37394d);
            return 2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.e$d */
    public class d extends InterfaceC37403m.c<AbstractC37394d> {

        /* renamed from: e */
        public long f138970e = C40025c.m162717b();

        /* renamed from: f */
        public final /* synthetic */ int f138971f;

        public d(int i11) {
            this.f138971f = i11;
        }

        @Override // l70.InterfaceC37403m.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public int mo63776a(AbstractC37394d abstractC37394d) {
            boolean zM153653y = abstractC37394d.m153653y();
            if (C40025c.m162717b() - this.f138970e > this.f138971f || !zM153653y) {
                return 1;
            }
            C37708e.this.f138948e.mo153670a(abstractC37394d);
            C37708e.this.mo154896u(abstractC37394d);
            return 2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.e$e */
    public class e extends InterfaceC37403m.c<AbstractC37394d> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC37403m f138973e;

        public e(InterfaceC37403m interfaceC37403m) {
            this.f138973e = interfaceC37403m;
        }

        @Override // l70.InterfaceC37403m.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public int mo63776a(AbstractC37394d abstractC37394d) {
            if (abstractC37394d.mo153652x() && !abstractC37394d.m153649u()) {
                this.f138973e.mo153671b(abstractC37394d);
                return 0;
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.e$f */
    public class f implements AbstractC38110a.a {
        public f() {
        }

        @Override // o70.AbstractC38110a.a
        /* renamed from: a */
        public void mo155004a(AbstractC37394d abstractC37394d) {
            InterfaceC37711h.a aVar = C37708e.this.f138950g;
            if (aVar != null) {
                aVar.mo154975a(abstractC37394d);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.e$g */
    public class g extends InterfaceC37403m.c<AbstractC37394d> {

        /* renamed from: e */
        public final /* synthetic */ long f138976e;

        public g(long j11) {
            this.f138976e = j11;
        }

        @Override // l70.InterfaceC37403m.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public int mo63776a(AbstractC37394d abstractC37394d) {
            if (abstractC37394d.m153649u()) {
                return 2;
            }
            abstractC37394d.m153626H(this.f138976e + abstractC37394d.f137997b);
            if (abstractC37394d.f137997b == 0) {
                return 2;
            }
            return 0;
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: a */
    public synchronized void mo154888a(AbstractC37394d abstractC37394d) {
        boolean zMo153671b;
        boolean zMo153671b2;
        InterfaceC37711h.a aVar;
        try {
            if (this.f138948e == null) {
                return;
            }
            if (abstractC37394d.f138021z) {
                this.f138963t.mo153671b(abstractC37394d);
                m154998v(10);
            }
            abstractC37394d.f138014s = this.f138948e.size();
            if (this.f138958o > abstractC37394d.m153630b() || abstractC37394d.m153630b() > this.f138959p) {
                zMo153671b = !abstractC37394d.f138021z;
            } else {
                synchronized (this.f138953j) {
                    zMo153671b = this.f138953j.mo153671b(abstractC37394d);
                }
            }
            synchronized (this.f138948e) {
                zMo153671b2 = this.f138948e.mo153671b(abstractC37394d);
            }
            if (!zMo153671b || !zMo153671b2) {
                this.f138959p = 0L;
                this.f138958o = 0L;
            }
            if (zMo153671b2 && (aVar = this.f138950g) != null) {
                aVar.mo154975a(abstractC37394d);
            }
            AbstractC37394d abstractC37394d2 = this.f138962s;
            if (abstractC37394d2 == null || (abstractC37394d2 != null && abstractC37394d.m153630b() > this.f138962s.m153630b())) {
                this.f138962s = abstractC37394d;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: b */
    public synchronized InterfaceC39239a.c mo154889b(AbstractC37392b abstractC37392b) {
        return m154994o(abstractC37392b, this.f138952i);
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: d */
    public synchronized void mo154891d(boolean z11) {
        InterfaceC37403m interfaceC37403m = this.f138948e;
        if (interfaceC37403m != null && !interfaceC37403m.isEmpty()) {
            synchronized (this.f138948e) {
                if (z11) {
                    this.f138948e.clear();
                } else {
                    try {
                        long j11 = this.f138952i.f138022a;
                        long j12 = this.f138946c.f138984A.f138806e;
                        InterfaceC37403m interfaceC37403mMo153678i = this.f138948e.mo153678i((j11 - j12) - 100, j11 + j12);
                        if (interfaceC37403mMo153678i != null) {
                            this.f138953j = interfaceC37403mMo153678i;
                        }
                        this.f138948e.clear();
                    } finally {
                    }
                }
            }
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: f */
    public synchronized void mo154987f() {
        InterfaceC37403m interfaceC37403m = this.f138953j;
        if (interfaceC37403m != null && !interfaceC37403m.isEmpty()) {
            synchronized (this.f138953j) {
                this.f138953j.mo153675f(new c());
            }
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: l */
    public void mo154991l() {
        this.f138954k = true;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: m */
    public void mo154992m() {
        this.f138961r = true;
    }

    /* renamed from: q */
    public boolean m154996q(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object[] objArr) {
        Boolean bool;
        if (danmakuConfigTag == null || DanmakuContext.DanmakuConfigTag.MAXIMUM_NUMS_IN_SCREEN.equals(danmakuConfigTag)) {
            return true;
        }
        if (DanmakuContext.DanmakuConfigTag.DUPLICATE_MERGING_ENABLED.equals(danmakuConfigTag)) {
            Boolean bool2 = (Boolean) objArr[0];
            if (bool2 != null) {
                if (bool2.booleanValue()) {
                    this.f138946c.f139013z.m154946f(C37705b.f138912w);
                } else {
                    this.f138946c.f139013z.m154952l(C37705b.f138912w);
                }
                return true;
            }
        } else {
            if (DanmakuContext.DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.SCROLL_SPEED_FACTOR.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.DANMAKU_MARGIN.equals(danmakuConfigTag)) {
                mo154991l();
                return false;
            }
            if (DanmakuContext.DanmakuConfigTag.MAXIMUN_LINES.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.OVERLAPPING_ENABLE.equals(danmakuConfigTag)) {
                InterfaceC39239a interfaceC39239a = this.f138951h;
                if (interfaceC39239a != null) {
                    interfaceC39239a.mo159670a(this.f138946c.m155075u() || this.f138946c.m155074t());
                }
                return true;
            }
            if (DanmakuContext.DanmakuConfigTag.ALIGN_BOTTOM.equals(danmakuConfigTag) && (bool = (Boolean) objArr[0]) != null) {
                InterfaceC39239a interfaceC39239a2 = this.f138951h;
                if (interfaceC39239a2 != null) {
                    interfaceC39239a2.mo159672c(bool.booleanValue());
                }
                return true;
            }
        }
        return false;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    public void requestRender() {
        this.f138965v = true;
    }

    /* renamed from: v */
    public synchronized void m154998v(int i11) {
        InterfaceC37403m interfaceC37403m = this.f138948e;
        if (interfaceC37403m != null && !interfaceC37403m.isEmpty() && !this.f138963t.isEmpty()) {
            this.f138963t.mo153675f(new d(i11));
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: c */
    public void mo154890c(AbstractC37394d abstractC37394d, boolean z11) {
        this.f138946c.m155064j().mo153615w().mo154831a(abstractC37394d);
        int i11 = abstractC37394d.f137993J;
        abstractC37394d.f137993J = i11 | 2;
        if (z11) {
            abstractC37394d.f138011p = -1.0f;
            abstractC37394d.f138012q = -1.0f;
            abstractC37394d.f137993J = i11 | 3;
            abstractC37394d.f138017v++;
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: e */
    public InterfaceC37403m mo154986e(long j11) {
        InterfaceC37403m interfaceC37403mMo153678i;
        long j12 = this.f138946c.f138984A.f138806e;
        long j13 = (j11 - j12) - 100;
        long j14 = j11 + j12;
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            if (i11 >= 3) {
                interfaceC37403mMo153678i = null;
                break;
            }
            try {
                interfaceC37403mMo153678i = this.f138948e.mo153678i(j13, j14);
                break;
            } catch (Exception unused) {
                i11 = i12;
            }
        }
        C37691c c37691c = new C37691c();
        if (interfaceC37403mMo153678i != null && !interfaceC37403mMo153678i.isEmpty()) {
            interfaceC37403mMo153678i.mo153675f(new e(c37691c));
        }
        return c37691c;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: h */
    public void mo154892h(long j11, long j12, long j13) {
        InterfaceC37403m interfaceC37403mM159684d = this.f138956m.m159684d();
        this.f138964u = interfaceC37403mM159684d;
        interfaceC37403mM159684d.mo153675f(new g(j13));
        this.f138955l = j12;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: i */
    public void mo154893i(int i11) {
        this.f138960q = i11;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: j */
    public void mo154989j() {
        this.f138959p = 0L;
        this.f138958o = 0L;
        this.f138961r = false;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: k */
    public void mo154990k(AbstractC38110a abstractC38110a) {
        this.f138949f = abstractC38110a;
        this.f138957n = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC39239a.c m154994o(AbstractC37392b abstractC37392b, C37396f c37396f) {
        long j11;
        if (this.f138954k) {
            this.f138951h.mo159674e();
            this.f138954k = false;
        }
        if (this.f138948e == null) {
            return null;
        }
        C37707d.m154980a((Canvas) abstractC37392b.mo153616x());
        if (this.f138961r && !this.f138965v) {
            return this.f138956m;
        }
        this.f138965v = false;
        InterfaceC39239a.c cVar = this.f138956m;
        long j12 = c37396f.f138022a;
        long j13 = this.f138946c.f138984A.f138806e;
        long j14 = (j12 - j13) - 100;
        long j15 = j13 + j12;
        InterfaceC37403m interfaceC37403mMo153674e = this.f138953j;
        long j16 = this.f138958o;
        if (j16 <= j14) {
            j11 = this.f138959p;
            if (j12 > j11) {
                interfaceC37403mMo153674e = this.f138948e.mo153674e(j14, j15);
                if (interfaceC37403mMo153674e != null) {
                    this.f138953j = interfaceC37403mMo153674e;
                }
                this.f138958o = j14;
                this.f138959p = j15;
                j11 = j15;
            } else {
                j14 = j16;
            }
        }
        InterfaceC37403m interfaceC37403m = interfaceC37403mMo153674e;
        InterfaceC37403m interfaceC37403m2 = this.f138964u;
        m154993n(cVar, interfaceC37403m2, interfaceC37403m);
        if (interfaceC37403m2 != null && !interfaceC37403m2.isEmpty()) {
            InterfaceC39239a.c cVar2 = this.f138956m;
            cVar2.f142581a = true;
            this.f138951h.mo159673d(abstractC37392b, interfaceC37403m2, 0L, cVar2);
        }
        this.f138956m.f142581a = false;
        if (interfaceC37403m == null || interfaceC37403m.isEmpty()) {
            cVar.f142596p = true;
            cVar.f142594n = j14;
            cVar.f142595o = j11;
            return cVar;
        }
        this.f138951h.mo159673d(this.f138947d, interfaceC37403m, this.f138955l, cVar);
        m154995p(cVar);
        if (cVar.f142596p) {
            AbstractC37394d abstractC37394d = this.f138962s;
            if (abstractC37394d != null && abstractC37394d.m153653y()) {
                this.f138962s = null;
                InterfaceC37711h.a aVar = this.f138950g;
                if (aVar != null) {
                    aVar.mo154977c();
                }
            }
            if (cVar.f142594n == -1) {
                cVar.f142594n = j14;
            }
            if (cVar.f142595o == -1) {
                cVar.f142595o = j11;
            }
        }
        return cVar;
    }

    /* renamed from: p */
    public final void m154995p(InterfaceC39239a.c cVar) {
        boolean z11 = cVar.f142591k == 0;
        cVar.f142596p = z11;
        if (z11) {
            cVar.f142594n = -1L;
        }
        AbstractC37394d abstractC37394d = cVar.f142585e;
        cVar.f142585e = null;
        cVar.f142595o = abstractC37394d != null ? abstractC37394d.m153630b() : -1L;
        cVar.f142593m = cVar.f142582b.m153657c(C40025c.m162717b());
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    public void prepare() {
        m154997s(this.f138949f);
        this.f138959p = 0L;
        this.f138958o = 0L;
        InterfaceC37711h.a aVar = this.f138950g;
        if (aVar != null) {
            aVar.mo154979e();
            this.f138957n = true;
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    public void quit() {
        this.f138946c.m155059d0();
        InterfaceC39239a interfaceC39239a = this.f138951h;
        if (interfaceC39239a != null) {
            interfaceC39239a.release();
        }
    }

    /* renamed from: r */
    public void mo154894r(C37396f c37396f) {
        this.f138952i = c37396f;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    public void reset() {
        if (this.f138953j != null) {
            this.f138953j = new C37691c();
        }
        InterfaceC39239a interfaceC39239a = this.f138951h;
        if (interfaceC39239a != null) {
            interfaceC39239a.clear();
        }
    }

    /* renamed from: s */
    public void m154997s(AbstractC38110a abstractC38110a) {
        this.f138948e = abstractC38110a.m156866i(this.f138946c).mo155173j(this.f138947d).m156868l(this.f138952i).m156867k(new f()).m156860a();
        this.f138946c.f139012y.m153661a();
        InterfaceC37403m interfaceC37403m = this.f138948e;
        if (interfaceC37403m != null) {
            this.f138962s = interfaceC37403m.last();
        }
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    public void start() {
        this.f138946c.m155078x(this.f138966w);
    }

    public C37708e(C37396f c37396f, DanmakuContext danmakuContext, InterfaceC37711h.a aVar) {
        boolean z11;
        if (danmakuContext != null) {
            this.f138946c = danmakuContext;
            this.f138947d = danmakuContext.m155064j();
            this.f138950g = aVar;
            C39481a c39481a = new C39481a(danmakuContext);
            this.f138951h = c39481a;
            c39481a.mo159676g(new b());
            if (!danmakuContext.m155075u() && !danmakuContext.m155074t()) {
                z11 = false;
            } else {
                z11 = true;
            }
            c39481a.mo159670a(z11);
            mo154894r(c37396f);
            if (danmakuContext.m155073s()) {
                danmakuContext.f139013z.m154946f(C37705b.f138912w);
                return;
            } else {
                danmakuContext.f139013z.m154952l(C37705b.f138912w);
                return;
            }
        }
        throw new IllegalArgumentException("context is null");
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: g */
    public void mo154988g(long j11) {
        reset();
        this.f138946c.f139012y.m153668h();
        this.f138946c.f139012y.m153664d();
        this.f138955l = j11;
    }

    /* renamed from: n */
    public final void m154993n(InterfaceC39239a.c cVar, InterfaceC37403m interfaceC37403m, InterfaceC37403m interfaceC37403m2) {
        int size;
        cVar.m159685e();
        cVar.f142582b.m153657c(C40025c.m162717b());
        int size2 = 0;
        cVar.f142583c = 0;
        if (interfaceC37403m != null) {
            size = interfaceC37403m.size();
        } else {
            size = 0;
        }
        if (interfaceC37403m2 != null) {
            size2 = interfaceC37403m2.size();
        }
        cVar.f142584d = size + size2;
    }

    @Override // master.flame.danmaku.controller.InterfaceC37711h
    public void seek(long j11) {
        AbstractC37394d abstractC37394dLast;
        reset();
        this.f138946c.f139012y.m153668h();
        this.f138946c.f139012y.m153664d();
        this.f138946c.f139012y.m153667g();
        this.f138946c.f139012y.m153666f();
        this.f138964u = new C37691c(4);
        if (j11 < 1000) {
            j11 = 0;
        }
        this.f138955l = j11;
        this.f138956m.m159685e();
        this.f138956m.f142595o = this.f138955l;
        this.f138959p = 0L;
        this.f138958o = 0L;
        InterfaceC37403m interfaceC37403m = this.f138948e;
        if (interfaceC37403m != null && (abstractC37394dLast = interfaceC37403m.last()) != null && !abstractC37394dLast.m153653y()) {
            this.f138962s = abstractC37394dLast;
        }
    }

    /* renamed from: t */
    public boolean mo154895t(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        boolean zM154996q = m154996q(danmakuContext, danmakuConfigTag, objArr);
        InterfaceC37711h.a aVar = this.f138950g;
        if (aVar != null) {
            aVar.mo154978d();
        }
        return zM154996q;
    }

    /* renamed from: u */
    public void mo154896u(AbstractC37394d abstractC37394d) {
    }
}
