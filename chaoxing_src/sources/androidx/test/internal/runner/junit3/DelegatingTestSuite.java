package androidx.test.internal.runner.junit3;

import java.util.Enumeration;
import junit.framework.C35220j;
import junit.framework.C35221k;
import junit.framework.InterfaceC35216f;
import org.junit.Ignore;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Ignore
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class DelegatingTestSuite extends C35221k {
    private C35221k wrappedSuite;

    @Override // junit.framework.C35221k
    public void addTest(InterfaceC35216f test) {
        this.wrappedSuite.addTest(test);
    }

    @Override // junit.framework.C35221k, junit.framework.InterfaceC35216f
    public int countTestCases() {
        return this.wrappedSuite.countTestCases();
    }

    public C35221k getDelegateSuite() {
        return this.wrappedSuite;
    }

    @Override // junit.framework.C35221k
    public String getName() {
        return this.wrappedSuite.getName();
    }

    @Override // junit.framework.C35221k, junit.framework.InterfaceC35216f
    public void run(C35220j result) {
        this.wrappedSuite.run(result);
    }

    @Override // junit.framework.C35221k
    public void runTest(InterfaceC35216f test, C35220j result) {
        this.wrappedSuite.runTest(test, result);
    }

    public void setDelegateSuite(C35221k newSuiteDelegate) {
        this.wrappedSuite = newSuiteDelegate;
    }

    @Override // junit.framework.C35221k
    public void setName(String name) {
        this.wrappedSuite.setName(name);
    }

    @Override // junit.framework.C35221k
    public InterfaceC35216f testAt(int index) {
        return this.wrappedSuite.testAt(index);
    }

    @Override // junit.framework.C35221k
    public int testCount() {
        return this.wrappedSuite.testCount();
    }

    @Override // junit.framework.C35221k
    public Enumeration<InterfaceC35216f> tests() {
        return this.wrappedSuite.tests();
    }

    @Override // junit.framework.C35221k
    public String toString() {
        return this.wrappedSuite.toString();
    }

    public DelegatingTestSuite(C35221k suiteDelegate) {
        this.wrappedSuite = suiteDelegate;
    }
}
