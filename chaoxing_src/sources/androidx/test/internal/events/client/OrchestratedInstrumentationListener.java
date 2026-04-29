package androidx.test.internal.events.client;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.test.internal.util.Checks;
import androidx.test.services.events.FailureInfo;
import androidx.test.services.events.ParcelableConverter;
import androidx.test.services.events.TestCaseInfo;
import androidx.test.services.events.TestEventException;
import androidx.test.services.events.run.TestAssumptionFailureEvent;
import androidx.test.services.events.run.TestFailureEvent;
import androidx.test.services.events.run.TestFinishedEvent;
import androidx.test.services.events.run.TestIgnoredEvent;
import androidx.test.services.events.run.TestRunFinishedEvent;
import androidx.test.services.events.run.TestRunStartedEvent;
import androidx.test.services.events.run.TestStartedEvent;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.junit.runner.Description;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class OrchestratedInstrumentationListener extends RunListener {
    private static final String TAG = "OrchestrationListener";
    private final TestRunEventService notificationService;
    private final AtomicBoolean isTestFailed = new AtomicBoolean(false);
    private Description description = Description.EMPTY;

    public boolean reportProcessCrash(Throwable t11, long timeoutMillis) {
        if (this.isTestFailed.get()) {
            return false;
        }
        Log.i(TAG, "No test failure has been reported. Report the process crash.");
        reportProcessCrash(t11);
        return true;
    }

    @Nullable
    private TestFailureEvent getTestFailureEventFromCachedDescription(@NonNull Failure failure) {
        Checks.checkNotNull(failure, "failure cannot be null");
        try {
            TestCaseInfo testCaseFromDescription = ParcelableConverter.getTestCaseFromDescription(this.description);
            return new TestFailureEvent(testCaseFromDescription, new FailureInfo(failure.getMessage(), failure.getTestHeader(), failure.getTrace(), testCaseFromDescription));
        } catch (TestEventException e11) {
            Log.e(TAG, "Unable to determine test case from description [" + String.valueOf(this.description) + "]", e11);
            return null;
        }
    }

    @Override // org.junit.runner.notification.RunListener
    public void testAssumptionFailure(Failure failure) {
        try {
            this.notificationService.send(new TestAssumptionFailureEvent(ParcelableConverter.getTestCaseFromDescription(failure.getDescription()), ParcelableConverter.getFailure(failure)));
        } catch (TestEventException e11) {
            Log.e(TAG, "Unable to send TestAssumptionFailureEvent to Orchestrator", e11);
        }
    }

    @Override // org.junit.runner.notification.RunListener
    public void testFailure(Failure failure) {
        TestFailureEvent testFailureEventFromCachedDescription;
        if (this.isTestFailed.compareAndSet(false, true)) {
            Description description = failure.getDescription();
            if (!JUnitValidator.validateDescription(description)) {
                Log.w(TAG, "testFailure: JUnit reported " + description.getClassName() + "#" + description.getMethodName() + "; discarding as bogus.");
                return;
            }
            try {
                testFailureEventFromCachedDescription = new TestFailureEvent(ParcelableConverter.getTestCaseFromDescription(failure.getDescription()), ParcelableConverter.getFailure(failure));
            } catch (TestEventException e11) {
                Log.d(TAG, "Unable to determine test case from failure [" + String.valueOf(failure) + "]", e11);
                testFailureEventFromCachedDescription = getTestFailureEventFromCachedDescription(failure);
                if (testFailureEventFromCachedDescription == null) {
                    return;
                }
            }
            try {
                this.notificationService.send(testFailureEventFromCachedDescription);
            } catch (TestEventException e12) {
                throw new IllegalStateException("Unable to send TestFailureEvent, terminating", e12);
            }
        }
    }

    @Override // org.junit.runner.notification.RunListener
    public void testIgnored(Description description) {
        try {
            TestCaseInfo testCaseFromDescription = ParcelableConverter.getTestCaseFromDescription(description);
            Log.i(TAG, "TestIgnoredEvent(" + description.getDisplayName() + "): " + description.getClassName() + "#" + description.getMethodName() + " = " + testCaseFromDescription.getClassAndMethodName());
            this.notificationService.send(new TestIgnoredEvent(testCaseFromDescription));
        } catch (TestEventException e11) {
            Log.e(TAG, "Unable to send TestIgnoredEvent to Orchestrator", e11);
        }
    }

    @Override // org.junit.runner.notification.RunListener
    public void testRunFinished(Result result) {
        List<FailureInfo> failuresFromList = Collections.EMPTY_LIST;
        try {
            failuresFromList = ParcelableConverter.getFailuresFromList(result.getFailures());
        } catch (TestEventException e11) {
            Log.w(TAG, "Failure event doesn't contain a test case", e11);
        }
        try {
            this.notificationService.send(new TestRunFinishedEvent(result.getRunCount(), result.getIgnoreCount(), result.getRunTime(), failuresFromList));
        } catch (TestEventException e12) {
            Log.e(TAG, "Unable to send TestRunFinishedEvent to Orchestrator", e12);
        }
    }

    @Override // org.junit.runner.notification.RunListener
    public void testRunStarted(Description description) {
        try {
            this.notificationService.send(new TestRunStartedEvent(ParcelableConverter.getTestCaseFromDescription(description)));
        } catch (TestEventException e11) {
            Log.e(TAG, "Unable to send TestRunStartedEvent to Orchestrator", e11);
        }
    }

    @Override // org.junit.runner.notification.RunListener
    public void testStarted(Description description) {
        this.description = description;
        if (JUnitValidator.validateDescription(description)) {
            try {
                this.notificationService.send(new TestStartedEvent(ParcelableConverter.getTestCaseFromDescription(description)));
                return;
            } catch (TestEventException e11) {
                Log.e(TAG, "Unable to send TestStartedEvent to Orchestrator", e11);
                return;
            }
        }
        Log.w(TAG, "testStarted: JUnit reported " + description.getClassName() + "#" + description.getMethodName() + "; discarding as bogus.");
    }

    public OrchestratedInstrumentationListener(@NonNull TestRunEventService notificationService) {
        Checks.checkNotNull(notificationService, "notificationService cannot be null");
        this.notificationService = notificationService;
    }

    @Override // org.junit.runner.notification.RunListener
    public void testFinished(Description description) {
        if (!JUnitValidator.validateDescription(description)) {
            Log.w(TAG, "testFinished: JUnit reported " + description.getClassName() + "#" + description.getMethodName() + "; discarding as bogus.");
            return;
        }
        try {
            this.notificationService.send(new TestFinishedEvent(ParcelableConverter.getTestCaseFromDescription(description)));
        } catch (TestEventException e11) {
            Log.e(TAG, "Unable to send TestFinishedEvent to Orchestrator", e11);
        }
    }

    private void reportProcessCrash(Throwable t11) {
        testFailure(new Failure(this.description, t11));
        testFinished(this.description);
    }
}
