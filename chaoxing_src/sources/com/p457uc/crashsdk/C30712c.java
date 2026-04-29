package com.p457uc.crashsdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.p457uc.crashsdk.p458a.C30703a;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.uc.crashsdk.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C30712c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private boolean f117529a = false;

    /* renamed from: b */
    private boolean f117530b = false;

    /* renamed from: a */
    private void m124747a(Activity activity, int i11) {
        if (1 == i11) {
            String unused = C30711b.f117496ad = activity.getComponentName().flattenToShortString();
        } else {
            String unused2 = C30711b.f117496ad = "";
        }
        C30711b.m124676D();
        if (C30716g.m124944M()) {
            C30711b.m124687O();
            synchronized (C30711b.f117494ab) {
                C30711b.f117494ab.put(activity, Integer.valueOf(i11));
                m124746a(i11);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m124747a(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m124747a(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m124747a(activity, 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m124747a(activity, 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        m124747a(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (C30716g.m124944M()) {
            C30711b.m124687O();
            synchronized (C30711b.f117494ab) {
                C30711b.f117494ab.remove(activity);
                m124746a(2);
            }
        }
    }

    /* renamed from: a */
    private void m124746a(int i11) {
        if (C30714e.m124883u()) {
            C30703a.m124545a("crashsdk", "[LifeCycle] ignore state change while crashing");
            return;
        }
        boolean z11 = true;
        boolean z12 = 1 == i11;
        if (z12) {
            z11 = z12;
        } else {
            Iterator it = C30711b.f117494ab.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                if (value != null && ((Integer) value).intValue() == 1) {
                    break;
                }
            }
            z11 = z12;
        }
        if (this.f117529a != z11) {
            C30711b.m124716b(z11);
            this.f117529a = z11;
        }
        boolean zIsEmpty = C30711b.f117494ab.isEmpty();
        if (this.f117530b != zIsEmpty) {
            if (zIsEmpty) {
                C30711b.m124742w();
            }
            this.f117530b = zIsEmpty;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
