package org.junit.internal.runners;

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
import org.junit.runner.manipulation.InvalidOrderingException;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.manipulation.Orderable;
import org.junit.runner.manipulation.Orderer;
import org.junit.runner.manipulation.Sortable;
import org.junit.runner.manipulation.Sorter;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunNotifier;
import org.junit.runner.notification.StoppedByUserException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class JUnit38ClassRunner extends Runner implements Filterable, Orderable {
    private volatile InterfaceC35216f test;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class OldTestClassAdaptingListener implements InterfaceC35219i {
        private final RunNotifier notifier;

        private OldTestClassAdaptingListener(RunNotifier runNotifier) {
            this.notifier = runNotifier;
        }

        private Description asDescription(InterfaceC35216f interfaceC35216f) {
            return interfaceC35216f instanceof Describable ? ((Describable) interfaceC35216f).getDescription() : Description.createTestDescription(getEffectiveClass(interfaceC35216f), getName(interfaceC35216f));
        }

        private String getName(InterfaceC35216f interfaceC35216f) {
            return interfaceC35216f instanceof AbstractC35217g ? ((AbstractC35217g) interfaceC35216f).m140132N() : interfaceC35216f.toString();
        }

        @Override // junit.framework.InterfaceC35219i
        public void addError(InterfaceC35216f interfaceC35216f, Throwable th2) {
            this.notifier.fireTestFailure(new Failure(asDescription(interfaceC35216f), th2));
        }

        @Override // junit.framework.InterfaceC35219i
        public void endTest(InterfaceC35216f interfaceC35216f) {
            this.notifier.fireTestFinished(asDescription(interfaceC35216f));
        }

        @Override // junit.framework.InterfaceC35219i
        public void startTest(InterfaceC35216f interfaceC35216f) throws StoppedByUserException {
            this.notifier.fireTestStarted(asDescription(interfaceC35216f));
        }

        private Class<? extends InterfaceC35216f> getEffectiveClass(InterfaceC35216f interfaceC35216f) {
            return interfaceC35216f.getClass();
        }

        @Override // junit.framework.InterfaceC35219i
        public void addFailure(InterfaceC35216f interfaceC35216f, AssertionFailedError assertionFailedError) {
            addError(interfaceC35216f, assertionFailedError);
        }
    }

    public JUnit38ClassRunner(Class<?> cls) {
        this(new C35221k(cls.asSubclass(AbstractC35217g.class)));
    }

    public JUnit38ClassRunner(InterfaceC35216f interfaceC35216f) {
        setTest(interfaceC35216f);
    }

    private InterfaceC35216f getTest() {
        return this.test;
    }

    private static Description makeDescription(InterfaceC35216f interfaceC35216f) {
        if (interfaceC35216f instanceof AbstractC35217g) {
            AbstractC35217g abstractC35217g = (AbstractC35217g) interfaceC35216f;
            return Description.createTestDescription(abstractC35217g.getClass(), abstractC35217g.m140132N(), getAnnotations(abstractC35217g));
        }
        if (!(interfaceC35216f instanceof C35221k)) {
            return interfaceC35216f instanceof Describable ? ((Describable) interfaceC35216f).getDescription() : interfaceC35216f instanceof C35208c ? makeDescription(((C35208c) interfaceC35216f).m140040N()) : Description.createSuiteDescription(interfaceC35216f.getClass());
        }
        C35221k c35221k = (C35221k) interfaceC35216f;
        Description descriptionCreateSuiteDescription = Description.createSuiteDescription(c35221k.getName() == null ? createSuiteDescription(c35221k) : c35221k.getName(), new Annotation[0]);
        int iTestCount = c35221k.testCount();
        for (int i11 = 0; i11 < iTestCount; i11++) {
            descriptionCreateSuiteDescription.addChild(makeDescription(c35221k.testAt(i11)));
        }
        return descriptionCreateSuiteDescription;
    }

    private void setTest(InterfaceC35216f interfaceC35216f) {
        this.test = interfaceC35216f;
    }

    public InterfaceC35219i createAdaptingListener(RunNotifier runNotifier) {
        return new OldTestClassAdaptingListener(runNotifier);
    }

    @Override // org.junit.runner.Runner
    public void run(RunNotifier runNotifier) {
        C35220j c35220j = new C35220j();
        c35220j.addListener(createAdaptingListener(runNotifier));
        getTest().run(c35220j);
    }

    private static String createSuiteDescription(C35221k c35221k) {
        String str;
        int iCountTestCases = c35221k.countTestCases();
        if (iCountTestCases == 0) {
            str = "";
        } else {
            str = String.format(" [example: %s]", c35221k.testAt(0));
        }
        return String.format("TestSuite with %s tests%s", Integer.valueOf(iCountTestCases), str);
    }

    private static Annotation[] getAnnotations(AbstractC35217g abstractC35217g) {
        try {
            return abstractC35217g.getClass().getMethod(abstractC35217g.m140132N(), null).getDeclaredAnnotations();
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

    @Override // org.junit.runner.manipulation.Orderable
    public void order(Orderer orderer) throws InvalidOrderingException {
        if (getTest() instanceof Orderable) {
            ((Orderable) getTest()).order(orderer);
        }
    }

    @Override // org.junit.runner.manipulation.Sortable
    public void sort(Sorter sorter) {
        if (getTest() instanceof Sortable) {
            ((Sortable) getTest()).sort(sorter);
        }
    }
}
