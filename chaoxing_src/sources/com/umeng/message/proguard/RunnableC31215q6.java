package com.umeng.message.proguard;

import android.content.Context;
import android.graphics.Bitmap;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.q6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31215q6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Context f120183a;

    /* renamed from: b */
    public final /* synthetic */ String f120184b;

    /* renamed from: c */
    public final /* synthetic */ WeakReference f120185c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31215q6(Context context, String str, WeakReference weakReference) {
        this.f120183a = context;
        this.f120184b = str;
        this.f120185c = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Bitmap bitmapM126798a = AbstractC31216q7.m126798a(this.f120183a, this.f120184b);
        if (bitmapM126798a != null) {
            C31210q1 c31210q1 = (C31210q1) this.f120185c.get();
            if (c31210q1 != null) {
                c31210q1.f120160b.f120166f = bitmapM126798a;
                c31210q1.f120159a.post(new RunnableC31209q0(c31210q1));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            } else {
                bitmapM126798a.recycle();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
