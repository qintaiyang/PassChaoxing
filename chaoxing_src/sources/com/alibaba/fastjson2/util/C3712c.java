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
public final class C3712c {
    /* renamed from: d */
    public static <A extends Annotation> A m7829d(Class<A> cls, Annotation[] annotationArr, boolean z9, Set<Annotation> set) {
        A a;
        for (Annotation annotation : annotationArr) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            String name = clsAnnotationType.getName();
            if (!name.startsWith("java.lang.annotation") && !name.startsWith("kotlin.") && set.add(annotation) && (a = (A) m7828c(clsAnnotationType, cls, z9, set)) != null) {
                return a;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <A extends Annotation> A m7826a(Annotation annotation, Class<A> cls) {
        if (annotation == 0) {
            throw new NullPointerException("annotation must not be null");
        }
        if (cls == null) {
            throw new NullPointerException("annotationType must not be null");
        }
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        return clsAnnotationType == cls ? annotation : (A) m7828c(clsAnnotationType, cls, cls.isAnnotationPresent(Inherited.class), new HashSet());
    }

    /* renamed from: b */
    public static <A extends Annotation> A m7827b(AnnotatedElement annotatedElement, Class<A> cls) {
        if (cls != null) {
            return (A) m7828c(annotatedElement, cls, cls.isAnnotationPresent(Inherited.class), new HashSet());
        }
        throw new NullPointerException("annotationType must not be null");
    }

    /* renamed from: c */
    public static <A extends Annotation> A m7828c(AnnotatedElement annotatedElement, Class<A> cls, boolean z9, Set<Annotation> set) {
        Class superclass;
        A a;
        A a2;
        if (annotatedElement == null || cls == null) {
            return null;
        }
        A a3 = (A) annotatedElement.getDeclaredAnnotation(cls);
        if (a3 != null) {
            return a3;
        }
        A a4 = (A) m7829d(cls, annotatedElement.getDeclaredAnnotations(), z9, set);
        if (a4 != null) {
            return a4;
        }
        if (annotatedElement instanceof Class) {
            Class cls2 = (Class) annotatedElement;
            for (Class<?> cls3 : cls2.getInterfaces()) {
                if (cls3 != Annotation.class && (a2 = (A) m7828c(cls3, cls, z9, set)) != null) {
                    return a2;
                }
            }
            if (z9 && (superclass = cls2.getSuperclass()) != null && superclass != Object.class && (a = (A) m7828c(superclass, cls, z9, set)) != null) {
                return a;
            }
        }
        return (A) m7829d(cls, m7832g(annotatedElement), z9, set);
    }

    /* renamed from: e */
    public static Annotation[] m7830e(Class cls) {
        try {
            return cls.getAnnotations();
        } catch (Throwable unused) {
            return new Annotation[0];
        }
    }

    /* renamed from: f */
    public static Annotation[] m7831f(AccessibleObject accessibleObject) {
        try {
            return accessibleObject.getAnnotations();
        } catch (Throwable unused) {
            return new Annotation[0];
        }
    }

    /* renamed from: g */
    public static Annotation[] m7832g(AnnotatedElement annotatedElement) {
        try {
            return annotatedElement.getAnnotations();
        } catch (Throwable unused) {
            return new Annotation[0];
        }
    }

    /* renamed from: h */
    public static Annotation[] m7833h(Parameter parameter) {
        try {
            return parameter.getAnnotations();
        } catch (Throwable unused) {
            return new Annotation[0];
        }
    }
}
