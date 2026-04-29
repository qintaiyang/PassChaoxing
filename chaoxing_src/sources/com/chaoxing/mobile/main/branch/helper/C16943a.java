package com.chaoxing.mobile.main.branch.helper;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.chaoxing.core.C6759c;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.main.branch.C16961r;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33967m;
import java.util.concurrent.Executor;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.branch.helper.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16943a {

    /* renamed from: e */
    public static C16943a f60243e = null;

    /* renamed from: f */
    public static final int f60244f = 10000;

    /* renamed from: g */
    public static final int f60245g = 1;

    /* renamed from: h */
    public static final int f60246h = 2;

    /* renamed from: i */
    public static String f60247i = "youngster_mode_cur_time";

    /* renamed from: a */
    public Executor f60248a = C10881c.m41487g();

    /* renamed from: b */
    public Handler f60249b = new a(Looper.getMainLooper());

    /* renamed from: c */
    public e f60250c;

    /* renamed from: d */
    public long f60251d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.branch.helper.a$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 1) {
                if (i11 == 2) {
                    C16943a.this.m65571i();
                }
            } else {
                C16943a.this.m65570h();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.helper.a$b */
    public class b extends C8115p {
        public b() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            C16943a.this.m65578q();
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            C16943a.this.m65579r();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.branch.helper.a$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C16943a.this.m65575n() && !AccountManager.m97946E().m98012c0()) {
                e eVarM65572k = C16943a.this.m65572k();
                if (eVarM65572k.f60255c == 2) {
                    C16943a.this.f60249b.sendEmptyMessage(2);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } else {
                    C16943a.this.f60251d = r1.m65574m();
                    eVarM65572k.f60253a = SystemClock.uptimeMillis();
                    C16943a.this.m65577p(eVarM65572k);
                    C16943a.this.f60249b.sendEmptyMessageDelayed(1, 10000L);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.branch.helper.a$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C16943a.this.f60250c == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (C16943a.this.f60250c.f60253a == 0) {
                C16943a.this.f60250c.f60253a = jUptimeMillis - 60000;
            }
            long j11 = jUptimeMillis - C16943a.this.f60250c.f60253a;
            C16943a.this.f60250c.f60253a = jUptimeMillis;
            C16943a.this.f60250c.f60254b += j11;
            if (C16943a.this.f60250c.f60254b >= C16943a.this.f60251d) {
                C16943a.this.f60250c.f60255c = 2;
                C16943a c16943a = C16943a.this;
                c16943a.m65577p(c16943a.f60250c);
                C16943a.this.f60249b.sendEmptyMessage(2);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C16943a c16943a2 = C16943a.this;
            c16943a2.m65577p(c16943a2.f60250c);
            C16943a.this.f60249b.sendEmptyMessageDelayed(1, 10000L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: g */
    public void m65569g() {
        m65577p(null);
    }

    /* renamed from: j */
    public static C16943a m65568j() {
        if (f60243e == null) {
            f60243e = new C16943a();
        }
        return f60243e;
    }

    /* renamed from: h */
    public void m65570h() {
        this.f60248a.execute(new d());
    }

    /* renamed from: k */
    public final e m65572k() {
        if (this.f60250c == null) {
            this.f60250c = m65573l();
        }
        return this.f60250c;
    }

    /* renamed from: m */
    public int m65574m() {
        return C16961r.m65660c(C6759c.m24570a(), C16961r.f60312q, 90) * 60000;
    }

    /* renamed from: n */
    public boolean m65575n() {
        return C16961r.m65659b(C6759c.m24570a(), C16961r.f60311p) == 1;
    }

    /* renamed from: p */
    public final void m65577p(e countTimeInfo) {
        if (countTimeInfo == null) {
            C33967m.m137196c(C6759c.m24570a(), f60247i);
        } else {
            C33967m.m137219z(C6759c.m24570a(), f60247i, C41243d.m166798a().m107913D(countTimeInfo));
        }
    }

    /* renamed from: q */
    public void m65578q() {
        this.f60249b.removeMessages(1);
        this.f60248a.execute(new c());
    }

    /* renamed from: r */
    public void m65579r() {
        this.f60249b.removeMessages(1);
        if (m65575n()) {
            return;
        }
        m65569g();
    }

    public C16943a() {
        C8104e.m30969l().m30971d(new b());
    }

    /* renamed from: l */
    public final e m65573l() {
        a aVar = null;
        String strM137207n = C33967m.m137207n(C6759c.m24570a(), f60247i, null);
        if (TextUtils.isEmpty(strM137207n)) {
            return new e(aVar);
        }
        return (e) C41243d.m166798a().m107935r(strM137207n, e.class);
    }

    /* renamed from: o */
    public void m65576o() {
        m65569g();
        m65578q();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.helper.a$e */
    public static class e {

        /* renamed from: a */
        public long f60253a;

        /* renamed from: b */
        public long f60254b;

        /* renamed from: c */
        public int f60255c;

        public e() {
            this.f60253a = 0L;
            this.f60254b = 0L;
            this.f60255c = 0;
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }

    /* renamed from: i */
    public void m65571i() {
    }
}
