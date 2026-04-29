package com.taobao.accs.net;

import anet.channel.session.TnetSpdySession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.p440ut.p441a.C30242d;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.net.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class RunnableC30231r implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f115003a;

    /* renamed from: b */
    final /* synthetic */ byte[] f115004b;

    /* renamed from: c */
    final /* synthetic */ TnetSpdySession f115005c;

    /* renamed from: d */
    final /* synthetic */ C30224k f115006d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30231r(C30224k c30224k, int i11, byte[] bArr, TnetSpdySession tnetSpdySession) {
        this.f115006d = c30224k;
        this.f115003a = i11;
        this.f115004b = bArr;
        this.f115005c = tnetSpdySession;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f115003a == 200) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.f115006d.f114946e.m122316a(this.f115004b, this.f115005c.getHost());
                C30242d c30242dM122324g = this.f115006d.f114946e.m122324g();
                if (c30242dM122324g != null) {
                    c30242dM122324g.f115077c = String.valueOf(jCurrentTimeMillis);
                    if (this.f115006d.f114944c == 0) {
                        str = "service";
                    } else {
                        str = "inapp";
                    }
                    c30242dM122324g.f115081g = str;
                    c30242dM122324g.m122458a();
                }
            } catch (Throwable th2) {
                ALog.m122466e(this.f115006d.mo122385d(), "onDataReceive ", th2, new Object[0]);
                UTMini.getInstance().commitEvent(66001, "DATA_RECEIVE", UtilityImpl.m122483a(th2));
            }
        } else {
            ALog.m122467e(this.f115006d.mo122385d(), "drop frame len:" + this.f115004b.length + " frameType" + this.f115003a, new Object[0]);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
