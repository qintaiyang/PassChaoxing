package com.efs.sdk.memleaksdk.monitor.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25660f implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private static final C25660f f98152a = new C25660f();

    /* renamed from: b */
    private boolean f98153b = true;

    /* renamed from: c */
    private String f98154c = "";

    /* renamed from: d */
    private int f98155d;

    /* renamed from: e */
    private boolean f98156e;

    /* renamed from: a */
    public static C25660f m104967a() {
        return f98152a;
    }

    /* renamed from: a */
    public void m104968a(Application application) {
        application.registerActivityLifecycleCallbacks(this);
    }

    /* renamed from: b */
    public String m104969b() {
        return TextUtils.isEmpty(this.f98154c) ? "null" : this.f98154c;
    }

    /* renamed from: c */
    public boolean m104970c() {
        return this.f98153b;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.f98154c = "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f98154c = "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        int i11 = this.f98155d + 1;
        this.f98155d = i11;
        if (i11 == 1 && !this.f98156e) {
            this.f98153b = true;
            C25679y.f98192b.m105056e();
        }
        this.f98154c = activity.getComponentName().flattenToShortString();
    }

    private C25660f() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f98154c = activity.getComponentName().flattenToShortString();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        boolean zIsChangingConfigurations = activity.isChangingConfigurations();
        this.f98156e = zIsChangingConfigurations;
        int i11 = this.f98155d - 1;
        this.f98155d = i11;
        if (i11 == 0 && !zIsChangingConfigurations) {
            this.f98153b = false;
            C25679y.f98192b.m105056e();
        }
        this.f98154c = "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
