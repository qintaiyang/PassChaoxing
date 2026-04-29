package androidx.test.internal.runner;

import android.util.Log;
import org.junit.runner.Runner;
import org.junit.runners.model.RunnerBuilder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class DirectTestLoader extends TestLoader {
    private static final String LOG_TAG = "DirectTestLoader";
    private final ClassLoader classLoader;
    private final RunnerBuilder runnerBuilder;

    @Override // androidx.test.internal.runner.TestLoader
    public Runner doCreateRunner(String className) {
        try {
            return this.runnerBuilder.safeRunnerForClass(Class.forName(className, false, this.classLoader));
        } catch (ClassNotFoundException | LinkageError e11) {
            String str = String.format("Failed loading specified test class '%s'", className);
            Log.e(LOG_TAG, str, e11);
            return new ErrorReportingRunner(className, new RuntimeException(str, e11));
        }
    }

    public DirectTestLoader(ClassLoader classLoader, RunnerBuilder runnerBuilder) {
        this.classLoader = classLoader;
        this.runnerBuilder = runnerBuilder;
    }
}
