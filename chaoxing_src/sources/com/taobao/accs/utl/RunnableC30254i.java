package com.taobao.accs.utl;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.utl.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC30254i implements Runnable {

    /* renamed from: a */
    final /* synthetic */ AccsDataListener f115158a;

    /* renamed from: b */
    final /* synthetic */ String f115159b;

    /* renamed from: c */
    final /* synthetic */ boolean f115160c;

    /* renamed from: d */
    final /* synthetic */ boolean f115161d;

    /* renamed from: e */
    final /* synthetic */ int f115162e;

    /* renamed from: f */
    final /* synthetic */ String f115163f;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30254i(AccsDataListener accsDataListener, String str, boolean z11, boolean z12, int i11, String str2) {
        this.f115158a = accsDataListener;
        this.f115159b = str;
        this.f115160c = z11;
        this.f115161d = z12;
        this.f115162e = i11;
        this.f115163f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f115158a.onDisconnected(new TaoBaseService.ConnectInfo(this.f115159b, this.f115160c, this.f115161d, this.f115162e, this.f115163f));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
