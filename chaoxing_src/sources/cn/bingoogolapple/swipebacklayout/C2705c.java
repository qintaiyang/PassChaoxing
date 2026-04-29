package cn.bingoogolapple.swipebacklayout;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.SurfaceView;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Stack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cn.bingoogolapple.swipebacklayout.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2705c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: c */
    public static final C2705c f2292c = new C2705c();

    /* renamed from: a */
    public Stack<Activity> f2293a = new Stack<>();

    /* renamed from: b */
    public Set<Class<? extends View>> f2294b = new HashSet();

    @Nullable
    /* renamed from: b */
    public Activity m2336b(Activity activity) {
        try {
            if (this.f2293a.size() <= 1) {
                return null;
            }
            Stack<Activity> stack = this.f2293a;
            Activity activity2 = stack.get(stack.size() - 2);
            try {
                if (activity.equals(activity2)) {
                    int iIndexOf = this.f2293a.indexOf(activity);
                    if (iIndexOf > 0) {
                        return this.f2293a.get(iIndexOf - 1);
                    }
                    if (this.f2293a.size() == 2) {
                        return this.f2293a.lastElement();
                    }
                }
                return activity2;
            } catch (Exception unused) {
                return activity2;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: a */
    public static C2705c m2335a() {
        return f2292c;
    }

    /* renamed from: d */
    public boolean m2338d(View view) {
        return this.f2294b.contains(view.getClass());
    }

    /* renamed from: e */
    public boolean m2339e() {
        return this.f2293a.size() > 1;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.f2293a.add(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.f2293a.remove(activity);
    }

    /* renamed from: c */
    public void m2337c(Application application, List<Class<? extends View>> list) {
        application.registerActivityLifecycleCallbacks(this);
        this.f2294b.add(WebView.class);
        this.f2294b.add(SurfaceView.class);
        if (list != null) {
            this.f2294b.addAll(list);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
