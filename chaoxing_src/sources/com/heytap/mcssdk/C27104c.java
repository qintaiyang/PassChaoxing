package com.heytap.mcssdk;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.p300e.AbstractC27115c;
import com.heytap.mcssdk.p301f.InterfaceC27119c;
import com.heytap.mcssdk.utils.C27124d;
import com.heytap.mcssdk.utils.C27126f;
import com.heytap.mcssdk.utils.Utils;
import com.heytap.msp.push.callback.IDataMessageCallBackService;
import com.heytap.msp.push.mode.BaseMode;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;

/* renamed from: com.heytap.mcssdk.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27104c {
    /* renamed from: a */
    public static void m109100a(final Context context, final Intent intent, final IDataMessageCallBackService iDataMessageCallBackService) {
        if (context == null) {
            C27124d.m109191e("context is null , please check param of parseIntent()");
            return;
        }
        if (intent == null) {
            C27124d.m109191e("intent is null , please check param of parseIntent()");
            return;
        }
        if (iDataMessageCallBackService == null) {
            C27124d.m109191e("callback is null , please check param of parseIntent()");
        } else if (Utils.isSupportPushByClient(context)) {
            C27126f.m109208a(new Runnable() { // from class: com.heytap.mcssdk.c.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() throws NumberFormatException {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    List<BaseMode> listM109153a = AbstractC27115c.m109153a(context, intent);
                    if (listM109153a == null) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    for (BaseMode baseMode : listM109153a) {
                        if (baseMode != null) {
                            for (InterfaceC27119c interfaceC27119c : PushService.getInstance().getProcessors()) {
                                if (interfaceC27119c != null) {
                                    interfaceC27119c.mo109156a(context, baseMode, iDataMessageCallBackService);
                                }
                            }
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } else {
            C27124d.m109191e("push is null ,please check system has push");
        }
    }
}
