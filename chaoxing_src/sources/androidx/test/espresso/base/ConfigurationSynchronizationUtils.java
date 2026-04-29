package androidx.test.espresso.base;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.test.espresso.NoActivityResumedException;
import androidx.test.espresso.UiController;
import androidx.test.espresso.core.internal.deps.guava.collect.ImmutableList;
import androidx.test.espresso.core.internal.deps.guava.collect.UnmodifiableIterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class ConfigurationSynchronizationUtils {
    private static final ImmutableList<Integer> ORIENTATION_WAIT_TIMES = ImmutableList.m2178of((Object) 10, (Object) 50, (Object) 100, (Object) 250, (Object) 500, (Object) 2000);
    private static final String TAG = "ConfigurationSynchronizationUtils";

    /* JADX WARN: Multi-variable type inference failed */
    public static void waitForConfigurationChangesOnActivity(Activity activity, UiController uiController, Context context) {
        int i11;
        if ((Build.VERSION.SDK_INT < 24 || !activity.isInMultiWindowMode()) && (i11 = context.getResources().getConfiguration().orientation) != activity.getResources().getConfiguration().orientation) {
            UnmodifiableIterator it = ORIENTATION_WAIT_TIMES.iterator();
            while (it.hasNext()) {
                long jIntValue = ((Integer) it.next()).intValue();
                Log.w(TAG, "Activity's orientation does not match the application's - waiting: " + jIntValue + "ms for orientation to update.");
                uiController.loopMainThreadForAtLeast(jIntValue);
                if (i11 == activity.getResources().getConfiguration().orientation) {
                    return;
                }
            }
            throw new NoActivityResumedException("Timed out waiting for Activity's orientation to update.");
        }
    }

    private ConfigurationSynchronizationUtils() {
    }
}
