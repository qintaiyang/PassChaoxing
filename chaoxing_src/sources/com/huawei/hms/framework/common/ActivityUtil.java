package com.huawei.hms.framework.common;

import android.app.Activity;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ActivityUtil {
    private static final int MAX_NUM = 20;
    private static final String TAG = "ActivityUtil";
    private static volatile ActivityUtil instance;
    private boolean isForeground;
    private List<OnAppStatusListener> onAppStatusListeners = new ArrayList();
    private Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.huawei.hms.framework.common.ActivityUtil.1
        private int activityStartCount = 0;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            int i11 = this.activityStartCount + 1;
            this.activityStartCount = i11;
            if (i11 == 1) {
                ActivityUtil.this.isForeground = true;
                Logger.m109873d(ActivityUtil.TAG, "onActivityStarted");
                for (int i12 = 0; i12 < ActivityUtil.this.onAppStatusListeners.size(); i12++) {
                    ((OnAppStatusListener) ActivityUtil.this.onAppStatusListeners.get(i12)).onFront();
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            int i11 = this.activityStartCount - 1;
            this.activityStartCount = i11;
            if (i11 == 0) {
                Logger.m109873d(ActivityUtil.TAG, "onActivityStopped");
                ActivityUtil.this.isForeground = false;
                for (int i12 = 0; i12 < ActivityUtil.this.onAppStatusListeners.size(); i12++) {
                    ((OnAppStatusListener) ActivityUtil.this.onAppStatusListeners.get(i12)).onBack();
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    };

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnAppStatusListener {
        void onBack();

        void onFront();
    }

    public static PendingIntent getActivities(Context context, int i11, Intent[] intentArr, int i12) {
        if (context == null) {
            Logger.m109882w(TAG, "context is null");
            return null;
        }
        try {
            return PendingIntent.getActivities(context, i11, intentArr, i12);
        } catch (RuntimeException e11) {
            Logger.m109876e(TAG, "dealType rethrowFromSystemServer:", e11);
            return null;
        }
    }

    @Deprecated
    public static boolean isForeground(Context context) {
        return getInstance().isForeground();
    }

    public static ActivityUtil getInstance() {
        if (instance == null) {
            synchronized (ActivityUtil.class) {
                try {
                    if (instance == null) {
                        instance = new ActivityUtil();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public boolean isForeground() {
        return this.isForeground;
    }

    public void setOnAppStatusListener(OnAppStatusListener onAppStatusListener) {
        if (onAppStatusListener == null) {
            Logger.m109882w(TAG, "onAppStatusListener is null");
        } else if (this.onAppStatusListeners.size() >= 20) {
            Logger.m109882w(TAG, "onAppStatusListener of count is max");
        } else {
            this.onAppStatusListeners.add(onAppStatusListener);
        }
    }

    private ActivityUtil() {
    }

    public void register() {
        Context appContext = ContextHolder.getAppContext();
        if (appContext instanceof Application) {
            ((Application) appContext).registerActivityLifecycleCallbacks(this.activityLifecycleCallbacks);
        } else {
            Logger.m109882w(TAG, "context is not application, register background fail");
        }
    }

    public void unRegister() {
        Context appContext = ContextHolder.getAppContext();
        if (appContext instanceof Application) {
            ((Application) appContext).unregisterActivityLifecycleCallbacks(this.activityLifecycleCallbacks);
        } else {
            Logger.m109882w(TAG, "context is not application, unRegister background fail");
        }
    }
}
