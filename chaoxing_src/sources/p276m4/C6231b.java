package p276m4;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5137h;
import com.chaoxing.aicommon.utils.InterfaceC5130a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6231b implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final Handler f19149a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public final CopyOnWriteArrayList<WeakReference<Activity>> f19150b = new CopyOnWriteArrayList<>();

    /* renamed from: c */
    public final CopyOnWriteArrayList<WeakReference<InterfaceC6232c>> f19151c = new CopyOnWriteArrayList<>();

    /* renamed from: d */
    public WeakReference<Activity> f19152d;

    /* renamed from: e */
    public boolean f19153e;

    /* renamed from: f */
    public boolean f19154f;

    /* renamed from: g */
    public int f19155g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m4.b$a */
    public class a implements InterfaceC5130a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6232c f19156a;

        /* renamed from: b */
        public final /* synthetic */ Activity f19157b;

        public a(final InterfaceC6232c val$listener, final Activity val$activity) {
            this.f19156a = val$listener;
            this.f19157b = val$activity;
        }

        @Override // com.chaoxing.aicommon.utils.InterfaceC5130a
        public void run() throws Throwable {
            this.f19156a.m20723c(this.f19157b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m4.b$b */
    public class b implements InterfaceC5130a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6232c f19159a;

        /* renamed from: b */
        public final /* synthetic */ Activity f19160b;

        public b(final InterfaceC6232c val$listener, final Activity val$activity) {
            this.f19159a = val$listener;
            this.f19160b = val$activity;
        }

        @Override // com.chaoxing.aicommon.utils.InterfaceC5130a
        public void run() throws Throwable {
            this.f19159a.m20721a(this.f19160b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m4.b$c */
    public class c implements InterfaceC5130a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6232c f19162a;

        /* renamed from: b */
        public final /* synthetic */ Activity f19163b;

        public c(final InterfaceC6232c val$listener, final Activity val$activity) {
            this.f19162a = val$listener;
            this.f19163b = val$activity;
        }

        @Override // com.chaoxing.aicommon.utils.InterfaceC5130a
        public void run() throws Throwable {
            this.f19162a.m20722b(this.f19163b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m4.b$d */
    public class d implements InterfaceC5130a {

        /* renamed from: a */
        public final /* synthetic */ Activity f19165a;

        public d(final Activity val$activity) {
            this.f19165a = val$activity;
        }

        @Override // com.chaoxing.aicommon.utils.InterfaceC5130a
        public void run() throws Throwable {
            Activity activity = this.f19165a;
            if (activity == null || activity.isFinishing()) {
                return;
            }
            this.f19165a.finish();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m20711a(C6231b c6231b, Activity activity) {
        if (c6231b.f19154f) {
            return;
        }
        Iterator<WeakReference<InterfaceC6232c>> it = c6231b.f19151c.iterator();
        while (it.hasNext()) {
            InterfaceC6232c interfaceC6232c = it.next().get();
            if (interfaceC6232c != null) {
                C5137h.m15594a(c6231b.new b(interfaceC6232c, activity));
            }
        }
    }

    /* renamed from: b */
    public void m20712b(InterfaceC6232c appFrontBackSwitchListener) {
        WeakReference<InterfaceC6232c> next;
        Iterator<WeakReference<InterfaceC6232c>> it = this.f19151c.iterator();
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
            this.f19151c.remove(next);
        }
        this.f19151c.add(new WeakReference<>(appFrontBackSwitchListener));
    }

    /* renamed from: c */
    public Activity m20713c(Class<? extends Activity> activityClazz) {
        for (int size = this.f19150b.size() - 1; size >= 0; size--) {
            Activity activity = this.f19150b.get(size).get();
            if (activity != null && activity.getClass() == activityClazz) {
                return activity;
            }
        }
        return null;
    }

    @MainThread
    /* renamed from: e */
    public void m20715e() {
        Iterator<WeakReference<Activity>> it = this.f19150b.iterator();
        while (it.hasNext()) {
            C5137h.m15594a(new d(it.next().get()));
        }
    }

    /* renamed from: f */
    public List<WeakReference<Activity>> m20716f() {
        return this.f19150b;
    }

    /* renamed from: g */
    public Activity m20717g() {
        WeakReference<Activity> weakReference = this.f19152d;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @MainThread
    /* renamed from: h */
    public Activity m20718h(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f19150b);
            for (int size = arrayList.size() - 1; size > 0; size--) {
                Activity activity2 = (Activity) ((WeakReference) arrayList.get(size)).get();
                if (activity2 != null && !activity2.isFinishing() && activity2 == activity) {
                    return (Activity) ((WeakReference) arrayList.get(size - 1)).get();
                }
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* renamed from: i */
    public boolean m20719i() {
        return this.f19154f;
    }

    /* renamed from: j */
    public void m20720j(InterfaceC6232c appFrontBackSwitchListener) {
        Iterator<WeakReference<InterfaceC6232c>> it = this.f19151c.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC6232c> next = it.next();
            if (next.get() == appFrontBackSwitchListener) {
                this.f19151c.remove(next);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle savedInstanceState) {
        this.f19150b.add(new WeakReference<>(activity));
        boolean z9 = this.f19153e;
        this.f19153e = true;
        if (z9 || this.f19155g != 0) {
            return;
        }
        Iterator<WeakReference<InterfaceC6232c>> it = this.f19151c.iterator();
        while (it.hasNext()) {
            InterfaceC6232c interfaceC6232c = it.next().get();
            if (interfaceC6232c != null) {
                C5137h.m15594a(new a(interfaceC6232c, activity));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
        Iterator<WeakReference<Activity>> it = this.f19150b.iterator();
        while (it.hasNext()) {
            WeakReference<Activity> next = it.next();
            if (next.get() == activity) {
                this.f19150b.remove(next);
                return;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        this.f19152d = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull final Activity activity) {
        int i9 = this.f19155g + 1;
        this.f19155g = i9;
        boolean z9 = this.f19154f;
        this.f19154f = false;
        if (i9 == 1 && z9) {
            this.f19149a.postDelayed(new Runnable() { // from class: m4.a
                @Override // java.lang.Runnable
                public final void run() {
                    C6231b.m20711a(this.f19147a, activity);
                }
            }, 500L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
        int i9 = this.f19155g - 1;
        this.f19155g = i9;
        if (i9 == 0) {
            this.f19154f = true;
            Iterator<WeakReference<InterfaceC6232c>> it = this.f19151c.iterator();
            while (it.hasNext()) {
                InterfaceC6232c interfaceC6232c = it.next().get();
                if (interfaceC6232c != null) {
                    C5137h.m15594a(new c(interfaceC6232c, activity));
                }
            }
        }
    }

    /* renamed from: d */
    public void m20714d(Class<? extends Activity> activityClazz) {
        Activity activityM20713c = m20713c(activityClazz);
        if (activityM20713c != null && !activityM20713c.isFinishing()) {
            activityM20713c.finish();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {
    }
}
