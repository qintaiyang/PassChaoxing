package com.chaoxing.aicommon.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicommon.utils.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5143n implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public Activity f15129a;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        if (activity == this.f15129a) {
            m15648a(activity, savedInstanceState);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity == this.f15129a) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this);
            mo15640b(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (activity == this.f15129a) {
            m15649c(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (activity == this.f15129a) {
            m15650d(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        if (activity == this.f15129a) {
            m15651e(activity, outState);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (activity == this.f15129a) {
            m15652f(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (activity == this.f15129a) {
            m15653g(activity);
        }
    }

    public C5143n(Activity targetActivity) {
        this.f15129a = targetActivity;
    }

    /* renamed from: b */
    public void mo15640b(Activity activity) {
    }

    /* renamed from: c */
    public void m15649c(Activity activity) {
    }

    /* renamed from: d */
    public void m15650d(Activity activity) {
    }

    /* renamed from: f */
    public void m15652f(Activity activity) {
    }

    /* renamed from: g */
    public void m15653g(Activity activity) {
    }

    /* renamed from: a */
    public void m15648a(Activity activity, Bundle savedInstanceState) {
    }

    /* renamed from: e */
    public void m15651e(Activity activity, Bundle outState) {
    }
}
