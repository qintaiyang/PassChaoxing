package com.umeng.message.proguard;

import android.graphics.Bitmap;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31209q0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C31210q1 f120158a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31209q0(C31210q1 c31210q1) {
        this.f120158a = c31210q1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            C31210q1 c31210q1 = this.f120158a;
            Bitmap bitmap = c31210q1.f120160b.f120166f;
            if (bitmap != null) {
                c31210q1.f120159a.setImageBitmap(bitmap);
                this.f120158a.f120159a.setVisibility(0);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
        } catch (Throwable unused) {
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
