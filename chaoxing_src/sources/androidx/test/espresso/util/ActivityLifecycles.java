package androidx.test.espresso.util;

import androidx.test.runner.lifecycle.ActivityLifecycleMonitor;
import androidx.test.runner.lifecycle.Stage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ActivityLifecycles {
    public static boolean hasForegroundActivities(ActivityLifecycleMonitor activityLifecycleMonitor) {
        return !activityLifecycleMonitor.getActivitiesInStage(Stage.RESUMED).isEmpty();
    }

    public static boolean hasTransitioningActivities(ActivityLifecycleMonitor activityLifecycleMonitor) {
        return (activityLifecycleMonitor.getActivitiesInStage(Stage.RESTARTED).isEmpty() && activityLifecycleMonitor.getActivitiesInStage(Stage.STARTED).isEmpty() && activityLifecycleMonitor.getActivitiesInStage(Stage.PAUSED).isEmpty()) ? false : true;
    }

    private ActivityLifecycles() {
    }

    public static boolean hasVisibleActivities(ActivityLifecycleMonitor activityLifecycleMonitor) {
        if (!hasForegroundActivities(activityLifecycleMonitor) && !hasTransitioningActivities(activityLifecycleMonitor)) {
            return false;
        }
        return true;
    }
}
