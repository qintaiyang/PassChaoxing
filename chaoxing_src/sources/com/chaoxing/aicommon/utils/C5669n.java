package com.chaoxing.aicommon.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicommon.utils.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5669n implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public Activity f16856a;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        if (activity == this.f16856a) {
            m18908a(activity, savedInstanceState);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity == this.f16856a) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this);
            mo18900b(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (activity == this.f16856a) {
            m18909c(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (activity == this.f16856a) {
            m18910d(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        if (activity == this.f16856a) {
            m18911e(activity, outState);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (activity == this.f16856a) {
            m18912f(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (activity == this.f16856a) {
            m18913g(activity);
        }
    }

    public C5669n(Activity targetActivity) {
        this.f16856a = targetActivity;
    }

    /* renamed from: b */
    public void mo18900b(Activity activity) {
    }

    /* renamed from: c */
    public void m18909c(Activity activity) {
    }

    /* renamed from: d */
    public void m18910d(Activity activity) {
    }

    /* renamed from: f */
    public void m18912f(Activity activity) {
    }

    /* renamed from: g */
    public void m18913g(Activity activity) {
    }

    /* renamed from: a */
    public void m18908a(Activity activity, Bundle savedInstanceState) {
    }

    /* renamed from: e */
    public void m18911e(Activity activity, Bundle outState) {
    }
}
