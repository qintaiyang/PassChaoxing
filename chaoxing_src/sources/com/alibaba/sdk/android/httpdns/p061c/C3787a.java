package com.alibaba.sdk.android.httpdns.p061c;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3787a {

    /* renamed from: a */
    private final AtomicBoolean f7328a = new AtomicBoolean(false);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.c.a$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private final Context f7329a;

        /* renamed from: a */
        private final C3787a f7330a;

        /* renamed from: a */
        private final C3800b f7331a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Context context, C3800b c3800b, C3787a c3787a) {
            this.f7329a = context;
            this.f7331a = c3800b;
            this.f7330a = c3787a;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f7330a.f7328a.set(false);
            SharedPreferences.Editor editorEdit = this.f7329a.getSharedPreferences("httpdns_config_" + this.f7331a.m8149b(), 0).edit();
            for (InterfaceC3790d interfaceC3790d : this.f7331a.m8147a()) {
                interfaceC3790d.mo8089a(editorEdit);
            }
            editorEdit.commit();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public void m8075a(Context context, C3800b c3800b) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("httpdns_config_" + c3800b.m8149b(), 0);
        for (InterfaceC3790d interfaceC3790d : c3800b.m8147a()) {
            interfaceC3790d.mo8090a(sharedPreferences);
        }
    }

    /* renamed from: b */
    public void m8076b(Context context, C3800b c3800b) {
        if (this.f7328a.compareAndSet(false, true)) {
            try {
                c3800b.m8154c().execute(new a(context, c3800b, this));
            } catch (Exception unused) {
                this.f7328a.set(false);
            }
        }
    }
}
