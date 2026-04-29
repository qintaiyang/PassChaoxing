package anetwork.channel.cookie;

import anet.channel.util.ALog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.net.HttpCookie;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.cookie.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2749c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f2574a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2749c(String str) {
        this.f2574a = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        anetwork.channel.cookie.C2747a.f2567e.f2570b = r1.toString();
        anetwork.channel.cookie.C2747a.f2567e.f2572d = r1.getDomain();
        anetwork.channel.cookie.C2747a.f2567e.f2571c = r5.f2574a;
        anetwork.channel.cookie.C2747a.f2567e.m2742a();
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (C2747a.f2567e == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        try {
            Iterator<HttpCookie> it = HttpCookie.parse(this.f2574a).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                HttpCookie next = it.next();
                if (next.getName().equals(C2747a.f2567e.f2569a)) {
                    break;
                }
            }
        } catch (Exception e11) {
            ALog.m2653e(C2747a.f2563a, "cookieMonitorSave error.", null, e11, new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
