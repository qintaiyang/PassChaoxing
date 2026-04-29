package androidx.test.internal.util;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import junit.framework.AbstractC35217g;
import junit.framework.C35221k;
import x40.AbstractC41305a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class AndroidRunnerBuilderUtil {
    public static boolean hasSuiteMethod(Class<?> testClass) throws NoSuchMethodException, SecurityException {
        try {
            testClass.getMethod(AbstractC41305a.f150028b, null);
            return true;
        } catch (NoSuchMethodException unused) {
            return false;
        }
    }

    public static boolean isJUnit3Test(Class<?> testClass) {
        return AbstractC35217g.class.isAssignableFrom(testClass);
    }

    public static boolean isJUnit3TestSuite(Class<?> testClass) {
        return C35221k.class.isAssignableFrom(testClass);
    }

    public static boolean hasJUnit3TestMethod(Class<?> loadedClass) throws SecurityException {
        for (Method method : loadedClass.getMethods()) {
            if (isPublicTestMethod(method)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isPublicTestMethod(Method m11) {
        if (isTestMethod(m11) && Modifier.isPublic(m11.getModifiers())) {
            return true;
        }
        return false;
    }

    private static boolean isTestMethod(Method m11) {
        if (m11.getParameterTypes().length == 0 && m11.getName().startsWith("test") && m11.getReturnType().equals(Void.TYPE)) {
            return true;
        }
        return false;
    }
}
