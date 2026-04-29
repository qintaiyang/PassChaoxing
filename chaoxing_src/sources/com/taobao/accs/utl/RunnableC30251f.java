package com.taobao.accs.utl;

import android.content.Intent;
import anet.channel.appmonitor.AppMonitor;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.p440ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.utl.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.utl.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC30251f implements Runnable {

    /* renamed from: a */
    final /* synthetic */ NetPerformanceMonitor f115146a;

    /* renamed from: b */
    final /* synthetic */ String f115147b;

    /* renamed from: c */
    final /* synthetic */ String f115148c;

    /* renamed from: d */
    final /* synthetic */ AccsDataListener f115149d;

    /* renamed from: e */
    final /* synthetic */ int f115150e;

    /* renamed from: f */
    final /* synthetic */ Intent f115151f;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30251f(NetPerformanceMonitor netPerformanceMonitor, String str, String str2, AccsDataListener accsDataListener, int i11, Intent intent) {
        this.f115146a = netPerformanceMonitor;
        this.f115147b = str;
        this.f115148c = str2;
        this.f115149d = accsDataListener;
        this.f115150e = i11;
        this.f115151f = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        NetPerformanceMonitor netPerformanceMonitor = this.f115146a;
        if (netPerformanceMonitor != null) {
            netPerformanceMonitor.real_to_bz_date = System.currentTimeMillis();
        }
        ALog.Level level = ALog.Level.D;
        if (ALog.isPrintLog(level) || "accs-impaas".equals(this.f115147b)) {
            ALog.m122467e(C30246a.TAG, "onSendData start dataId:" + this.f115148c + " serviceId:" + this.f115147b, new Object[0]);
        }
        this.f115149d.onSendData(this.f115147b, this.f115148c, this.f115150e, C30246a.m122528c(this.f115151f));
        if (ALog.isPrintLog(level) || "accs-impaas".equals(this.f115147b)) {
            ALog.m122467e(C30246a.TAG, "onSendData end dataId:" + this.f115148c, new Object[0]);
        }
        AppMonitor.getInstance().commitStat(this.f115146a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
