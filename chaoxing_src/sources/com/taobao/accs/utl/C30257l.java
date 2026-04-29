package com.taobao.accs.utl;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.agoo.TaobaoRegister;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.utl.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30257l implements Application.ActivityLifecycleCallbacks {
    public static final int STATE_BACK = 0;
    public static final int STATE_FORE = 1;

    /* renamed from: a */
    private static final String f115168a = "l";

    /* renamed from: b */
    private static volatile C30257l f115169b;

    /* renamed from: c */
    private static ArrayList<a> f115170c;

    /* renamed from: d */
    private static ArrayList<b> f115171d;

    /* renamed from: e */
    private static Application f115172e;

    /* renamed from: j */
    private static boolean f115173j;

    /* renamed from: g */
    private boolean f115175g;

    /* renamed from: f */
    private int f115174f = 0;

    /* renamed from: h */
    private int f115176h = 0;

    /* renamed from: i */
    private int f115177i = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.taobao.accs.utl.l$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private String f115178a;

        /* renamed from: b */
        private int f115179b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: c */
        private long f115180c = C30265t.m122560a(C30257l.f115172e);

        public a(String str, int i11) {
            this.f115178a = str;
            this.f115179b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            long jCurrentTimeMillis = System.currentTimeMillis();
            ALog.m122467e(C30257l.f115168a, "click report", "lastActiveTime", Long.valueOf(this.f115180c), "currentActiveTime", Long.valueOf(jCurrentTimeMillis));
            long j11 = this.f115180c;
            if (j11 == 0 || UtilityImpl.m122489a(j11, jCurrentTimeMillis)) {
                this.f115179b |= 8;
            }
            TaobaoRegister.clickMessage(C30257l.f115172e, this.f115178a, null, this.f115179b, this.f115180c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.taobao.accs.utl.l$b */
    public interface b {
        /* renamed from: a */
        void mo122361a();

        /* renamed from: b */
        void mo122362b();
    }

    /* renamed from: a */
    public static C30257l m122539a() {
        if (f115169b == null) {
            synchronized (C30257l.class) {
                try {
                    if (f115169b == null) {
                        f115169b = new C30257l();
                    }
                } finally {
                }
            }
        }
        return f115169b;
    }

    /* renamed from: b */
    public void m122544b() {
        ArrayList<a> arrayList = f115170c;
        if (arrayList != null) {
            Iterator<a> it = arrayList.iterator();
            while (it.hasNext()) {
                ThreadPoolExecutorFactory.getScheduledExecutor().execute(it.next());
            }
            f115170c.clear();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        int i11 = this.f115174f;
        if ((i11 & 1) != 1) {
            this.f115174f = i11 | 3;
        } else if ((i11 & 2) == 2) {
            this.f115174f = i11 & (-3);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (this.f115175g) {
            C30265t.m122561a(f115172e, System.currentTimeMillis());
            if (!f115173j) {
                f115173j = true;
            }
        }
        this.f115175g = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        int i11 = this.f115176h;
        this.f115176h = i11 + 1;
        if (i11 == 0) {
            ALog.m122468i(f115168a, "onActivityStarted back to force", new Object[0]);
            this.f115175g = true;
            this.f115177i = 1;
            ThreadPoolExecutorFactory.execute(new RunnableC30258m(this));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i11 = this.f115176h - 1;
        this.f115176h = i11;
        if (i11 == 0) {
            this.f115177i = 0;
            ThreadPoolExecutorFactory.execute(new RunnableC30259n(this));
        }
    }

    private C30257l() {
        f115170c = new ArrayList<>();
        f115171d = new ArrayList<>();
    }

    /* renamed from: a */
    public void m122543a(b bVar) {
        if (bVar != null) {
            f115171d.add(bVar);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
