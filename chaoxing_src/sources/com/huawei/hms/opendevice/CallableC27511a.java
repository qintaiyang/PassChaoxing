package com.huawei.hms.opendevice;

import android.content.Context;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.aaid.entity.AAIDResult;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.huawei.hms.opendevice.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CallableC27511a implements Callable<AAIDResult> {

    /* renamed from: a */
    private Context f103450a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public CallableC27511a(Context context) {
        this.f103450a = context;
    }

    /* renamed from: a */
    public AAIDResult m110624a() throws Exception {
        Context context = this.f103450a;
        if (context == null) {
            throw ErrorEnum.ERROR_ARGUMENTS_INVALID.toApiException();
        }
        String strM110632b = C27512b.m110632b(context);
        AAIDResult aAIDResult = new AAIDResult();
        aAIDResult.setId(strM110632b);
        return aAIDResult;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ AAIDResult call() throws Exception {
        NBSRunnableInstrumentation.preRunMethod(this);
        AAIDResult aAIDResultM110624a = m110624a();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aAIDResultM110624a;
    }
}
