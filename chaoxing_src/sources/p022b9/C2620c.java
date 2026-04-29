package p022b9;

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
public class C2620c {

    /* renamed from: a */
    public static final String f2020a = " ActivityLifecycle";

    /* renamed from: e */
    public static int f2024e;

    /* renamed from: f */
    public static boolean f2025f;

    /* renamed from: g */
    public static boolean f2026g;

    /* renamed from: h */
    public static Activity f2027h;

    /* renamed from: b */
    public static final List<InterfaceC2624g> f2021b = new ArrayList();

    /* renamed from: c */
    public static final List<InterfaceC2625h> f2022c = new ArrayList();

    /* renamed from: d */
    public static final List<Activity> f2023d = new ArrayList();

    /* renamed from: i */
    public static final AtomicBoolean f2028i = new AtomicBoolean(false);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b9.c$a */
    public static class a implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
            b.j().i(C2620c.f2020a).f(activity.getClass().getSimpleName() + ": Created");
            C2620c.f2023d.add(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity activity) {
            C2620c.f2023d.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NonNull Activity activity) {
            b.j().i(C2620c.f2020a).f(activity.getClass().getSimpleName() + ": Paused");
            Activity unused = C2620c.f2027h = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostDestroyed(@NonNull Activity activity) {
            super.onActivityPostDestroyed(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreResumed(@NonNull Activity activity) {
            b.j().i(C2620c.f2020a).f(activity.getClass().getSimpleName() + ": PreResumed");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStarted(@NonNull Activity activity) {
            b.j().i(C2620c.f2020a).f(activity.getClass().getSimpleName() + ": PreStarted");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NonNull Activity activity) {
            b.j().i(C2620c.f2020a).f(activity.getClass().getSimpleName() + ": Resumed");
            Activity unused = C2620c.f2027h = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
            b.j().i(C2620c.f2020a).f(activity.getClass().getSimpleName() + ": SaveInstanceState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity activity) {
            b.j().i(C2620c.f2020a).f(activity.getClass().getSimpleName() + ": Started");
            C2620c.m1994e();
            boolean z9 = C2620c.f2026g;
            boolean unused = C2620c.f2026g = false;
            if (C2620c.f2024e == 1) {
                if (z9) {
                    b.j().i(C2620c.f2020a).f("onAppForeground: " + activity.getClass().getSimpleName());
                    Iterator it = C2620c.f2022c.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC2625h) it.next()).m2013a(activity);
                    }
                    return;
                }
                if (!C2620c.f2025f) {
                    boolean unused2 = C2620c.f2025f = true;
                    b.j().i(C2620c.f2020a).f("onAppStarted: " + activity.getClass().getSimpleName());
                    Iterator it2 = C2620c.f2021b.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC2624g) it2.next()).m2012a(activity);
                    }
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NonNull Activity activity) {
            b.j().i(C2620c.f2020a).f(activity.getClass().getSimpleName() + ": Stopped");
            C2620c.m1995f();
            if (C2620c.f2024e == 0) {
                boolean unused = C2620c.f2026g = true;
                b.j().i(C2620c.f2020a).f("onAppBackground: " + activity.getClass().getSimpleName());
                Iterator it = C2620c.f2022c.iterator();
                while (it.hasNext()) {
                    ((InterfaceC2625h) it.next()).m2014b(activity);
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
    public static /* synthetic */ void m1990a(InterfaceC2624g interfaceC2624g, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            Iterator<InterfaceC2624g> it = f2021b.iterator();
            while (it.hasNext()) {
                if (it.next() == interfaceC2624g) {
                    it.remove();
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m1991b(InterfaceC2625h interfaceC2625h, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            Iterator<InterfaceC2625h> it = f2022c.iterator();
            while (it.hasNext()) {
                if (it.next() == interfaceC2625h) {
                    it.remove();
                    return;
                }
            }
        }
    }

    /* renamed from: e */
    public static /* synthetic */ int m1994e() {
        int i9 = f2024e + 1;
        f2024e = i9;
        return i9;
    }

    /* renamed from: f */
    public static /* synthetic */ int m1995f() {
        int i9 = f2024e - 1;
        f2024e = i9;
        return i9;
    }

    /* renamed from: n */
    public static void m2003n(@Nullable LifecycleOwner lifecycleOwner, @NonNull final InterfaceC2624g interfaceC2624g) {
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: b9.b
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    C2620c.m1990a(interfaceC2624g, lifecycleOwner2, event);
                }
            });
        }
        f2021b.add(interfaceC2624g);
    }

    /* renamed from: o */
    public static void m2004o(@Nullable LifecycleOwner lifecycleOwner, @NonNull final InterfaceC2625h interfaceC2625h) {
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: b9.a
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    C2620c.m1991b(interfaceC2625h, lifecycleOwner2, event);
                }
            });
        }
        f2022c.add(interfaceC2625h);
    }

    /* renamed from: s */
    public static void m2005s(@NonNull Application application) {
        if (f2028i.compareAndSet(false, true)) {
            application.registerActivityLifecycleCallbacks(new a());
        }
    }

    /* renamed from: t */
    public static void m2006t(@NonNull InterfaceC2624g interfaceC2624g) {
        f2021b.remove(interfaceC2624g);
    }

    /* renamed from: u */
    public static void m2007u(@NonNull InterfaceC2625h interfaceC2625h) {
        f2022c.remove(interfaceC2625h);
    }

    @NonNull
    /* renamed from: p */
    public List<Activity> m2008p() {
        return new ArrayList(f2023d);
    }

    @Nullable
    /* renamed from: q */
    public Activity m2009q() {
        return f2027h;
    }

    /* renamed from: r */
    public boolean m2010r() {
        return f2026g;
    }
}
