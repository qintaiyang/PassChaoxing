package com.umeng.message.proguard;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.u9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31262u9 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final /* synthetic */ C31265v1 f120276a;

    public C31262u9(C31265v1 c31265v1) {
        this.f120276a = c31265v1;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f120276a.f120292d) {
            System.currentTimeMillis();
            try {
                C31087f.f119887e.getClass();
                AbstractC31175n.m126785a(activity);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f120276a.f120289a = new WeakReference(activity);
        C31265v1 c31265v1 = this.f120276a;
        if (!c31265v1.f120290b) {
            c31265v1.f120290b = true;
            c31265v1.f120293e = SystemClock.elapsedRealtime();
            if (c31265v1.f120292d) {
                AbstractC31173m8.m126781b(new RunnableC31276w1());
            }
        }
        if (this.f120276a.f120292d) {
            System.currentTimeMillis();
            try {
                C31087f.f119887e.m126716a();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
