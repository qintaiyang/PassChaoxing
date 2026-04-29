package com.chaoxing.study.settings.cache.book;

import android.content.Context;
import at.InterfaceC2800a;
import com.chaoxing.bookshelf.C6661n;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.settings.cache.book.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24860b implements InterfaceC2800a {

    /* renamed from: a */
    public Context f94516a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.settings.cache.book.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6661n.m24289c().m24296i(C24860b.this.f94516a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // at.InterfaceC2800a
    /* renamed from: a */
    public void mo2936a() {
        new Thread(new a()).start();
    }

    public C24860b(Context context) {
        this.f94516a = context.getApplicationContext();
    }
}
