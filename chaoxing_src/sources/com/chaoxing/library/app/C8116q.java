package com.chaoxing.library.app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.app.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8116q implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public Activity f26387a;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        if (activity == this.f26387a) {
            m31066a(activity, savedInstanceState);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity == this.f26387a) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this);
            mo31067b(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (activity == this.f26387a) {
            m31068c(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (activity == this.f26387a) {
            m31069d(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        if (activity == this.f26387a) {
            m31070e(activity, outState);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (activity == this.f26387a) {
            m31071f(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (activity == this.f26387a) {
            m31072g(activity);
        }
    }

    public C8116q(Activity targetActivity) {
        this.f26387a = targetActivity;
    }

    /* renamed from: b */
    public void mo31067b(Activity activity) {
    }

    /* renamed from: c */
    public void m31068c(Activity activity) {
    }

    /* renamed from: d */
    public void m31069d(Activity activity) {
    }

    /* renamed from: f */
    public void m31071f(Activity activity) {
    }

    /* renamed from: g */
    public void m31072g(Activity activity) {
    }

    /* renamed from: a */
    public void m31066a(Activity activity, Bundle savedInstanceState) {
    }

    /* renamed from: e */
    public void m31070e(Activity activity, Bundle outState) {
    }
}
