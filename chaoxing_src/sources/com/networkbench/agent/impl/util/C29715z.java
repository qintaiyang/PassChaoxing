package com.networkbench.agent.impl.util;

import com.networkbench.agent.impl.socket.p425a.C29629a;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29715z {
    /* renamed from: a */
    public static <C, F> F m120091a(Field field, C c11) throws SecurityException, C29693d {
        if (field == null) {
            C29685b.m119721a(field);
            return null;
        }
        field.setAccessible(true);
        try {
            return (F) field.get(c11);
        } catch (ThreadDeath e11) {
            throw e11;
        } catch (Throwable th2) {
            throw new C29693d("Unable to get value of field", th2);
        }
    }

    /* renamed from: b */
    public static Object m120100b(Field field, Object obj) throws SecurityException {
        if (field == null || obj == null) {
            return null;
        }
        field.setAccessible(true);
        try {
            return field.get(obj);
        } catch (ThreadDeath e11) {
            throw e11;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static String m120101b(String str, String str2) {
        try {
            Class<?> cls = Class.forName(str);
            return (String) cls.getField(str2).get(cls);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static <C, T> void m120098a(Field field, C c11, T t11) throws SecurityException, C29693d {
        if (field == null) {
            C29685b.m119721a(field);
            return;
        }
        field.setAccessible(true);
        try {
            field.set(c11, t11);
        } catch (ThreadDeath e11) {
            throw e11;
        } catch (Throwable th2) {
            throw new C29693d("Unable to set field", th2);
        }
    }

    /* renamed from: a */
    public static Field m120093a(Class<?> cls, Class<?> cls2) throws SecurityException, C29693d {
        Field[] declaredFields = cls.getDeclaredFields();
        Field field = null;
        for (int i11 = 0; i11 < declaredFields.length; i11++) {
            if (cls2.isAssignableFrom(declaredFields[i11].getType())) {
                if (field == null) {
                    field = declaredFields[i11];
                } else {
                    throw new C29693d("Field is ambiguous: " + field.getName() + ", " + declaredFields[i11].getName());
                }
            }
        }
        if (field != null) {
            field.setAccessible(true);
            return field;
        }
        C29685b.m119721a(field);
        throw new C29693d("Could not find field matching type: " + cls2.getName());
    }

    /* renamed from: a */
    public static Field m120094a(Class cls, Class cls2, boolean z11) throws C29629a, SecurityException {
        Field[] declaredFields = cls.getDeclaredFields();
        Field field = null;
        for (int i11 = 0; i11 < declaredFields.length; i11++) {
            if (cls2.isAssignableFrom(declaredFields[i11].getType())) {
                if (field == null) {
                    field = declaredFields[i11];
                } else {
                    throw new C29629a("Field is ambiguous: " + field.getName() + ", " + declaredFields[i11].getName());
                }
            }
        }
        if (field != null) {
            field.setAccessible(true);
            return field;
        }
        if (!z11) {
            return field;
        }
        throw new C29629a("Could not find field matching type: " + cls2.getName());
    }

    /* renamed from: a */
    public static void m120096a(Class<?> cls, Object obj, Object obj2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Field[] fields = cls.getFields();
        for (int i11 = 0; i11 < fields.length; i11++) {
            fields[i11].setAccessible(true);
            Field field = fields[i11];
            field.set(obj2, field.get(obj));
        }
    }

    /* renamed from: a */
    public static void m120097a(AccessibleObject accessibleObject, AccessibleObject[] accessibleObjectArr) throws SecurityException {
        C29685b.m119721a(accessibleObject);
        if (accessibleObject != null) {
            accessibleObject.setAccessible(true);
        }
        if (accessibleObjectArr == null || accessibleObjectArr.length <= 0) {
            return;
        }
        m120099a(accessibleObjectArr);
    }

    /* renamed from: a */
    public static void m120099a(AccessibleObject[] accessibleObjectArr) throws SecurityException {
        C29685b.m119721a(accessibleObjectArr);
        for (AccessibleObject accessibleObject : accessibleObjectArr) {
            C29685b.m119721a(accessibleObject);
            if (accessibleObject != null) {
                accessibleObject.setAccessible(true);
            }
        }
    }

    /* renamed from: a */
    public static <T> T m120090a(Object obj, String str) throws Exception {
        Field fieldM120095a = m120095a((Class) obj.getClass(), str);
        if (fieldM120095a == null) {
            return null;
        }
        fieldM120095a.setAccessible(true);
        return (T) fieldM120095a.get(obj);
    }

    /* renamed from: a */
    private static Field m120095a(Class cls, String str) throws Exception {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e11) {
            Class superclass = cls.getSuperclass();
            if (superclass != null) {
                return m120095a(superclass, str);
            }
            throw e11;
        }
    }

    /* renamed from: a */
    public static String m120092a(String str, String str2) {
        try {
            Class<?> cls = Class.forName(str);
            return (String) cls.getMethod(str2, null).invoke(cls, null);
        } catch (Throwable unused) {
            return null;
        }
    }
}
