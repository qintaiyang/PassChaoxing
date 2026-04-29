package org.junit.internal.runners;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import junit.framework.InterfaceC35216f;
import x40.AbstractC41305a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SuiteMethod extends JUnit38ClassRunner {
    public static InterfaceC35216f testFromSuiteMethod(Class<?> cls) throws Exception {
        try {
            Method method = cls.getMethod(AbstractC41305a.f150028b, null);
            if (Modifier.isStatic(method.getModifiers())) {
                return (InterfaceC35216f) method.invoke(null, null);
            }
            throw new Exception(cls.getName() + ".suite() must be static");
        } catch (InvocationTargetException e11) {
            throw e11.getCause();
        }
    }

    public SuiteMethod(Class<?> cls) throws Throwable {
        super(testFromSuiteMethod(cls));
    }
}
