package androidx.test.orchestrator.listeners;

import android.app.Instrumentation;
import android.os.Bundle;
import android.util.Log;
import androidx.test.orchestrator.junit.BundleJUnitUtils;
import androidx.test.orchestrator.junit.ParcelableDescription;
import androidx.test.orchestrator.junit.ParcelableFailure;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class OrchestrationListenerManager {
    public static final String KEY_TEST_EVENT = "TestEvent";
    private static final String TAG = "ListenerManager";
    private final Instrumentation instrumentation;
    private ParcelableDescription lastDescription;
    private final List<OrchestrationRunListener> listeners = new ArrayList();
    private boolean markTerminationAsFailure = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TestEvent {
        TEST_RUN_STARTED,
        TEST_RUN_FINISHED,
        TEST_STARTED,
        TEST_FINISHED,
        TEST_FAILURE,
        TEST_ASSUMPTION_FAILURE,
        TEST_IGNORED
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.orchestrator.listeners.OrchestrationListenerManager$1 */
    public static /* synthetic */ class C23131 {

        /* renamed from: $SwitchMap$androidx$test$orchestrator$listeners$OrchestrationListenerManager$TestEvent */
        static final /* synthetic */ int[] f1854x9b59c564;

        static {
            int[] iArr = new int[TestEvent.values().length];
            f1854x9b59c564 = iArr;
            try {
                iArr[TestEvent.TEST_RUN_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1854x9b59c564[TestEvent.TEST_FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1854x9b59c564[TestEvent.TEST_RUN_FINISHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1854x9b59c564[TestEvent.TEST_STARTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1854x9b59c564[TestEvent.TEST_FINISHED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1854x9b59c564[TestEvent.TEST_ASSUMPTION_FAILURE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1854x9b59c564[TestEvent.TEST_IGNORED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private void handleNotificationForListener(OrchestrationRunListener listener, Bundle bundle) {
        switch (C23131.f1854x9b59c564[TestEvent.valueOf(bundle.getString(KEY_TEST_EVENT)).ordinal()]) {
            case 1:
                listener.testRunStarted(BundleJUnitUtils.getDescription(bundle));
                break;
            case 2:
                listener.testFailure(BundleJUnitUtils.getFailure(bundle));
                break;
            case 3:
                listener.testRunFinished(BundleJUnitUtils.getResult(bundle));
                break;
            case 4:
                listener.testStarted(BundleJUnitUtils.getDescription(bundle));
                break;
            case 5:
                listener.testFinished(BundleJUnitUtils.getDescription(bundle));
                break;
            case 6:
                listener.testAssumptionFailure(BundleJUnitUtils.getFailure(bundle));
                break;
            case 7:
                listener.testIgnored(BundleJUnitUtils.getDescription(bundle));
                break;
            default:
                Log.e(TAG, "Unknown notification type");
                break;
        }
    }

    public void addListener(OrchestrationRunListener listener) {
        listener.setInstrumentation(this.instrumentation);
        this.listeners.add(listener);
    }

    public void handleNotification(Bundle bundle) {
        bundle.setClassLoader(OrchestrationListenerManager.class.getClassLoader());
        cacheStatus(bundle);
        Iterator<OrchestrationRunListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            handleNotificationForListener(it.next(), bundle);
        }
    }

    public void orchestrationRunStarted(int testCount) {
        Iterator<OrchestrationRunListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().orchestrationRunStarted(testCount);
        }
    }

    public void testProcessFinished(String outputFile) {
        if (this.markTerminationAsFailure) {
            for (OrchestrationRunListener orchestrationRunListener : this.listeners) {
                orchestrationRunListener.testFailure(new ParcelableFailure(this.lastDescription, new Throwable("Test instrumentation process crashed. Check " + outputFile + " for details")));
                orchestrationRunListener.testFinished(this.lastDescription);
            }
        }
    }

    public void testProcessStarted(ParcelableDescription description) {
        this.lastDescription = description;
        this.markTerminationAsFailure = true;
    }

    public OrchestrationListenerManager(Instrumentation instrumentation) {
        if (instrumentation != null) {
            this.instrumentation = instrumentation;
            return;
        }
        throw new IllegalArgumentException("Instrumentation must not be null");
    }

    private void cacheStatus(Bundle bundle) {
        if (BundleJUnitUtils.getDescription(bundle) != null) {
            this.lastDescription = BundleJUnitUtils.getDescription(bundle);
        }
        int i11 = C23131.f1854x9b59c564[TestEvent.valueOf(bundle.getString(KEY_TEST_EVENT)).ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                this.markTerminationAsFailure = false;
                return;
            }
            this.markTerminationAsFailure = false;
            return;
        }
        this.markTerminationAsFailure = true;
    }
}
