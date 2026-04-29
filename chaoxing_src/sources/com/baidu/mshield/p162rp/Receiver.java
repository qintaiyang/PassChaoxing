package com.baidu.mshield.p162rp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.baidu.mshield.sharedpreferences.C5061a;
import com.baidu.mshield.utility.C5064a;
import com.baidu.mshield.utility.C5065b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import org.joda.time.DateTimeConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Receiver extends BroadcastReceiver {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mshield.rp.Receiver$a */
    public class RunnableC5053a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f14299a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5053a(Receiver receiver, Context context) {
            this.f14299a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C5061a c5061aM15413a = C5061a.m15413a(this.f14299a);
            C5064a.m15504a(this.f14299a, c5061aM15413a.m15423J() * DateTimeConstants.MILLIS_PER_HOUR);
            c5061aM15413a.m15437b(System.currentTimeMillis());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public void m15361a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            new Thread(new RunnableC5053a(this, context)).start();
            C5065b.m15520a(context).m15528d();
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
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
                m15361a(context, intent);
            }
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }
}
