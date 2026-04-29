package androidx.test.internal.runner.junit3;

import junit.framework.C35221k;
import junit.framework.InterfaceC35216f;
import org.junit.Ignore;
import org.junit.runner.Description;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.Filterable;
import org.junit.runner.manipulation.NoTestsRemainException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Ignore
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class DelegatingFilterableTestSuite extends DelegatingTestSuite implements Filterable {
    public DelegatingFilterableTestSuite(C35221k suiteDelegate) {
        super(suiteDelegate);
    }

    private static Description makeDescription(InterfaceC35216f test) {
        return JUnit38ClassRunner.makeDescription(test);
    }

    @Override // org.junit.runner.manipulation.Filterable
    public void filter(Filter filter) throws NoTestsRemainException {
        C35221k delegateSuite = getDelegateSuite();
        C35221k c35221k = new C35221k(delegateSuite.getName());
        int iTestCount = delegateSuite.testCount();
        for (int i11 = 0; i11 < iTestCount; i11++) {
            InterfaceC35216f interfaceC35216fTestAt = delegateSuite.testAt(i11);
            if (filter.shouldRun(makeDescription(interfaceC35216fTestAt))) {
                c35221k.addTest(interfaceC35216fTestAt);
            }
        }
        setDelegateSuite(c35221k);
        if (c35221k.testCount() == 0) {
            throw new NoTestsRemainException();
        }
    }
}
