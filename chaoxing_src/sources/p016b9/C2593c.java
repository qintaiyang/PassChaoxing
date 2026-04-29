package p016b9;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import ba.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b9.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2593c {

    /* renamed from: a */
    public static final String f1988a = " ActivityLifecycle";

    /* renamed from: e */
    public static int f1992e;

    /* renamed from: f */
    public static boolean f1993f;

    /* renamed from: g */
    public static boolean f1994g;

    /* renamed from: h */
    public static Activity f1995h;

    /* renamed from: b */
    public static final List<InterfaceC2597g> f1989b = new ArrayList();

    /* renamed from: c */
    public static final List<InterfaceC2598h> f1990c = new ArrayList();

    /* renamed from: d */
    public static final List<Activity> f1991d = new ArrayList();

    /* renamed from: i */
    public static final AtomicBoolean f1996i = new AtomicBoolean(false);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b9.c$a */
    public static class a implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
            b.j().i(C2593c.f1988a).f(activity.getClass().getSimpleName() + ": Created");
            C2593c.f1991d.add(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity activity) {
            C2593c.f1991d.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NonNull Activity activity) {
            b.j().i(C2593c.f1988a).f(activity.getClass().getSimpleName() + ": Paused");
            Activity unused = C2593c.f1995h = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostDestroyed(@NonNull Activity activity) {
            super.onActivityPostDestroyed(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreResumed(@NonNull Activity activity) {
            b.j().i(C2593c.f1988a).f(activity.getClass().getSimpleName() + ": PreResumed");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStarted(@NonNull Activity activity) {
            b.j().i(C2593c.f1988a).f(activity.getClass().getSimpleName() + ": PreStarted");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NonNull Activity activity) {
            b.j().i(C2593c.f1988a).f(activity.getClass().getSimpleName() + ": Resumed");
            Activity unused = C2593c.f1995h = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
            b.j().i(C2593c.f1988a).f(activity.getClass().getSimpleName() + ": SaveInstanceState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity activity) {
            b.j().i(C2593c.f1988a).f(activity.getClass().getSimpleName() + ": Started");
            C2593c.m1928e();
            boolean z = C2593c.f1994g;
            boolean unused = C2593c.f1994g = false;
            if (C2593c.f1992e == 1) {
                if (z) {
                    b.j().i(C2593c.f1988a).f("onAppForeground: " + activity.getClass().getSimpleName());
                    Iterator it = C2593c.f1990c.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC2598h) it.next()).m1947a(activity);
                    }
                    return;
                }
                if (!C2593c.f1993f) {
                    boolean unused2 = C2593c.f1993f = true;
                    b.j().i(C2593c.f1988a).f("onAppStarted: " + activity.getClass().getSimpleName());
                    Iterator it2 = C2593c.f1989b.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC2597g) it2.next()).m1946a(activity);
                    }
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NonNull Activity activity) {
            b.j().i(C2593c.f1988a).f(activity.getClass().getSimpleName() + ": Stopped");
            C2593c.m1929f();
            if (C2593c.f1992e == 0) {
                boolean unused = C2593c.f1994g = true;
                b.j().i(C2593c.f1988a).f("onAppBackground: " + activity.getClass().getSimpleName());
                Iterator it = C2593c.f1990c.iterator();
                while (it.hasNext()) {
                    ((InterfaceC2598h) it.next()).m1948b(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostPaused(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStopped(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(@NonNull Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostSaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreSaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m1924a(InterfaceC2597g interfaceC2597g, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            Iterator<InterfaceC2597g> it = f1989b.iterator();
            while (it.hasNext()) {
                if (it.next() == interfaceC2597g) {
                    it.remove();
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m1925b(InterfaceC2598h interfaceC2598h, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            Iterator<InterfaceC2598h> it = f1990c.iterator();
            while (it.hasNext()) {
                if (it.next() == interfaceC2598h) {
                    it.remove();
                    return;
                }
            }
        }
    }

    /* renamed from: e */
    public static /* synthetic */ int m1928e() {
        int i2 = f1992e + 1;
        f1992e = i2;
        return i2;
    }

    /* renamed from: f */
    public static /* synthetic */ int m1929f() {
        int i2 = f1992e - 1;
        f1992e = i2;
        return i2;
    }

    /* renamed from: n */
    public static void m1937n(@Nullable LifecycleOwner lifecycleOwner, @NonNull final InterfaceC2597g interfaceC2597g) {
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: b9.b
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    C2593c.m1924a(interfaceC2597g, lifecycleOwner2, event);
                }
            });
        }
        f1989b.add(interfaceC2597g);
    }

    /* renamed from: o */
    public static void m1938o(@Nullable LifecycleOwner lifecycleOwner, @NonNull final InterfaceC2598h interfaceC2598h) {
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: b9.a
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    C2593c.m1925b(interfaceC2598h, lifecycleOwner2, event);
                }
            });
        }
        f1990c.add(interfaceC2598h);
    }

    /* renamed from: s */
    public static void m1939s(@NonNull Application application) {
        if (f1996i.compareAndSet(false, true)) {
            application.registerActivityLifecycleCallbacks(new a());
        }
    }

    /* renamed from: t */
    public static void m1940t(@NonNull InterfaceC2597g interfaceC2597g) {
        f1989b.remove(interfaceC2597g);
    }

    /* renamed from: u */
    public static void m1941u(@NonNull InterfaceC2598h interfaceC2598h) {
        f1990c.remove(interfaceC2598h);
    }

    @NonNull
    /* renamed from: p */
    public List<Activity> m1942p() {
        return new ArrayList(f1991d);
    }

    @Nullable
    /* renamed from: q */
    public Activity m1943q() {
        return f1995h;
    }

    /* renamed from: r */
    public boolean m1944r() {
        return f1994g;
    }
}
