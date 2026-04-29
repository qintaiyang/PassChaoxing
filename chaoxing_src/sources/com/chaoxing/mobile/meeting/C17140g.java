package com.chaoxing.mobile.meeting;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.meeting.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17140g {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.meeting.g$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ InterfaceC17136c val$listener;
        final /* synthetic */ String val$urlStr;

        public a(final String val$urlStr, final InterfaceC17136c val$listener) {
            this.val$urlStr = val$urlStr;
            this.val$listener = val$listener;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strM139179k = C35095f.m139230l(this.val$urlStr).m139277n().m139179k();
                InterfaceC17136c interfaceC17136c = this.val$listener;
                if (interfaceC17136c != null) {
                    interfaceC17136c.onSuccess(strM139179k);
                }
            } catch (Exception unused) {
                InterfaceC17136c interfaceC17136c2 = this.val$listener;
                if (interfaceC17136c2 != null) {
                    interfaceC17136c2.onError("请求错误");
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static void m66406a(final String urlStr, final InterfaceC17136c listener) {
        new Thread(new a(urlStr, listener)).start();
    }
}
