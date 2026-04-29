package com.chaoxing.study.contacts.statistic;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.statistic.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24203a {

    /* renamed from: b */
    public int f91204b;

    /* renamed from: c */
    public boolean f91205c = false;

    /* renamed from: a */
    public b f91203a = new b(this, null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.statistic.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ c val$loadMethod;

        public a(final c val$loadMethod) {
            this.val$loadMethod = val$loadMethod;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$loadMethod.mo98381b();
            synchronized (C24203a.this.f91203a) {
                try {
                    b.m98678d(C24203a.this.f91203a);
                    if (C24203a.this.f91204b > 0) {
                        if (C24203a.this.f91203a.f91207b == C24203a.this.f91204b) {
                            C24203a.this.f91205c = true;
                            this.val$loadMethod.mo98380a();
                        }
                    } else if (C24203a.this.f91203a.f91207b == C24203a.this.f91203a.f91206a) {
                        C24203a.this.f91205c = true;
                        this.val$loadMethod.mo98380a();
                    }
                } catch (Throwable th2) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.statistic.a$b */
    public class b {

        /* renamed from: a */
        public int f91206a;

        /* renamed from: b */
        public int f91207b;

        public b() {
            this.f91206a = 0;
            this.f91207b = 0;
        }

        /* renamed from: b */
        public static /* synthetic */ int m98676b(b bVar) {
            int i11 = bVar.f91206a;
            bVar.f91206a = i11 + 1;
            return i11;
        }

        /* renamed from: d */
        public static /* synthetic */ int m98678d(b bVar) {
            int i11 = bVar.f91207b;
            bVar.f91207b = i11 + 1;
            return i11;
        }

        public /* synthetic */ b(C24203a c24203a, a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.statistic.a$c */
    public static abstract class c {
        /* renamed from: a */
        public abstract void mo98380a();

        /* renamed from: b */
        public abstract void mo98381b();
    }

    /* renamed from: d */
    public void m98672d(final c loadMethod, Executor executor) {
        if (this.f91204b <= 0) {
            b.m98676b(this.f91203a);
        }
        executor.execute(new a(loadMethod));
    }

    /* renamed from: e */
    public int m98673e() {
        return this.f91203a.f91207b;
    }

    /* renamed from: f */
    public boolean m98674f() {
        return this.f91205c;
    }

    public C24203a(int maxLoadCount) {
        this.f91204b = maxLoadCount;
    }
}
