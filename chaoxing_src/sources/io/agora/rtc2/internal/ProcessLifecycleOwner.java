package io.agora.rtc2.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class ProcessLifecycleOwner implements Application.ActivityLifecycleCallbacks {
    private static final String TAG = "ProcessLifecycleOwner";
    private static final long TIMEOUT_MS = 1000;
    private boolean isForeground;
    private final WeakReference<CommonUtility> mCommonUtility;
    private final Runnable mDelayedPauseRunnable = new Runnable() { // from class: io.agora.rtc2.internal.ProcessLifecycleOwner.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ProcessLifecycleOwner.this.setForeground(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };
    private final Runnable mDelayedResumeRunnable = new Runnable() { // from class: io.agora.rtc2.internal.ProcessLifecycleOwner.2
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ProcessLifecycleOwner.this.setForeground(true);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: private */
    public void setForeground(boolean para) {
        if (this.isForeground == para) {
            return;
        }
        this.isForeground = para;
        CommonUtility commonUtility = this.mCommonUtility.get();
        if (commonUtility == null) {
            return;
        }
        commonUtility.onForegroundChanged(this.isForeground);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Logging.m137354d(TAG, "onActivityPaused()");
        this.handler.removeCallbacks(this.mDelayedResumeRunnable);
        this.handler.postDelayed(this.mDelayedPauseRunnable, 1000L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Logging.m137354d(TAG, "onActivityResumed()");
        this.handler.removeCallbacks(this.mDelayedPauseRunnable);
        this.handler.postDelayed(this.mDelayedResumeRunnable, 1000L);
    }

    public ProcessLifecycleOwner(boolean foreground, CommonUtility cu2) {
        this.isForeground = foreground;
        this.mCommonUtility = new WeakReference<>(cu2);
        Logging.m137354d(TAG, "ProcessLifecycleOwner, isForeground : " + this.isForeground);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
    }
}
