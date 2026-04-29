package com.umeng.message.proguard;

import android.app.Activity;
import android.view.WindowManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31186o implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Activity f120111a;

    /* renamed from: b */
    public final /* synthetic */ C30996a4 f120112b;

    /* renamed from: c */
    public final /* synthetic */ C31028b f120113c;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31186o(Activity activity, C30996a4 c30996a4, C31028b c31028b) {
        this.f120111a = activity;
        this.f120112b = c30996a4;
        this.f120113c = c31028b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z11;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            if (this.f120111a.isFinishing()) {
                UPLog.m126626e("Pop", "Activity finish. cannot show");
                try {
                    this.f120113c.m126665a(this.f120112b.f119684a, false);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } catch (Throwable th2) {
                    UPLog.m126626e("Pop", "callback fail", th2.getMessage());
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            C31230s c31230s = AbstractC31175n.f120087a;
            C30996a4 c30996a4 = c31230s.f120225a;
            ViewOnTouchListenerC30992a0 viewOnTouchListenerC30992a0 = null;
            if (c30996a4 == null ? false : c30996a4.f119685b.isShown()) {
                Activity activity = this.f120111a;
                if (!activity.isFinishing()) {
                    C30996a4 c30996a42 = c31230s.f120225a;
                    if (c30996a42 == null ? false : c30996a42.f119685b.isShown()) {
                        activity.runOnUiThread(new RunnableC31208q((WindowManager) activity.getSystemService("window"), c31230s.f120225a.f119685b));
                        c31230s.f120225a = null;
                    }
                }
            }
            WindowManager windowManager = (WindowManager) this.f120111a.getSystemService("window");
            C30996a4 c30996a43 = this.f120112b;
            C31241t c31241t = c30996a43.f119685b;
            if (C31087f.f119887e.f119891d.f120047g) {
                ViewOnClickListenerC30994a2 viewOnClickListenerC30994a2 = c30996a43.f119686c;
                if (viewOnClickListenerC30994a2 != null) {
                    viewOnTouchListenerC30992a0 = new ViewOnTouchListenerC30992a0(c31241t, new C31219r(viewOnClickListenerC30994a2));
                }
                this.f120112b.f119685b.setOnTouchListener(viewOnTouchListenerC30992a0);
            }
            windowManager.addView(c31241t, C31230s.m126811a(this.f120111a, this.f120112b.f119687d));
            c31230s.f120225a = this.f120112b;
            try {
                C31230s.m126812a(c31241t);
            } catch (Throwable th3) {
                th = th3;
                z11 = true;
                try {
                    UPLog.m126626e("Pop", "show fail", th.getMessage());
                    try {
                        this.f120113c.m126665a(this.f120112b.f119684a, z11);
                    } catch (Throwable th4) {
                        UPLog.m126626e("Pop", "callback fail", th4.getMessage());
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th5) {
                    try {
                        this.f120113c.m126665a(this.f120112b.f119684a, z11);
                    } catch (Throwable th6) {
                        UPLog.m126626e("Pop", "callback fail", th6.getMessage());
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th5;
                }
            }
            try {
                this.f120113c.m126665a(this.f120112b.f119684a, true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th7) {
                UPLog.m126626e("Pop", "callback fail", th7.getMessage());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        } catch (Throwable th8) {
            th = th8;
            z11 = false;
        }
    }
}
