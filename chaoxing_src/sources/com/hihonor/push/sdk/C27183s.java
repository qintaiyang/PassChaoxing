package com.hihonor.push.sdk;

import android.content.Context;
import com.hihonor.push.sdk.common.data.ApiException;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27183s {

    /* renamed from: a */
    public final Context f102307a;

    /* renamed from: b */
    public C27139a0 f102308b = new C27139a0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.hihonor.push.sdk.s$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Callable f102309a;

        /* renamed from: b */
        public final /* synthetic */ HonorPushCallback f102310b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Callable callable, HonorPushCallback honorPushCallback) {
            this.f102309a = callable;
            this.f102310b = honorPushCallback;
        }

        @Override // java.lang.Runnable
        public void run() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Object objCall = this.f102309a.call();
                C27183s c27183s = C27183s.this;
                HonorPushCallback honorPushCallback = this.f102310b;
                c27183s.getClass();
                C27143b1.m109279a(new RunnableC27185t(c27183s, honorPushCallback, objCall));
            } catch (ApiException e11) {
                C27183s.m109304a(C27183s.this, this.f102310b, e11.getErrorCode(), e11.getMessage());
            } catch (Exception unused) {
                C27183s c27183s2 = C27183s.this;
                HonorPushCallback honorPushCallback2 = this.f102310b;
                HonorPushErrorEnum honorPushErrorEnum = HonorPushErrorEnum.ERROR_INTERNAL_ERROR;
                C27183s.m109304a(c27183s2, honorPushCallback2, honorPushErrorEnum.getErrorCode(), honorPushErrorEnum.getMessage());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static void m109304a(C27183s c27183s, HonorPushCallback honorPushCallback, int i11, String str) {
        c27183s.getClass();
        C27143b1.m109279a(new RunnableC27187u(c27183s, honorPushCallback, i11, str));
    }

    public C27183s(Context context) {
        this.f102307a = context;
    }

    /* renamed from: a */
    public final <T> void m109305a(Callable<T> callable, HonorPushCallback<T> honorPushCallback) {
        a aVar = new a(callable, honorPushCallback);
        C27143b1 c27143b1 = C27143b1.f102237d;
        if (c27143b1.f102239b == null) {
            synchronized (c27143b1.f102240c) {
                try {
                    if (c27143b1.f102239b == null) {
                        c27143b1.f102239b = c27143b1.m109281b();
                    }
                } finally {
                }
            }
        }
        c27143b1.f102239b.execute(aVar);
    }
}
