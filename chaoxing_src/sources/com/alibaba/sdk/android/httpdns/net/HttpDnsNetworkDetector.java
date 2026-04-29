package com.alibaba.sdk.android.httpdns.net;

import android.content.Context;
import com.alibaba.sdk.android.httpdns.HttpDnsSettings;
import com.alibaba.sdk.android.httpdns.NetType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p107p.C4398c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ExecutorService;
import p1143z2.C41840b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HttpDnsNetworkDetector implements HttpDnsSettings.NetworkDetector {

    /* renamed from: a */
    private Context f9407a;

    /* renamed from: a */
    private NetType f9408a;

    /* renamed from: a */
    private String f9409a;

    /* renamed from: a */
    private final ExecutorService f9410a;

    /* renamed from: a */
    private boolean f9411a;

    /* renamed from: b */
    private boolean f9412b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.net.HttpDnsNetworkDetector$a */
    public class RunnableC4393a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC4393a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (HttpDnsNetworkDetector.this.f9407a != null) {
                HttpDnsNetworkDetector httpDnsNetworkDetector = HttpDnsNetworkDetector.this;
                httpDnsNetworkDetector.f9408a = httpDnsNetworkDetector.m11708a(httpDnsNetworkDetector.f9407a);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.net.HttpDnsNetworkDetector$b */
    public static class C4394b {

        /* renamed from: a */
        private static final HttpDnsNetworkDetector f9414a = new HttpDnsNetworkDetector(null);
    }

    private HttpDnsNetworkDetector() {
        this.f9410a = C4398c.m11720a("NetType");
        this.f9411a = true;
        this.f9409a = "www.taobao.com";
        this.f9408a = NetType.none;
        this.f9412b = false;
    }

    public /* synthetic */ HttpDnsNetworkDetector(RunnableC4393a runnableC4393a) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public NetType m11708a(Context context) {
        this.f9407a = context.getApplicationContext();
        try {
            int iM169214c = this.f9411a ? C41840b.m169214c(context) : C41840b.m169217f(context);
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("ip detector type is " + iM169214c);
            }
            return iM169214c == 3 ? NetType.both : iM169214c == 1 ? NetType.v4 : iM169214c == 2 ? NetType.v6 : NetType.none;
        } catch (Throwable unused) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11669c("ip detector not exist.");
            }
            return NetType.none;
        }
    }

    public void cleanCache(boolean z11) {
        if (this.f9412b) {
            return;
        }
        this.f9408a = NetType.none;
        if (!z11 || this.f9407a == null) {
            return;
        }
        this.f9410a.execute(new RunnableC4393a());
    }

    public void disableCache(boolean z11) {
        this.f9412b = z11;
    }

    @Override // com.alibaba.sdk.android.httpdns.HttpDnsSettings.NetworkDetector
    public NetType getNetType(Context context) {
        if (this.f9412b) {
            NetType netTypeM11708a = m11708a(context);
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("ipdetector type is " + netTypeM11708a.name());
            }
            return netTypeM11708a;
        }
        NetType netType = this.f9408a;
        if (netType != NetType.none) {
            return netType;
        }
        this.f9408a = m11708a(context);
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("ipdetector type is " + this.f9408a.name());
        }
        return this.f9408a;
    }

    public void setCheckInterface(boolean z11) {
        this.f9411a = z11;
    }

    public void setHostToCheckNetType(String str) {
        this.f9409a = str;
    }

    public static HttpDnsNetworkDetector getInstance() {
        return C4394b.f9414a;
    }
}
