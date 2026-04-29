package cn.fly.tools.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import java.util.HashSet;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ActivityTracker implements PublicMemberKeeper {

    /* renamed from: a */
    private static ActivityTracker f5834a;

    /* renamed from: b */
    private HashSet<Tracker> f5835b = new HashSet<>();

    public interface EachTracker extends PublicMemberKeeper {
        void each(Tracker tracker);
    }

    public interface Tracker extends PublicMemberKeeper {
        void onCreated(Activity activity, Bundle bundle);

        void onDestroyed(Activity activity);

        void onPaused(Activity activity);

        void onResumed(Activity activity);

        void onSaveInstanceState(Activity activity, Bundle bundle);

        void onStarted(Activity activity);

        void onStopped(Activity activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7960c(final Activity activity) {
        m7953a(new EachTracker() { // from class: cn.fly.tools.utils.ActivityTracker.5
            @Override // cn.fly.tools.utils.ActivityTracker.EachTracker
            public void each(Tracker tracker) {
                tracker.onPaused(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m7962d(final Activity activity) {
        m7953a(new EachTracker() { // from class: cn.fly.tools.utils.ActivityTracker.6
            @Override // cn.fly.tools.utils.ActivityTracker.EachTracker
            public void each(Tracker tracker) {
                tracker.onStopped(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m7964e(final Activity activity) {
        m7953a(new EachTracker() { // from class: cn.fly.tools.utils.ActivityTracker.7
            @Override // cn.fly.tools.utils.ActivityTracker.EachTracker
            public void each(Tracker tracker) {
                tracker.onDestroyed(activity);
            }
        });
    }

    public static synchronized ActivityTracker getInstance(Context context) {
        try {
            if (f5834a == null) {
                f5834a = new ActivityTracker(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f5834a;
    }

    public void addTracker(Tracker tracker) {
        synchronized (this.f5835b) {
            this.f5835b.add(tracker);
        }
    }

    public void removeTracker(Tracker tracker) {
        synchronized (this.f5835b) {
            this.f5835b.remove(tracker);
        }
    }

    private ActivityTracker(Context context) {
        m7952a(context);
    }

    /* renamed from: a */
    private void m7952a(Context context) {
        try {
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: cn.fly.tools.utils.ActivityTracker.1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                    ActivityTracker.this.m7951a(activity, bundle);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                    ActivityTracker.this.m7964e(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                    ActivityTracker.this.m7960c(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    ActivityTracker.this.m7956b(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    ActivityTracker.this.m7957b(activity, bundle);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    ActivityTracker.this.m7950a(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    ActivityTracker.this.m7962d(activity);
                }
            });
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7956b(final Activity activity) {
        m7953a(new EachTracker() { // from class: cn.fly.tools.utils.ActivityTracker.4
            @Override // cn.fly.tools.utils.ActivityTracker.EachTracker
            public void each(Tracker tracker) {
                tracker.onResumed(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7957b(final Activity activity, final Bundle bundle) {
        m7953a(new EachTracker() { // from class: cn.fly.tools.utils.ActivityTracker.8
            @Override // cn.fly.tools.utils.ActivityTracker.EachTracker
            public void each(Tracker tracker) {
                tracker.onSaveInstanceState(activity, bundle);
            }
        });
    }

    /* renamed from: a */
    private void m7953a(EachTracker eachTracker) {
        Tracker[] trackerArr;
        try {
            synchronized (this.f5835b) {
                HashSet<Tracker> hashSet = this.f5835b;
                trackerArr = (Tracker[]) hashSet.toArray(new Tracker[hashSet.size()]);
            }
            for (Tracker tracker : trackerArr) {
                if (tracker != null) {
                    eachTracker.each(tracker);
                }
            }
        } catch (Throwable th2) {
            FlyLog.getInstance().m7936w(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7951a(final Activity activity, final Bundle bundle) {
        m7953a(new EachTracker() { // from class: cn.fly.tools.utils.ActivityTracker.2
            @Override // cn.fly.tools.utils.ActivityTracker.EachTracker
            public void each(Tracker tracker) {
                tracker.onCreated(activity, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7950a(final Activity activity) {
        m7953a(new EachTracker() { // from class: cn.fly.tools.utils.ActivityTracker.3
            @Override // cn.fly.tools.utils.ActivityTracker.EachTracker
            public void each(Tracker tracker) {
                tracker.onStarted(activity);
            }
        });
    }
}
