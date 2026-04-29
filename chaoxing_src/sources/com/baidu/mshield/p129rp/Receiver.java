package com.baidu.mshield.p129rp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.baidu.mshield.sharedpreferences.C4535a;
import com.baidu.mshield.utility.C4538a;
import com.baidu.mshield.utility.C4539b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Receiver extends BroadcastReceiver {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mshield.rp.Receiver$a */
    public class RunnableC4527a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f12572a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC4527a(Receiver receiver, Context context) {
            this.f12572a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4535a c4535aM12132a = C4535a.m12132a(this.f12572a);
            C4538a.m12223a(this.f12572a, c4535aM12132a.m12142J() * 3600000);
            c4535aM12132a.m12156b(System.currentTimeMillis());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public void m12080a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            new Thread(new RunnableC4527a(this, context)).start();
            C4539b.m12239a(context).m12247d();
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action) && action.equals("com.b.r.p")) {
                m12080a(context, intent);
            }
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }
}
