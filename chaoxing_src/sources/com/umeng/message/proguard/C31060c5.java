package com.umeng.message.proguard;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.c5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31060c5 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final /* synthetic */ C31063c8 f119838a;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        try {
            this.f119838a.f119841a = new WeakReference(activity);
            C31063c8 c31063c8 = this.f119838a;
            if (!c31063c8.f119842b) {
                c31063c8.f119842b = true;
            }
            C31061c6 c31061c6 = c31063c8.f119844d;
            if (c31061c6 != null && !c31061c6.f119839a.isEmpty()) {
                Iterator it = c31061c6.f119839a.iterator();
                while (it.hasNext()) {
                    ((AbstractC31062c7) it.next()).mo126691c(activity);
                }
            }
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("AppLC"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
    }

    public C31060c5(C31063c8 c31063c8) {
        this.f119838a = c31063c8;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        try {
            C31061c6 c31061c6 = this.f119838a.f119844d;
            if (c31061c6 != null && !c31061c6.f119839a.isEmpty()) {
                Iterator it = c31061c6.f119839a.iterator();
                while (it.hasNext()) {
                    ((AbstractC31062c7) it.next()).mo126688a(activity);
                }
            }
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("AppLC"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        try {
            C31061c6 c31061c6 = this.f119838a.f119844d;
            if (c31061c6 != null && !c31061c6.f119839a.isEmpty()) {
                Iterator it = c31061c6.f119839a.iterator();
                while (it.hasNext()) {
                    ((AbstractC31062c7) it.next()).mo126690b(activity);
                }
            }
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("AppLC"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        try {
            C31061c6 c31061c6 = this.f119838a.f119844d;
            if (c31061c6 != null && !c31061c6.f119839a.isEmpty()) {
                Iterator it = c31061c6.f119839a.iterator();
                while (it.hasNext()) {
                    ((AbstractC31062c7) it.next()).mo126692d(activity);
                }
            }
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("AppLC"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        try {
            C31061c6 c31061c6 = this.f119838a.f119844d;
            if (c31061c6 != null && !c31061c6.f119839a.isEmpty()) {
                Iterator it = c31061c6.f119839a.iterator();
                while (it.hasNext()) {
                    ((AbstractC31062c7) it.next()).mo126693e(activity);
                }
            }
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("AppLC"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
