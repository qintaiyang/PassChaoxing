package p604gk;

import android.view.View;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gk.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C33365d {
    /* renamed from: a */
    public static int m135226a(View view) throws Exception {
        return ((Integer) m135229d(view.getClass(), "computeVerticalScrollExtent", new Class[0]).invoke(view, null)).intValue();
    }

    /* renamed from: b */
    public static int m135227b(View view) throws Exception {
        return ((Integer) m135229d(view.getClass(), "computeVerticalScrollOffset", new Class[0]).invoke(view, null)).intValue();
    }

    /* renamed from: c */
    public static int m135228c(View view) throws Exception {
        Method methodM135229d = m135229d(view.getClass(), "computeVerticalScrollRange", new Class[0]);
        methodM135229d.setAccessible(true);
        return ((Integer) methodM135229d.invoke(view, null)).intValue();
    }

    /* renamed from: d */
    public static Method m135229d(Class cur_class, String methodName, Class<?>... parameterTypes) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        try {
            declaredMethod = cur_class.getDeclaredMethod(methodName, parameterTypes);
        } catch (NoSuchMethodException unused) {
            declaredMethod = null;
        }
        if (declaredMethod == null && cur_class.getSuperclass() != null) {
            return m135229d(cur_class.getSuperclass(), methodName, parameterTypes);
        }
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
        }
        return declaredMethod;
    }
}
