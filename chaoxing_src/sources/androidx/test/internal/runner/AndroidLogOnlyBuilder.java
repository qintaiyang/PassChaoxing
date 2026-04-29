package androidx.test.internal.runner;

import androidx.test.internal.runner.junit3.JUnit38ClassRunner;
import androidx.test.internal.runner.junit3.NonExecutingTestSuite;
import androidx.test.internal.util.AndroidRunnerBuilderUtil;
import androidx.test.internal.util.AndroidRunnerParams;
import androidx.test.internal.util.Checks;
import java.util.List;
import junit.framework.C35221k;
import junit.framework.InterfaceC35216f;
import org.junit.internal.runners.SuiteMethod;
import org.junit.runner.Runner;
import org.junit.runners.model.RunnerBuilder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class AndroidLogOnlyBuilder extends RunnerBuilder {
    private final AndroidRunnerBuilder builder;
    private int runnerCount = 0;
    private final AndroidRunnerParams runnerParams;

    @Override // org.junit.runners.model.RunnerBuilder
    public Runner runnerForClass(Class<?> testClass) throws Exception {
        this.runnerCount++;
        if (AndroidRunnerBuilderUtil.isJUnit3Test(testClass)) {
            return !AndroidRunnerBuilderUtil.hasJUnit3TestMethod(testClass) ? new EmptyTestRunner(testClass) : new JUnit38ClassRunner(new NonExecutingTestSuite(testClass));
        }
        if (!AndroidRunnerBuilderUtil.hasSuiteMethod(testClass)) {
            int i11 = this.runnerCount;
            Runner runnerRunnerForClass = this.builder.runnerForClass(testClass);
            if (runnerRunnerForClass == null) {
                return null;
            }
            return ((runnerRunnerForClass instanceof org.junit.internal.runners.ErrorReportingRunner) || (runnerRunnerForClass instanceof ErrorReportingRunner) || this.runnerCount > i11) ? runnerRunnerForClass : new NonExecutingRunner(runnerRunnerForClass);
        }
        if (this.runnerParams.isIgnoreSuiteMethods()) {
            return null;
        }
        InterfaceC35216f interfaceC35216fTestFromSuiteMethod = SuiteMethod.testFromSuiteMethod(testClass);
        if (interfaceC35216fTestFromSuiteMethod instanceof C35221k) {
            return new JUnit38ClassRunner(new NonExecutingTestSuite((C35221k) interfaceC35216fTestFromSuiteMethod));
        }
        throw new IllegalArgumentException(testClass.getName() + "#suite() did not return a TestSuite");
    }

    public AndroidLogOnlyBuilder(AndroidRunnerParams runnerParams, List<Class<? extends RunnerBuilder>> customRunnerBuilderClasses) {
        this.runnerParams = (AndroidRunnerParams) Checks.checkNotNull(runnerParams, "runnerParams cannot be null!");
        this.builder = new AndroidRunnerBuilder(this, runnerParams, customRunnerBuilderClasses);
    }
}
