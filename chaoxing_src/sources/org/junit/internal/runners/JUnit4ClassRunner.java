package org.junit.internal.runners;

import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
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
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class JUnit4ClassRunner extends Runner implements Filterable, Sortable {
    private TestClass testClass;
    private final List<Method> testMethods = getTestMethods();

    public Annotation[] classAnnotations() {
        return this.testClass.getJavaClass().getAnnotations();
    }

    @Override // org.junit.runner.manipulation.Filterable
    public void filter(Filter filter) throws NoTestsRemainException {
        Iterator<Method> it = this.testMethods.iterator();
        while (it.hasNext()) {
            if (!filter.shouldRun(methodDescription(it.next()))) {
                it.remove();
            }
        }
        if (this.testMethods.isEmpty()) {
            throw new NoTestsRemainException();
        }
    }

    public TestClass getTestClass() {
        return this.testClass;
    }

    public List<Method> getTestMethods() {
        return this.testClass.getTestMethods();
    }

    @Override // org.junit.runner.Runner
    public void run(final RunNotifier runNotifier) {
        new ClassRoadie(runNotifier, this.testClass, getDescription(), new Runnable() { // from class: org.junit.internal.runners.JUnit4ClassRunner.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws StoppedByUserException {
                NBSRunnableInstrumentation.preRunMethod(this);
                JUnit4ClassRunner.this.runMethods(runNotifier);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }).runProtected();
    }

    public void runMethods(RunNotifier runNotifier) throws StoppedByUserException {
        Iterator<Method> it = this.testMethods.iterator();
        while (it.hasNext()) {
            invokeTestMethod(it.next(), runNotifier);
        }
    }

    @Override // org.junit.runner.manipulation.Sortable
    public void sort(final Sorter sorter) {
        Collections.sort(this.testMethods, new Comparator<Method>() { // from class: org.junit.internal.runners.JUnit4ClassRunner.2
            @Override // java.util.Comparator
            public int compare(Method method, Method method2) {
                return sorter.compare(JUnit4ClassRunner.this.methodDescription(method), JUnit4ClassRunner.this.methodDescription(method2));
            }
        });
    }

    public void validate() throws InitializationError {
        MethodValidator methodValidator = new MethodValidator(this.testClass);
        methodValidator.validateMethodsForDefaultRunner();
        methodValidator.assertValid();
    }

    public TestMethod wrapMethod(Method method) {
        return new TestMethod(method, this.testClass);
    }

    public JUnit4ClassRunner(Class<?> cls) throws InitializationError {
        this.testClass = new TestClass(cls);
        validate();
    }

    private void testAborted(RunNotifier runNotifier, Description description, Throwable th2) throws StoppedByUserException {
        runNotifier.fireTestStarted(description);
        runNotifier.fireTestFailure(new Failure(description, th2));
        runNotifier.fireTestFinished(description);
    }

    public Object createTest() throws Exception {
        return getTestClass().getConstructor().newInstance(null);
    }

    @Override // org.junit.runner.Runner, org.junit.runner.Describable
    public Description getDescription() {
        Description descriptionCreateSuiteDescription = Description.createSuiteDescription(getName(), classAnnotations());
        Iterator<Method> it = this.testMethods.iterator();
        while (it.hasNext()) {
            descriptionCreateSuiteDescription.addChild(methodDescription(it.next()));
        }
        return descriptionCreateSuiteDescription;
    }

    public String getName() {
        return getTestClass().getName();
    }

    public void invokeTestMethod(Method method, RunNotifier runNotifier) throws StoppedByUserException {
        Description descriptionMethodDescription = methodDescription(method);
        try {
            new MethodRoadie(createTest(), wrapMethod(method), runNotifier, descriptionMethodDescription).run();
        } catch (InvocationTargetException e11) {
            testAborted(runNotifier, descriptionMethodDescription, e11.getCause());
        } catch (Exception e12) {
            testAborted(runNotifier, descriptionMethodDescription, e12);
        }
    }

    public Description methodDescription(Method method) {
        return Description.createTestDescription(getTestClass().getJavaClass(), testName(method), testAnnotations(method));
    }

    public Annotation[] testAnnotations(Method method) {
        return method.getAnnotations();
    }

    public String testName(Method method) {
        return method.getName();
    }
}
