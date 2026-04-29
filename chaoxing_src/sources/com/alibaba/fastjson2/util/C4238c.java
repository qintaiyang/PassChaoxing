package com.alibaba.fastjson2.util;

import java.lang.annotation.Annotation;
import java.lang.annotation.Inherited;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Parameter;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4238c {
    /* renamed from: d */
    public static <A extends Annotation> A m11111d(Class<A> cls, Annotation[] annotationArr, boolean z11, Set<Annotation> set) {
        A a11;
        for (Annotation annotation : annotationArr) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            String name = clsAnnotationType.getName();
            if (!name.startsWith("java.lang.annotation") && !name.startsWith("kotlin.") && set.add(annotation) && (a11 = (A) m11110c(clsAnnotationType, cls, z11, set)) != null) {
                return a11;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <A extends Annotation> A m11108a(Annotation annotation, Class<A> cls) {
        if (annotation == 0) {
            throw new NullPointerException("annotation must not be null");
        }
        if (cls == null) {
            throw new NullPointerException("annotationType must not be null");
        }
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        return clsAnnotationType == cls ? annotation : (A) m11110c(clsAnnotationType, cls, cls.isAnnotationPresent(Inherited.class), new HashSet());
    }

    /* renamed from: b */
    public static <A extends Annotation> A m11109b(AnnotatedElement annotatedElement, Class<A> cls) {
        if (cls != null) {
            return (A) m11110c(annotatedElement, cls, cls.isAnnotationPresent(Inherited.class), new HashSet());
        }
        throw new NullPointerException("annotationType must not be null");
    }

    /* renamed from: c */
    public static <A extends Annotation> A m11110c(AnnotatedElement annotatedElement, Class<A> cls, boolean z11, Set<Annotation> set) {
        Class superclass;
        A a11;
        A a12;
        if (annotatedElement == null || cls == null) {
            return null;
        }
        A a13 = (A) annotatedElement.getDeclaredAnnotation(cls);
        if (a13 != null) {
            return a13;
        }
        A a14 = (A) m11111d(cls, annotatedElement.getDeclaredAnnotations(), z11, set);
        if (a14 != null) {
            return a14;
        }
        if (annotatedElement instanceof Class) {
            Class cls2 = (Class) annotatedElement;
            for (Class<?> cls3 : cls2.getInterfaces()) {
                if (cls3 != Annotation.class && (a12 = (A) m11110c(cls3, cls, z11, set)) != null) {
                    return a12;
                }
            }
            if (z11 && (superclass = cls2.getSuperclass()) != null && superclass != Object.class && (a11 = (A) m11110c(superclass, cls, z11, set)) != null) {
                return a11;
            }
        }
        return (A) m11111d(cls, m11114g(annotatedElement), z11, set);
    }

    /* renamed from: e */
    public static Annotation[] m11112e(Class cls) {
        try {
            return cls.getAnnotations();
        } catch (Throwable unused) {
            return new Annotation[0];
        }
    }

    /* renamed from: f */
    public static Annotation[] m11113f(AccessibleObject accessibleObject) {
        try {
            return accessibleObject.getAnnotations();
        } catch (Throwable unused) {
            return new Annotation[0];
        }
    }

    /* renamed from: g */
    public static Annotation[] m11114g(AnnotatedElement annotatedElement) {
        try {
            return annotatedElement.getAnnotations();
        } catch (Throwable unused) {
            return new Annotation[0];
        }
    }

    /* renamed from: h */
    public static Annotation[] m11115h(Parameter parameter) {
        try {
            return parameter.getAnnotations();
        } catch (Throwable unused) {
            return new Annotation[0];
        }
    }
}
