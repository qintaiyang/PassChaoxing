package com.umeng.analytics.pro;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(14)
/* renamed from: com.umeng.analytics.pro.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30845o implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private static C30845o f118584a = new C30845o();

    /* renamed from: b */
    private final int f118585b = 3000;

    /* renamed from: c */
    private boolean f118586c = false;

    /* renamed from: d */
    private boolean f118587d = true;

    /* renamed from: e */
    private Handler f118588e = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    private ArrayList<InterfaceC30846p> f118589f = new ArrayList<>();

    /* renamed from: g */
    private a f118590g = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.umeng.analytics.pro.o$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C30845o.this.f118586c && C30845o.this.f118587d) {
                C30845o.this.f118586c = false;
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> went background.");
                for (int i11 = 0; i11 < C30845o.this.f118589f.size(); i11++) {
                    ((InterfaceC30846p) C30845o.this.f118589f.get(i11)).mo125061n();
                }
            } else {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> still foreground.");
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f118587d = true;
        a aVar = this.f118590g;
        if (aVar != null) {
            this.f118588e.removeCallbacks(aVar);
            this.f118588e.postDelayed(this.f118590g, 3000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f118587d = false;
        this.f118586c = true;
        a aVar = this.f118590g;
        if (aVar != null) {
            this.f118588e.removeCallbacks(aVar);
        }
    }

    /* renamed from: b */
    public synchronized void m125713b(InterfaceC30846p interfaceC30846p) {
        if (interfaceC30846p != null) {
            for (int i11 = 0; i11 < this.f118589f.size(); i11++) {
                try {
                    if (this.f118589f.get(i11) == interfaceC30846p) {
                        this.f118589f.remove(i11);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private C30845o() {
    }

    /* renamed from: a */
    public static void m125707a(Context context) {
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(f118584a);
        }
    }

    /* renamed from: a */
    public static C30845o m125706a() {
        return f118584a;
    }

    /* renamed from: a */
    public synchronized void m125712a(InterfaceC30846p interfaceC30846p) {
        if (interfaceC30846p != null) {
            this.f118589f.add(interfaceC30846p);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
