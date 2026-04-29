package zw;

import com.google.gson.JsonIOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zw.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C41994a {

    /* renamed from: a */
    public static final b f152571a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zw.a$b */
    public static abstract class b {
        public b() {
        }

        /* renamed from: a */
        public abstract Method mo170058a(Class<?> cls, Field field);

        /* renamed from: b */
        public abstract <T> Constructor<T> mo170059b(Class<T> cls);

        /* renamed from: c */
        public abstract String[] mo170060c(Class<?> cls);

        /* renamed from: d */
        public abstract boolean mo170061d(Class<?> cls);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zw.a$c */
    public static class c extends b {
        public c() {
            super();
        }

        @Override // zw.C41994a.b
        /* renamed from: d */
        public boolean mo170061d(Class<?> cls) {
            return false;
        }

        @Override // zw.C41994a.b
        /* renamed from: a */
        public Method mo170058a(Class<?> cls, Field field) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // zw.C41994a.b
        /* renamed from: b */
        public <T> Constructor<T> mo170059b(Class<T> cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // zw.C41994a.b
        /* renamed from: c */
        public String[] mo170060c(Class<?> cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: zw.a$d */
    public static class d extends b {

        /* renamed from: a */
        public final Method f152572a;

        /* renamed from: b */
        public final Method f152573b;

        /* renamed from: c */
        public final Method f152574c;

        /* renamed from: d */
        public final Method f152575d;

        public d() throws NoSuchMethodException, SecurityException {
            super();
            this.f152572a = Class.class.getMethod("isRecord", null);
            Method method = Class.class.getMethod("getRecordComponents", null);
            this.f152573b = method;
            Class<?> componentType = method.getReturnType().getComponentType();
            this.f152574c = componentType.getMethod("getName", null);
            this.f152575d = componentType.getMethod("getType", null);
        }

        @Override // zw.C41994a.b
        /* renamed from: b */
        public <T> Constructor<T> mo170059b(Class<T> cls) {
            try {
                Object[] objArr = (Object[]) this.f152573b.invoke(cls, null);
                Class<?>[] clsArr = new Class[objArr.length];
                for (int i11 = 0; i11 < objArr.length; i11++) {
                    clsArr[i11] = (Class) this.f152575d.invoke(objArr[i11], null);
                }
                return cls.getDeclaredConstructor(clsArr);
            } catch (ReflectiveOperationException e11) {
                throw C41994a.m170048d(e11);
            }
        }

        @Override // zw.C41994a.b
        /* renamed from: c */
        public String[] mo170060c(Class<?> cls) {
            try {
                Object[] objArr = (Object[]) this.f152573b.invoke(cls, null);
                String[] strArr = new String[objArr.length];
                for (int i11 = 0; i11 < objArr.length; i11++) {
                    strArr[i11] = (String) this.f152574c.invoke(objArr[i11], null);
                }
                return strArr;
            } catch (ReflectiveOperationException e11) {
                throw C41994a.m170048d(e11);
            }
        }

        @Override // zw.C41994a.b
        /* renamed from: d */
        public boolean mo170061d(Class<?> cls) {
            try {
                return ((Boolean) this.f152572a.invoke(cls, null)).booleanValue();
            } catch (ReflectiveOperationException e11) {
                throw C41994a.m170048d(e11);
            }
        }

        @Override // zw.C41994a.b
        /* renamed from: a */
        public Method mo170058a(Class<?> cls, Field field) {
            try {
                return cls.getMethod(field.getName(), null);
            } catch (ReflectiveOperationException e11) {
                throw C41994a.m170048d(e11);
            }
        }
    }

    static {
        b cVar;
        try {
            cVar = new d();
        } catch (NoSuchMethodException unused) {
            cVar = new c();
        }
        f152571a = cVar;
    }

    /* renamed from: l */
    public static void m170056l(AccessibleObject accessibleObject) throws JsonIOException, SecurityException {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e11) {
            throw new JsonIOException("Failed making " + m170051g(accessibleObject, false) + " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.", e11);
        }
    }

    /* renamed from: m */
    public static String m170057m(Constructor<?> constructor) throws SecurityException {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e11) {
            return "Failed making constructor '" + m170047c(constructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e11.getMessage();
        }
    }

    /* renamed from: b */
    public static void m170046b(AccessibleObject accessibleObject, StringBuilder sb2) {
        sb2.append('(');
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i11 = 0; i11 < parameterTypes.length; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(parameterTypes[i11].getSimpleName());
        }
        sb2.append(')');
    }

    /* renamed from: c */
    public static String m170047c(Constructor<?> constructor) {
        StringBuilder sb2 = new StringBuilder(constructor.getDeclaringClass().getName());
        m170046b(constructor, sb2);
        return sb2.toString();
    }

    /* renamed from: d */
    public static RuntimeException m170048d(ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException);
    }

    /* renamed from: e */
    public static RuntimeException m170049e(IllegalAccessException illegalAccessException) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException);
    }

    /* renamed from: f */
    public static String m170050f(Field field) {
        return field.getDeclaringClass().getName() + "#" + field.getName();
    }

    /* renamed from: g */
    public static String m170051g(AccessibleObject accessibleObject, boolean z11) {
        String str;
        if (accessibleObject instanceof Field) {
            str = "field '" + m170050f((Field) accessibleObject) + "'";
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb2 = new StringBuilder(method.getName());
            m170046b(method, sb2);
            str = "method '" + method.getDeclaringClass().getName() + "#" + sb2.toString() + "'";
        } else if (accessibleObject instanceof Constructor) {
            str = "constructor '" + m170047c((Constructor) accessibleObject) + "'";
        } else {
            str = "<unknown AccessibleObject> " + accessibleObject.toString();
        }
        if (!z11 || !Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    /* renamed from: h */
    public static Method m170052h(Class<?> cls, Field field) {
        return f152571a.mo170058a(cls, field);
    }

    /* renamed from: i */
    public static <T> Constructor<T> m170053i(Class<T> cls) {
        return f152571a.mo170059b(cls);
    }

    /* renamed from: j */
    public static String[] m170054j(Class<?> cls) {
        return f152571a.mo170060c(cls);
    }

    /* renamed from: k */
    public static boolean m170055k(Class<?> cls) {
        return f152571a.mo170061d(cls);
    }
}
