package com.chaoxing.library.app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.helper.C8162a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.app.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8105f implements Application.ActivityLifecycleCallbacks {

    /* renamed from: b */
    public WeakReference<Activity> f26352b;

    /* renamed from: e */
    public boolean f26355e;

    /* renamed from: f */
    public boolean f26356f;

    /* renamed from: g */
    public int f26357g;

    /* renamed from: a */
    public Handler f26351a = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public CopyOnWriteArrayList<WeakReference<Activity>> f26353c = new CopyOnWriteArrayList<>();

    /* renamed from: d */
    public CopyOnWriteArrayList<WeakReference<InterfaceC8103d>> f26354d = new CopyOnWriteArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.f$a */
    public class a implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC8103d f26358a;

        /* renamed from: b */
        public final /* synthetic */ Activity f26359b;

        public a(final InterfaceC8103d val$listener, final Activity val$activity) {
            this.f26358a = val$listener;
            this.f26359b = val$activity;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            this.f26358a.mo4566c(this.f26359b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.library.app.f$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Activity val$activity;

        public b(final Activity val$activity) {
            this.val$activity = val$activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!this.val$activity.isFinishing()) {
                C8162a.m31304d(this.val$activity, C8108i.m31053c().m31055d());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.library.app.f$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Activity val$activity;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.library.app.f$c$a */
        public class a implements InterfaceC33958d {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC8103d f26361a;

            public a(final InterfaceC8103d val$listener) {
                this.f26361a = val$listener;
            }

            @Override // ie.InterfaceC33958d
            public void run() throws Throwable {
                this.f26361a.mo4564a(c.this.val$activity);
            }
        }

        public c(final Activity val$activity) {
            this.val$activity = val$activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C8105f.this.f26356f) {
                Iterator it = C8105f.this.f26354d.iterator();
                while (it.hasNext()) {
                    InterfaceC8103d interfaceC8103d = (InterfaceC8103d) ((WeakReference) it.next()).get();
                    if (interfaceC8103d != null) {
                        C33968n.m137221b(new a(interfaceC8103d));
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.f$d */
    public class d implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC8103d f26363a;

        /* renamed from: b */
        public final /* synthetic */ Activity f26364b;

        public d(final InterfaceC8103d val$listener, final Activity val$activity) {
            this.f26363a = val$listener;
            this.f26364b = val$activity;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            this.f26363a.mo4565b(this.f26364b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.app.f$e */
    public class e implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ Activity f26366a;

        public e(final Activity val$activity) {
            this.f26366a = val$activity;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            Activity activity = this.f26366a;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            this.f26366a.finish();
        }
    }

    /* renamed from: c */
    public void m30997c(InterfaceC8103d appFrontBackSwitchListener) {
        WeakReference<InterfaceC8103d> next;
        Iterator<WeakReference<InterfaceC8103d>> it = this.f26354d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next.get() == appFrontBackSwitchListener) {
                    break;
                }
            }
        }
        if (next != null) {
            this.f26354d.remove(next);
        }
        this.f26354d.add(new WeakReference<>(appFrontBackSwitchListener));
    }

    /* renamed from: d */
    public Activity m30998d(Class<? extends Activity> activityClazz) {
        for (int size = this.f26353c.size() - 1; size >= 0; size--) {
            Activity activity = this.f26353c.get(size).get();
            if (activity != null && activity.getClass() == activityClazz) {
                return activity;
            }
        }
        return null;
    }

    @MainThread
    /* renamed from: f */
    public void m31000f() {
        Iterator<WeakReference<Activity>> it = this.f26353c.iterator();
        while (it.hasNext()) {
            C33968n.m137221b(new e(it.next().get()));
        }
    }

    /* renamed from: g */
    public List<WeakReference<Activity>> m31001g() {
        return this.f26353c;
    }

    /* renamed from: h */
    public Activity m31002h() {
        WeakReference<Activity> weakReference = this.f26352b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @MainThread
    /* renamed from: i */
    public Activity m31003i(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f26353c);
            for (int size = arrayList.size() - 1; size > 0; size--) {
                Activity activity2 = (Activity) ((WeakReference) arrayList.get(size)).get();
                if (activity2 != null && !activity2.isFinishing() && activity2 == activity) {
                    return (Activity) ((WeakReference) arrayList.get(size - 1)).get();
                }
            }
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: j */
    public boolean m31004j() {
        return this.f26356f;
    }

    /* renamed from: k */
    public void m31005k(InterfaceC8103d appFrontBackSwitchListener) {
        Iterator<WeakReference<InterfaceC8103d>> it = this.f26354d.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC8103d> next = it.next();
            if (next.get() == appFrontBackSwitchListener) {
                this.f26354d.remove(next);
            }
        }
    }

    /* renamed from: e */
    public void m30999e(Class<? extends Activity> activityClazz) {
        Activity activityM30998d = m30998d(activityClazz);
        if (activityM30998d != null && !activityM30998d.isFinishing()) {
            activityM30998d.finish();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(final Activity activity, Bundle savedInstanceState) {
        C6335d.m22919d().m23008u().mo22935D("onActivityCreated: " + activity.getClass().getName());
        this.f26353c.add(new WeakReference<>(activity));
        boolean z11 = this.f26355e;
        this.f26355e = true;
        if (!z11 && this.f26357g == 0) {
            C6335d.m22919d().m23008u().mo22935D("firstActivityCreated: " + activity.getClass().getName());
            Iterator<WeakReference<InterfaceC8103d>> it = this.f26354d.iterator();
            while (it.hasNext()) {
                InterfaceC8103d interfaceC8103d = it.next().get();
                if (interfaceC8103d != null) {
                    C33968n.m137221b(new a(interfaceC8103d, activity));
                }
            }
        }
        this.f26351a.post(new b(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        C6335d.m22919d().m23008u().mo22935D("onActivityDestroyed: " + activity.getClass().getName());
        Iterator<WeakReference<Activity>> it = this.f26353c.iterator();
        while (it.hasNext()) {
            WeakReference<Activity> next = it.next();
            if (next.get() == activity) {
                this.f26353c.remove(next);
                return;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        C6335d.m22919d().m23008u().mo22935D("onActivityPaused: " + activity.getClass().getName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        C6335d.m22919d().m23008u().mo22935D("onActivityResumed: " + activity.getClass().getName());
        this.f26352b = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        C6335d.m22919d().m23008u().mo22935D("onActivitySaveInstanceState: " + activity.getClass().getName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        C6335d.m22919d().mo22935D("onActivityStarted: " + activity.getClass().getName());
        int i11 = this.f26357g + 1;
        this.f26357g = i11;
        boolean z11 = this.f26356f;
        this.f26356f = false;
        if (i11 == 1 && z11) {
            this.f26351a.postDelayed(new c(activity), 500L);
            C6335d.m22919d().m23008u().mo22935D("onAppForeground: " + activity.getClass().getName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        C6335d.m22919d().m23008u().mo22935D("onActivityStopped: " + activity.getClass().getName());
        int i11 = this.f26357g - 1;
        this.f26357g = i11;
        if (i11 == 0) {
            this.f26356f = true;
            C6335d.m22919d().m23008u().mo22935D("onAppBackground: " + activity.getClass().getName());
            Iterator<WeakReference<InterfaceC8103d>> it = this.f26354d.iterator();
            while (it.hasNext()) {
                InterfaceC8103d interfaceC8103d = it.next().get();
                if (interfaceC8103d != null) {
                    C33968n.m137221b(new d(interfaceC8103d, activity));
                }
            }
        }
    }
}
