package androidx.test.orchestrator.listeners;

import android.app.Instrumentation;
import androidx.test.orchestrator.junit.ParcelableDescription;
import androidx.test.orchestrator.junit.ParcelableFailure;
import androidx.test.orchestrator.junit.ParcelableResult;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class OrchestrationRunListener {
    private Instrumentation instrumentation;

    public Instrumentation getInstrumentation() {
        return this.instrumentation;
    }

    public void setInstrumentation(Instrumentation instrumentation) {
        if (instrumentation == null) {
            throw new IllegalArgumentException("Instrumentation should not be null");
        }
        this.instrumentation = instrumentation;
    }

    public void orchestrationRunStarted(int testCount) {
    }

    public void testAssumptionFailure(ParcelableFailure failure) {
    }

    public void testFailure(ParcelableFailure failure) {
    }

    public void testFinished(ParcelableDescription description) {
    }

    public void testIgnored(ParcelableDescription description) {
    }

    public void testProcessFinished(String message) {
    }

    public void testRunFinished(ParcelableResult result) {
    }

    public void testRunStarted(ParcelableDescription description) {
    }

    public void testStarted(ParcelableDescription description) {
    }
}
