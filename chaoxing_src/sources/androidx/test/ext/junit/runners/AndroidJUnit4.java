package androidx.test.ext.junit.runners;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.Filterable;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.manipulation.Sortable;
import org.junit.runner.manipulation.Sorter;
import org.junit.runner.notification.RunNotifier;
import org.junit.runners.model.InitializationError;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AndroidJUnit4 extends Runner implements Filterable, Sortable {
    private static final String TAG = "AndroidJUnit4";
    private final Runner delegate;

    private static Runner loadRunner(Class<?> testClass) throws InitializationError {
        return loadRunner(testClass, getRunnerClassName());
    }

    private static String getInitializationErrorDetails(Throwable throwable, Class<?> testClass) {
        StringBuilder sb2 = new StringBuilder();
        Throwable cause = throwable.getCause();
        if (cause == null) {
            return "";
        }
        if (cause.getClass() == InitializationError.class) {
            List<Throwable> causes = ((InitializationError) cause).getCauses();
            sb2.append(String.format("Test class %s is malformed. (%s problems):\n", testClass, Integer.valueOf(causes.size())));
            Iterator<Throwable> it = causes.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }

    private static String getRunnerClassName() {
        String property = System.getProperty("android.junit.runner", null);
        return property == null ? (System.getProperty("java.runtime.name").toLowerCase().contains("android") || !hasClass("org.robolectric.RobolectricTestRunner")) ? "androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner" : "org.robolectric.RobolectricTestRunner" : property;
    }

    private static void throwInitializationError(String details, Throwable cause) throws InitializationError {
        throw new InitializationError(new RuntimeException(details, cause));
    }

    @Override // org.junit.runner.manipulation.Filterable
    public void filter(Filter filter) throws NoTestsRemainException {
        ((Filterable) this.delegate).filter(filter);
    }

    @Override // org.junit.runner.Runner, org.junit.runner.Describable
    public Description getDescription() {
        return this.delegate.getDescription();
    }

    @Override // org.junit.runner.Runner
    public void run(RunNotifier runNotifier) {
        this.delegate.run(runNotifier);
    }

    @Override // org.junit.runner.manipulation.Sortable
    public void sort(Sorter sorter) {
        ((Sortable) this.delegate).sort(sorter);
    }

    public AndroidJUnit4(Class<?> klass) throws InitializationError {
        this.delegate = loadRunner(klass);
    }

    private static boolean hasClass(String className) throws ClassNotFoundException {
        try {
            Class.forName(className);
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static Runner loadRunner(Class<?> testClass, String runnerClassName) throws NoSuchMethodException, ClassNotFoundException, SecurityException, InitializationError {
        Class<?> cls;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName(runnerClassName);
        } catch (ClassNotFoundException e11) {
            throwInitializationError(String.format("Delegate runner %s for AndroidJUnit4 could not be found.\n", runnerClassName), e11);
            cls = null;
        }
        try {
            constructor = cls.getConstructor(Class.class);
        } catch (NoSuchMethodException e12) {
            throwInitializationError(String.format("Delegate runner %s for AndroidJUnit4 requires a public constructor that takes a Class<?>.\n", runnerClassName), e12);
        }
        try {
            return (Runner) constructor.newInstance(testClass);
        } catch (IllegalAccessException e13) {
            throwInitializationError(String.format("Illegal constructor access for test runner %s\n", runnerClassName), e13);
            throw new IllegalStateException("Should never reach here");
        } catch (InstantiationException e14) {
            throwInitializationError(String.format("Failed to instantiate test runner %s\n", runnerClassName), e14);
            throw new IllegalStateException("Should never reach here");
        } catch (InvocationTargetException e15) {
            throwInitializationError(String.format("Failed to instantiate test runner %s\n%s\n", cls, getInitializationErrorDetails(e15, testClass)), e15);
            throw new IllegalStateException("Should never reach here");
        }
    }
}
