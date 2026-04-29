package com.umeng.message.proguard;

import android.app.Application;
import android.content.Context;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.ACCSClient;
import com.taobao.agoo.TaobaoRegister;
import com.umeng.message.api.UPushRegisterCallback;
import com.umeng.message.common.UPLog;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.w5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31280w5 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Context f120318a;

    /* renamed from: b */
    public final /* synthetic */ String f120319b;

    /* renamed from: c */
    public final /* synthetic */ String f120320c;

    /* renamed from: d */
    public final /* synthetic */ C31284w9 f120321d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31280w5(C31284w9 c31284w9, Application application, String str, String str2) {
        this.f120321d = c31284w9;
        this.f120318a = application;
        this.f120319b = str;
        this.f120320c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            TaobaoRegister.register(this.f120318a, "default", "umeng:" + this.f120319b, this.f120320c, "android@umeng", new C31278w3());
        } catch (Throwable th2) {
            try {
                UPLog.m126625e("Mgr", th2);
                UPLog.m126626e("Mgr", "register failed! code: -2");
                try {
                    UPushRegisterCallback uPushRegisterCallback = this.f120321d.f120329e;
                    if (uPushRegisterCallback != null) {
                        uPushRegisterCallback.onFailure("-2", "register failed.");
                    }
                } catch (Throwable th3) {
                    UPLog.m126625e("Mgr", th3);
                }
            } catch (Throwable th4) {
                UPLog.m126626e("Mgr", "register failed! code: -2");
                try {
                    UPushRegisterCallback uPushRegisterCallback2 = this.f120321d.f120329e;
                    if (uPushRegisterCallback2 != null) {
                        uPushRegisterCallback2.onFailure("-2", "register failed.");
                    }
                } catch (Throwable th5) {
                    UPLog.m126625e("Mgr", th5);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th4;
            }
        }
        try {
            if (!this.f120321d.f120337m) {
                this.f120321d.f120337m = true;
                this.f120321d.f120338n = ACCSClient.getAccsClient("default");
                this.f120321d.f120338n.registerConnectStateListener(new C31279w4(this, new AtomicBoolean(false)));
            }
        } catch (Throwable th6) {
            UPLog.m126625e("Mgr", th6);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
