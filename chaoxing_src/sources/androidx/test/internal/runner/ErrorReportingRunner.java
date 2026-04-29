package androidx.test.internal.runner;

import java.lang.annotation.Annotation;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunNotifier;
import org.junit.runner.notification.StoppedByUserException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ErrorReportingRunner extends Runner {
    private final Throwable cause;
    private final String className;

    private Description describeCause() {
        return Description.createTestDescription(this.className, "initializationError", new Annotation[0]);
    }

    @Override // org.junit.runner.Runner, org.junit.runner.Describable
    public Description getDescription() {
        Description descriptionCreateSuiteDescription = Description.createSuiteDescription(this.className, new Annotation[0]);
        descriptionCreateSuiteDescription.addChild(describeCause());
        return descriptionCreateSuiteDescription;
    }

    public ErrorReportingRunner(String className, Throwable e11) {
        this.className = className;
        this.cause = e11;
    }

    @Override // org.junit.runner.Runner
    public void run(RunNotifier notifier) throws StoppedByUserException {
        Description descriptionDescribeCause = describeCause();
        notifier.fireTestStarted(descriptionDescribeCause);
        notifier.fireTestFailure(new Failure(descriptionDescribeCause, this.cause));
        notifier.fireTestFinished(descriptionDescribeCause);
    }
}
