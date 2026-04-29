package com.taobao.accs.utl;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.vivo.push.PushClientConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.taobao.accs.utl.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC30249d implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f115132a;

    /* renamed from: b */
    final /* synthetic */ String f115133b;

    /* renamed from: c */
    final /* synthetic */ int f115134c;

    /* renamed from: d */
    final /* synthetic */ AccsDataListener f115135d;

    /* renamed from: e */
    final /* synthetic */ String f115136e;

    /* renamed from: f */
    final /* synthetic */ byte[] f115137f;

    /* renamed from: g */
    final /* synthetic */ TaoBaseService.ExtraInfo f115138g;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30249d(String str, String str2, int i11, AccsDataListener accsDataListener, String str3, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        this.f115132a = str;
        this.f115133b = str2;
        this.f115134c = i11;
        this.f115135d = accsDataListener;
        this.f115136e = str3;
        this.f115137f = bArr;
        this.f115138g = extraInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        ALog.Level level = ALog.Level.D;
        if (ALog.isPrintLog(level) || "accs-impaas".equals(this.f115132a)) {
            ALog.m122467e(C30246a.TAG, "onData start", "dataId", this.f115133b, Constants.KEY_SERVICE_ID, this.f115132a, "command", Integer.valueOf(this.f115134c), PushClientConstants.TAG_CLASS_NAME, this.f115135d.getClass().getName());
        }
        this.f115135d.onData(this.f115132a, this.f115136e, this.f115133b, this.f115137f, this.f115138g);
        if (ALog.isPrintLog(level) || "accs-impaas".equals(this.f115132a)) {
            ALog.m122467e(C30246a.TAG, "onData end", "dataId", this.f115133b);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
