package com.networkbench.agent.impl.asyncaction;

import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.asyncaction.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29118h {

    /* renamed from: a */
    private static final InterfaceC29242e f109802a = C29243f.m117462a();

    /* renamed from: b */
    private Runnable m116840b(Runnable runnable) {
        return new RunnableC29120j(runnable, new NBSRunnableHandler(m116844b()));
    }

    /* renamed from: a */
    public Callable m116842a(Callable callable) {
        C29126p c29126pM116844b = m116844b();
        if (c29126pM116844b == null) {
            f109802a.mo117461e("createProxyCallable traceEngine is null, skip proxy callable");
            return callable;
        }
        C29119i c29119i = new C29119i();
        c29119i.m116848a((InterfaceC29114d) new NBSRunnableHandler(c29126pM116844b));
        Object objM116847a = c29119i.m116847a(callable);
        if (objM116847a instanceof Callable) {
            return (Callable) objM116847a;
        }
        f109802a.mo117461e("proxyObj is not instanceOf Callable proxyObj class:" + objM116847a.getClass().getName());
        return callable;
    }

    /* renamed from: b */
    public C29126p m116844b() {
        return C29126p.m116874a();
    }

    /* renamed from: a */
    public Runnable m116841a(Runnable runnable) {
        C29126p c29126pM116844b = m116844b();
        if (c29126pM116844b == null) {
            f109802a.mo117461e("createProxyRunnable traceEngine is null, skip proxy runnable");
            return runnable;
        }
        C29119i c29119i = new C29119i();
        c29119i.m116848a((InterfaceC29114d) new NBSRunnableHandler(c29126pM116844b));
        Object objM116847a = c29119i.m116847a(runnable);
        if (objM116847a instanceof Runnable) {
            return (Runnable) objM116847a;
        }
        InterfaceC29242e interfaceC29242e = f109802a;
        interfaceC29242e.mo117461e("proxyObj is not instanceOf Runnable proxyObj class:" + objM116847a.getClass().getName() + ", class loader is different");
        interfaceC29242e.mo117454a("use wrapper instead proxy");
        return m116840b(runnable);
    }

    /* renamed from: a */
    public boolean m116843a() {
        if (!C29705p.m119822v().m119883ah()) {
            f109802a.mo117454a("ui is closed");
            return false;
        }
        C29126p c29126pM116844b = m116844b();
        return (c29126pM116844b == null || c29126pM116844b.m116885d() == null) ? false : true;
    }
}
