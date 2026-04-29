package androidx.test.internal.runner;

import android.util.Log;
import java.lang.reflect.Modifier;
import org.junit.runner.Runner;
import org.junit.runners.model.RunnerBuilder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class ScanningTestLoader extends TestLoader {
    private static final String LOG_TAG = "ScanningTestLoader";
    private final ClassLoader classLoader;
    private final RunnerBuilder runnerBuilder;

    private static void logDebug(String msg, Object... objects) {
        if (Log.isLoggable(LOG_TAG, 3)) {
            Log.d(LOG_TAG, String.format(msg, objects));
        }
    }

    @Override // androidx.test.internal.runner.TestLoader
    public Runner doCreateRunner(String className) {
        try {
            Class<?> cls = Class.forName(className, false, this.classLoader);
            if (Modifier.isAbstract(cls.getModifiers())) {
                logDebug("Skipping abstract class %s: not a test", cls.getName());
                return null;
            }
            Runner runnerRunnerForClass = this.runnerBuilder.runnerForClass(cls);
            if (!(runnerRunnerForClass instanceof EmptyTestRunner)) {
                return runnerRunnerForClass;
            }
            logDebug("Skipping class %s: class with no test methods", cls.getName());
            return null;
        } catch (Throwable th2) {
            Log.w(LOG_TAG, String.format("Could not load class: %s", className), th2);
            return null;
        }
    }

    public ScanningTestLoader(ClassLoader classLoader, RunnerBuilder runnerBuilder) {
        this.classLoader = classLoader;
        this.runnerBuilder = runnerBuilder;
    }
}
