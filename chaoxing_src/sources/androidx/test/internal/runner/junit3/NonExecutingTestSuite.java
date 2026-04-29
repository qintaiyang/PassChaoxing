package androidx.test.internal.runner.junit3;

import java.util.Enumeration;
import junit.framework.C35220j;
import junit.framework.C35221k;
import junit.framework.InterfaceC35216f;
import org.junit.Ignore;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.NoTestsRemainException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Ignore
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class NonExecutingTestSuite extends DelegatingFilterableTestSuite {
    public NonExecutingTestSuite(Class<?> testClass) {
        this(new C35221k(testClass));
    }

    public NonExecutingTestSuite(C35221k s11) {
        super(s11);
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingTestSuite, junit.framework.C35221k, junit.framework.InterfaceC35216f
    public void run(C35220j result) {
        super.run(new NonExecutingTestResult(result));
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingTestSuite, junit.framework.C35221k
    public /* bridge */ /* synthetic */ void addTest(InterfaceC35216f test) {
        super.addTest(test);
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingTestSuite, junit.framework.C35221k, junit.framework.InterfaceC35216f
    public /* bridge */ /* synthetic */ int countTestCases() {
        return super.countTestCases();
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingFilterableTestSuite, org.junit.runner.manipulation.Filterable
    public /* bridge */ /* synthetic */ void filter(Filter filter) throws NoTestsRemainException {
        super.filter(filter);
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingTestSuite
    public /* bridge */ /* synthetic */ C35221k getDelegateSuite() {
        return super.getDelegateSuite();
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingTestSuite, junit.framework.C35221k
    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingTestSuite, junit.framework.C35221k
    public /* bridge */ /* synthetic */ void runTest(InterfaceC35216f test, C35220j result) {
        super.runTest(test, result);
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingTestSuite
    public /* bridge */ /* synthetic */ void setDelegateSuite(C35221k newSuiteDelegate) {
        super.setDelegateSuite(newSuiteDelegate);
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingTestSuite, junit.framework.C35221k
    public /* bridge */ /* synthetic */ void setName(String name) {
        super.setName(name);
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingTestSuite, junit.framework.C35221k
    public /* bridge */ /* synthetic */ InterfaceC35216f testAt(int index) {
        return super.testAt(index);
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingTestSuite, junit.framework.C35221k
    public /* bridge */ /* synthetic */ int testCount() {
        return super.testCount();
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingTestSuite, junit.framework.C35221k
    public /* bridge */ /* synthetic */ Enumeration tests() {
        return super.tests();
    }

    @Override // androidx.test.internal.runner.junit3.DelegatingTestSuite, junit.framework.C35221k
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
