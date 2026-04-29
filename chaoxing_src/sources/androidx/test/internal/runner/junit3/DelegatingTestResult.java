package androidx.test.internal.runner.junit3;

import java.util.Enumeration;
import junit.framework.AssertionFailedError;
import junit.framework.C35218h;
import junit.framework.C35220j;
import junit.framework.InterfaceC35215e;
import junit.framework.InterfaceC35216f;
import junit.framework.InterfaceC35219i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class DelegatingTestResult extends C35220j {
    private C35220j wrappedResult;

    @Override // junit.framework.C35220j
    public void addError(InterfaceC35216f test, Throwable t11) {
        this.wrappedResult.addError(test, t11);
    }

    @Override // junit.framework.C35220j
    public void addFailure(InterfaceC35216f test, AssertionFailedError t11) {
        this.wrappedResult.addFailure(test, t11);
    }

    @Override // junit.framework.C35220j
    public void addListener(InterfaceC35219i listener) {
        this.wrappedResult.addListener(listener);
    }

    @Override // junit.framework.C35220j
    public void endTest(InterfaceC35216f test) {
        this.wrappedResult.endTest(test);
    }

    @Override // junit.framework.C35220j
    public int errorCount() {
        return this.wrappedResult.errorCount();
    }

    @Override // junit.framework.C35220j
    public Enumeration<C35218h> errors() {
        return this.wrappedResult.errors();
    }

    @Override // junit.framework.C35220j
    public int failureCount() {
        return this.wrappedResult.failureCount();
    }

    @Override // junit.framework.C35220j
    public Enumeration<C35218h> failures() {
        return this.wrappedResult.failures();
    }

    @Override // junit.framework.C35220j
    public void removeListener(InterfaceC35219i listener) {
        this.wrappedResult.removeListener(listener);
    }

    @Override // junit.framework.C35220j
    public int runCount() {
        return this.wrappedResult.runCount();
    }

    @Override // junit.framework.C35220j
    public void runProtected(final InterfaceC35216f test, InterfaceC35215e p11) {
        this.wrappedResult.runProtected(test, p11);
    }

    @Override // junit.framework.C35220j
    public boolean shouldStop() {
        return this.wrappedResult.shouldStop();
    }

    @Override // junit.framework.C35220j
    public void startTest(InterfaceC35216f test) {
        this.wrappedResult.startTest(test);
    }

    @Override // junit.framework.C35220j
    public void stop() {
        this.wrappedResult.stop();
    }

    @Override // junit.framework.C35220j
    public boolean wasSuccessful() {
        return this.wrappedResult.wasSuccessful();
    }

    public DelegatingTestResult(C35220j wrappedResult) {
        this.wrappedResult = wrappedResult;
    }
}
