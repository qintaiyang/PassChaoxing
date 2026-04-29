package p759m4;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5663h;
import com.chaoxing.aicommon.utils.InterfaceC5656a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37629b implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final Handler f138682a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public final CopyOnWriteArrayList<WeakReference<Activity>> f138683b = new CopyOnWriteArrayList<>();

    /* renamed from: c */
    public final CopyOnWriteArrayList<WeakReference<InterfaceC37630c>> f138684c = new CopyOnWriteArrayList<>();

    /* renamed from: d */
    public WeakReference<Activity> f138685d;

    /* renamed from: e */
    public boolean f138686e;

    /* renamed from: f */
    public boolean f138687f;

    /* renamed from: g */
    public int f138688g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m4.b$a */
    public class a implements InterfaceC5656a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC37630c f138689a;

        /* renamed from: b */
        public final /* synthetic */ Activity f138690b;

        public a(final InterfaceC37630c val$listener, final Activity val$activity) {
            this.f138689a = val$listener;
            this.f138690b = val$activity;
        }

        @Override // com.chaoxing.aicommon.utils.InterfaceC5656a
        public void run() throws Throwable {
            this.f138689a.m154690c(this.f138690b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m4.b$b */
    public class b implements InterfaceC5656a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC37630c f138692a;

        /* renamed from: b */
        public final /* synthetic */ Activity f138693b;

        public b(final InterfaceC37630c val$listener, final Activity val$activity) {
            this.f138692a = val$listener;
            this.f138693b = val$activity;
        }

        @Override // com.chaoxing.aicommon.utils.InterfaceC5656a
        public void run() throws Throwable {
            this.f138692a.m154688a(this.f138693b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m4.b$c */
    public class c implements InterfaceC5656a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC37630c f138695a;

        /* renamed from: b */
        public final /* synthetic */ Activity f138696b;

        public c(final InterfaceC37630c val$listener, final Activity val$activity) {
            this.f138695a = val$listener;
            this.f138696b = val$activity;
        }

        @Override // com.chaoxing.aicommon.utils.InterfaceC5656a
        public void run() throws Throwable {
            this.f138695a.m154689b(this.f138696b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m4.b$d */
    public class d implements InterfaceC5656a {

        /* renamed from: a */
        public final /* synthetic */ Activity f138698a;

        public d(final Activity val$activity) {
            this.f138698a = val$activity;
        }

        @Override // com.chaoxing.aicommon.utils.InterfaceC5656a
        public void run() throws Throwable {
            Activity activity = this.f138698a;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            this.f138698a.finish();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m154678a(C37629b c37629b, Activity activity) {
        if (c37629b.f138687f) {
            return;
        }
        Iterator<WeakReference<InterfaceC37630c>> it = c37629b.f138684c.iterator();
        while (it.hasNext()) {
            InterfaceC37630c interfaceC37630c = it.next().get();
            if (interfaceC37630c != null) {
                C5663h.m18854a(c37629b.new b(interfaceC37630c, activity));
            }
        }
    }

    /* renamed from: b */
    public void m154679b(InterfaceC37630c appFrontBackSwitchListener) {
        WeakReference<InterfaceC37630c> next;
        Iterator<WeakReference<InterfaceC37630c>> it = this.f138684c.iterator();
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
            this.f138684c.remove(next);
        }
        this.f138684c.add(new WeakReference<>(appFrontBackSwitchListener));
    }

    /* renamed from: c */
    public Activity m154680c(Class<? extends Activity> activityClazz) {
        for (int size = this.f138683b.size() - 1; size >= 0; size--) {
            Activity activity = this.f138683b.get(size).get();
            if (activity != null && activity.getClass() == activityClazz) {
                return activity;
            }
        }
        return null;
    }

    @MainThread
    /* renamed from: e */
    public void m154682e() {
        Iterator<WeakReference<Activity>> it = this.f138683b.iterator();
        while (it.hasNext()) {
            C5663h.m18854a(new d(it.next().get()));
        }
    }

    /* renamed from: f */
    public List<WeakReference<Activity>> m154683f() {
        return this.f138683b;
    }

    /* renamed from: g */
    public Activity m154684g() {
        WeakReference<Activity> weakReference = this.f138685d;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @MainThread
    /* renamed from: h */
    public Activity m154685h(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f138683b);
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

    /* renamed from: i */
    public boolean m154686i() {
        return this.f138687f;
    }

    /* renamed from: j */
    public void m154687j(InterfaceC37630c appFrontBackSwitchListener) {
        Iterator<WeakReference<InterfaceC37630c>> it = this.f138684c.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC37630c> next = it.next();
            if (next.get() == appFrontBackSwitchListener) {
                this.f138684c.remove(next);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle savedInstanceState) {
        this.f138683b.add(new WeakReference<>(activity));
        boolean z11 = this.f138686e;
        this.f138686e = true;
        if (z11 || this.f138688g != 0) {
            return;
        }
        Iterator<WeakReference<InterfaceC37630c>> it = this.f138684c.iterator();
        while (it.hasNext()) {
            InterfaceC37630c interfaceC37630c = it.next().get();
            if (interfaceC37630c != null) {
                C5663h.m18854a(new a(interfaceC37630c, activity));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
        Iterator<WeakReference<Activity>> it = this.f138683b.iterator();
        while (it.hasNext()) {
            WeakReference<Activity> next = it.next();
            if (next.get() == activity) {
                this.f138683b.remove(next);
                return;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        this.f138685d = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull final Activity activity) {
        int i11 = this.f138688g + 1;
        this.f138688g = i11;
        boolean z11 = this.f138687f;
        this.f138687f = false;
        if (i11 == 1 && z11) {
            this.f138682a.postDelayed(new Runnable() { // from class: m4.a
                @Override // java.lang.Runnable
                public final void run() {
                    C37629b.m154678a(this.f138680a, activity);
                }
            }, 500L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
        int i11 = this.f138688g - 1;
        this.f138688g = i11;
        if (i11 == 0) {
            this.f138687f = true;
            Iterator<WeakReference<InterfaceC37630c>> it = this.f138684c.iterator();
            while (it.hasNext()) {
                InterfaceC37630c interfaceC37630c = it.next().get();
                if (interfaceC37630c != null) {
                    C5663h.m18854a(new c(interfaceC37630c, activity));
                }
            }
        }
    }

    /* renamed from: d */
    public void m154681d(Class<? extends Activity> activityClazz) {
        Activity activityM154680c = m154680c(activityClazz);
        if (activityM154680c != null && !activityM154680c.isFinishing()) {
            activityM154680c.finish();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {
    }
}
