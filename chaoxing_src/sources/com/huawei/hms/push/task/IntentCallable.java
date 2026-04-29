package com.huawei.hms.push.task;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.PushNaming;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class IntentCallable implements Callable<Void> {

    /* renamed from: a */
    private Context f103593a;

    /* renamed from: b */
    private Intent f103594b;

    /* renamed from: c */
    private String f103595c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidCall2 = call2();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidCall2;
    }

    public IntentCallable(Context context, Intent intent, String str) {
        this.f103593a = context;
        this.f103594b = intent;
        this.f103595c = str;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() throws Exception {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f103593a.sendBroadcast(this.f103594b);
        PushBiUtil.reportExit(this.f103593a, PushNaming.SET_NOTIFY_FLAG, this.f103595c, ErrorEnum.SUCCESS);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return null;
    }
}
