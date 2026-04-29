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
/* renamed from: com.taobao.accs.utl.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC30250e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ NetPerformanceMonitor f115139a;

    /* renamed from: b */
    final /* synthetic */ String f115140b;

    /* renamed from: c */
    final /* synthetic */ String f115141c;

    /* renamed from: d */
    final /* synthetic */ AccsDataListener f115142d;

    /* renamed from: e */
    final /* synthetic */ int f115143e;

    /* renamed from: f */
    final /* synthetic */ byte[] f115144f;

    /* renamed from: g */
    final /* synthetic */ Intent f115145g;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30250e(NetPerformanceMonitor netPerformanceMonitor, String str, String str2, AccsDataListener accsDataListener, int i11, byte[] bArr, Intent intent) {
        this.f115139a = netPerformanceMonitor;
        this.f115140b = str;
        this.f115141c = str2;
        this.f115142d = accsDataListener;
        this.f115143e = i11;
        this.f115144f = bArr;
        this.f115145g = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        NetPerformanceMonitor netPerformanceMonitor = this.f115139a;
        if (netPerformanceMonitor != null) {
            netPerformanceMonitor.real_to_bz_date = System.currentTimeMillis();
        }
        ALog.Level level = ALog.Level.D;
        if (ALog.isPrintLog(level) || "accs-impaas".equals(this.f115140b)) {
            ALog.m122467e(C30246a.TAG, "onResponse start dataId:" + this.f115141c + " serviceId:" + this.f115140b, new Object[0]);
        }
        this.f115142d.onResponse(this.f115140b, this.f115141c, this.f115143e, this.f115144f, C30246a.m122528c(this.f115145g));
        if (ALog.isPrintLog(level) || "accs-impaas".equals(this.f115140b)) {
            ALog.m122467e(C30246a.TAG, "onResponse end dataId:" + this.f115141c, new Object[0]);
        }
        AppMonitor.getInstance().commitStat(this.f115139a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
