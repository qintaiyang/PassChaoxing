package master.flame.danmaku.controller;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import l70.AbstractC37392b;
import l70.AbstractC37394d;
import l70.C37396f;
import l70.InterfaceC37401k;
import l70.InterfaceC37403m;
import l70.InterfaceC37405o;
import m70.C37690b;
import m70.C37691c;
import m70.C37692d;
import m70.C37694f;
import master.flame.danmaku.controller.InterfaceC37711h;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import n70.C37889e;
import n70.InterfaceC37886b;
import q70.InterfaceC39239a;
import s70.C40023a;
import s70.C40025c;
import tv.cjump.jni.NativeBitmapFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: master.flame.danmaku.controller.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37704a extends C37708e {

    /* renamed from: D */
    public static final int f138851D = 3;

    /* renamed from: E */
    public static final /* synthetic */ boolean f138852E = false;

    /* renamed from: A */
    public C37396f f138853A;

    /* renamed from: B */
    public final Object f138854B;

    /* renamed from: C */
    public int f138855C;

    /* renamed from: y */
    public int f138856y;

    /* renamed from: z */
    public b f138857z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: master.flame.danmaku.controller.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C37704a.this.f138950g.mo154978d();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.controller.a$b */
    public class b implements InterfaceC37401k {

        /* renamed from: k */
        public static final String f138858k = "CacheManager";

        /* renamed from: l */
        public static final byte f138859l = 0;

        /* renamed from: m */
        public static final byte f138860m = 1;

        /* renamed from: n */
        public static final byte f138861n = 2;

        /* renamed from: a */
        public HandlerThread f138862a;

        /* renamed from: b */
        public C37691c f138863b = new C37691c();

        /* renamed from: c */
        public C37694f f138864c;

        /* renamed from: d */
        public InterfaceC37886b<C37692d> f138865d;

        /* renamed from: e */
        public int f138866e;

        /* renamed from: f */
        public int f138867f;

        /* renamed from: g */
        public int f138868g;

        /* renamed from: h */
        public f f138869h;

        /* renamed from: i */
        public boolean f138870i;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: master.flame.danmaku.controller.a$b$a */
        public class a extends InterfaceC37403m.c<AbstractC37394d> {
            public a() {
            }

            @Override // l70.InterfaceC37403m.b
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public int mo63776a(AbstractC37394d abstractC37394d) {
                b.this.m154926t(true, abstractC37394d, null);
                return 0;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: master.flame.danmaku.controller.a$b$b, reason: collision with other inner class name */
        public class C42273b extends InterfaceC37403m.c<AbstractC37394d> {
            public C42273b() {
            }

            @Override // l70.InterfaceC37403m.b
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public int mo63776a(AbstractC37394d abstractC37394d) {
                if (abstractC37394d.m153649u()) {
                    b.this.m154926t(true, abstractC37394d, null);
                    return 2;
                }
                return 0;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: master.flame.danmaku.controller.a$b$c */
        public class c extends InterfaceC37403m.c<AbstractC37394d> {
            public c() {
            }

            @Override // l70.InterfaceC37403m.b
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public int mo63776a(AbstractC37394d abstractC37394d) {
                if (!abstractC37394d.m153653y()) {
                    return 1;
                }
                InterfaceC37405o<?> interfaceC37405o = abstractC37394d.f138020y;
                if (C37704a.this.f138946c.f138985B.f138789c == -1 && interfaceC37405o != null && !interfaceC37405o.hasReferences() && interfaceC37405o.size() / C37704a.this.f138856y < C37704a.this.f138946c.f138985B.f138790d) {
                    return 0;
                }
                if (!b.this.f138870i) {
                    synchronized (C37704a.this.f138854B) {
                        try {
                            try {
                                C37704a.this.f138854B.wait(30L);
                            } catch (InterruptedException e11) {
                                e11.printStackTrace();
                                return 1;
                            }
                        } finally {
                        }
                    }
                }
                b.this.m154926t(false, abstractC37394d, null);
                return 2;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: master.flame.danmaku.controller.a$b$d */
        public class d extends InterfaceC37403m.b<AbstractC37394d, AbstractC37394d> {

            /* renamed from: e */
            public int f138875e = 0;

            /* renamed from: f */
            public AbstractC37394d f138876f;

            /* renamed from: g */
            public final /* synthetic */ int f138877g;

            /* renamed from: h */
            public final /* synthetic */ AbstractC37394d f138878h;

            /* renamed from: i */
            public final /* synthetic */ boolean f138879i;

            /* renamed from: j */
            public final /* synthetic */ int f138880j;

            public d(int i11, AbstractC37394d abstractC37394d, boolean z11, int i12) {
                this.f138877g = i11;
                this.f138878h = abstractC37394d;
                this.f138879i = z11;
                this.f138880j = i12;
            }

            @Override // l70.InterfaceC37403m.b
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public int mo63776a(AbstractC37394d abstractC37394d) {
                int i11 = this.f138875e;
                this.f138875e = i11 + 1;
                if (i11 >= this.f138877g) {
                    return 1;
                }
                InterfaceC37405o<?> interfaceC37405oM153633e = abstractC37394d.m153633e();
                if (interfaceC37405oM153633e != null && interfaceC37405oM153633e.get() != null) {
                    float f11 = abstractC37394d.f138011p;
                    AbstractC37394d abstractC37394d2 = this.f138878h;
                    if (f11 == abstractC37394d2.f138011p && abstractC37394d.f138012q == abstractC37394d2.f138012q && abstractC37394d.f138006k == abstractC37394d2.f138006k && abstractC37394d.f138008m == abstractC37394d2.f138008m && abstractC37394d.f138002g == abstractC37394d2.f138002g && abstractC37394d.f137998c.equals(abstractC37394d2.f137998c) && abstractC37394d.f138001f == this.f138878h.f138001f) {
                        this.f138876f = abstractC37394d;
                        return 1;
                    }
                    if (this.f138879i) {
                        return 0;
                    }
                    if (!abstractC37394d.m153653y()) {
                        return 1;
                    }
                    if (interfaceC37405oM153633e.hasReferences()) {
                        return 0;
                    }
                    float fMo153705a = interfaceC37405oM153633e.mo153705a() - this.f138878h.f138011p;
                    float fMo153706b = interfaceC37405oM153633e.mo153706b() - this.f138878h.f138012q;
                    if (fMo153705a >= 0.0f) {
                        int i12 = this.f138880j;
                        if (fMo153705a <= i12 && fMo153706b >= 0.0f && fMo153706b <= i12) {
                            this.f138876f = abstractC37394d;
                            return 1;
                        }
                    }
                }
                return 0;
            }

            @Override // l70.InterfaceC37403m.b
            /* renamed from: f, reason: merged with bridge method [inline-methods] */
            public AbstractC37394d mo153684d() {
                return this.f138876f;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: master.flame.danmaku.controller.a$b$e */
        public class e extends InterfaceC37403m.c<AbstractC37394d> {

            /* renamed from: e */
            public final /* synthetic */ int f138882e;

            /* renamed from: f */
            public final /* synthetic */ boolean f138883f;

            public e(int i11, boolean z11) {
                this.f138882e = i11;
                this.f138883f = z11;
            }

            @Override // l70.InterfaceC37403m.b
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public int mo63776a(AbstractC37394d abstractC37394d) {
                if (b.this.f138870i || b.this.f138867f + this.f138882e <= b.this.f138866e) {
                    return 1;
                }
                if (!abstractC37394d.m153653y() && !abstractC37394d.m153644p()) {
                    return this.f138883f ? 1 : 0;
                }
                b.this.m154926t(false, abstractC37394d, null);
                return 2;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: master.flame.danmaku.controller.a$b$f */
        public class f extends Handler {
            public static final int ADD_DANMAKU = 2;
            public static final int BUILD_CACHES = 3;
            public static final int CLEAR_ALL_CACHES = 7;
            public static final int CLEAR_OUTSIDE_CACHES = 8;
            public static final int CLEAR_OUTSIDE_CACHES_AND_RESET = 9;
            public static final int CLEAR_TIMEOUT_CACHES = 4;
            public static final int DISABLE_CANCEL_FLAG = 18;
            public static final int DISPATCH_ACTIONS = 16;
            private static final int PREPARE = 1;
            public static final int QUIT = 6;
            public static final int REBUILD_CACHE = 17;
            public static final int SEEK = 5;
            private boolean mCancelFlag;
            private boolean mIsPlayerPause;
            private boolean mPause;
            private boolean mSeekedFlag;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: master.flame.danmaku.controller.a$b$f$a */
            public class a extends InterfaceC37403m.c<AbstractC37394d> {
                public a() {
                }

                @Override // l70.InterfaceC37403m.b
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                public int mo63776a(AbstractC37394d abstractC37394d) {
                    AbstractC37394d abstractC37394d2;
                    if (f.this.mPause || f.this.mCancelFlag) {
                        return 1;
                    }
                    if (abstractC37394d.m153643o()) {
                        abstractC37394d2 = abstractC37394d;
                    } else {
                        DanmakuContext danmakuContext = C37704a.this.f138946c;
                        abstractC37394d2 = abstractC37394d;
                        danmakuContext.f139013z.m154942b(abstractC37394d2, 0, 0, null, true, danmakuContext);
                    }
                    if (abstractC37394d2.m153644p()) {
                        return 0;
                    }
                    if (!abstractC37394d2.m153647s()) {
                        abstractC37394d2.mo153620B(C37704a.this.f138947d, true);
                    }
                    if (!abstractC37394d2.m153651w()) {
                        abstractC37394d2.m153621C(C37704a.this.f138947d, true);
                    }
                    return 0;
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: master.flame.danmaku.controller.a$b$f$b, reason: collision with other inner class name */
            public class C42274b extends InterfaceC37403m.c<AbstractC37394d> {

                /* renamed from: e */
                public int f138886e = 0;

                /* renamed from: f */
                public int f138887f = 0;

                /* renamed from: g */
                public final /* synthetic */ AbstractC37394d f138888g;

                /* renamed from: h */
                public final /* synthetic */ boolean f138889h;

                /* renamed from: i */
                public final /* synthetic */ int f138890i;

                /* renamed from: j */
                public final /* synthetic */ long f138891j;

                /* renamed from: k */
                public final /* synthetic */ long f138892k;

                /* renamed from: l */
                public final /* synthetic */ long f138893l;

                public C42274b(AbstractC37394d abstractC37394d, boolean z11, int i11, long j11, long j12, long j13) {
                    this.f138888g = abstractC37394d;
                    this.f138889h = z11;
                    this.f138890i = i11;
                    this.f138891j = j11;
                    this.f138892k = j12;
                    this.f138893l = j13;
                }

                @Override // l70.InterfaceC37403m.b
                /* renamed from: e, reason: merged with bridge method [inline-methods] */
                public int mo63776a(AbstractC37394d abstractC37394d) {
                    AbstractC37394d abstractC37394d2;
                    if (f.this.mPause || f.this.mCancelFlag || this.f138888g.m153630b() < C37704a.this.f138952i.f138022a) {
                        return 1;
                    }
                    InterfaceC37405o<?> interfaceC37405oM153633e = abstractC37394d.m153633e();
                    if (interfaceC37405oM153633e != null && interfaceC37405oM153633e.get() != null) {
                        return 0;
                    }
                    if (!this.f138889h && (abstractC37394d.m153653y() || !abstractC37394d.m153649u())) {
                        return 0;
                    }
                    if (abstractC37394d.m153643o()) {
                        abstractC37394d2 = abstractC37394d;
                    } else {
                        DanmakuContext danmakuContext = C37704a.this.f138946c;
                        abstractC37394d2 = abstractC37394d;
                        danmakuContext.f139013z.m154942b(abstractC37394d2, this.f138886e, this.f138890i, null, true, danmakuContext);
                    }
                    if (abstractC37394d2.f138010o == 0 && abstractC37394d2.m153644p()) {
                        return 0;
                    }
                    if (abstractC37394d2.mo153642n() == 1) {
                        int iM153630b = (int) ((abstractC37394d2.m153630b() - this.f138891j) / C37704a.this.f138946c.f138984A.f138806e);
                        if (this.f138887f == iM153630b) {
                            this.f138886e++;
                        } else {
                            this.f138886e = 0;
                            this.f138887f = iM153630b;
                        }
                    }
                    if (!this.f138889h && !f.this.mIsPlayerPause) {
                        try {
                            synchronized (C37704a.this.f138854B) {
                                C37704a.this.f138854B.wait(this.f138892k);
                            }
                        } catch (InterruptedException e11) {
                            e11.printStackTrace();
                            return 1;
                        }
                    }
                    f.this.buildCache(abstractC37394d2, false);
                    if (!this.f138889h) {
                        long jM162717b = C40025c.m162717b() - this.f138893l;
                        C37690b c37690b = C37704a.this.f138946c.f138984A;
                        if (jM162717b >= r11.f138868g * C37690b.f138798p) {
                            return 1;
                        }
                    }
                    return 0;
                }
            }

            public void begin() {
                sendEmptyMessage(1);
                sendEmptyMessageDelayed(4, C37704a.this.f138946c.f138984A.f138806e);
            }

            public void pause() {
                this.mPause = true;
                sendEmptyMessage(6);
            }

            public void requestBuildCacheAndDraw(long j11) {
                removeMessages(3);
                this.mSeekedFlag = true;
                sendEmptyMessage(18);
                C37704a.this.f138853A.m153657c(C37704a.this.f138952i.f138022a + j11);
                sendEmptyMessage(3);
            }

            public void requestCancelCaching() {
                this.mCancelFlag = true;
            }

            public f(Looper looper) {
                super(looper);
            }

            private long dispatchAction() {
                long j11 = C37704a.this.f138853A.f138022a;
                b bVar = b.this;
                C37704a c37704a = C37704a.this;
                long j12 = c37704a.f138952i.f138022a;
                DanmakuContext danmakuContext = c37704a.f138946c;
                if (j11 <= j12 - danmakuContext.f138984A.f138806e) {
                    if (danmakuContext.f138985B.f138789c != -1) {
                        bVar.m154928v();
                    }
                    C37704a.this.f138853A.m153657c(C37704a.this.f138952i.f138022a);
                    sendEmptyMessage(3);
                    return 0L;
                }
                float fM154931y = bVar.m154931y();
                AbstractC37394d abstractC37394dFirst = b.this.f138863b.first();
                long jM153630b = abstractC37394dFirst != null ? abstractC37394dFirst.m153630b() - C37704a.this.f138952i.f138022a : 0L;
                C37704a c37704a2 = C37704a.this;
                long j13 = c37704a2.f138946c.f138984A.f138806e;
                long j14 = 2 * j13;
                if (fM154931y < 0.6f && jM153630b > j13) {
                    c37704a2.f138853A.m153657c(C37704a.this.f138952i.f138022a);
                    removeMessages(3);
                    sendEmptyMessage(3);
                    return 0L;
                }
                if (fM154931y > 0.4f && jM153630b < (-j14)) {
                    removeMessages(4);
                    sendEmptyMessage(4);
                    return 0L;
                }
                if (fM154931y >= 0.9f) {
                    return 0L;
                }
                long j15 = c37704a2.f138853A.f138022a - C37704a.this.f138952i.f138022a;
                if (abstractC37394dFirst != null && abstractC37394dFirst.m153653y()) {
                    C37704a c37704a3 = C37704a.this;
                    if (j15 < (-c37704a3.f138946c.f138984A.f138806e)) {
                        c37704a3.f138853A.m153657c(C37704a.this.f138952i.f138022a);
                        sendEmptyMessage(8);
                        sendEmptyMessage(3);
                        return 0L;
                    }
                }
                if (j15 > j14) {
                    return 0L;
                }
                removeMessages(3);
                sendEmptyMessage(3);
                return 0L;
            }

            private void preMeasure() {
                InterfaceC37403m interfaceC37403mMo153678i;
                try {
                    C37704a c37704a = C37704a.this;
                    long j11 = c37704a.f138952i.f138022a;
                    long j12 = c37704a.f138946c.f138984A.f138806e;
                    interfaceC37403mMo153678i = c37704a.f138948e.mo153678i(j11 - j12, (2 * j12) + j11);
                } catch (Exception unused) {
                    interfaceC37403mMo153678i = null;
                }
                if (interfaceC37403mMo153678i == null || interfaceC37403mMo153678i.isEmpty()) {
                    return;
                }
                interfaceC37403mMo153678i.mo153679j(new a());
            }

            private long prepareCaches(boolean z11) {
                long j11;
                preMeasure();
                long j12 = 30;
                long j13 = C37704a.this.f138853A.f138022a - 30;
                long j14 = j13 + (C37704a.this.f138946c.f138984A.f138806e * r0.f138868g);
                if (j14 < C37704a.this.f138952i.f138022a) {
                    return 0L;
                }
                long jM162717b = C40025c.m162717b();
                int i11 = 0;
                InterfaceC37403m interfaceC37403mMo153678i = null;
                boolean z12 = false;
                while (true) {
                    j11 = j12;
                    try {
                        interfaceC37403mMo153678i = C37704a.this.f138948e.mo153678i(j13, j14);
                    } catch (Exception unused) {
                        C40025c.m162716a(10L);
                        z12 = true;
                    }
                    i11++;
                    if (i11 >= 3 || interfaceC37403mMo153678i != null || !z12) {
                        break;
                    }
                    j12 = j11;
                }
                if (interfaceC37403mMo153678i == null) {
                    C37704a.this.f138853A.m153657c(j14);
                    return 0L;
                }
                AbstractC37394d abstractC37394dFirst = interfaceC37403mMo153678i.first();
                AbstractC37394d abstractC37394dLast = interfaceC37403mMo153678i.last();
                if (abstractC37394dFirst == null || abstractC37394dLast == null) {
                    C37704a.this.f138853A.m153657c(j14);
                    return 0L;
                }
                long jM153630b = abstractC37394dFirst.m153630b();
                C37704a c37704a = C37704a.this;
                long j15 = jM153630b - c37704a.f138952i.f138022a;
                interfaceC37403mMo153678i.mo153679j(new C42274b(abstractC37394dLast, z11, interfaceC37403mMo153678i.size(), j13, z11 ? 0L : Math.min(100L, j15 < 0 ? j11 : ((j15 * 10) / c37704a.f138946c.f138984A.f138806e) + j11), jM162717b));
                long jM162717b2 = C40025c.m162717b() - jM162717b;
                C37704a.this.f138853A.m153657c(j14);
                return jM162717b2;
            }

            private void releaseDanmakuCache(AbstractC37394d abstractC37394d, C37692d c37692d) {
                if (c37692d == null) {
                    c37692d = (C37692d) abstractC37394d.f138020y;
                }
                abstractC37394d.f138020y = null;
                if (c37692d == null) {
                    return;
                }
                c37692d.destroy();
                b.this.f138865d.mo155875a(c37692d);
            }

            public boolean isPause() {
                return this.mPause;
            }

            public void onPlayStateChanged(boolean z11) {
                this.mIsPlayerPause = !z11;
            }

            public void resume() {
                sendEmptyMessage(18);
                this.mPause = false;
                removeMessages(16);
                sendEmptyMessage(16);
                sendEmptyMessageDelayed(4, C37704a.this.f138946c.f138984A.f138806e);
            }

            private final void addDanmakuAndBuildCache(AbstractC37394d abstractC37394d) {
                if (!abstractC37394d.m153653y()) {
                    if (abstractC37394d.m153630b() <= C37704a.this.f138853A.f138022a + C37704a.this.f138946c.f138984A.f138806e || abstractC37394d.f138021z) {
                        if (abstractC37394d.f138010o != 0 || !abstractC37394d.m153644p()) {
                            InterfaceC37405o<?> interfaceC37405oM153633e = abstractC37394d.m153633e();
                            if (interfaceC37405oM153633e == null || interfaceC37405oM153633e.get() == null) {
                                buildCache(abstractC37394d, true);
                            }
                        }
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public byte buildCache(AbstractC37394d abstractC37394d, boolean z11) {
                C37692d c37692d;
                if (!abstractC37394d.m153647s()) {
                    abstractC37394d.mo153620B(C37704a.this.f138947d, true);
                }
                C37692d c37692d2 = null;
                try {
                    b bVar = b.this;
                    AbstractC37394d abstractC37394dM154929w = bVar.m154929w(abstractC37394d, true, C37704a.this.f138946c.f138985B.f138792f);
                    if (abstractC37394dM154929w != null) {
                        c37692d = (C37692d) abstractC37394dM154929w.f138020y;
                    } else {
                        c37692d = null;
                    }
                } catch (Exception unused) {
                } catch (OutOfMemoryError unused2) {
                }
                try {
                    if (c37692d != null) {
                        c37692d.mo153710j();
                        abstractC37394d.f138020y = c37692d;
                        C37704a.this.f138857z.m154912D(abstractC37394d, 0, z11);
                        return (byte) 0;
                    }
                    b bVar2 = b.this;
                    AbstractC37394d abstractC37394dM154929w2 = bVar2.m154929w(abstractC37394d, false, C37704a.this.f138946c.f138985B.f138793g);
                    if (abstractC37394dM154929w2 != null) {
                        c37692d = (C37692d) abstractC37394dM154929w2.f138020y;
                    }
                    if (c37692d != null) {
                        abstractC37394dM154929w2.f138020y = null;
                        C37704a c37704a = C37704a.this;
                        abstractC37394d.f138020y = C40023a.m162703a(abstractC37394d, c37704a.f138947d, c37692d, c37704a.f138946c.f138985B.f138787a);
                        C37704a.this.f138857z.m154912D(abstractC37394d, 0, z11);
                        return (byte) 0;
                    }
                    int iM162708f = C40023a.m162708f((int) abstractC37394d.f138011p, (int) abstractC37394d.f138012q, C37704a.this.f138946c.f138985B.f138787a / 8);
                    if (iM162708f * 2 > C37704a.this.f138856y) {
                        return (byte) 1;
                    }
                    if (!z11 && b.this.f138867f + iM162708f > b.this.f138866e) {
                        C37704a.this.f138857z.m154923q(iM162708f, false);
                        return (byte) 1;
                    }
                    C37692d c37692d3 = (C37692d) b.this.f138865d.acquire();
                    C37704a c37704a2 = C37704a.this;
                    C37692d c37692dM162703a = C40023a.m162703a(abstractC37394d, c37704a2.f138947d, c37692d3, c37704a2.f138946c.f138985B.f138787a);
                    abstractC37394d.f138020y = c37692dM162703a;
                    boolean zM154912D = C37704a.this.f138857z.m154912D(abstractC37394d, b.this.m154919K(abstractC37394d), z11);
                    if (!zM154912D) {
                        releaseDanmakuCache(abstractC37394d, c37692dM162703a);
                    }
                    return !zM154912D ? (byte) 1 : (byte) 0;
                } catch (Exception unused3) {
                    c37692d2 = c37692d;
                    releaseDanmakuCache(abstractC37394d, c37692d2);
                    return (byte) 1;
                } catch (OutOfMemoryError unused4) {
                    c37692d2 = c37692d;
                    releaseDanmakuCache(abstractC37394d, c37692d2);
                    return (byte) 1;
                }
            }

            public boolean createCache(AbstractC37394d abstractC37394d) {
                C37692d c37692dM162703a;
                if (!abstractC37394d.m153647s()) {
                    abstractC37394d.mo153620B(C37704a.this.f138947d, true);
                }
                try {
                    c37692dM162703a = (C37692d) b.this.f138865d.acquire();
                    try {
                        C37704a c37704a = C37704a.this;
                        c37692dM162703a = C40023a.m162703a(abstractC37394d, c37704a.f138947d, c37692dM162703a, c37704a.f138946c.f138985B.f138787a);
                        abstractC37394d.f138020y = c37692dM162703a;
                        return true;
                    } catch (Exception unused) {
                        if (c37692dM162703a != null) {
                            b.this.f138865d.mo155875a(c37692dM162703a);
                        }
                        abstractC37394d.f138020y = null;
                        return false;
                    } catch (OutOfMemoryError unused2) {
                        if (c37692dM162703a != null) {
                            b.this.f138865d.mo155875a(c37692dM162703a);
                        }
                        abstractC37394d.f138020y = null;
                        return false;
                    }
                } catch (Exception unused3) {
                    c37692dM162703a = null;
                } catch (OutOfMemoryError unused4) {
                    c37692dM162703a = null;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:39:0x0129  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x019b  */
            @Override // android.os.Handler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void handleMessage(Message message) {
                boolean z11;
                long jDispatchAction;
                NBSRunnableInstrumentation.preRunMethod(this);
                int i11 = message.what;
                switch (i11) {
                    case 1:
                        b.this.m154928v();
                        for (int i12 = 0; i12 < 300; i12++) {
                            b.this.f138865d.mo155875a(new C37692d());
                        }
                        jDispatchAction = dispatchAction();
                        if (jDispatchAction <= 0) {
                            jDispatchAction = C37704a.this.f138946c.f138984A.f138806e / 2;
                        }
                        sendEmptyMessageDelayed(16, jDispatchAction);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        break;
                    case 2:
                        addDanmakuAndBuildCache((AbstractC37394d) message.obj);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        break;
                    case 3:
                        removeMessages(3);
                        C37704a c37704a = C37704a.this;
                        if ((c37704a.f138950g != null && !c37704a.f138957n) || this.mSeekedFlag) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        prepareCaches(z11);
                        if (z11) {
                            this.mSeekedFlag = false;
                        }
                        C37704a c37704a2 = C37704a.this;
                        InterfaceC37711h.a aVar = c37704a2.f138950g;
                        if (aVar != null && !c37704a2.f138957n) {
                            aVar.mo154979e();
                            C37704a.this.f138957n = true;
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        break;
                    case 4:
                        b.this.m154924r();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        break;
                    case 5:
                        Long l11 = (Long) message.obj;
                        if (l11 != null) {
                            long jLongValue = l11.longValue();
                            long j11 = C37704a.this.f138853A.f138022a;
                            C37704a.this.f138853A.m153657c(jLongValue);
                            this.mSeekedFlag = true;
                            long jM154930x = b.this.m154930x();
                            if (jLongValue <= j11) {
                                long j12 = jM154930x - jLongValue;
                                b bVar = b.this;
                                if (j12 > C37704a.this.f138946c.f138984A.f138806e) {
                                    b.this.m154928v();
                                } else {
                                    bVar.m154924r();
                                }
                                prepareCaches(true);
                                resume();
                            }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        break;
                    case 6:
                        removeCallbacksAndMessages(null);
                        this.mPause = true;
                        b.this.m154927u();
                        b.this.m154922p();
                        getLooper().quit();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        break;
                    case 7:
                        b.this.m154927u();
                        C37396f c37396f = C37704a.this.f138853A;
                        C37704a c37704a3 = C37704a.this;
                        c37396f.m153657c(c37704a3.f138952i.f138022a - c37704a3.f138946c.f138984A.f138806e);
                        this.mSeekedFlag = true;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        break;
                    case 8:
                        b.this.m154928v();
                        C37704a.this.f138853A.m153657c(C37704a.this.f138952i.f138022a);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        break;
                    case 9:
                        b.this.m154928v();
                        C37704a.this.f138853A.m153657c(C37704a.this.f138952i.f138022a);
                        C37704a.this.mo154989j();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        break;
                    default:
                        switch (i11) {
                            case 16:
                                jDispatchAction = dispatchAction();
                                if (jDispatchAction <= 0) {
                                }
                                sendEmptyMessageDelayed(16, jDispatchAction);
                                break;
                            case 17:
                                AbstractC37394d abstractC37394d = (AbstractC37394d) message.obj;
                                if (abstractC37394d != null) {
                                    InterfaceC37405o<?> interfaceC37405oM153633e = abstractC37394d.m153633e();
                                    if ((abstractC37394d.f137993J & 1) == 0 && interfaceC37405oM153633e != null && interfaceC37405oM153633e.get() != null && !interfaceC37405oM153633e.hasReferences()) {
                                        C37704a c37704a4 = C37704a.this;
                                        abstractC37394d.f138020y = C40023a.m162703a(abstractC37394d, c37704a4.f138947d, (C37692d) abstractC37394d.f138020y, c37704a4.f138946c.f138985B.f138787a);
                                        b.this.m154912D(abstractC37394d, 0, true);
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        break;
                                    } else if (abstractC37394d.f138021z) {
                                        b.this.m154921o(abstractC37394d);
                                        createCache(abstractC37394d);
                                        break;
                                    } else {
                                        if (interfaceC37405oM153633e != null && interfaceC37405oM153633e.hasReferences()) {
                                            interfaceC37405oM153633e.destroy();
                                        }
                                        b.this.m154926t(true, abstractC37394d, null);
                                        addDanmakuAndBuildCache(abstractC37394d);
                                        break;
                                    }
                                }
                                break;
                            case 18:
                                this.mCancelFlag = false;
                                break;
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        break;
                }
            }
        }

        /* renamed from: n */
        public void m154920n() {
            this.f138870i = false;
            if (this.f138862a == null) {
                HandlerThread handlerThread = new HandlerThread("DFM Cache-Building Thread");
                this.f138862a = handlerThread;
                handlerThread.start();
            }
            if (this.f138869h == null) {
                this.f138869h = new f(this.f138862a.getLooper());
            }
            this.f138869h.begin();
        }

        /* renamed from: s */
        public void m154925s() throws InterruptedException {
            this.f138870i = true;
            synchronized (C37704a.this.f138854B) {
                C37704a.this.f138854B.notifyAll();
            }
            f fVar = this.f138869h;
            if (fVar != null) {
                fVar.pause();
                this.f138869h = null;
            }
            HandlerThread handlerThread = this.f138862a;
            if (handlerThread != null) {
                try {
                    handlerThread.join();
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
                this.f138862a.quit();
                this.f138862a = null;
            }
        }

        public b(int i11, int i12) {
            C37694f c37694f = new C37694f();
            this.f138864c = c37694f;
            this.f138865d = C37889e.m155876a(c37694f, 800);
            this.f138870i = false;
            this.f138867f = 0;
            this.f138866e = i11;
            this.f138868g = i12;
        }

        /* renamed from: A */
        public boolean m154909A() {
            return this.f138867f + BmLocated.HALF_LEFT_TOP >= this.f138866e;
        }

        /* renamed from: B */
        public void m154910B(int i11) {
            f fVar = this.f138869h;
            if (fVar != null) {
                fVar.onPlayStateChanged(i11 == 1);
            }
        }

        /* renamed from: C */
        public void m154911C(Runnable runnable) {
            f fVar = this.f138869h;
            if (fVar == null) {
                return;
            }
            fVar.post(runnable);
        }

        /* renamed from: D */
        public final boolean m154912D(AbstractC37394d abstractC37394d, int i11, boolean z11) {
            if (i11 > 0) {
                m154923q(i11, z11);
            }
            this.f138863b.mo153671b(abstractC37394d);
            this.f138867f += i11;
            return true;
        }

        /* renamed from: E */
        public void m154913E(long j11) {
            f fVar = this.f138869h;
            if (fVar != null) {
                fVar.requestBuildCacheAndDraw(j11);
            }
        }

        /* renamed from: F */
        public void m154914F() {
            f fVar = this.f138869h;
            if (fVar == null) {
                return;
            }
            fVar.removeMessages(3);
            this.f138869h.removeMessages(18);
            this.f138869h.requestCancelCaching();
            this.f138869h.removeMessages(7);
            this.f138869h.sendEmptyMessage(7);
        }

        /* renamed from: G */
        public void m154915G() {
            f fVar = this.f138869h;
            if (fVar == null) {
                return;
            }
            fVar.removeMessages(4);
            this.f138869h.sendEmptyMessage(4);
        }

        /* renamed from: H */
        public void m154916H() {
            f fVar = this.f138869h;
            if (fVar == null) {
                return;
            }
            fVar.removeMessages(9);
            this.f138869h.sendEmptyMessage(9);
        }

        /* renamed from: I */
        public void m154917I() {
            f fVar = this.f138869h;
            if (fVar != null) {
                fVar.resume();
            } else {
                m154920n();
            }
        }

        /* renamed from: J */
        public void m154918J(long j11) {
            f fVar = this.f138869h;
            if (fVar == null) {
                return;
            }
            fVar.requestCancelCaching();
            this.f138869h.removeMessages(3);
            this.f138869h.obtainMessage(5, Long.valueOf(j11)).sendToTarget();
        }

        /* renamed from: K */
        public int m154919K(AbstractC37394d abstractC37394d) {
            InterfaceC37405o<?> interfaceC37405o = abstractC37394d.f138020y;
            if (interfaceC37405o == null || interfaceC37405o.hasReferences()) {
                return 0;
            }
            return abstractC37394d.f138020y.size();
        }

        @Override // l70.InterfaceC37401k
        /* renamed from: a */
        public void mo153669a(AbstractC37394d abstractC37394d) {
            f fVar = this.f138869h;
            if (fVar != null) {
                if (!abstractC37394d.f138021z || !abstractC37394d.f137984A) {
                    fVar.obtainMessage(2, abstractC37394d).sendToTarget();
                } else {
                    if (abstractC37394d.m153653y()) {
                        return;
                    }
                    this.f138869h.createCache(abstractC37394d);
                }
            }
        }

        /* renamed from: o */
        public final long m154921o(AbstractC37394d abstractC37394d) {
            InterfaceC37405o<?> interfaceC37405o = abstractC37394d.f138020y;
            if (interfaceC37405o == null) {
                return 0L;
            }
            if (interfaceC37405o.hasReferences()) {
                interfaceC37405o.mo153707d();
                abstractC37394d.f138020y = null;
                return 0L;
            }
            long jM154919K = m154919K(abstractC37394d);
            interfaceC37405o.destroy();
            abstractC37394d.f138020y = null;
            return jM154919K;
        }

        /* renamed from: p */
        public final void m154922p() {
            while (true) {
                C37692d c37692d = (C37692d) this.f138865d.acquire();
                if (c37692d == null) {
                    return;
                } else {
                    c37692d.destroy();
                }
            }
        }

        /* renamed from: q */
        public final void m154923q(int i11, boolean z11) {
            this.f138863b.mo153679j(new e(i11, z11));
        }

        /* renamed from: r */
        public final void m154924r() {
            this.f138863b.mo153679j(new c());
        }

        /* renamed from: u */
        public final void m154927u() {
            C37691c c37691c = this.f138863b;
            if (c37691c != null) {
                c37691c.mo153679j(new a());
                this.f138863b.clear();
            }
            this.f138867f = 0;
        }

        /* renamed from: v */
        public final void m154928v() {
            C37691c c37691c = this.f138863b;
            if (c37691c != null) {
                c37691c.mo153679j(new C42273b());
            }
        }

        /* renamed from: w */
        public final AbstractC37394d m154929w(AbstractC37394d abstractC37394d, boolean z11, int i11) {
            d dVar = new d(i11, abstractC37394d, z11, (!z11 ? C37704a.this.f138947d.mo153699o() * 2 : 0) + C37704a.this.f138946c.f138985B.f138791e);
            this.f138863b.mo153679j(dVar);
            return dVar.mo153684d();
        }

        /* renamed from: x */
        public long m154930x() {
            AbstractC37394d abstractC37394dFirst;
            C37691c c37691c = this.f138863b;
            if (c37691c == null || c37691c.size() <= 0 || (abstractC37394dFirst = this.f138863b.first()) == null) {
                return 0L;
            }
            return abstractC37394dFirst.m153630b();
        }

        /* renamed from: y */
        public float m154931y() {
            int i11 = this.f138866e;
            if (i11 == 0) {
                return 0.0f;
            }
            return this.f138867f / i11;
        }

        /* renamed from: z */
        public void m154932z(AbstractC37394d abstractC37394d, boolean z11) {
            f fVar = this.f138869h;
            if (fVar != null) {
                fVar.requestCancelCaching();
                this.f138869h.obtainMessage(17, abstractC37394d).sendToTarget();
            }
        }

        /* renamed from: t */
        public void m154926t(boolean z11, AbstractC37394d abstractC37394d, AbstractC37394d abstractC37394d2) {
            InterfaceC37405o<?> interfaceC37405oM153633e = abstractC37394d.m153633e();
            if (interfaceC37405oM153633e != null) {
                long jM154921o = m154921o(abstractC37394d);
                if (abstractC37394d.m153653y()) {
                    C37704a.this.f138946c.m155064j().mo153615w().mo102399g(abstractC37394d);
                }
                if (jM154921o > 0) {
                    this.f138867f = (int) (this.f138867f - jM154921o);
                    this.f138865d.mo155875a((C37692d) interfaceC37405oM153633e);
                }
            }
        }
    }

    @Override // master.flame.danmaku.controller.C37708e, master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: c */
    public void mo154890c(AbstractC37394d abstractC37394d, boolean z11) {
        b bVar = this.f138857z;
        if (bVar == null) {
            super.mo154890c(abstractC37394d, z11);
        } else {
            bVar.m154932z(abstractC37394d, z11);
        }
    }

    @Override // master.flame.danmaku.controller.C37708e, master.flame.danmaku.controller.InterfaceC37711h
    public void prepare() {
        m154997s(this.f138949f);
        this.f138857z.m154920n();
    }

    @Override // master.flame.danmaku.controller.C37708e
    /* renamed from: r */
    public void mo154894r(C37396f c37396f) {
        this.f138952i = c37396f;
        C37396f c37396f2 = new C37396f();
        this.f138853A = c37396f2;
        c37396f2.m153657c(c37396f.f138022a);
    }

    public C37704a(C37396f c37396f, DanmakuContext danmakuContext, InterfaceC37711h.a aVar) throws NoSuchFieldException, SecurityException {
        super(c37396f, danmakuContext, aVar);
        this.f138856y = 2;
        this.f138854B = new Object();
        NativeBitmapFactory.loadLibs();
        int iMax = (int) Math.max(4194304.0f, Runtime.getRuntime().maxMemory() * danmakuContext.f138985B.f138788b);
        this.f138856y = iMax;
        b bVar = new b(iMax, 3);
        this.f138857z = bVar;
        this.f138951h.mo159671b(bVar);
    }

    @Override // master.flame.danmaku.controller.C37708e, master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: a */
    public void mo154888a(AbstractC37394d abstractC37394d) {
        super.mo154888a(abstractC37394d);
        b bVar = this.f138857z;
        if (bVar == null) {
            return;
        }
        bVar.mo153669a(abstractC37394d);
    }

    @Override // master.flame.danmaku.controller.C37708e, master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: b */
    public InterfaceC39239a.c mo154889b(AbstractC37392b abstractC37392b) {
        b bVar;
        InterfaceC39239a.c cVarMo154889b = super.mo154889b(abstractC37392b);
        synchronized (this.f138854B) {
            this.f138854B.notify();
        }
        if (cVarMo154889b != null && (bVar = this.f138857z) != null && cVarMo154889b.f142591k - cVarMo154889b.f142592l < -20) {
            bVar.m154915G();
            this.f138857z.m154913E(-this.f138946c.f138984A.f138806e);
        }
        return cVarMo154889b;
    }

    @Override // master.flame.danmaku.controller.C37708e, master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: d */
    public void mo154891d(boolean z11) {
        super.mo154891d(z11);
        b bVar = this.f138857z;
        if (bVar != null) {
            bVar.m154914F();
        }
    }

    @Override // master.flame.danmaku.controller.C37708e, master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: h */
    public void mo154892h(long j11, long j12, long j13) {
        super.mo154892h(j11, j12, j13);
        b bVar = this.f138857z;
        if (bVar != null) {
            bVar.m154918J(j12);
        }
    }

    @Override // master.flame.danmaku.controller.C37708e, master.flame.danmaku.controller.InterfaceC37711h
    /* renamed from: i */
    public void mo154893i(int i11) {
        super.mo154893i(i11);
        b bVar = this.f138857z;
        if (bVar != null) {
            bVar.m154910B(i11);
        }
    }

    @Override // master.flame.danmaku.controller.C37708e, master.flame.danmaku.controller.InterfaceC37711h
    public void quit() throws InterruptedException {
        super.quit();
        reset();
        this.f138951h.mo159671b(null);
        b bVar = this.f138857z;
        if (bVar != null) {
            bVar.m154925s();
            this.f138857z = null;
        }
        NativeBitmapFactory.releaseLibs();
    }

    @Override // master.flame.danmaku.controller.C37708e, master.flame.danmaku.controller.InterfaceC37711h
    public void seek(long j11) throws NoSuchFieldException, SecurityException {
        super.seek(j11);
        if (this.f138857z == null) {
            start();
        }
        this.f138857z.m154918J(j11);
    }

    @Override // master.flame.danmaku.controller.C37708e, master.flame.danmaku.controller.InterfaceC37711h
    public void start() throws NoSuchFieldException, SecurityException {
        super.start();
        NativeBitmapFactory.loadLibs();
        b bVar = this.f138857z;
        if (bVar == null) {
            b bVar2 = new b(this.f138856y, 3);
            this.f138857z = bVar2;
            bVar2.m154920n();
            this.f138951h.mo159671b(this.f138857z);
            return;
        }
        bVar.m154917I();
    }

    @Override // master.flame.danmaku.controller.C37708e
    /* renamed from: t */
    public boolean mo154895t(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        b bVar;
        Object obj;
        b bVar2;
        if (!super.m154996q(danmakuContext, danmakuConfigTag, objArr)) {
            if (DanmakuContext.DanmakuConfigTag.SCROLL_SPEED_FACTOR.equals(danmakuConfigTag)) {
                this.f138947d.mo153685a(this.f138946c.f138990c);
                mo154989j();
            } else if (danmakuConfigTag.isVisibilityRelatedTag()) {
                if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null && ((!(obj instanceof Boolean) || ((Boolean) obj).booleanValue()) && (bVar2 = this.f138857z) != null)) {
                    bVar2.m154913E(0L);
                }
                mo154989j();
            } else if (!DanmakuContext.DanmakuConfigTag.TRANSPARENCY.equals(danmakuConfigTag) && !DanmakuContext.DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag) && !DanmakuContext.DanmakuConfigTag.DANMAKU_STYLE.equals(danmakuConfigTag)) {
                b bVar3 = this.f138857z;
                if (bVar3 != null) {
                    bVar3.m154916H();
                    this.f138857z.m154913E(0L);
                }
            } else {
                if (DanmakuContext.DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag)) {
                    this.f138947d.mo153685a(this.f138946c.f138990c);
                }
                b bVar4 = this.f138857z;
                if (bVar4 != null) {
                    bVar4.m154914F();
                    this.f138857z.m154913E(-this.f138946c.f138984A.f138806e);
                }
            }
        }
        if (this.f138950g != null && (bVar = this.f138857z) != null) {
            bVar.m154911C(new a());
            return true;
        }
        return true;
    }

    @Override // master.flame.danmaku.controller.C37708e
    /* renamed from: u */
    public void mo154896u(AbstractC37394d abstractC37394d) {
        super.mo154896u(abstractC37394d);
        b bVar = this.f138857z;
        if (bVar != null) {
            int i11 = this.f138855C + 1;
            this.f138855C = i11;
            if (i11 > 5) {
                bVar.m154915G();
                this.f138855C = 0;
                return;
            }
            return;
        }
        InterfaceC37405o<?> interfaceC37405oM153633e = abstractC37394d.m153633e();
        if (interfaceC37405oM153633e != null) {
            if (interfaceC37405oM153633e.hasReferences()) {
                interfaceC37405oM153633e.mo153707d();
            } else {
                interfaceC37405oM153633e.destroy();
            }
            abstractC37394d.f138020y = null;
        }
    }
}
