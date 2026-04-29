package com.alibaba.sdk.android.httpdns.p094c;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4313a {

    /* renamed from: a */
    private final AtomicBoolean f9055a = new AtomicBoolean(false);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.c.a$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private final Context f9056a;

        /* renamed from: a */
        private final C4313a f9057a;

        /* renamed from: a */
        private final C4326b f9058a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Context context, C4326b c4326b, C4313a c4313a) {
            this.f9056a = context;
            this.f9058a = c4326b;
            this.f9057a = c4313a;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f9057a.f9055a.set(false);
            SharedPreferences.Editor editorEdit = this.f9056a.getSharedPreferences("httpdns_config_" + this.f9058a.m11431b(), 0).edit();
            for (InterfaceC4316d interfaceC4316d : this.f9058a.m11429a()) {
                interfaceC4316d.mo11371a(editorEdit);
            }
            editorEdit.commit();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public void m11357a(Context context, C4326b c4326b) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("httpdns_config_" + c4326b.m11431b(), 0);
        for (InterfaceC4316d interfaceC4316d : c4326b.m11429a()) {
            interfaceC4316d.mo11372a(sharedPreferences);
        }
    }

    /* renamed from: b */
    public void m11358b(Context context, C4326b c4326b) {
        if (this.f9055a.compareAndSet(false, true)) {
            try {
                c4326b.m11436c().execute(new a(context, c4326b, this));
            } catch (Exception unused) {
                this.f9055a.set(false);
            }
        }
    }
}
