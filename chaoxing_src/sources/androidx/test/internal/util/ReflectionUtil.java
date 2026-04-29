package androidx.test.internal.util;

import android.util.Log;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ReflectionUtil {
    private static final String TAG = "ReflectionUtil";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class ReflectionException extends Exception {
        public ReflectionException(Exception cause) {
            super("Reflective call failed", cause);
        }
    }

    public static Object callStaticMethod(String className, String methodName, ReflectionParams... params) throws ReflectionException {
        try {
            return callStaticMethod(Class.forName(className), methodName, params);
        } catch (ClassNotFoundException e11) {
            throw new ReflectionException(e11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ReflectionParams {
        final Class<?> type;
        final Object value;

        public static Class<?>[] getTypes(ReflectionParams[] params) {
            Class<?>[] clsArr = new Class[params.length];
            for (int i11 = 0; i11 < params.length; i11++) {
                clsArr[i11] = params[i11].type;
            }
            return clsArr;
        }

        public static Object[] getValues(ReflectionParams[] params) {
            Object[] objArr = new Object[params.length];
            for (int i11 = 0; i11 < params.length; i11++) {
                objArr[i11] = params[i11].value;
            }
            return objArr;
        }

        public ReflectionParams(Class<?> type, Object value) {
            this.type = type;
            this.value = value;
        }
    }

    public static Object callStaticMethod(Class<?> clazz, String methodName, ReflectionParams... params) throws ReflectionException, NoSuchMethodException, SecurityException {
        Log.d(TAG, "Attempting to reflectively call: " + methodName);
        try {
            Class<?>[] types = ReflectionParams.getTypes(params);
            Object[] values = ReflectionParams.getValues(params);
            Method declaredMethod = clazz.getDeclaredMethod(methodName, types);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, values);
        } catch (IllegalAccessException e11) {
            throw new ReflectionException(e11);
        } catch (NoSuchMethodException e12) {
            throw new ReflectionException(e12);
        } catch (InvocationTargetException e13) {
            throw new ReflectionException(e13);
        }
    }
}
