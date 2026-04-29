package com.networkbench.nbslens.nbsnativecrashlib;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.nbslens.nbsnativecrashlib.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C29806a {

    /* renamed from: a */
    private static final C29806a f112868a = new C29806a();

    /* renamed from: d */
    private static final int f112869d = 100;

    /* renamed from: b */
    private LinkedList<Activity> f112870b = null;

    /* renamed from: c */
    private boolean f112871c = false;

    /* renamed from: b */
    public void m120551b() {
        LinkedList<Activity> linkedList = this.f112870b;
        if (linkedList != null) {
            Iterator<Activity> it = linkedList.iterator();
            while (it.hasNext()) {
                it.next().finish();
            }
            this.f112870b.clear();
        }
    }

    /* renamed from: c */
    public boolean m120552c() {
        return this.f112871c;
    }

    private C29806a() {
    }

    /* renamed from: a */
    public static C29806a m120547a() {
        return f112868a;
    }

    /* renamed from: a */
    public void m120550a(Application application) {
        this.f112870b = new LinkedList<>();
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.networkbench.nbslens.nbsnativecrashlib.a.1

            /* renamed from: b */
            private int f112873b = 0;

            /* renamed from: c */
            private boolean f112874c = false;

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                C29806a.this.f112870b.addFirst(activity);
                if (C29806a.this.f112870b.size() > 100) {
                    C29806a.this.f112870b.removeLast();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                C29806a.this.f112870b.remove(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                int i11 = this.f112873b + 1;
                this.f112873b = i11;
                if (i11 != 1 || this.f112874c) {
                    return;
                }
                C29806a.this.f112871c = true;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                boolean zIsChangingConfigurations = activity.isChangingConfigurations();
                this.f112874c = zIsChangingConfigurations;
                int i11 = this.f112873b - 1;
                this.f112873b = i11;
                if (i11 == 0 && !zIsChangingConfigurations) {
                    C29806a.this.f112871c = false;
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }
        });
    }
}
