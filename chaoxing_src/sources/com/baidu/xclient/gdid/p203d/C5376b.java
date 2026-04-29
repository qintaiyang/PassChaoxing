package com.baidu.xclient.gdid.p203d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.xclient.gdid.C5374d;
import com.baidu.xclient.gdid.p206j.C5386d;
import com.baidu.xclient.gdid.p206j.HandlerThreadC5384b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* renamed from: com.baidu.xclient.gdid.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5376b extends BroadcastReceiver {

    /* renamed from: a */
    public static String f15469a = "action_tir_mshield";

    /* renamed from: b */
    public boolean f15470b = true;

    @NBSInstrumented
    /* renamed from: com.baidu.xclient.gdid.d.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Intent f15471a;

        /* renamed from: b */
        public final /* synthetic */ Context f15472b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Intent intent, Context context) {
            this.f15471a = intent;
            this.f15472b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            Intent intent;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                intent = this.f15471a;
            } catch (Throwable th2) {
                C5386d.m17130a(th2);
            }
            if (intent == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            String action = intent.getAction();
            if (C5376b.f15469a.equals(action)) {
                C5374d.m16988a().m17000a(false, true);
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                if (C5376b.this.f15470b) {
                    C5376b.this.f15470b = false;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } else {
                    if (!C5386d.m17131a(this.f15472b)) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    C5374d.m16988a().m17000a(false, false);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public final void m17017a(Context context, Intent intent) {
        HandlerThreadC5384b.m17122a().m17125a(new a(intent, context));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            m17017a(context, intent);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }
}
