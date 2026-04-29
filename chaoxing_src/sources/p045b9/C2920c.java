package p045b9;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import ba.C2934b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b9.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2920c {

    /* renamed from: a */
    public static final String f2948a = " ActivityLifecycle";

    /* renamed from: e */
    public static int f2952e;

    /* renamed from: f */
    public static boolean f2953f;

    /* renamed from: g */
    public static boolean f2954g;

    /* renamed from: h */
    public static Activity f2955h;

    /* renamed from: b */
    public static final List<InterfaceC2924g> f2949b = new ArrayList();

    /* renamed from: c */
    public static final List<InterfaceC2925h> f2950c = new ArrayList();

    /* renamed from: d */
    public static final List<Activity> f2951d = new ArrayList();

    /* renamed from: i */
    public static final AtomicBoolean f2956i = new AtomicBoolean(false);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b9.c$a */
    public static class a implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
            C2934b.m4126j().m4162i(C2920c.f2948a).m4159f(activity.getClass().getSimpleName() + ": Created");
            C2920c.f2951d.add(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NonNull Activity activity) {
            C2920c.f2951d.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NonNull Activity activity) {
            C2934b.m4126j().m4162i(C2920c.f2948a).m4159f(activity.getClass().getSimpleName() + ": Paused");
            Activity unused = C2920c.f2955h = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostDestroyed(@NonNull Activity activity) {
            super.onActivityPostDestroyed(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreResumed(@NonNull Activity activity) {
            C2934b.m4126j().m4162i(C2920c.f2948a).m4159f(activity.getClass().getSimpleName() + ": PreResumed");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStarted(@NonNull Activity activity) {
            C2934b.m4126j().m4162i(C2920c.f2948a).m4159f(activity.getClass().getSimpleName() + ": PreStarted");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NonNull Activity activity) {
            C2934b.m4126j().m4162i(C2920c.f2948a).m4159f(activity.getClass().getSimpleName() + ": Resumed");
            Activity unused = C2920c.f2955h = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
            C2934b.m4126j().m4162i(C2920c.f2948a).m4159f(activity.getClass().getSimpleName() + ": SaveInstanceState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NonNull Activity activity) {
            C2934b.m4126j().m4162i(C2920c.f2948a).m4159f(activity.getClass().getSimpleName() + ": Started");
            C2920c.m4091e();
            boolean z11 = C2920c.f2954g;
            boolean unused = C2920c.f2954g = false;
            if (C2920c.f2952e == 1) {
                if (z11) {
                    C2934b.m4126j().m4162i(C2920c.f2948a).m4159f("onAppForeground: " + activity.getClass().getSimpleName());
                    Iterator it = C2920c.f2950c.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC2925h) it.next()).mo4110a(activity);
                    }
                    return;
                }
                if (!C2920c.f2953f) {
                    boolean unused2 = C2920c.f2953f = true;
                    C2934b.m4126j().m4162i(C2920c.f2948a).m4159f("onAppStarted: " + activity.getClass().getSimpleName());
                    Iterator it2 = C2920c.f2949b.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC2924g) it2.next()).m4109a(activity);
                    }
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NonNull Activity activity) {
            C2934b.m4126j().m4162i(C2920c.f2948a).m4159f(activity.getClass().getSimpleName() + ": Stopped");
            C2920c.m4092f();
            if (C2920c.f2952e == 0) {
                boolean unused = C2920c.f2954g = true;
                C2934b.m4126j().m4162i(C2920c.f2948a).m4159f("onAppBackground: " + activity.getClass().getSimpleName());
                Iterator it = C2920c.f2950c.iterator();
                while (it.hasNext()) {
                    ((InterfaceC2925h) it.next()).mo4111b(activity);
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
    public static /* synthetic */ void m4087a(InterfaceC2924g interfaceC2924g, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            Iterator<InterfaceC2924g> it = f2949b.iterator();
            while (it.hasNext()) {
                if (it.next() == interfaceC2924g) {
                    it.remove();
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m4088b(InterfaceC2925h interfaceC2925h, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            Iterator<InterfaceC2925h> it = f2950c.iterator();
            while (it.hasNext()) {
                if (it.next() == interfaceC2925h) {
                    it.remove();
                    return;
                }
            }
        }
    }

    /* renamed from: e */
    public static /* synthetic */ int m4091e() {
        int i11 = f2952e + 1;
        f2952e = i11;
        return i11;
    }

    /* renamed from: f */
    public static /* synthetic */ int m4092f() {
        int i11 = f2952e - 1;
        f2952e = i11;
        return i11;
    }

    /* renamed from: n */
    public static void m4100n(@Nullable LifecycleOwner lifecycleOwner, @NonNull final InterfaceC2924g interfaceC2924g) {
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: b9.b
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    C2920c.m4087a(interfaceC2924g, lifecycleOwner2, event);
                }
            });
        }
        f2949b.add(interfaceC2924g);
    }

    /* renamed from: o */
    public static void m4101o(@Nullable LifecycleOwner lifecycleOwner, @NonNull final InterfaceC2925h interfaceC2925h) {
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: b9.a
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    C2920c.m4088b(interfaceC2925h, lifecycleOwner2, event);
                }
            });
        }
        f2950c.add(interfaceC2925h);
    }

    /* renamed from: s */
    public static void m4102s(@NonNull Application application) {
        if (f2956i.compareAndSet(false, true)) {
            application.registerActivityLifecycleCallbacks(new a());
        }
    }

    /* renamed from: t */
    public static void m4103t(@NonNull InterfaceC2924g interfaceC2924g) {
        f2949b.remove(interfaceC2924g);
    }

    /* renamed from: u */
    public static void m4104u(@NonNull InterfaceC2925h interfaceC2925h) {
        f2950c.remove(interfaceC2925h);
    }

    @NonNull
    /* renamed from: p */
    public List<Activity> m4105p() {
        return new ArrayList(f2951d);
    }

    @Nullable
    /* renamed from: q */
    public Activity m4106q() {
        return f2955h;
    }

    /* renamed from: r */
    public boolean m4107r() {
        return f2954g;
    }
}
