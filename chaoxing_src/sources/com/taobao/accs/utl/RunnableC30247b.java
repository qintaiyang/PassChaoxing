package com.taobao.accs.utl;

import android.content.Intent;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.base.AccsDataListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.utl.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC30247b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ AccsDataListener f115124a;

    /* renamed from: b */
    final /* synthetic */ String f115125b;

    /* renamed from: c */
    final /* synthetic */ int f115126c;

    /* renamed from: d */
    final /* synthetic */ Intent f115127d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30247b(AccsDataListener accsDataListener, String str, int i11, Intent intent) {
        this.f115124a = accsDataListener;
        this.f115125b = str;
        this.f115126c = i11;
        this.f115127d = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f115124a.onBind(this.f115125b, this.f115126c, C30246a.m122528c(this.f115127d));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
