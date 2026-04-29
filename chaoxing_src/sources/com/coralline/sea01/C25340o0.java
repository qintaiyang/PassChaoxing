package com.coralline.sea01;

import android.os.Build;
import com.alibaba.android.arouter.utils.C3734b;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25340o0 {

    /* renamed from: c */
    public static Method f96439c;

    /* renamed from: d */
    public static Method f96440d;

    /* renamed from: e */
    public static Method f96441e;

    /* renamed from: f */
    public static Method f96442f;

    /* renamed from: g */
    public static Method f96443g;

    /* renamed from: h */
    public static Method f96444h;

    /* renamed from: i */
    public static boolean f96445i;

    /* renamed from: a */
    public final Class<?> f96446a;

    /* renamed from: b */
    public final Object f96447b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.o0$a */
    public static class a {
    }

    /* renamed from: a */
    public static C25340o0 m103577a(Object obj) {
        return new C25340o0(obj == null ? Object.class : obj.getClass(), obj);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.o0$b */
    public static class b extends RuntimeException {
        public b(Throwable th2) {
            super(th2);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                f96439c = Class.class.getDeclaredMethod("getMethod", String.class, Class[].class);
                f96440d = Class.class.getDeclaredMethod("getMethods", null);
                f96441e = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                f96442f = Class.class.getDeclaredMethod("getDeclaredMethods", null);
                Class.class.getDeclaredMethod("getField", String.class);
                Class.class.getDeclaredMethod("getFields", null);
                Class.class.getDeclaredMethod("getDeclaredField", String.class);
                Class.class.getDeclaredMethod("getDeclaredFields", null);
                f96443g = Class.class.getDeclaredMethod("getSuperclass", null);
                f96444h = AccessibleObject.class.getDeclaredMethod("setAccessible", Boolean.TYPE);
                f96445i = true;
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static C25340o0 m103579a(Method method, Object obj, Object... objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            m103581a(method);
            if (method.getReturnType() != Void.TYPE) {
                return m103577a(method.invoke(obj, objArr));
            }
            method.invoke(obj, objArr);
            return m103577a(obj);
        } catch (Exception e11) {
            throw new b(e11);
        }
    }

    /* renamed from: b */
    public final Method m103585b(String str, Class<?>[] clsArr) throws NoSuchMethodException, SecurityException {
        Method[] methods;
        Method[] declaredMethods;
        Class<?> superclass = this.f96446a;
        if (f96445i) {
            try {
                methods = (Method[]) f96440d.invoke(superclass, null);
            } catch (Throwable unused) {
                methods = null;
            }
        } else {
            methods = superclass.getMethods();
        }
        for (Method method : methods) {
            if (m103584a(method, str, clsArr)) {
                return method;
            }
        }
        if (f96445i) {
            try {
                declaredMethods = (Method[]) f96442f.invoke(superclass, null);
            } catch (Throwable unused2) {
                declaredMethods = null;
            }
        } else {
            declaredMethods = superclass.getDeclaredMethods();
        }
        do {
            for (Method method2 : declaredMethods) {
                if (m103584a(method2, str, clsArr)) {
                    return method2;
                }
            }
            if (f96445i) {
                try {
                    superclass = (Class) f96443g.invoke(superclass, null);
                } catch (Throwable unused3) {
                }
            } else {
                superclass = superclass.getSuperclass();
            }
        } while (superclass != null);
        throw new NoSuchMethodException("No similar method " + str + " with params " + Arrays.toString(clsArr) + " could be found on type " + this.f96446a + C3734b.f7400h);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C25340o0) {
            return this.f96447b.equals(((C25340o0) obj).f96447b);
        }
        return false;
    }

    public int hashCode() {
        return this.f96447b.hashCode();
    }

    public String toString() {
        return this.f96447b.toString();
    }

    public C25340o0(Class<?> cls, Object obj) {
        this.f96446a = cls;
        this.f96447b = obj;
    }

    /* renamed from: a */
    public static Class<?> m103580a(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        return cls.isPrimitive() ? Boolean.TYPE == cls ? Boolean.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : Byte.TYPE == cls ? Byte.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Character.TYPE == cls ? Character.class : Void.TYPE == cls ? Void.class : cls : cls;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T extends AccessibleObject> T m103581a(T t11) throws SecurityException {
        if (t11 == null) {
            return null;
        }
        if (t11 instanceof Member) {
            Member member = (Member) t11;
            if (!Modifier.isPublic(member.getModifiers()) || !Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                if (!t11.isAccessible()) {
                    if (f96445i) {
                        try {
                            f96444h.invoke(t11, Boolean.TRUE);
                            return t11;
                        } catch (Throwable unused) {
                        }
                    } else {
                        t11.setAccessible(true);
                    }
                }
            }
        }
        return t11;
    }

    /* renamed from: a */
    public C25340o0 m103582a(String str, Object... objArr) {
        Class<?>[] clsArr;
        if (objArr == null) {
            clsArr = new Class[0];
        } else {
            Class<?>[] clsArr2 = new Class[objArr.length];
            for (int i11 = 0; i11 < objArr.length; i11++) {
                Object obj = objArr[i11];
                clsArr2[i11] = obj == null ? a.class : obj.getClass();
            }
            clsArr = clsArr2;
        }
        try {
            try {
                return m103579a(m103583a(str, clsArr), this.f96447b, objArr);
            } catch (NoSuchMethodException unused) {
                return m103579a(m103585b(str, clsArr), this.f96447b, objArr);
            }
        } catch (NoSuchMethodException e11) {
            throw new b(e11);
        }
    }

    /* renamed from: a */
    public final Method m103583a(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> superclass = this.f96446a;
        try {
            return f96445i ? (Method) f96439c.invoke(superclass, str, clsArr) : superclass.getMethod(str, clsArr);
        } catch (Exception unused) {
            do {
                try {
                    return f96445i ? (Method) f96441e.invoke(superclass, str, clsArr) : superclass.getDeclaredMethod(str, clsArr);
                } catch (Exception unused2) {
                    if (f96445i) {
                        try {
                            superclass = (Class) f96443g.invoke(superclass, null);
                        } catch (Throwable unused3) {
                        }
                    } else {
                        superclass = superclass.getSuperclass();
                    }
                    if (superclass == null) {
                        throw new NoSuchMethodException();
                    }
                }
            } while (superclass == null);
            throw new NoSuchMethodException();
        }
    }

    /* renamed from: a */
    public final boolean m103584a(Method method, String str, Class<?>[] clsArr) {
        if (method.getName().equals(str)) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == clsArr.length) {
                for (int i11 = 0; i11 < clsArr.length; i11++) {
                    if (clsArr[i11] == a.class || m103580a(parameterTypes[i11]).isAssignableFrom(m103580a(clsArr[i11]))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static C25340o0 m103578a(String str) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName(str);
            return new C25340o0(cls, cls);
        } catch (Exception e11) {
            throw new b(e11);
        }
    }
}
