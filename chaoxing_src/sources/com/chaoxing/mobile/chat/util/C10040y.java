package com.chaoxing.mobile.chat.util;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10040y {

    /* renamed from: b */
    public int f33579b;

    /* renamed from: c */
    public boolean f33580c = false;

    /* renamed from: a */
    public b f33578a = new b(this, null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.util.y$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ c val$loadMethod;

        public a(final c val$loadMethod) {
            this.val$loadMethod = val$loadMethod;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$loadMethod.mo33924b();
            synchronized (C10040y.this.f33578a) {
                try {
                    b.m38345d(C10040y.this.f33578a);
                    if (C10040y.this.f33579b > 0) {
                        if (C10040y.this.f33578a.f33582b == C10040y.this.f33579b) {
                            C10040y.this.f33580c = true;
                            this.val$loadMethod.mo33923a();
                        }
                    } else if (C10040y.this.f33578a.f33582b == C10040y.this.f33578a.f33581a) {
                        C10040y.this.f33580c = true;
                        this.val$loadMethod.mo33923a();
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
    /* renamed from: com.chaoxing.mobile.chat.util.y$b */
    public class b {

        /* renamed from: a */
        public int f33581a;

        /* renamed from: b */
        public int f33582b;

        public b() {
            this.f33581a = 0;
            this.f33582b = 0;
        }

        /* renamed from: b */
        public static /* synthetic */ int m38343b(b bVar) {
            int i11 = bVar.f33581a;
            bVar.f33581a = i11 + 1;
            return i11;
        }

        /* renamed from: d */
        public static /* synthetic */ int m38345d(b bVar) {
            int i11 = bVar.f33582b;
            bVar.f33582b = i11 + 1;
            return i11;
        }

        public /* synthetic */ b(C10040y c10040y, a aVar) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.y$c */
    public static abstract class c {
        /* renamed from: a */
        public abstract void mo33923a();

        /* renamed from: b */
        public abstract void mo33924b();
    }

    /* renamed from: d */
    public void m38339d(final c loadMethod, Executor executor) {
        if (this.f33579b <= 0) {
            b.m38343b(this.f33578a);
        }
        executor.execute(new a(loadMethod));
    }

    /* renamed from: e */
    public int m38340e() {
        return this.f33578a.f33582b;
    }

    /* renamed from: f */
    public boolean m38341f() {
        return this.f33580c;
    }

    public C10040y(int maxLoadCount) {
        this.f33579b = maxLoadCount;
    }
}
