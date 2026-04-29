package master.flame.danmaku.p765ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import l70.AbstractC37394d;
import l70.C37393c;
import l70.C37396f;
import l70.C37397g;
import l70.C37408r;
import l70.InterfaceC37403m;
import l70.InterfaceC37404n;
import m70.C37690b;
import m70.C37691c;
import master.flame.danmaku.controller.C37707d;
import master.flame.danmaku.controller.HandlerC37706c;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import o70.AbstractC38110a;
import s70.C40023a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class FakeDanmakuView extends DanmakuView implements HandlerC37706c.d {

    /* renamed from: A */
    public InterfaceC37721c f139124A;

    /* renamed from: B */
    public int f139125B;

    /* renamed from: C */
    public int f139126C;

    /* renamed from: D */
    public float f139127D;

    /* renamed from: E */
    public C37396f f139128E;

    /* renamed from: F */
    public long f139129F;

    /* renamed from: G */
    public long f139130G;

    /* renamed from: H */
    public long f139131H;

    /* renamed from: I */
    public Bitmap f139132I;

    /* renamed from: J */
    public Canvas f139133J;

    /* renamed from: K */
    public int f139134K;

    /* renamed from: L */
    public long f139135L;

    /* renamed from: y */
    public C37396f f139136y;

    /* renamed from: z */
    public boolean f139137z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: master.flame.danmaku.ui.widget.FakeDanmakuView$a */
    public class RunnableC37719a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$frameRate;

        public RunnableC37719a(int i11) {
            this.val$frameRate = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            FakeDanmakuView.this.m155159K(this.val$frameRate);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.ui.widget.FakeDanmakuView$b */
    public class C37720b extends AbstractC38110a {

        /* renamed from: k */
        public final AbstractC38110a f139138k;

        /* renamed from: l */
        public final long f139139l;

        /* renamed from: m */
        public final long f139140m;

        /* renamed from: n */
        public float f139141n;

        /* renamed from: o */
        public float f139142o;

        /* renamed from: p */
        public int f139143p;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: master.flame.danmaku.ui.widget.FakeDanmakuView$b$a */
        public class a extends InterfaceC37403m.b<AbstractC37394d, Object> {

            /* renamed from: e */
            public final /* synthetic */ InterfaceC37403m f139145e;

            public a(InterfaceC37403m interfaceC37403m) {
                this.f139145e = interfaceC37403m;
            }

            @Override // l70.InterfaceC37403m.b
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public int mo63776a(AbstractC37394d abstractC37394d) {
                long jM153639k = abstractC37394d.m153639k();
                if (jM153639k < C37720b.this.f139139l) {
                    return 0;
                }
                if (jM153639k > C37720b.this.f139140m) {
                    return 1;
                }
                AbstractC37394d abstractC37394dM154795f = C37720b.this.f140701i.f138984A.m154795f(abstractC37394d.mo153642n(), C37720b.this.f140701i);
                if (abstractC37394dM154795f != null) {
                    abstractC37394dM154795f.m153625G(abstractC37394d.m153639k());
                    C40023a.m162707e(abstractC37394dM154795f, abstractC37394d.f137998c);
                    abstractC37394dM154795f.f138007l = abstractC37394d.f138007l;
                    abstractC37394dM154795f.f138002g = abstractC37394d.f138002g;
                    abstractC37394dM154795f.f138005j = abstractC37394d.f138005j;
                    if (abstractC37394d instanceof C37408r) {
                        C37408r c37408r = (C37408r) abstractC37394d;
                        abstractC37394dM154795f.f138014s = abstractC37394d.f138014s;
                        abstractC37394dM154795f.f138013r = new C37397g(c37408r.m153634f());
                        abstractC37394dM154795f.f138003h = c37408r.f138075l0;
                        abstractC37394dM154795f.f138004i = c37408r.f138004i;
                        ((C37408r) abstractC37394dM154795f).f138069f0 = c37408r.f138069f0;
                        C37720b.this.f140701i.f138984A.m154797i(abstractC37394dM154795f, c37408r.f138061X, c37408r.f138062Y, c37408r.f138063Z, c37408r.f138064a0, c37408r.f138067d0, c37408r.f138068e0, C37720b.this.f139141n, C37720b.this.f139142o);
                        C37720b.this.f140701i.f138984A.m154796g(abstractC37394dM154795f, c37408r.f138070g0, c37408r.f138071h0, abstractC37394dM154795f.m153634f());
                        return 0;
                    }
                    abstractC37394dM154795f.m153627I(C37720b.this.f140694b);
                    abstractC37394dM154795f.f137990G = abstractC37394d.f137990G;
                    abstractC37394dM154795f.f137991H = abstractC37394d.f137991H;
                    abstractC37394dM154795f.f137992I = C37720b.this.f140701i.f139012y;
                    synchronized (this.f139145e.mo153673d()) {
                        this.f139145e.mo153671b(abstractC37394dM154795f);
                    }
                }
                return 0;
            }
        }

        public C37720b(AbstractC38110a abstractC38110a, long j11, long j12) {
            this.f139138k = abstractC38110a;
            this.f139139l = j11;
            this.f139140m = j12;
        }

        @Override // o70.AbstractC38110a
        /* renamed from: d */
        public float mo155172d() {
            return (this.f140701i.f138984A.f138806e * 1.1f) / ((this.f139143p * C37690b.f138798p) / 682.0f);
        }

        @Override // o70.AbstractC38110a
        /* renamed from: f */
        public InterfaceC37403m mo64728f() {
            InterfaceC37403m interfaceC37403mM156860a;
            C37691c c37691c = new C37691c();
            try {
                interfaceC37403mM156860a = this.f139138k.m156860a().mo153678i(this.f139139l, this.f139140m);
            } catch (Exception unused) {
                interfaceC37403mM156860a = this.f139138k.m156860a();
            }
            if (interfaceC37403mM156860a == null) {
                return c37691c;
            }
            interfaceC37403mM156860a.mo153679j(new a(c37691c));
            return c37691c;
        }

        @Override // o70.AbstractC38110a
        /* renamed from: j */
        public AbstractC38110a mo155173j(InterfaceC37404n interfaceC37404n) {
            super.mo155173j(interfaceC37404n);
            this.f139141n = this.f140695c / this.f139138k.m156861b().getWidth();
            this.f139142o = this.f140696d / this.f139138k.m156861b().getHeight();
            if (this.f139143p <= 1) {
                this.f139143p = interfaceC37404n.getWidth();
            }
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.ui.widget.FakeDanmakuView$c */
    public interface InterfaceC37721c {
        /* renamed from: a */
        void m155175a(int i11, String str);

        /* renamed from: b */
        void m155176b(long j11);

        /* renamed from: c */
        void m155177c(long j11, Bitmap bitmap);

        /* renamed from: d */
        void m155178d(DanmakuContext danmakuContext);
    }

    public FakeDanmakuView(Context context) {
        super(context);
        this.f139125B = 0;
        this.f139126C = 0;
        this.f139127D = 1.0f;
        this.f139130G = 16L;
        this.f139134K = 0;
        this.f139135L = 0L;
    }

    @Override // master.flame.danmaku.p765ui.widget.DanmakuView, android.view.View, master.flame.danmaku.controller.InterfaceC37709f
    public boolean isShown() {
        return true;
    }

    @Override // master.flame.danmaku.p765ui.widget.DanmakuView, master.flame.danmaku.controller.InterfaceC37710g
    /* renamed from: n */
    public boolean mo155024n() {
        return true;
    }

    @Override // master.flame.danmaku.p765ui.widget.DanmakuView, master.flame.danmaku.controller.InterfaceC37709f
    public void release() {
        this.f139137z = true;
        super.release();
        this.f139132I = null;
    }

    /* renamed from: K */
    public void m155159K(int i11) {
        int i12 = this.f139134K;
        this.f139134K = i12 + 1;
        if (i12 > 5) {
            release();
            InterfaceC37721c interfaceC37721c = this.f139124A;
            if (interfaceC37721c != null) {
                interfaceC37721c.m155175a(100, "not prepared");
                return;
            }
            return;
        }
        if (!mo155015k()) {
            HandlerC37706c handlerC37706c = this.f139105c;
            if (handlerC37706c == null) {
                return;
            }
            handlerC37706c.postDelayed(new RunnableC37719a(i11), 1000L);
            return;
        }
        this.f139130G = 1000 / i11;
        setCallback(this);
        long jMax = Math.max(0L, this.f139135L - ((getConfig().f138984A.f138806e * 3) / 2));
        this.f139128E = new C37396f(jMax);
        mo155007b(jMax);
    }

    /* renamed from: L */
    public void m155160L(int i11, int i12) {
        this.f139132I = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        this.f139133J = new Canvas(this.f139132I);
    }

    /* renamed from: M */
    public void m155161M(long j11, long j12) {
        this.f139135L = j11;
        this.f139129F = Math.max(0L, j11 - 30000);
        this.f139131H = j12;
    }

    @Override // master.flame.danmaku.p765ui.widget.DanmakuView, master.flame.danmaku.controller.InterfaceC37710g
    public int getViewHeight() {
        return this.f139126C;
    }

    @Override // master.flame.danmaku.p765ui.widget.DanmakuView, master.flame.danmaku.controller.InterfaceC37710g
    public int getViewWidth() {
        return this.f139125B;
    }

    @Override // master.flame.danmaku.p765ui.widget.DanmakuView, master.flame.danmaku.controller.InterfaceC37710g
    /* renamed from: i */
    public long mo155023i() {
        Canvas canvas;
        Bitmap bitmapCreateScaledBitmap;
        C37396f c37396f;
        boolean z11;
        if (this.f139137z || (canvas = this.f139133J) == null || (bitmapCreateScaledBitmap = this.f139132I) == null || bitmapCreateScaledBitmap.isRecycled()) {
            return 0L;
        }
        bitmapCreateScaledBitmap.eraseColor(0);
        if (this.f139121s) {
            C37707d.m154980a(canvas);
            this.f139121s = false;
        } else if (this.f139105c != null) {
            this.f139105c.draw(canvas);
        }
        InterfaceC37721c interfaceC37721c = this.f139124A;
        if (interfaceC37721c != null) {
            long j11 = this.f139128E.f138022a;
            try {
                try {
                    if (j11 >= this.f139135L - this.f139130G) {
                        float f11 = this.f139127D;
                        if (f11 == 1.0f) {
                            z11 = false;
                        } else {
                            z11 = true;
                            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, (int) (this.f139125B * f11), (int) (this.f139126C * f11), true);
                        }
                        interfaceC37721c.m155177c(j11, bitmapCreateScaledBitmap);
                        if (z11) {
                            bitmapCreateScaledBitmap.recycle();
                        }
                    }
                } catch (Exception e11) {
                    release();
                    interfaceC37721c.m155175a(101, e11.getMessage());
                    if (j11 >= this.f139131H) {
                        release();
                        c37396f = this.f139136y;
                        if (c37396f != null) {
                        }
                    }
                }
                if (j11 >= this.f139131H) {
                    release();
                    c37396f = this.f139136y;
                    if (c37396f != null) {
                        c37396f.m153657c(this.f139131H);
                    }
                    interfaceC37721c.m155176b(j11);
                }
            } catch (Throwable th2) {
                if (j11 >= this.f139131H) {
                    release();
                    C37396f c37396f2 = this.f139136y;
                    if (c37396f2 != null) {
                        c37396f2.m153657c(this.f139131H);
                    }
                    interfaceC37721c.m155176b(j11);
                }
                throw th2;
            }
        }
        this.f139118p = false;
        return 2L;
    }

    @Override // master.flame.danmaku.controller.HandlerC37706c.d
    /* renamed from: o */
    public void mo64748o(C37396f c37396f) {
        this.f139136y = c37396f;
        c37396f.m153657c(this.f139128E.f138022a);
        this.f139128E.m153655a(this.f139130G);
        c37396f.m153655a(this.f139130G);
    }

    @Override // master.flame.danmaku.p765ui.widget.DanmakuView, master.flame.danmaku.controller.InterfaceC37709f
    /* renamed from: p */
    public void mo155018p(AbstractC38110a abstractC38110a, DanmakuContext danmakuContext) {
        C37720b c37720b = new C37720b(abstractC38110a, this.f139129F, this.f139131H);
        try {
            DanmakuContext danmakuContext2 = (DanmakuContext) danmakuContext.clone();
            danmakuContext2.m155027B();
            int i11 = C37393c.f137971a;
            danmakuContext2.f138989b = i11;
            danmakuContext2.m155036K(danmakuContext.f138989b / i11);
            danmakuContext2.f139012y.f138035c = danmakuContext.f139012y.f138035c;
            danmakuContext2.m155035J(null);
            danmakuContext2.m155059d0();
            danmakuContext2.f139012y.m153662b();
            danmakuContext = danmakuContext2;
        } catch (CloneNotSupportedException e11) {
            e11.printStackTrace();
        }
        danmakuContext.f138987D = (byte) 1;
        InterfaceC37721c interfaceC37721c = this.f139124A;
        if (interfaceC37721c != null) {
            interfaceC37721c.m155178d(danmakuContext);
        }
        super.mo155018p(c37720b, danmakuContext);
        this.f139105c.setIdleSleep(false);
        this.f139105c.enableNonBlockMode(true);
    }

    public void setOnFrameAvailableListener(InterfaceC37721c interfaceC37721c) {
        this.f139124A = interfaceC37721c;
    }

    public FakeDanmakuView(Context context, int i11, int i12, float f11) {
        super(context);
        this.f139130G = 16L;
        this.f139134K = 0;
        this.f139135L = 0L;
        this.f139125B = i11;
        this.f139126C = i12;
        this.f139127D = f11;
        m155160L(i11, i12);
    }

    @Override // master.flame.danmaku.controller.HandlerC37706c.d
    /* renamed from: s */
    public void mo64749s() {
    }

    @Override // master.flame.danmaku.controller.HandlerC37706c.d
    /* renamed from: v */
    public void mo64751v() {
    }

    @Override // master.flame.danmaku.p765ui.widget.DanmakuView, android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // master.flame.danmaku.controller.HandlerC37706c.d
    /* renamed from: u */
    public void mo64750u(AbstractC37394d abstractC37394d) {
    }
}
