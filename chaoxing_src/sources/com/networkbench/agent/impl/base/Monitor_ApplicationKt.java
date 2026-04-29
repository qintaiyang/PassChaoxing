package com.networkbench.agent.impl.base;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Monitor_ApplicationKt {
    private static WeakReference<Activity> _currentActivity;
    private static boolean _isForeground;
    private static final CopyOnWriteArrayList<LifecycleEventObserver> _lifecycleEventObservers = new CopyOnWriteArrayList<>();

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
            iArr[Lifecycle.Event.ON_STOP.ordinal()] = 2;
        }
    }

    @Nullable
    public static final Activity getCurrentActivity(@NotNull Application currentActivity) {
        C35645f0.m144276p(currentActivity, "$this$currentActivity");
        WeakReference<Activity> weakReference = _currentActivity;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static final boolean isForeground(@NotNull Application isForeground) {
        C35645f0.m144276p(isForeground, "$this$isForeground");
        return _isForeground;
    }

    public static final boolean registerProcessLifecycleObserver(@NotNull Application registerProcessLifecycleObserver, @NotNull LifecycleEventObserver observer) {
        C35645f0.m144276p(registerProcessLifecycleObserver, "$this$registerProcessLifecycleObserver");
        C35645f0.m144276p(observer, "observer");
        return _lifecycleEventObservers.add(observer);
    }

    public static final boolean sdkVersionMatch() {
        return MonitorManager.INSTANCE.getCommonConfig$koom_monitor_base_release().getSdkVersionMatch$koom_monitor_base_release();
    }

    public static final boolean unregisterProcessLifecycleObserver(@NotNull Application unregisterProcessLifecycleObserver, @NotNull LifecycleEventObserver observer) {
        C35645f0.m144276p(unregisterProcessLifecycleObserver, "$this$unregisterProcessLifecycleObserver");
        C35645f0.m144276p(observer, "observer");
        return _lifecycleEventObservers.remove(observer);
    }

    public static final void registerApplicationExtension() {
        MonitorManager.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.networkbench.agent.impl.base.Monitor_ApplicationKt.registerApplicationExtension.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
                C35645f0.m144276p(activity, "activity");
                updateCurrentActivityWeakRef(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@NotNull Activity activity) {
                C35645f0.m144276p(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@NotNull Activity activity) {
                C35645f0.m144276p(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NotNull Activity activity) {
                C35645f0.m144276p(activity, "activity");
                updateCurrentActivityWeakRef(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
                C35645f0.m144276p(activity, "activity");
                C35645f0.m144276p(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(@NotNull Activity activity) {
                C35645f0.m144276p(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(@NotNull Activity activity) {
                C35645f0.m144276p(activity, "activity");
            }

            private final void updateCurrentActivityWeakRef(Activity activity) {
                Activity activity2;
                WeakReference weakReference;
                WeakReference weakReference2 = Monitor_ApplicationKt._currentActivity;
                if (weakReference2 != null) {
                    activity2 = (Activity) weakReference2.get();
                } else {
                    activity2 = null;
                }
                if (C35645f0.m144267g(activity2, activity)) {
                    weakReference = Monitor_ApplicationKt._currentActivity;
                } else {
                    weakReference = new WeakReference(activity);
                }
                Monitor_ApplicationKt._currentActivity = weakReference;
            }
        });
        LifecycleOwner lifecycleOwner = ProcessLifecycleOwner.get();
        C35645f0.m144275o(lifecycleOwner, "ProcessLifecycleOwner.get()");
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.networkbench.agent.impl.base.Monitor_ApplicationKt.registerApplicationExtension.2
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
                C35645f0.m144276p(source, "source");
                C35645f0.m144276p(event, "event");
                int i11 = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
                if (i11 == 1) {
                    Monitor_ApplicationKt._isForeground = true;
                } else if (i11 == 2) {
                    Monitor_ApplicationKt._isForeground = false;
                }
                Iterator it = Monitor_ApplicationKt._lifecycleEventObservers.iterator();
                while (it.hasNext()) {
                    ((LifecycleEventObserver) it.next()).onStateChanged(source, event);
                }
            }
        });
    }
}
