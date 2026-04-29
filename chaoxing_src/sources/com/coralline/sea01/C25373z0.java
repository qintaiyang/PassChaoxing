package com.coralline.sea01;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25373z0 implements InterfaceC25352s0 {

    /* renamed from: a */
    public final Context f96569a;

    /* renamed from: b */
    public final Handler f96570b = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.coralline.sea01.z0$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC25349r0 f96571a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(InterfaceC25349r0 interfaceC25349r0) {
            this.f96571a = interfaceC25349r0;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C25373z0.this.m103713b(this.f96571a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public void mo103489a(InterfaceC25349r0 interfaceC25349r0) {
        if (this.f96569a == null || interfaceC25349r0 == null) {
            return;
        }
        Executors.newSingleThreadExecutor().execute(new a(interfaceC25349r0));
    }

    @Override // com.coralline.sea01.InterfaceC25352s0
    /* renamed from: a */
    public boolean mo103490a() {
        Context context = this.f96569a;
        if (context == null) {
            return false;
        }
        return new ServiceConnectionC25362v1().m103661a(context);
    }

    /* renamed from: b */
    public final void m103713b(InterfaceC25349r0 interfaceC25349r0) {
        try {
            C25350r1 c25350r1M103655a = C25358u0.m103655a(this.f96569a);
            if (c25350r1M103655a == null) {
                this.f96570b.post(new RunnableC25297b1(this, interfaceC25349r0, new C25355t0("Advertising identifier info is null")));
            } else if (c25350r1M103655a.f96480b) {
                this.f96570b.post(new RunnableC25297b1(this, interfaceC25349r0, new C25355t0("User has disabled advertising identifier")));
            } else {
                this.f96570b.post(new RunnableC25293a1(this, interfaceC25349r0, c25350r1M103655a.f96479a));
            }
        } catch (Exception e11) {
            this.f96570b.post(new RunnableC25297b1(this, interfaceC25349r0, new C25355t0(e11)));
        }
    }

    public C25373z0(Context context) {
        this.f96569a = context;
    }
}
