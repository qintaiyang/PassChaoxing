package androidx.test.espresso.action;

import android.app.Activity;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import androidx.test.espresso.InjectEventSecurityException;
import androidx.test.espresso.NoActivityResumedException;
import androidx.test.espresso.PerformException;
import androidx.test.espresso.UiController;
import androidx.test.espresso.ViewAction;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.core.internal.deps.guava.collect.Iterables;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.espresso.util.ActivityLifecycles;
import androidx.test.espresso.util.HumanReadables;
import androidx.test.runner.lifecycle.ActivityLifecycleMonitor;
import androidx.test.runner.lifecycle.ActivityLifecycleMonitorRegistry;
import androidx.test.runner.lifecycle.Stage;
import java.util.Locale;
import org.hamcrest.Matcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class KeyEventActionBase implements ViewAction {
    public static final int BACK_ACTIVITY_TRANSITION_MILLIS_DELAY = 150;
    public static final int CLEAR_TRANSITIONING_ACTIVITIES_ATTEMPTS = 4;
    public static final int CLEAR_TRANSITIONING_ACTIVITIES_MILLIS_DELAY = 150;
    private static final String TAG = "KeyEventActionBase";
    final EspressoKey espressoKey;

    private boolean sendKeyEvent(UiController uiController) throws InjectEventSecurityException {
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean zInjectKeyEvent = false;
        boolean zInjectKeyEvent2 = false;
        for (int i11 = 0; !zInjectKeyEvent2 && i11 < 4; i11++) {
            zInjectKeyEvent2 = uiController.injectKeyEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 0, this.espressoKey.getKeyCode(), 0, this.espressoKey.getMetaState()));
        }
        if (!zInjectKeyEvent2) {
            return false;
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        for (int i12 = 0; !zInjectKeyEvent && i12 < 4; i12++) {
            zInjectKeyEvent = uiController.injectKeyEvent(new KeyEvent(jUptimeMillis2, jUptimeMillis2, 1, this.espressoKey.getKeyCode(), 0, this.espressoKey.getMetaState()));
        }
        return zInjectKeyEvent;
    }

    @Override // androidx.test.espresso.ViewAction
    public String getDescription() {
        return String.format(Locale.ROOT, "send %s key event", this.espressoKey);
    }

    @Override // androidx.test.espresso.ViewAction
    public void perform(UiController uiController, View view) {
        try {
            if (sendKeyEvent(uiController)) {
                return;
            }
            Log.e(TAG, "Failed to inject espressoKey event: " + String.valueOf(this.espressoKey));
            throw new PerformException.Builder().withActionDescription(getDescription()).withViewDescription(HumanReadables.describe(view)).withCause(new RuntimeException("Failed to inject espressoKey event " + String.valueOf(this.espressoKey))).build();
        } catch (InjectEventSecurityException e11) {
            Log.e(TAG, "Failed to inject espressoKey event: " + String.valueOf(this.espressoKey));
            throw new PerformException.Builder().withActionDescription(getDescription()).withViewDescription(HumanReadables.describe(view)).withCause(e11).build();
        }
    }

    public KeyEventActionBase(EspressoKey espressoKey) {
        this.espressoKey = (EspressoKey) Preconditions.checkNotNull(espressoKey);
    }

    public static Activity getCurrentActivity() {
        return (Activity) Iterables.getOnlyElement(ActivityLifecycleMonitorRegistry.getInstance().getActivitiesInStage(Stage.RESUMED));
    }

    private static boolean isActivityResumed(Activity activity) {
        if (ActivityLifecycleMonitorRegistry.getInstance().getLifecycleStageOf(activity) == Stage.RESUMED) {
            return true;
        }
        return false;
    }

    public static void waitForPendingForegroundActivities(UiController uiController, boolean z11) {
        ActivityLifecycleMonitor activityLifecycleMonitorRegistry = ActivityLifecycleMonitorRegistry.getInstance();
        boolean zHasTransitioningActivities = false;
        for (int i11 = 0; i11 < 4; i11++) {
            uiController.loopMainThreadUntilIdle();
            zHasTransitioningActivities = ActivityLifecycles.hasTransitioningActivities(activityLifecycleMonitorRegistry);
            if (!zHasTransitioningActivities) {
                break;
            }
            uiController.loopMainThreadForAtLeast(150L);
        }
        if (!ActivityLifecycles.hasForegroundActivities(activityLifecycleMonitorRegistry)) {
            if (!z11) {
                Log.w(TAG, "Pressed back and hopped to a different process or potentially killed the app");
            } else {
                throw new NoActivityResumedException("Pressed back and killed the app");
            }
        }
        if (zHasTransitioningActivities) {
            Log.w(TAG, "Back was pressed and left the application in an inconsistent state even after 600ms.");
        }
    }

    public static void waitForStageChangeInitialActivity(UiController uiController, Activity activity) {
        if (isActivityResumed(activity)) {
            uiController.loopMainThreadForAtLeast(150L);
            if (isActivityResumed(activity)) {
                Log.i(TAG, "Back was pressed but there was no Activity stage transition in 150ms. Pressing back may trigger an activity stage transition if the activity is finished as a result. However, the activity may handle the back behavior in any number of other ways internally as well, such as popping the fragment back stack, dismissing a dialog, otherwise manually transacting fragments, etc.");
            }
        }
    }

    @Override // androidx.test.espresso.ViewAction
    public Matcher<View> getConstraints() {
        return ViewMatchers.isDisplayed();
    }
}
