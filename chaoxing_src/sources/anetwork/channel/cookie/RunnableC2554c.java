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
public class RunnableC2554c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f1844a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2554c(String str) {
        this.f1844a = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        anetwork.channel.cookie.C2552a.f1837e.f1840b = r1.toString();
        anetwork.channel.cookie.C2552a.f1837e.f1842d = r1.getDomain();
        anetwork.channel.cookie.C2552a.f1837e.f1841c = r5.f1844a;
        anetwork.channel.cookie.C2552a.f1837e.m1806a();
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (C2552a.f1837e == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        try {
            Iterator<HttpCookie> it = HttpCookie.parse(this.f1844a).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                HttpCookie next = it.next();
                if (next.getName().equals(C2552a.f1837e.f1839a)) {
                    break;
                }
            }
        } catch (Exception e10) {
            ALog.m1717e(C2552a.f1833a, "cookieMonitorSave error.", null, e10, new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
