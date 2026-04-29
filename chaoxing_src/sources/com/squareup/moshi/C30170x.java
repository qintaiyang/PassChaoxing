package com.squareup.moshi;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;
import n20.C37858c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@CheckReturnValue
/* renamed from: com.squareup.moshi.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30170x {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.x$a */
    public class a implements InvocationHandler {

        /* renamed from: a */
        public final /* synthetic */ Class f114788a;

        public a(Class cls) {
            this.f114788a = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            name.getClass();
            switch (name) {
                case "toString":
                    return "@" + this.f114788a.getName() + "()";
                case "equals":
                    return Boolean.valueOf(this.f114788a.isInstance(objArr[0]));
                case "hashCode":
                    return 0;
                case "annotationType":
                    return this.f114788a;
                default:
                    return method.invoke(obj, objArr);
            }
        }
    }

    /* renamed from: e */
    public static boolean m122168e(@Nullable Type type, @Nullable Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type2 instanceof GenericArrayType ? m122168e(((Class) type).getComponentType(), ((GenericArrayType) type2).getGenericComponentType()) : type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return m122168e(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType instanceof C37858c.b ? ((C37858c.b) parameterizedType).f139803c : parameterizedType.getActualTypeArguments(), parameterizedType2 instanceof C37858c.b ? ((C37858c.b) parameterizedType2).f139803c : parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof Class) {
                return m122168e(((Class) type2).getComponentType(), ((GenericArrayType) type).getGenericComponentType());
            }
            if (type2 instanceof GenericArrayType) {
                return m122168e(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* renamed from: m */
    public static ParameterizedType m122176m(Type type, Type... typeArr) {
        if (typeArr.length != 0) {
            return new C37858c.b(null, type, typeArr);
        }
        throw new IllegalArgumentException("Missing type arguments for " + type);
    }

    /* renamed from: n */
    public static ParameterizedType m122177n(Type type, Type type2, Type... typeArr) {
        if (typeArr.length != 0) {
            return new C37858c.b(type, type2, typeArr);
        }
        throw new IllegalArgumentException("Missing type arguments for " + type2);
    }

    /* renamed from: a */
    public static Type m122164a(Type type) {
        if (type instanceof GenericArrayType) {
            return ((GenericArrayType) type).getGenericComponentType();
        }
        if (type instanceof Class) {
            return ((Class) type).getComponentType();
        }
        return null;
    }

    /* renamed from: b */
    public static GenericArrayType m122165b(Type type) {
        return new C37858c.a(type);
    }

    /* renamed from: c */
    public static Type m122166c(Type type, Class<?> cls) {
        Type typeM122174k = m122174k(type, cls, Collection.class);
        if (typeM122174k instanceof WildcardType) {
            typeM122174k = ((WildcardType) typeM122174k).getUpperBounds()[0];
        }
        return typeM122174k instanceof ParameterizedType ? ((ParameterizedType) typeM122174k).getActualTypeArguments()[0] : Object.class;
    }

    /* renamed from: f */
    public static String m122169f(Class<?> cls) {
        if (cls.getAnnotation(InterfaceC30155i.class) != null) {
            return m122170g(cls.getName());
        }
        throw new IllegalArgumentException("Class does not have a JsonClass annotation: " + cls);
    }

    /* renamed from: g */
    public static String m122170g(String str) {
        return str.replace("$", "_") + "JsonAdapter";
    }

    /* renamed from: j */
    public static Class<?> m122173j(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance(m122173j(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m122173j(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* renamed from: l */
    public static Type[] m122175l(Type type, Class<?> cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type typeM122174k = m122174k(type, cls, Map.class);
        return typeM122174k instanceof ParameterizedType ? ((ParameterizedType) typeM122174k).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    @Nullable
    /* renamed from: o */
    public static Set<? extends Annotation> m122178o(Set<? extends Annotation> set, Class<? extends Annotation> cls) {
        if (!cls.isAnnotationPresent(InterfaceC30156j.class)) {
            throw new IllegalArgumentException(cls + " is not a JsonQualifier.");
        }
        if (set.isEmpty()) {
            return null;
        }
        for (Annotation annotation : set) {
            if (cls.equals(annotation.annotationType())) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(set);
                linkedHashSet.remove(annotation);
                return Collections.unmodifiableSet(linkedHashSet);
            }
        }
        return null;
    }

    /* renamed from: p */
    public static WildcardType m122179p(Type type) {
        return new C37858c.c(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, C37858c.f139796b);
    }

    /* renamed from: q */
    public static WildcardType m122180q(Type type) {
        return new C37858c.c(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    /* renamed from: d */
    public static <T extends Annotation> T m122167d(Class<T> cls) {
        if (cls.isAnnotation()) {
            if (cls.isAnnotationPresent(InterfaceC30156j.class)) {
                if (cls.getDeclaredMethods().length == 0) {
                    return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
                }
                throw new IllegalArgumentException(cls + " must not declare methods.");
            }
            throw new IllegalArgumentException(cls + " must have @JsonQualifier.");
        }
        throw new IllegalArgumentException(cls + " must be an annotation.");
    }

    @Deprecated
    /* renamed from: h */
    public static Set<? extends Annotation> m122171h(Class<?> cls, String str) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            Annotation[] declaredAnnotations = declaredField.getDeclaredAnnotations();
            LinkedHashSet linkedHashSet = new LinkedHashSet(declaredAnnotations.length);
            for (Annotation annotation : declaredAnnotations) {
                if (annotation.annotationType().isAnnotationPresent(InterfaceC30156j.class)) {
                    linkedHashSet.add(annotation);
                }
            }
            return Collections.unmodifiableSet(linkedHashSet);
        } catch (NoSuchFieldException e11) {
            throw new IllegalArgumentException("Could not access field " + str + " on class " + cls.getCanonicalName(), e11);
        }
    }

    /* renamed from: i */
    public static Type m122172i(Type type) {
        Class<?> clsM122173j = m122173j(type);
        return C37858c.m155807u(type, clsM122173j, clsM122173j.getGenericSuperclass());
    }

    /* renamed from: k */
    public static Type m122174k(Type type, Class<?> cls, Class<?> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return C37858c.m155807u(type, cls, C37858c.m155793g(type, cls, cls2));
        }
        throw new IllegalArgumentException();
    }
}
