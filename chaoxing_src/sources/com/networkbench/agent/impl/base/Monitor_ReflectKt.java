package com.networkbench.agent.impl.base;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Monitor_ReflectKt {
    @Nullable
    public static final <T> T callMethod(@NotNull Object callMethod, @NotNull String methodName, @Nullable Class<?>[] clsArr, @Nullable Object[] objArr) {
        Object objM170506constructorimpl;
        C35645f0.m144276p(callMethod, "$this$callMethod");
        C35645f0.m144276p(methodName, "methodName");
        try {
            Result.C35324a c35324a = Result.Companion;
            Method declaredMethodQuietly = getDeclaredMethodQuietly(callMethod.getClass(), methodName, clsArr);
            objM170506constructorimpl = Result.m170506constructorimpl(declaredMethodQuietly != null ? objArr == null ? declaredMethodQuietly.invoke(callMethod, null) : declaredMethodQuietly.invoke(callMethod, Arrays.copyOf(objArr, objArr.length)) : null);
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        if (Result.m170512isFailureimpl(objM170506constructorimpl)) {
            return null;
        }
        return (T) objM170506constructorimpl;
    }

    public static /* synthetic */ Object callMethod$default(Object obj, String str, Class[] clsArr, Object[] objArr, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            clsArr = null;
        }
        if ((i11 & 4) != 0) {
            objArr = null;
        }
        return callMethod(obj, str, clsArr, objArr);
    }

    @Nullable
    public static final <T> T callStaticMethod(@NotNull Class<?> callStaticMethod, @NotNull String methodName, @Nullable Class<?>[] clsArr, @Nullable Object[] objArr) {
        Object objM170506constructorimpl;
        C35645f0.m144276p(callStaticMethod, "$this$callStaticMethod");
        C35645f0.m144276p(methodName, "methodName");
        try {
            Result.C35324a c35324a = Result.Companion;
            Method declaredMethodQuietly = getDeclaredMethodQuietly(callStaticMethod, methodName, clsArr);
            objM170506constructorimpl = Result.m170506constructorimpl(declaredMethodQuietly != null ? objArr == null ? declaredMethodQuietly.invoke(null, null) : declaredMethodQuietly.invoke(null, Arrays.copyOf(objArr, objArr.length)) : null);
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        if (Result.m170512isFailureimpl(objM170506constructorimpl)) {
            return null;
        }
        return (T) objM170506constructorimpl;
    }

    public static /* synthetic */ Object callStaticMethod$default(Class cls, String str, Class[] clsArr, Object[] objArr, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            clsArr = null;
        }
        if ((i11 & 4) != 0) {
            objArr = null;
        }
        return callStaticMethod(cls, str, clsArr, objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x004d A[SYNTHETIC] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Method getDeclaredMethodQuietly(@NotNull Class<?> getDeclaredMethodQuietly, @NotNull String filedName, @Nullable Class<?>[] clsArr) {
        Object objM170506constructorimpl;
        Method method;
        Object objM170506constructorimpl2;
        Method declaredMethod;
        C35645f0.m144276p(getDeclaredMethodQuietly, "$this$getDeclaredMethodQuietly");
        C35645f0.m144276p(filedName, "filedName");
        try {
            Result.C35324a c35324a = Result.Companion;
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        while (true) {
            if (C35645f0.m144267g(getDeclaredMethodQuietly, Object.class)) {
                method = null;
                break;
            }
            try {
                Result.C35324a c35324a3 = Result.Companion;
            } catch (Throwable th3) {
                Result.C35324a c35324a4 = Result.Companion;
                objM170506constructorimpl2 = Result.m170506constructorimpl(C35328a1.m140684a(th3));
            }
            if (clsArr == null) {
                declaredMethod = getDeclaredMethodQuietly != null ? getDeclaredMethodQuietly.getDeclaredMethod(filedName, null) : null;
                objM170506constructorimpl2 = Result.m170506constructorimpl(declaredMethod);
                if (Result.m170512isFailureimpl(objM170506constructorimpl2)) {
                    objM170506constructorimpl2 = null;
                }
                method = (Method) objM170506constructorimpl2;
                if (method == null) {
                    method.setAccessible(true);
                    break;
                }
                getDeclaredMethodQuietly = getDeclaredMethodQuietly != null ? getDeclaredMethodQuietly.getSuperclass() : null;
            } else {
                if (getDeclaredMethodQuietly != null) {
                    declaredMethod = getDeclaredMethodQuietly.getDeclaredMethod(filedName, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
                }
                objM170506constructorimpl2 = Result.m170506constructorimpl(declaredMethod);
                if (Result.m170512isFailureimpl(objM170506constructorimpl2)) {
                }
                method = (Method) objM170506constructorimpl2;
                if (method == null) {
                }
            }
            return (Method) (Result.m170512isFailureimpl(objM170506constructorimpl) ? null : objM170506constructorimpl);
        }
        objM170506constructorimpl = Result.m170506constructorimpl(method);
        return (Method) (Result.m170512isFailureimpl(objM170506constructorimpl) ? null : objM170506constructorimpl);
    }

    public static /* synthetic */ Method getDeclaredMethodQuietly$default(Class cls, String str, Class[] clsArr, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            clsArr = null;
        }
        return getDeclaredMethodQuietly(cls, str, clsArr);
    }

    @Nullable
    public static final Field getFiledQuietly(@NotNull Class<?> getFiledQuietly, @NotNull String filedName) {
        Object objM170506constructorimpl;
        Field field;
        Object objM170506constructorimpl2;
        C35645f0.m144276p(getFiledQuietly, "$this$getFiledQuietly");
        C35645f0.m144276p(filedName, "filedName");
        try {
            Result.C35324a c35324a = Result.Companion;
            while (true) {
                if (C35645f0.m144267g(getFiledQuietly, Object.class)) {
                    field = null;
                    break;
                }
                try {
                    Result.C35324a c35324a2 = Result.Companion;
                    objM170506constructorimpl2 = Result.m170506constructorimpl(getFiledQuietly != null ? getFiledQuietly.getDeclaredField(filedName) : null);
                } catch (Throwable th2) {
                    Result.C35324a c35324a3 = Result.Companion;
                    objM170506constructorimpl2 = Result.m170506constructorimpl(C35328a1.m140684a(th2));
                }
                if (Result.m170512isFailureimpl(objM170506constructorimpl2)) {
                    objM170506constructorimpl2 = null;
                }
                field = (Field) objM170506constructorimpl2;
                if (field != null) {
                    field.setAccessible(true);
                    break;
                }
                getFiledQuietly = getFiledQuietly != null ? getFiledQuietly.getSuperclass() : null;
            }
            objM170506constructorimpl = Result.m170506constructorimpl(field);
        } catch (Throwable th3) {
            Result.C35324a c35324a4 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th3));
        }
        return (Field) (Result.m170512isFailureimpl(objM170506constructorimpl) ? null : objM170506constructorimpl);
    }

    @Nullable
    public static final <T> T getFiledValue(@NotNull Object getFiledValue, @NotNull String filedName) {
        Object objM170506constructorimpl;
        C35645f0.m144276p(getFiledValue, "$this$getFiledValue");
        C35645f0.m144276p(filedName, "filedName");
        try {
            Result.C35324a c35324a = Result.Companion;
            Field filedQuietly = getFiledQuietly(getFiledValue.getClass(), filedName);
            objM170506constructorimpl = Result.m170506constructorimpl(filedQuietly != null ? filedQuietly.get(getFiledValue) : null);
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        if (Result.m170512isFailureimpl(objM170506constructorimpl)) {
            return null;
        }
        return (T) objM170506constructorimpl;
    }

    @Nullable
    public static final <T> T getStaticFiledValue(@NotNull Class<?> getStaticFiledValue, @NotNull String filedName) {
        Object objM170506constructorimpl;
        C35645f0.m144276p(getStaticFiledValue, "$this$getStaticFiledValue");
        C35645f0.m144276p(filedName, "filedName");
        try {
            Result.C35324a c35324a = Result.Companion;
            Field filedQuietly = getFiledQuietly(getStaticFiledValue, filedName);
            objM170506constructorimpl = Result.m170506constructorimpl(filedQuietly != null ? filedQuietly.get(null) : null);
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        if (Result.m170512isFailureimpl(objM170506constructorimpl)) {
            return null;
        }
        return (T) objM170506constructorimpl;
    }

    public static final void setFiledValue(@NotNull Object setFiledValue, @NotNull String filedName, @Nullable Object obj) {
        C35487h2 c35487h2;
        C35645f0.m144276p(setFiledValue, "$this$setFiledValue");
        C35645f0.m144276p(filedName, "filedName");
        try {
            Result.C35324a c35324a = Result.Companion;
            Field filedQuietly = getFiledQuietly(setFiledValue.getClass(), filedName);
            if (filedQuietly != null) {
                filedQuietly.set(setFiledValue, obj);
                c35487h2 = C35487h2.f133515a;
            } else {
                c35487h2 = null;
            }
            Result.m170506constructorimpl(c35487h2);
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
    }

    public static final void setStaticFiledValue(@NotNull Class<?> setStaticFiledValue, @NotNull String filedName, @Nullable Object obj) {
        C35645f0.m144276p(setStaticFiledValue, "$this$setStaticFiledValue");
        C35645f0.m144276p(filedName, "filedName");
        try {
            Result.C35324a c35324a = Result.Companion;
            Field filedQuietly = getFiledQuietly(setStaticFiledValue, filedName);
            C35487h2 c35487h2 = null;
            if (filedQuietly != null) {
                filedQuietly.set(null, obj);
                c35487h2 = C35487h2.f133515a;
            }
            Result.m170506constructorimpl(c35487h2);
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
    }

    @Nullable
    public static final Class<?> toClass(@NotNull String toClass) {
        Object objM170506constructorimpl;
        C35645f0.m144276p(toClass, "$this$toClass");
        try {
            Result.C35324a c35324a = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(Class.forName(toClass));
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        if (Result.m170512isFailureimpl(objM170506constructorimpl)) {
            objM170506constructorimpl = null;
        }
        return (Class) objM170506constructorimpl;
    }
}
