package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.internal.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC26934l {

    /* renamed from: a */
    public static final AbstractC26934l f101468a = m108245c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.l$a */
    public class a extends AbstractC26934l {

        /* renamed from: b */
        public final /* synthetic */ Method f101469b;

        /* renamed from: c */
        public final /* synthetic */ Object f101470c;

        public a(Method method, Object obj) {
            this.f101469b = method;
            this.f101470c = obj;
        }

        @Override // com.google.gson.internal.AbstractC26934l
        /* renamed from: d */
        public <T> T mo108246d(Class<T> cls) throws Exception {
            AbstractC26934l.m108244b(cls);
            return (T) this.f101469b.invoke(this.f101470c, cls);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.l$b */
    public class b extends AbstractC26934l {

        /* renamed from: b */
        public final /* synthetic */ Method f101471b;

        /* renamed from: c */
        public final /* synthetic */ int f101472c;

        public b(Method method, int i11) {
            this.f101471b = method;
            this.f101472c = i11;
        }

        @Override // com.google.gson.internal.AbstractC26934l
        /* renamed from: d */
        public <T> T mo108246d(Class<T> cls) throws Exception {
            AbstractC26934l.m108244b(cls);
            return (T) this.f101471b.invoke(null, cls, Integer.valueOf(this.f101472c));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.l$c */
    public class c extends AbstractC26934l {

        /* renamed from: b */
        public final /* synthetic */ Method f101473b;

        public c(Method method) {
            this.f101473b = method;
        }

        @Override // com.google.gson.internal.AbstractC26934l
        /* renamed from: d */
        public <T> T mo108246d(Class<T> cls) throws Exception {
            AbstractC26934l.m108244b(cls);
            return (T) this.f101473b.invoke(null, cls, Object.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.l$d */
    public class d extends AbstractC26934l {
        @Override // com.google.gson.internal.AbstractC26934l
        /* renamed from: d */
        public <T> T mo108246d(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    /* renamed from: d */
    public abstract <T> T mo108246d(Class<T> cls) throws Exception;

    /* renamed from: c */
    public static AbstractC26934l m108245c() throws NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new b(declaredMethod2, iIntValue);
                } catch (Exception unused2) {
                    return new d();
                }
            } catch (Exception unused3) {
                Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod3.setAccessible(true);
                return new c(declaredMethod3);
            }
        }
    }

    /* renamed from: b */
    public static void m108244b(Class<?> cls) {
        String strM108082a = C26874b.m108082a(cls);
        if (strM108082a == null) {
            return;
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + strM108082a);
    }
}
