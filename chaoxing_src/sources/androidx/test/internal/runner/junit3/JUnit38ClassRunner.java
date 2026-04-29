package androidx.test.internal.runner.junit3;

import java.lang.annotation.Annotation;
import junit.extensions.C35208c;
import junit.framework.AbstractC35217g;
import junit.framework.AssertionFailedError;
import junit.framework.C35220j;
import junit.framework.C35221k;
import junit.framework.InterfaceC35216f;
import junit.framework.InterfaceC35219i;
import org.junit.runner.Describable;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.Filterable;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.manipulation.Sortable;
import org.junit.runner.manipulation.Sorter;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunNotifier;
import org.junit.runner.notification.StoppedByUserException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class JUnit38ClassRunner extends Runner implements Filterable, Sortable {
    private volatile InterfaceC35216f fTest;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class OldTestClassAdaptingListener implements InterfaceC35219i {
        private InterfaceC35216f currentTest;
        private Description description;
        private final RunNotifier fNotifier;

        private OldTestClassAdaptingListener(RunNotifier notifier) {
            this.currentTest = null;
            this.description = null;
            this.fNotifier = notifier;
        }

        private Description asDescription(InterfaceC35216f test) {
            Description description;
            InterfaceC35216f interfaceC35216f = this.currentTest;
            if (interfaceC35216f != null && interfaceC35216f.equals(test) && (description = this.description) != null) {
                return description;
            }
            this.currentTest = test;
            if (test instanceof Describable) {
                this.description = ((Describable) test).getDescription();
            } else if (test instanceof AbstractC35217g) {
                this.description = JUnit38ClassRunner.makeDescription(test);
            } else {
                this.description = Description.createTestDescription(getEffectiveClass(test), test.toString());
            }
            return this.description;
        }

        @Override // junit.framework.InterfaceC35219i
        public void addError(InterfaceC35216f test, Throwable t11) {
            this.fNotifier.fireTestFailure(new Failure(asDescription(test), t11));
        }

        @Override // junit.framework.InterfaceC35219i
        public void endTest(InterfaceC35216f test) {
            this.fNotifier.fireTestFinished(asDescription(test));
        }

        @Override // junit.framework.InterfaceC35219i
        public void startTest(InterfaceC35216f test) throws StoppedByUserException {
            this.fNotifier.fireTestStarted(asDescription(test));
        }

        private Class<? extends InterfaceC35216f> getEffectiveClass(InterfaceC35216f test) {
            return test.getClass();
        }

        @Override // junit.framework.InterfaceC35219i
        public void addFailure(InterfaceC35216f test, AssertionFailedError t11) {
            addError(test, t11);
        }
    }

    public JUnit38ClassRunner(Class<?> klass) {
        this(new C35221k(klass.asSubclass(AbstractC35217g.class)));
    }

    public JUnit38ClassRunner(InterfaceC35216f test) {
        setTest(test);
    }

    private InterfaceC35216f getTest() {
        return this.fTest;
    }

    public static Description makeDescription(InterfaceC35216f test) {
        if (test instanceof AbstractC35217g) {
            AbstractC35217g abstractC35217g = (AbstractC35217g) test;
            return Description.createTestDescription(abstractC35217g.getClass(), abstractC35217g.m140132N(), getAnnotations(abstractC35217g));
        }
        if (!(test instanceof C35221k)) {
            return test instanceof Describable ? ((Describable) test).getDescription() : test instanceof C35208c ? makeDescription(((C35208c) test).m140040N()) : Description.createSuiteDescription(test.getClass());
        }
        C35221k c35221k = (C35221k) test;
        Description descriptionCreateSuiteDescription = Description.createSuiteDescription(c35221k.getName() == null ? createSuiteDescription(c35221k) : c35221k.getName(), new Annotation[0]);
        int iTestCount = c35221k.testCount();
        for (int i11 = 0; i11 < iTestCount; i11++) {
            descriptionCreateSuiteDescription.addChild(makeDescription(c35221k.testAt(i11)));
        }
        return descriptionCreateSuiteDescription;
    }

    private void setTest(InterfaceC35216f test) {
        this.fTest = test;
    }

    public InterfaceC35219i createAdaptingListener(final RunNotifier notifier) {
        return new OldTestClassAdaptingListener(notifier);
    }

    @Override // org.junit.runner.Runner
    public void run(RunNotifier notifier) {
        C35220j c35220j = new C35220j();
        c35220j.addListener(createAdaptingListener(notifier));
        getTest().run(c35220j);
    }

    private static String createSuiteDescription(C35221k ts2) {
        String str;
        int iCountTestCases = ts2.countTestCases();
        if (iCountTestCases == 0) {
            str = "";
        } else {
            str = String.format(" [example: %s]", ts2.testAt(0));
        }
        return String.format("TestSuite with %s tests%s", Integer.valueOf(iCountTestCases), str);
    }

    private static Annotation[] getAnnotations(AbstractC35217g test) {
        try {
            return test.getClass().getMethod(test.m140132N(), null).getDeclaredAnnotations();
        } catch (NoSuchMethodException | SecurityException unused) {
            return new Annotation[0];
        }
    }

    @Override // org.junit.runner.manipulation.Filterable
    public void filter(Filter filter) throws NoTestsRemainException {
        if (getTest() instanceof Filterable) {
            ((Filterable) getTest()).filter(filter);
            return;
        }
        if (getTest() instanceof C35221k) {
            C35221k c35221k = (C35221k) getTest();
            C35221k c35221k2 = new C35221k(c35221k.getName());
            int iTestCount = c35221k.testCount();
            for (int i11 = 0; i11 < iTestCount; i11++) {
                InterfaceC35216f interfaceC35216fTestAt = c35221k.testAt(i11);
                if (filter.shouldRun(makeDescription(interfaceC35216fTestAt))) {
                    c35221k2.addTest(interfaceC35216fTestAt);
                }
            }
            setTest(c35221k2);
            if (c35221k2.testCount() == 0) {
                throw new NoTestsRemainException();
            }
        }
    }

    @Override // org.junit.runner.Runner, org.junit.runner.Describable
    public Description getDescription() {
        return makeDescription(getTest());
    }

    @Override // org.junit.runner.manipulation.Sortable
    public void sort(Sorter sorter) {
        if (getTest() instanceof Sortable) {
            ((Sortable) getTest()).sort(sorter);
        }
    }
}
