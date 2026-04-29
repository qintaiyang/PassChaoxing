package androidx.test.runner.intent;

import android.os.Looper;
import androidx.test.internal.util.Checks;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class IntentStubberRegistry {
    private static IntentStubber instance;
    private static AtomicBoolean isLoaded = new AtomicBoolean();

    public static boolean isLoaded() {
        return isLoaded.get();
    }

    public static void load(IntentStubber intentStubber) {
        Checks.checkNotNull(intentStubber, "IntentStubber cannot be null!");
        Checks.checkState(!isLoaded.getAndSet(true), "Intent stubber already registered! Multiple stubbers are notallowedAre you running under an ");
        instance = intentStubber;
    }

    public static synchronized void reset() {
        instance = null;
        isLoaded.set(false);
    }

    private IntentStubberRegistry() {
    }

    private static void checkMain() {
        boolean z11;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z11 = true;
        } else {
            z11 = false;
        }
        Checks.checkState(z11, "Must be called on main thread.");
    }

    public static IntentStubber getInstance() {
        boolean z11;
        checkMain();
        if (instance != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        Checks.checkState(z11, "No intent monitor registered! Are you running under an Instrumentation which registers intent monitors?");
        return instance;
    }
}
