package com.baidu.xclient.gdid.p170d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.xclient.gdid.C4848d;
import com.baidu.xclient.gdid.p173j.C4860d;
import com.baidu.xclient.gdid.p173j.HandlerThreadC4858b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* renamed from: com.baidu.xclient.gdid.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4850b extends BroadcastReceiver {

    /* renamed from: a */
    public static String f13742a = "action_tir_mshield";

    /* renamed from: b */
    public boolean f13743b = true;

    @NBSInstrumented
    /* renamed from: com.baidu.xclient.gdid.d.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Intent f13744a;

        /* renamed from: b */
        public final /* synthetic */ Context f13745b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Intent intent, Context context) {
            this.f13744a = intent;
            this.f13745b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            Intent intent;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                intent = this.f13744a;
            } catch (Throwable th) {
                C4860d.m13849a(th);
            }
            if (intent == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            String action = intent.getAction();
            if (C4850b.f13742a.equals(action)) {
                C4848d.m13707a().m13719a(false, true);
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                if (C4850b.this.f13743b) {
                    C4850b.this.f13743b = false;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } else {
                    if (!C4860d.m13850a(this.f13745b)) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    C4848d.m13707a().m13719a(false, false);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public final void m13736a(Context context, Intent intent) {
        HandlerThreadC4858b.m13841a().m13844a(new a(intent, context));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            m13736a(context, intent);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }
}
