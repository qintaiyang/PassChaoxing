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
public class RunnableC2555d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f1845a;

    /* renamed from: b */
    final /* synthetic */ String f1846b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC2555d(String str, String str2) {
        this.f1845a = str;
        this.f1846b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (C2552a.f1837e == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        try {
            if (!TextUtils.isEmpty(C2552a.f1837e.f1839a) && HttpCookie.domainMatches(C2552a.f1837e.f1842d, HttpUrl.parse(this.f1845a).host()) && !TextUtils.isEmpty(this.f1846b)) {
                if (!this.f1846b.contains(C2552a.f1837e.f1839a + "=")) {
                    CookieMonitorStat cookieMonitorStat = new CookieMonitorStat(this.f1845a);
                    cookieMonitorStat.cookieName = C2552a.f1837e.f1839a;
                    cookieMonitorStat.cookieText = C2552a.f1837e.f1840b;
                    cookieMonitorStat.setCookie = C2552a.f1837e.f1841c;
                    cookieMonitorStat.missType = 1;
                    AppMonitor.getInstance().commitStat(cookieMonitorStat);
                }
            }
        } catch (Exception e10) {
            ALog.m1717e(C2552a.f1833a, "cookieMonitorReport error.", null, e10, new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
