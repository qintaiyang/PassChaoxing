package com.meizu.p341f;

import com.meizu.cloud.pushinternal.DebugLogger;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28925c {

    /* renamed from: d */
    private static final HashMap<String, Method> f108830d = new HashMap<>();

    /* renamed from: a */
    private final C28923a f108831a;

    /* renamed from: b */
    private final String f108832b;

    /* renamed from: c */
    private Class<?>[] f108833c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.f.c$a */
    public class a {
    }

    /* renamed from: a */
    public <T> C28926d<T> m115629a(Object obj, Object... objArr) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C28926d<T> c28926d = new C28926d<>();
        try {
            String strM115625a = m115625a();
            Method methodM115628b = f108830d.get(strM115625a);
            if (methodM115628b == null) {
                if (this.f108833c.length == objArr.length) {
                    methodM115628b = this.f108831a.m115622a().getMethod(this.f108832b, this.f108833c);
                } else {
                    if (objArr.length > 0) {
                        this.f108833c = new Class[objArr.length];
                        for (int i11 = 0; i11 < objArr.length; i11++) {
                            this.f108833c[i11] = objArr[i11].getClass();
                        }
                    }
                    methodM115628b = m115628b();
                }
                f108830d.put(strM115625a, methodM115628b);
            }
            methodM115628b.setAccessible(true);
            c28926d.f108835b = (T) methodM115628b.invoke(obj, objArr);
            c28926d.f108834a = true;
            return c28926d;
        } catch (Exception e11) {
            DebugLogger.m115482d("ReflectMethod", "invoke exception, " + e11.getMessage());
            return c28926d;
        }
    }

    /* renamed from: b */
    private Method m115628b() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Class<?> clsM115622a = this.f108831a.m115622a();
        for (Method method : clsM115622a.getMethods()) {
            if (m115626a(method, this.f108832b, this.f108833c)) {
                return method;
            }
        }
        for (Method method2 : clsM115622a.getDeclaredMethods()) {
            if (m115626a(method2, this.f108832b, this.f108833c)) {
                return method2;
            }
        }
        throw new NoSuchMethodException("No similar method " + this.f108832b + " with params " + Arrays.toString(this.f108833c) + " could be found on type " + clsM115622a);
    }

    /* renamed from: a */
    public <T> C28926d<T> m115630a(Object... objArr) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            return m115629a(this.f108831a.m115622a(), objArr);
        } catch (ClassNotFoundException unused) {
            return new C28926d<>();
        }
    }

    public C28925c(C28923a c28923a, String str, Class<?>... clsArr) {
        this.f108831a = c28923a;
        this.f108832b = str;
        this.f108833c = clsArr;
    }

    /* renamed from: a */
    private Class<?> m115624a(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        return cls.isPrimitive() ? Boolean.TYPE == cls ? Boolean.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : Byte.TYPE == cls ? Byte.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Character.TYPE == cls ? Character.class : Void.TYPE == cls ? Void.class : cls : cls;
    }

    /* renamed from: a */
    private String m115625a() throws ClassNotFoundException {
        StringBuilder sb2 = new StringBuilder(this.f108831a.m115622a().getName());
        sb2.append(this.f108832b);
        for (Class<?> cls : this.f108833c) {
            sb2.append(cls.getName());
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private boolean m115626a(Method method, String str, Class<?>[] clsArr) {
        return method.getName().equals(str) && m115627a(method.getParameterTypes(), clsArr);
    }

    /* renamed from: a */
    private boolean m115627a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i11 = 0; i11 < clsArr2.length; i11++) {
            if (clsArr2[i11] != a.class && !m115624a(clsArr[i11]).isAssignableFrom(m115624a(clsArr2[i11]))) {
                return false;
            }
        }
        return true;
    }
}
