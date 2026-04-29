package uz;

import com.nineoldandroids.util.NoSuchPropertyException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: uz.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40592d<T, V> extends AbstractC40591c<T, V> {

    /* renamed from: f */
    public static final String f148095f = "get";

    /* renamed from: g */
    public static final String f148096g = "is";

    /* renamed from: h */
    public static final String f148097h = "set";

    /* renamed from: c */
    public Method f148098c;

    /* renamed from: d */
    public Method f148099d;

    /* renamed from: e */
    public Field f148100e;

    /* renamed from: g */
    public final boolean m165171g(Class<V> cls, Class cls2) {
        if (cls2 != cls) {
            return cls2.isPrimitive() && ((cls2 == Float.TYPE && cls == Float.class) || ((cls2 == Integer.TYPE && cls == Integer.class) || ((cls2 == Boolean.TYPE && cls == Boolean.class) || ((cls2 == Long.TYPE && cls == Long.class) || ((cls2 == Double.TYPE && cls == Double.class) || ((cls2 == Short.TYPE && cls == Short.class) || ((cls2 == Byte.TYPE && cls == Byte.class) || (cls2 == Character.TYPE && cls == Character.class))))))));
        }
        return true;
    }

    public C40592d(Class<T> cls, Class<V> cls2, String str) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        super(cls2, str);
        String str2 = Character.toUpperCase(str.charAt(0)) + str.substring(1);
        String str3 = f148095f + str2;
        try {
            try {
                this.f148099d = cls.getMethod(str3, null);
            } catch (NoSuchMethodException unused) {
                String str4 = "is" + str2;
                try {
                    try {
                        try {
                            this.f148099d = cls.getMethod(str4, null);
                        } catch (NoSuchMethodException unused2) {
                            Method declaredMethod = cls.getDeclaredMethod(str4, null);
                            this.f148099d = declaredMethod;
                            declaredMethod.setAccessible(true);
                        }
                    } catch (NoSuchMethodException unused3) {
                        Field field = cls.getField(str);
                        this.f148100e = field;
                        Class<?> type = field.getType();
                        if (m165171g(cls2, type)) {
                            return;
                        }
                        throw new NoSuchPropertyException("Underlying type (" + type + ") does not match Property type (" + cls2 + ")");
                    }
                } catch (NoSuchFieldException unused4) {
                    throw new NoSuchPropertyException("No accessor method or field found for property with name " + str);
                }
            }
        } catch (NoSuchMethodException unused5) {
            Method declaredMethod2 = cls.getDeclaredMethod(str3, null);
            this.f148099d = declaredMethod2;
            declaredMethod2.setAccessible(true);
        }
        Class<?> returnType = this.f148099d.getReturnType();
        if (m165171g(cls2, returnType)) {
            try {
                Method declaredMethod3 = cls.getDeclaredMethod(f148097h + str2, returnType);
                this.f148098c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                return;
            } catch (NoSuchMethodException unused6) {
                return;
            }
        }
        throw new NoSuchPropertyException("Underlying type (" + returnType + ") does not match Property type (" + cls2 + ")");
    }

    @Override // uz.AbstractC40591c
    /* renamed from: a */
    public V mo164122a(T t11) {
        Method method = this.f148099d;
        if (method != null) {
            try {
                return (V) method.invoke(t11, null);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException e11) {
                throw new RuntimeException(e11.getCause());
            }
        }
        Field field = this.f148100e;
        if (field == null) {
            throw new AssertionError();
        }
        try {
            return (V) field.get(t11);
        } catch (IllegalAccessException unused2) {
            throw new AssertionError();
        }
    }

    @Override // uz.AbstractC40591c
    /* renamed from: d */
    public boolean mo165170d() {
        return this.f148098c == null && this.f148100e == null;
    }

    @Override // uz.AbstractC40591c
    /* renamed from: f */
    public void mo165164f(T t11, V v11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = this.f148098c;
        if (method != null) {
            try {
                method.invoke(t11, v11);
                return;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException e11) {
                throw new RuntimeException(e11.getCause());
            }
        }
        Field field = this.f148100e;
        if (field != null) {
            try {
                field.set(t11, v11);
            } catch (IllegalAccessException unused2) {
                throw new AssertionError();
            }
        } else {
            throw new UnsupportedOperationException("Property " + m165168b() + " is read-only");
        }
    }
}
