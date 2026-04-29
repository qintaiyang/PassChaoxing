package com.squareup.moshi;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import n20.C37858c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC30149c<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.c$a */
    public class a extends AbstractC30149c<T> {

        /* renamed from: a */
        public final /* synthetic */ Constructor f114626a;

        /* renamed from: b */
        public final /* synthetic */ Class f114627b;

        @Override // com.squareup.moshi.AbstractC30149c
        /* renamed from: b */
        public T mo122024b() throws IllegalAccessException, InstantiationException, InvocationTargetException {
            return (T) this.f114626a.newInstance(null);
        }

        public a(Constructor constructor, Class cls) {
            this.f114626a = constructor;
            this.f114627b = cls;
        }

        public String toString() {
            return this.f114627b.getName();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.c$b */
    public class b extends AbstractC30149c<T> {

        /* renamed from: a */
        public final /* synthetic */ Method f114628a;

        /* renamed from: b */
        public final /* synthetic */ Object f114629b;

        /* renamed from: c */
        public final /* synthetic */ Class f114630c;

        public b(Method method, Object obj, Class cls) {
            this.f114628a = method;
            this.f114629b = obj;
            this.f114630c = cls;
        }

        @Override // com.squareup.moshi.AbstractC30149c
        /* renamed from: b */
        public T mo122024b() throws IllegalAccessException, InvocationTargetException {
            return (T) this.f114628a.invoke(this.f114629b, this.f114630c);
        }

        public String toString() {
            return this.f114630c.getName();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.c$c */
    public class c extends AbstractC30149c<T> {

        /* renamed from: a */
        public final /* synthetic */ Method f114631a;

        /* renamed from: b */
        public final /* synthetic */ Class f114632b;

        /* renamed from: c */
        public final /* synthetic */ int f114633c;

        public c(Method method, Class cls, int i11) {
            this.f114631a = method;
            this.f114632b = cls;
            this.f114633c = i11;
        }

        @Override // com.squareup.moshi.AbstractC30149c
        /* renamed from: b */
        public T mo122024b() throws IllegalAccessException, InvocationTargetException {
            return (T) this.f114631a.invoke(null, this.f114632b, Integer.valueOf(this.f114633c));
        }

        public String toString() {
            return this.f114632b.getName();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.c$d */
    public class d extends AbstractC30149c<T> {

        /* renamed from: a */
        public final /* synthetic */ Method f114634a;

        /* renamed from: b */
        public final /* synthetic */ Class f114635b;

        public d(Method method, Class cls) {
            this.f114634a = method;
            this.f114635b = cls;
        }

        @Override // com.squareup.moshi.AbstractC30149c
        /* renamed from: b */
        public T mo122024b() throws IllegalAccessException, InvocationTargetException {
            return (T) this.f114634a.invoke(null, this.f114635b, Object.class);
        }

        public String toString() {
            return this.f114635b.getName();
        }
    }

    /* renamed from: b */
    public abstract T mo122024b() throws IllegalAccessException, InstantiationException, InvocationTargetException;

    /* renamed from: a */
    public static <T> AbstractC30149c<T> m122023a(Class<?> cls) throws NoSuchFieldException, NoSuchMethodException, SecurityException, ClassNotFoundException {
        try {
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            return new a(declaredConstructor, cls);
        } catch (NoSuchMethodException unused) {
            try {
                Class<?> cls2 = Class.forName("sun.misc.Unsafe");
                Field declaredField = cls2.getDeclaredField("theUnsafe");
                declaredField.setAccessible(true);
                return new b(cls2.getMethod("allocateInstance", Class.class), declaredField.get(null), cls);
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                try {
                    try {
                        Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                        declaredMethod.setAccessible(true);
                        int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                        Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                        declaredMethod2.setAccessible(true);
                        return new c(declaredMethod2, cls, iIntValue);
                    } catch (Exception unused3) {
                        throw new IllegalArgumentException("cannot construct instances of " + cls.getName());
                    }
                } catch (IllegalAccessException unused4) {
                    throw new AssertionError();
                } catch (NoSuchMethodException unused5) {
                    Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod3.setAccessible(true);
                    return new d(declaredMethod3, cls);
                } catch (InvocationTargetException e11) {
                    throw C37858c.m155810x(e11);
                }
            } catch (IllegalAccessException unused6) {
                throw new AssertionError();
            }
        }
    }
}
