package com.meizu.p369v;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.meizu.p368u.InterfaceC29032a;
import com.meizu.p370w.C29037a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.meizu.v.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HandlerC29036d extends Handler {

    /* renamed from: a */
    private final WeakReference<InterfaceC29032a> f109358a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public HandlerC29036d(InterfaceC29032a interfaceC29032a) {
        super(Looper.getMainLooper());
        this.f109358a = new WeakReference<>(interfaceC29032a);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        NBSRunnableInstrumentation.preRunMethod(this);
        InterfaceC29032a interfaceC29032a = this.f109358a.get();
        if (message.what == 1) {
            if (interfaceC29032a != null) {
                C29037a c29037a = (C29037a) message.obj;
                interfaceC29032a.mo116197a(c29037a.f109359a, c29037a.f109360b);
            }
        } else {
            super.handleMessage(message);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
