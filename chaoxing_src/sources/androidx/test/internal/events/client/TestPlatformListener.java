package androidx.test.internal.events.client;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.test.internal.util.Checks;
import androidx.test.services.events.ErrorInfo;
import androidx.test.services.events.ParcelableConverter;
import androidx.test.services.events.TestCaseInfo;
import androidx.test.services.events.TestEventException;
import androidx.test.services.events.TestRunInfo;
import androidx.test.services.events.TestStatus;
import androidx.test.services.events.TimeStamp;
import androidx.test.services.events.platform.TestCaseErrorEvent;
import androidx.test.services.events.platform.TestCaseFinishedEvent;
import androidx.test.services.events.platform.TestCaseStartedEvent;
import androidx.test.services.events.platform.TestPlatformEvent;
import androidx.test.services.events.platform.TestRunErrorEvent;
import androidx.test.services.events.platform.TestRunFinishedEvent;
import androidx.test.services.events.platform.TestRunStartedEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.runner.Description;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TestPlatformListener extends RunListener {
    private static final String INIT_ERROR = "initializationError";
    private static final String TAG = "TestPlatformListener";
    private final AtomicReference<Description> currentTestCase;
    private Set<Description> finishedTestCases;
    private Set<Description> foundTestCases;
    private TestRunInfo memoizedTestRun;
    private final TestPlatformEventService notificationService;
    private final AtomicReference<Result> ongoingResult;
    private final AtomicReference<RunListener> ongoingResultListener;
    private final AtomicBoolean processCrashed;
    private Set<Description> startedTestCases;
    private Map<Description, TestStatus.Status> testCaseToStatus;
    private Description testRunDescription;

    private static TestRunInfo convertToTestRun(Description testRun) throws TestEventException {
        ArrayList arrayList = new ArrayList();
        Iterator<Description> it = JUnitDescriptionParser.getAllTestCaseDescriptions(testRun).iterator();
        while (it.hasNext()) {
            arrayList.add(convertToTestCase(it.next()));
        }
        return new TestRunInfo(testRun.getDisplayName(), arrayList);
    }

    private void initListener() {
        this.finishedTestCases = new HashSet();
        this.foundTestCases = new HashSet();
        this.startedTestCases = new HashSet();
        this.testCaseToStatus = new HashMap();
        AtomicReference<Description> atomicReference = this.currentTestCase;
        Description description = Description.EMPTY;
        atomicReference.set(description);
        this.testRunDescription = description;
        this.memoizedTestRun = null;
        this.processCrashed.set(false);
        this.ongoingResult.set(new Result());
        this.ongoingResultListener.set(this.ongoingResult.get().createListener());
    }

    private void setRunDescription(Description description) {
        this.testRunDescription = description;
        while (this.testRunDescription.getDisplayName().equals("null") && this.testRunDescription.getChildren().size() == 1) {
            this.testRunDescription = this.testRunDescription.getChildren().get(0);
        }
    }

    public boolean reportProcessCrash(Throwable t11) {
        boolean z11;
        this.processCrashed.set(true);
        Description description = this.currentTestCase.get();
        if (description.equals(Description.EMPTY)) {
            description = this.testRunDescription;
            z11 = false;
        } else {
            z11 = true;
        }
        try {
            Log.e(TAG, "reporting crash as testfailure", t11);
            testFailure(new Failure(description, t11));
            if (z11) {
                testFinished(description);
            }
            testRunFinished(this.ongoingResult.get());
            return true;
        } catch (Exception e11) {
            Log.e(TAG, "An exception was encountered while reporting the process crash", e11);
            return false;
        }
    }

    @Override // org.junit.runner.notification.RunListener
    public void testAssumptionFailure(Failure failure) {
        this.ongoingResultListener.get().testAssumptionFailure(failure);
        if (failure.getDescription().isTest()) {
            this.testCaseToStatus.put(failure.getDescription(), TestStatus.Status.SKIPPED);
        }
        try {
            this.notificationService.send(createErrorEvent(failure, TimeStamp.now()));
        } catch (TestEventException e11) {
            Log.e(TAG, "Unable to send TestAssumptionFailureEvent to Test Platform", e11);
        }
    }

    @Override // org.junit.runner.notification.RunListener
    public void testIgnored(Description description) throws Exception {
        this.ongoingResultListener.get().testIgnored(description);
        Log.i(TAG, "TestIgnoredEvent(" + description.getDisplayName() + "): " + description.getClassName() + "#" + description.getMethodName());
        this.testCaseToStatus.put(description, TestStatus.Status.IGNORED);
        testFinishedInternal(description, TimeStamp.now());
    }

    @Override // org.junit.runner.notification.RunListener
    public void testRunFinished(Result result) throws Exception {
        this.ongoingResultListener.get().testRunFinished(result);
        TestStatus.Status status = result.wasSuccessful() ? TestStatus.Status.PASSED : TestStatus.Status.FAILED;
        if (this.processCrashed.get()) {
            status = TestStatus.Status.FAILED;
        }
        if (this.foundTestCases.size() > this.finishedTestCases.size()) {
            if (status.equals(TestStatus.Status.PASSED)) {
                status = TestStatus.Status.ABORTED;
            }
            for (Description description : JUnitDescriptionParser.getAllTestCaseDescriptions(this.testRunDescription)) {
                if (!this.finishedTestCases.contains(description)) {
                    if (this.startedTestCases.contains(description)) {
                        this.testCaseToStatus.put(description, TestStatus.Status.ABORTED);
                    } else {
                        this.testCaseToStatus.put(description, TestStatus.Status.CANCELLED);
                    }
                    testFinishedInternal(description, TimeStamp.now());
                }
            }
        }
        try {
            this.notificationService.send(new TestRunFinishedEvent(this.memoizedTestRun, new TestStatus(status), TimeStamp.now()));
        } catch (TestEventException e11) {
            Log.e(TAG, "Unable to send TestRunFinishedEvent to Test Platform", e11);
        }
    }

    public TestPlatformListener(@NonNull TestPlatformEventService notificationService) {
        Description description = Description.EMPTY;
        this.testRunDescription = description;
        this.currentTestCase = new AtomicReference<>(description);
        this.processCrashed = new AtomicBoolean(false);
        AtomicReference<Result> atomicReference = new AtomicReference<>(new Result());
        this.ongoingResult = atomicReference;
        this.ongoingResultListener = new AtomicReference<>(atomicReference.get().createListener());
        initListener();
        this.notificationService = (TestPlatformEventService) Checks.checkNotNull(notificationService, "notificationService cannot be null");
    }

    private static TestCaseInfo convertToTestCase(Description testCase) throws TestEventException {
        return ParcelableConverter.getTestCaseFromDescription(testCase);
    }

    private TestPlatformEvent createErrorEvent(Failure failure, TimeStamp timeStamp) throws TestEventException {
        Description description = failure.getDescription();
        if (!description.isTest() || isInitError(description)) {
            description = this.testRunDescription;
        }
        ErrorInfo errorInfoCreateFromFailure = ErrorInfo.createFromFailure(failure);
        if (!description.equals(this.testRunDescription)) {
            try {
                return new TestCaseErrorEvent(convertToTestCase(description), errorInfoCreateFromFailure, timeStamp);
            } catch (TestEventException e11) {
                Log.e(TAG, "Unable to create TestCaseErrorEvent", e11);
            }
        }
        if (this.memoizedTestRun == null) {
            Log.d(TAG, "No test run info. Reporting an error before test run has ever started.");
            this.memoizedTestRun = convertToTestRun(Description.EMPTY);
        }
        return new TestRunErrorEvent(this.memoizedTestRun, errorInfoCreateFromFailure, timeStamp);
    }

    private static boolean isInitError(Description description) {
        if (description.getMethodName() != null && description.getMethodName().equals(INIT_ERROR)) {
            return true;
        }
        return false;
    }

    private void testFinishedInternal(Description description, TimeStamp timeStamp) throws Exception {
        if (isInitError(description)) {
            return;
        }
        this.ongoingResultListener.get().testFinished(description);
        this.finishedTestCases.add(description);
        try {
            try {
                this.notificationService.send(new TestCaseFinishedEvent(convertToTestCase(description), new TestStatus(this.testCaseToStatus.get(description)), timeStamp));
            } catch (TestEventException e11) {
                Log.e(TAG, "Unable to send TestFinishedEvent to Test Platform", e11);
            }
        } finally {
            this.currentTestCase.set(Description.EMPTY);
        }
    }

    @Override // org.junit.runner.notification.RunListener
    public void testFailure(Failure failure) throws Exception {
        Description description = failure.getDescription();
        this.ongoingResultListener.get().testFailure(failure);
        if (description.isTest() && !isInitError(description)) {
            this.testCaseToStatus.put(description, TestStatus.Status.FAILED);
        }
        try {
            this.notificationService.send(createErrorEvent(failure, TimeStamp.now()));
        } catch (TestEventException e11) {
            throw new IllegalStateException("Unable to send error event", e11);
        }
    }

    @Override // org.junit.runner.notification.RunListener
    public void testFinished(Description description) throws Exception {
        testFinishedInternal(description, TimeStamp.now());
    }

    @Override // org.junit.runner.notification.RunListener
    public void testRunStarted(Description description) throws Exception {
        initListener();
        this.ongoingResultListener.get().testRunStarted(description);
        setRunDescription(description);
        for (Description description2 : JUnitDescriptionParser.getAllTestCaseDescriptions(this.testRunDescription)) {
            this.foundTestCases.add(description2);
            this.testCaseToStatus.put(description2, TestStatus.Status.PASSED);
        }
        try {
            this.memoizedTestRun = convertToTestRun(this.testRunDescription);
            this.notificationService.send(new TestRunStartedEvent(this.memoizedTestRun, TimeStamp.now()));
        } catch (TestEventException e11) {
            Log.e(TAG, "Unable to send TestRunStartedEvent to Test Platform", e11);
        }
    }

    @Override // org.junit.runner.notification.RunListener
    public void testStarted(Description description) throws Exception {
        if (isInitError(description)) {
            return;
        }
        this.ongoingResultListener.get().testStarted(description);
        this.startedTestCases.add(description);
        this.currentTestCase.set(description);
        try {
            this.notificationService.send(new TestCaseStartedEvent(convertToTestCase(description), TimeStamp.now()));
        } catch (TestEventException e11) {
            Log.e(TAG, "Unable to send TestStartedEvent to Test Platform", e11);
        }
    }
}
