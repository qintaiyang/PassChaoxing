package androidx.test.internal.runner.junit3;

import android.util.Log;
import androidx.test.internal.util.AndroidRunnerParams;
import junit.framework.C35221k;
import junit.framework.InterfaceC35216f;
import org.junit.internal.builders.SuiteMethodBuilder;
import org.junit.internal.runners.SuiteMethod;
import org.junit.runner.Runner;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class AndroidSuiteBuilder extends SuiteMethodBuilder {
    private static final String LOG_TAG = "AndroidSuiteBuilder";
    private final AndroidRunnerParams androidRunnerParams;

    @Override // org.junit.internal.builders.SuiteMethodBuilder, org.junit.runners.model.RunnerBuilder
    public Runner runnerForClass(Class<?> testClass) throws Throwable {
        if (this.androidRunnerParams.isIgnoreSuiteMethods()) {
            return null;
        }
        try {
            if (!hasSuiteMethod(testClass)) {
                return null;
            }
            InterfaceC35216f interfaceC35216fTestFromSuiteMethod = SuiteMethod.testFromSuiteMethod(testClass);
            if (interfaceC35216fTestFromSuiteMethod instanceof C35221k) {
                return new JUnit38ClassRunner(new AndroidTestSuite((C35221k) interfaceC35216fTestFromSuiteMethod, this.androidRunnerParams));
            }
            throw new IllegalArgumentException(testClass.getName() + "#suite() did not return a TestSuite");
        } catch (Throwable th2) {
            Log.e(LOG_TAG, "Error constructing runner", th2);
            throw th2;
        }
    }

    public AndroidSuiteBuilder(AndroidRunnerParams runnerParams) {
        this.androidRunnerParams = runnerParams;
    }
}
