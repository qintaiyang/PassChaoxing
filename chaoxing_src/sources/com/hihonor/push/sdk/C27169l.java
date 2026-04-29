package com.hihonor.push.sdk;

import android.content.Context;
import com.hihonor.push.sdk.internal.HonorPushErrorEnum;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27169l {

    /* renamed from: e */
    public static final C27169l f102282e = new C27169l();

    /* renamed from: a */
    public WeakReference<Context> f102283a;

    /* renamed from: b */
    public volatile boolean f102284b = false;

    /* renamed from: c */
    public volatile boolean f102285c = false;

    /* renamed from: d */
    public C27183s f102286d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.hihonor.push.sdk.l$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Runnable f102287a;

        /* renamed from: b */
        public final /* synthetic */ HonorPushCallback f102288b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Runnable runnable, HonorPushCallback honorPushCallback) {
            this.f102287a = runnable;
            this.f102288b = honorPushCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C27169l.this.f102284b) {
                this.f102287a.run();
            } else {
                HonorPushCallback honorPushCallback = this.f102288b;
                if (honorPushCallback != null) {
                    HonorPushErrorEnum honorPushErrorEnum = HonorPushErrorEnum.ERROR_NOT_INITIALIZED;
                    honorPushCallback.onFailure(honorPushErrorEnum.getErrorCode(), honorPushErrorEnum.getMessage());
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public boolean m109301a(Context context) {
        return HonorPushErrorEnum.SUCCESS.statusCode == C27141b.m109277b(context);
    }

    /* renamed from: a */
    public Context m109299a() {
        return this.f102283a.get();
    }

    /* renamed from: a */
    public final void m109300a(Runnable runnable, HonorPushCallback<?> honorPushCallback) {
        C27143b1.m109279a(new a(runnable, honorPushCallback));
    }
}
