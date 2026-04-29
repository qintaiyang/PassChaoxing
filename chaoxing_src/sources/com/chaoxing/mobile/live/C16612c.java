package com.chaoxing.mobile.live;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.chaoxing.mobile.chat.manager.C8695c;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16612c {

    /* renamed from: a */
    public static final AtomicBoolean f59319a = new AtomicBoolean();

    /* renamed from: b */
    public static final Handler f59320b = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.c$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;
        final /* synthetic */ c val$listener;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.live.c$a$a, reason: collision with other inner class name */
        public class RunnableC42107a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42107a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                c cVar = a.this.val$listener;
                if (cVar != null) {
                    cVar.mo63570a();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final Context val$context, final c val$listener) {
            this.val$context = val$context;
            this.val$listener = val$listener;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (AccountManager.m97946E().m98012c0()) {
                C8695c.m32979h(this.val$context.getApplicationContext()).m32989l();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                C8695c.m32979h(this.val$context.getApplicationContext()).m32988k(AccountManager.m97946E().m97969F().getUid());
                C16612c.f59320b.post(new RunnableC42107a());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.c$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;

        public b(final Context val$context) {
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8695c.m32979h(this.val$context.getApplicationContext()).m32989l();
            C16612c.f59319a.set(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.c$c */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface c {
        /* renamed from: a */
        void mo63570a();
    }

    /* renamed from: c */
    public static void m64596c(Context context) {
        m64597d(context, null);
    }

    /* renamed from: d */
    public static void m64597d(Context context, c listener) {
        AtomicBoolean atomicBoolean = f59319a;
        if (!atomicBoolean.get()) {
            new Thread(new a(context, listener)).start();
        }
        if (atomicBoolean.get() && listener != null) {
            listener.mo63570a();
        }
        atomicBoolean.set(true);
    }

    /* renamed from: e */
    public static void m64598e(Context context) {
        if (f59319a.get()) {
            new Thread(new b(context)).start();
        }
    }
}
