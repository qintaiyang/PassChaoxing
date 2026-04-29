package org.android.agoo.control;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.base.TaoBaseService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: org.android.agoo.control.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class RunnableC38287b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ byte[] f141233a;

    /* renamed from: b */
    final /* synthetic */ String f141234b;

    /* renamed from: c */
    final /* synthetic */ TaoBaseService.ExtraInfo f141235c;

    /* renamed from: d */
    final /* synthetic */ AgooFactory f141236d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC38287b(AgooFactory agooFactory, byte[] bArr, String str, TaoBaseService.ExtraInfo extraInfo) {
        this.f141236d = agooFactory;
        this.f141233a = bArr;
        this.f141234b = str;
        this.f141235c = extraInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f141236d.msgReceiverPreHandler(this.f141233a, this.f141234b, this.f141235c, true);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
