package xcrash;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xcrash.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7780a {

    /* renamed from: c */
    public static final C7780a f24056c = new C7780a();

    /* renamed from: d */
    public static final int f24057d = 100;

    /* renamed from: a */
    public LinkedList<Activity> f24058a = null;

    /* renamed from: b */
    public boolean f24059b = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.a$a */
    public class a implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a */
        public int f24060a = 0;

        /* renamed from: b */
        public boolean f24061b = false;

        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            C7780a.this.f24058a.addFirst(activity);
            if (C7780a.this.f24058a.size() > 100) {
                C7780a.this.f24058a.removeLast();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            C7780a.this.f24058a.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            int i9 = this.f24060a + 1;
            this.f24060a = i9;
            if (i9 != 1 || this.f24061b) {
                return;
            }
            C7780a.this.f24059b = true;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            boolean zIsChangingConfigurations = activity.isChangingConfigurations();
            this.f24061b = zIsChangingConfigurations;
            int i9 = this.f24060a - 1;
            this.f24060a = i9;
            if (i9 == 0 && !zIsChangingConfigurations) {
                C7780a.this.f24059b = false;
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
    }

    /* renamed from: d */
    public static C7780a m25594d() {
        return f24056c;
    }

    /* renamed from: c */
    public void m25595c() {
        LinkedList<Activity> linkedList = this.f24058a;
        if (linkedList != null) {
            Iterator<Activity> it = linkedList.iterator();
            while (it.hasNext()) {
                it.next().finish();
            }
            this.f24058a.clear();
        }
    }

    /* renamed from: e */
    public void m25596e(Application application) {
        this.f24058a = new LinkedList<>();
        application.registerActivityLifecycleCallbacks(new a());
    }

    /* renamed from: f */
    public boolean m25597f() {
        return this.f24059b;
    }
}
