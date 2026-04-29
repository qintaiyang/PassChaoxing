package anetwork.channel.cookie;

import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.CookieMonitorStat;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.net.HttpCookie;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anetwork.channel.cookie.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnableC2750d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f2575a;

    /* renamed from: b */
    final /* synthetic */ String f2576b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2750d(String str, String str2) {
        this.f2575a = str;
        this.f2576b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (C2747a.f2567e == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        try {
            if (!TextUtils.isEmpty(C2747a.f2567e.f2569a) && HttpCookie.domainMatches(C2747a.f2567e.f2572d, HttpUrl.parse(this.f2575a).host()) && !TextUtils.isEmpty(this.f2576b)) {
                if (!this.f2576b.contains(C2747a.f2567e.f2569a + "=")) {
                    CookieMonitorStat cookieMonitorStat = new CookieMonitorStat(this.f2575a);
                    cookieMonitorStat.cookieName = C2747a.f2567e.f2569a;
                    cookieMonitorStat.cookieText = C2747a.f2567e.f2570b;
                    cookieMonitorStat.setCookie = C2747a.f2567e.f2571c;
                    cookieMonitorStat.missType = 1;
                    AppMonitor.getInstance().commitStat(cookieMonitorStat);
                }
            }
        } catch (Exception e11) {
            ALog.m2653e(C2747a.f2563a, "cookieMonitorReport error.", null, e11, new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
