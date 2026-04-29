package androidx.test.internal.runner.junit3;

import junit.framework.C35220j;
import junit.framework.C35221k;
import junit.framework.InterfaceC35216f;
import org.junit.Ignore;
import org.junit.runner.Describable;
import org.junit.runner.Description;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Ignore
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class NonLeakyTestSuite extends C35221k {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class NonLeakyTest implements InterfaceC35216f, Describable {
        private InterfaceC35216f delegate;
        private final Description desc;

        @Override // junit.framework.InterfaceC35216f
        public int countTestCases() {
            InterfaceC35216f interfaceC35216f = this.delegate;
            if (interfaceC35216f != null) {
                return interfaceC35216f.countTestCases();
            }
            return 0;
        }

        @Override // org.junit.runner.Describable
        public Description getDescription() {
            return this.desc;
        }

        @Override // junit.framework.InterfaceC35216f
        public void run(C35220j result) {
            this.delegate.run(result);
            this.delegate = null;
        }

        public String toString() {
            InterfaceC35216f interfaceC35216f = this.delegate;
            return interfaceC35216f != null ? interfaceC35216f.toString() : this.desc.toString();
        }

        public NonLeakyTest(InterfaceC35216f delegate) {
            this.delegate = delegate;
            this.desc = JUnit38ClassRunner.makeDescription(delegate);
        }
    }

    @Override // junit.framework.C35221k
    public void addTest(InterfaceC35216f test) {
        super.addTest(new NonLeakyTest(test));
    }

    public NonLeakyTestSuite(Class<?> testClass) {
        super(testClass);
    }
}
