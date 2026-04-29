package xcrash;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xcrash.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41367a {

    /* renamed from: c */
    public static final C41367a f150409c = new C41367a();

    /* renamed from: d */
    public static final int f150410d = 100;

    /* renamed from: a */
    public LinkedList<Activity> f150411a = null;

    /* renamed from: b */
    public boolean f150412b = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.a$a */
    public class a implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a */
        public int f150413a = 0;

        /* renamed from: b */
        public boolean f150414b = false;

        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            C41367a.this.f150411a.addFirst(activity);
            if (C41367a.this.f150411a.size() > 100) {
                C41367a.this.f150411a.removeLast();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            C41367a.this.f150411a.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            int i11 = this.f150413a + 1;
            this.f150413a = i11;
            if (i11 != 1 || this.f150414b) {
                return;
            }
            C41367a.this.f150412b = true;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            boolean zIsChangingConfigurations = activity.isChangingConfigurations();
            this.f150414b = zIsChangingConfigurations;
            int i11 = this.f150413a - 1;
            this.f150413a = i11;
            if (i11 == 0 && !zIsChangingConfigurations) {
                C41367a.this.f150412b = false;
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
    public static C41367a m167481d() {
        return f150409c;
    }

    /* renamed from: c */
    public void m167482c() {
        LinkedList<Activity> linkedList = this.f150411a;
        if (linkedList != null) {
            Iterator<Activity> it = linkedList.iterator();
            while (it.hasNext()) {
                it.next().finish();
            }
            this.f150411a.clear();
        }
    }

    /* renamed from: e */
    public void m167483e(Application application) {
        this.f150411a = new LinkedList<>();
        application.registerActivityLifecycleCallbacks(new a());
    }

    /* renamed from: f */
    public boolean m167484f() {
        return this.f150412b;
    }
}
