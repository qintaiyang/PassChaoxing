package com.umeng.crash;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.crash.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C30975e implements Application.ActivityLifecycleCallbacks {

    /* renamed from: c */
    private static final C30975e f119530c = new C30975e();

    /* renamed from: a */
    boolean f119531a;

    /* renamed from: b */
    String f119532b = "";

    /* renamed from: d */
    private final LinkedList<Activity> f119533d = new LinkedList<>();

    /* renamed from: e */
    private int f119534e;

    /* renamed from: f */
    private boolean f119535f;

    /* renamed from: a */
    public static C30975e m126523a() {
        return f119530c;
    }

    /* renamed from: b */
    public final void m126524b() {
        Iterator<Activity> it = this.f119533d.iterator();
        while (it.hasNext()) {
            it.next().finish();
        }
        this.f119533d.clear();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.f119533d.addFirst(activity);
        if (this.f119533d.size() > 10) {
            this.f119533d.removeLast();
        }
        this.f119532b = "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f119533d.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f119532b = "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        int i11 = this.f119534e + 1;
        this.f119534e = i11;
        if (i11 == 1 && !this.f119535f) {
            this.f119531a = true;
        }
        this.f119532b = activity.getComponentName().flattenToShortString();
    }

    private C30975e() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f119532b = activity.getComponentName().flattenToShortString();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        boolean zIsChangingConfigurations = activity.isChangingConfigurations();
        this.f119535f = zIsChangingConfigurations;
        int i11 = this.f119534e - 1;
        this.f119534e = i11;
        if (i11 == 0 && !zIsChangingConfigurations) {
            this.f119531a = false;
        }
        this.f119532b = "";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
