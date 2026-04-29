package com.umeng.message.proguard;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.aj */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class HandlerC31011aj extends Handler {

    /* renamed from: a */
    public final /* synthetic */ AbstractServiceC31016ao f119736a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC31011aj(AbstractServiceC31016ao abstractServiceC31016ao, Looper looper) {
        super(looper);
        this.f119736a = abstractServiceC31016ao;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        if (message != null) {
            try {
                UPLog.m126627i("BaseSvc", "handleMessage receive", "msg", message);
                Intent intent = (Intent) message.getData().getParcelable(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                if (intent != null) {
                    UPLog.m126627i("BaseSvc", "handleMessage", "intent action", intent.getAction());
                    this.f119736a.onStartCommand(intent, 0, 0);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            } catch (Throwable th2) {
                UPLog.m126625e("BaseSvc", th2);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
