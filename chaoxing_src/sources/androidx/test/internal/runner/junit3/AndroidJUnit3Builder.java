package androidx.test.internal.runner.junit3;

import android.util.Log;
import androidx.test.internal.runner.EmptyTestRunner;
import androidx.test.internal.util.AndroidRunnerBuilderUtil;
import androidx.test.internal.util.AndroidRunnerParams;
import org.junit.internal.builders.JUnit3Builder;
import org.junit.runner.Runner;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class AndroidJUnit3Builder extends JUnit3Builder {
    private static final String TAG = "AndroidJUnit3Builder";
    private final AndroidRunnerParams androidRunnerParams;

    public AndroidJUnit3Builder(AndroidRunnerParams runnerParams) {
        this.androidRunnerParams = runnerParams;
    }

    @Override // org.junit.internal.builders.JUnit3Builder, org.junit.runners.model.RunnerBuilder
    public Runner runnerForClass(Class<?> testClass) throws Throwable {
        try {
            if (AndroidRunnerBuilderUtil.isJUnit3Test(testClass)) {
                if (!AndroidRunnerBuilderUtil.hasJUnit3TestMethod(testClass)) {
                    return new EmptyTestRunner(testClass);
                }
                return new JUnit38ClassRunner(new AndroidTestSuite(testClass, this.androidRunnerParams));
            }
            return null;
        } catch (Throwable th2) {
            Log.e(TAG, "Error constructing runner", th2);
            throw th2;
        }
    }
}
