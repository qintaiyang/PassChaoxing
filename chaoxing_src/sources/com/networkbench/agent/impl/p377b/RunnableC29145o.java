package com.networkbench.agent.impl.p377b;

import com.networkbench.agent.impl.crash.C29229i;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29693d;
import com.networkbench.agent.impl.util.C29705p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.b.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC29145o implements Runnable {

    /* renamed from: a */
    private static InterfaceC29242e f109949a = C29243f.m117462a();

    /* renamed from: b */
    private C29141k f109950b;

    @Override // java.lang.Runnable
    public void run() {
        try {
            C29144n c29144n = new C29144n();
            this.f109950b.m117004a(C29705p.m119822v().m119922f());
            this.f109950b.m117013i();
            this.f109950b.f109921a = C29229i.m117383a();
            this.f109950b.m117002a();
            this.f109950b.m117003a(c29144n.m117031c());
            this.f109950b.m117006b(Thread.getAllStackTraces());
            this.f109950b.f109924d = C29140j.m116981a().m116986a(0L, 0L);
            if (this.f109950b.f109924d.size() == 0) {
                throw new C29693d("stack trace is empty, skip collection");
            }
            String strM117009e = this.f109950b.m117009e();
            C29680ae.m119551a(this.f109950b);
            c29144n.m117029a(C29705p.m119822v().m119833K());
            C29139i c29139i = new C29139i();
            c29139i.f109911a = c29144n.m117030b();
            c29139i.f109912b = c29144n.m117028a();
            C29143m.m117015a().f109942a.put(strM117009e, c29139i);
        } catch (Throwable th2) {
            f109949a.mo117454a(th2.getMessage());
        }
    }

    public RunnableC29145o(C29141k c29141k) {
        this.f109950b = c29141k;
    }
}
