package com.meizu.p360o0;

import com.meizu.p352k0.C28967b;
import com.meizu.p354l0.C28971b;
import com.meizu.p358n0.AbstractC28990a;
import com.meizu.p358n0.C28991b;
import com.meizu.p362p0.C29005c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.o0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28999a extends AbstractC28990a {

    /* renamed from: o */
    private static final String f109115o = "a";

    /* renamed from: p */
    private static ScheduledExecutorService f109116p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.meizu.o0.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C28991b f109117a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(C28991b c28991b) {
            this.f109117a = c28991b;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f109117a.m116044a();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.meizu.o0.a$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C28971b f109119a;

        /* renamed from: b */
        final /* synthetic */ boolean f109120b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(C28971b c28971b, boolean z11) {
            this.f109119a = c28971b;
            this.f109120b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28999a.super.mo116033a(this.f109119a, this.f109120b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.meizu.p358n0.AbstractC28990a
    /* renamed from: a */
    public void mo116033a(C28971b c28971b, boolean z11) {
        C28967b.m115883a(new b(c28971b, z11));
    }

    /* renamed from: c */
    public void m116069c() {
        if (f109116p == null && this.f109081i) {
            C29005c.m116084a(f109115o, "Session checking has been resumed.", new Object[0]);
            C28991b c28991b = this.f109076d;
            ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
            f109116p = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
            a aVar = new a(c28991b);
            long j11 = this.f109082j;
            scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(aVar, j11, j11, this.f109084l);
        }
    }

    public C28999a(AbstractC28990a.a aVar) {
        super(aVar);
        C28967b.m115882a(this.f109083k);
        m116069c();
    }
}
