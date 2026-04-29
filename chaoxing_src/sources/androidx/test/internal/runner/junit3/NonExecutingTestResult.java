package androidx.test.internal.runner.junit3;

import junit.framework.AbstractC35217g;
import junit.framework.C35220j;
import junit.framework.InterfaceC35215e;
import junit.framework.InterfaceC35216f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class NonExecutingTestResult extends DelegatingTestResult {
    public NonExecutingTestResult(C35220j wrappedResult) {
        super(wrappedResult);
    }

    @Override // junit.framework.C35220j
    public void run(final AbstractC35217g test) {
        startTest(test);
        endTest(test);
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingTestResult, junit.framework.C35220j
    public void runProtected(InterfaceC35216f test, InterfaceC35215e p11) {
    }
}
