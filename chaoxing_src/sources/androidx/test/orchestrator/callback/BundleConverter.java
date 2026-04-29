package androidx.test.orchestrator.callback;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.test.internal.events.client.TestEventClientException;
import androidx.test.orchestrator.junit.ParcelableDescription;
import androidx.test.orchestrator.junit.ParcelableFailure;
import androidx.test.orchestrator.junit.ParcelableResult;
import androidx.test.orchestrator.listeners.OrchestrationListenerManager;
import androidx.test.services.events.FailureInfo;
import androidx.test.services.events.run.TestAssumptionFailureEvent;
import androidx.test.services.events.run.TestFailureEvent;
import androidx.test.services.events.run.TestFinishedEvent;
import androidx.test.services.events.run.TestIgnoredEvent;
import androidx.test.services.events.run.TestRunEvent;
import androidx.test.services.events.run.TestRunEventWithTestCase;
import androidx.test.services.events.run.TestRunFinishedEvent;
import androidx.test.services.events.run.TestRunStartedEvent;
import androidx.test.services.events.run.TestStartedEvent;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class BundleConverter {
    private static final String KEY_DESCRIPTION = "description";
    private static final String KEY_FAILURE = "failure";
    private static final String KEY_RESULT = "result";

    @NonNull
    private static Bundle getBundleFromFailureEvent(@NonNull TestFailureEvent event, @NonNull OrchestrationListenerManager.TestEvent testFailureEventType) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("failure", new ParcelableFailure(new ParcelableDescription(event.testCase.getClassAndMethodName()), event.failure.stackTrace));
        bundle.putString(OrchestrationListenerManager.KEY_TEST_EVENT, testFailureEventType.name());
        return bundle;
    }

    @NonNull
    private static Bundle getBundleFromTestCaseEvent(@NonNull TestRunEventWithTestCase event, @NonNull OrchestrationListenerManager.TestEvent testEventType) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("description", new ParcelableDescription(event.testCase.getClassAndMethodName()));
        bundle.putString(OrchestrationListenerManager.KEY_TEST_EVENT, testEventType.name());
        return bundle;
    }

    @NonNull
    public static Bundle getBundleFromTestRunEvent(@NonNull TestRunEvent event) throws TestEventClientException {
        if (event instanceof TestAssumptionFailureEvent) {
            return getBundleFromFailureEvent((TestAssumptionFailureEvent) event, OrchestrationListenerManager.TestEvent.TEST_ASSUMPTION_FAILURE);
        }
        if (event instanceof TestFailureEvent) {
            return getBundleFromFailureEvent((TestFailureEvent) event, OrchestrationListenerManager.TestEvent.TEST_FAILURE);
        }
        if (event instanceof TestFinishedEvent) {
            return getBundleFromTestCaseEvent((TestFinishedEvent) event, OrchestrationListenerManager.TestEvent.TEST_FINISHED);
        }
        if (event instanceof TestIgnoredEvent) {
            return getBundleFromTestCaseEvent((TestIgnoredEvent) event, OrchestrationListenerManager.TestEvent.TEST_IGNORED);
        }
        if (event instanceof TestRunFinishedEvent) {
            return getBundleFromTestRunFinishedEvent((TestRunFinishedEvent) event);
        }
        if (event instanceof TestRunStartedEvent) {
            return getBundleFromTestCaseEvent((TestRunStartedEvent) event, OrchestrationListenerManager.TestEvent.TEST_RUN_STARTED);
        }
        if (event instanceof TestStartedEvent) {
            return getBundleFromTestCaseEvent((TestStartedEvent) event, OrchestrationListenerManager.TestEvent.TEST_STARTED);
        }
        throw new TestEventClientException("Unrecognized test run event type [" + String.valueOf(event) + "]");
    }

    @NonNull
    private static Bundle getBundleFromTestRunFinishedEvent(@NonNull TestRunFinishedEvent event) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("result", new ParcelableResult(getParcelableFailureFromList(event.failures)));
        bundle.putString(OrchestrationListenerManager.KEY_TEST_EVENT, OrchestrationListenerManager.TestEvent.TEST_RUN_FINISHED.name());
        return bundle;
    }

    @NonNull
    private static List<ParcelableFailure> getParcelableFailureFromList(@NonNull List<FailureInfo> failures) {
        ArrayList arrayList = new ArrayList();
        for (FailureInfo failureInfo : failures) {
            arrayList.add(new ParcelableFailure(new ParcelableDescription(failureInfo.testCase.getClassAndMethodName()), failureInfo.stackTrace));
        }
        return arrayList;
    }

    private BundleConverter() {
    }
}
