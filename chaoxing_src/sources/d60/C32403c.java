package d60;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.collections.C35340a0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C35818c;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC36116p;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.name.C36208h;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C36282f;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;
import p50.C38917b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d60.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C32403c {

    /* renamed from: a */
    @NotNull
    public static final C32403c f125407a = new C32403c();

    /* renamed from: a */
    public final C36282f m132019a(Class<?> cls) {
        int i11 = 0;
        while (cls.isArray()) {
            i11++;
            cls = cls.getComponentType();
            C35645f0.m144275o(cls, "currentClass.componentType");
        }
        if (!cls.isPrimitive()) {
            C36202b c36202bM145792a = ReflectClassUtilKt.m145792a(cls);
            C35818c c35818c = C35818c.f134143a;
            C36203c c36203cM147292b = c36202bM145792a.m147292b();
            C35645f0.m144275o(c36203cM147292b, "javaClassId.asSingleFqName()");
            C36202b c36202bM145320m = c35818c.m145320m(c36203cM147292b);
            if (c36202bM145320m != null) {
                c36202bM145792a = c36202bM145320m;
            }
            return new C36282f(c36202bM145792a, i11);
        }
        if (C35645f0.m144267g(cls, Void.TYPE)) {
            C36202b c36202bM147291m = C36202b.m147291m(C35803h.a.f134063f.m147324l());
            C35645f0.m144275o(c36202bM147291m, "topLevel(StandardNames.FqNames.unit.toSafe())");
            return new C36282f(c36202bM147291m, i11);
        }
        PrimitiveType primitiveType = JvmPrimitiveType.get(cls.getName()).getPrimitiveType();
        C35645f0.m144275o(primitiveType, "get(currentClass.name).primitiveType");
        if (i11 > 0) {
            C36202b c36202bM147291m2 = C36202b.m147291m(primitiveType.getArrayTypeFqName());
            C35645f0.m144275o(c36202bM147291m2, "topLevel(primitiveType.arrayTypeFqName)");
            return new C36282f(c36202bM147291m2, i11 - 1);
        }
        C36202b c36202bM147291m3 = C36202b.m147291m(primitiveType.getTypeFqName());
        C35645f0.m144275o(c36202bM147291m3, "topLevel(primitiveType.typeFqName)");
        return new C36282f(c36202bM147291m3, i11);
    }

    /* renamed from: b */
    public final void m132020b(@NotNull Class<?> klass, @NotNull InterfaceC36116p.c visitor) {
        C35645f0.m144276p(klass, "klass");
        C35645f0.m144276p(visitor, "visitor");
        Annotation[] declaredAnnotations = klass.getDeclaredAnnotations();
        C35645f0.m144275o(declaredAnnotations, "klass.declaredAnnotations");
        for (Annotation annotation : declaredAnnotations) {
            C35645f0.m144275o(annotation, "annotation");
            m132024f(visitor, annotation);
        }
        visitor.mo146485a();
    }

    /* renamed from: i */
    public final void m132027i(@NotNull Class<?> klass, @NotNull InterfaceC36116p.d memberVisitor) {
        C35645f0.m144276p(klass, "klass");
        C35645f0.m144276p(memberVisitor, "memberVisitor");
        m132023e(klass, memberVisitor);
        m132021c(klass, memberVisitor);
        m132022d(klass, memberVisitor);
    }

    /* renamed from: c */
    public final void m132021c(Class<?> cls, InterfaceC36116p.d dVar) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean z11;
        Constructor<?>[] constructorArr;
        int i11;
        int i12;
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        C35645f0.m144275o(declaredConstructors, "klass.declaredConstructors");
        int length = declaredConstructors.length;
        int i13 = 0;
        while (i13 < length) {
            Constructor<?> constructor = declaredConstructors[i13];
            C36206f c36206f = C36208h.f135315j;
            C32413m c32413m = C32413m.f125421a;
            C35645f0.m144275o(constructor, "constructor");
            InterfaceC36116p.e eVarMo146482a = dVar.mo146482a(c36206f, c32413m.m132054a(constructor));
            if (eVarMo146482a == null) {
                constructorArr = declaredConstructors;
                i11 = length;
                i12 = i13;
            } else {
                Annotation[] declaredAnnotations = constructor.getDeclaredAnnotations();
                C35645f0.m144275o(declaredAnnotations, "constructor.declaredAnnotations");
                for (Annotation annotation : declaredAnnotations) {
                    C35645f0.m144275o(annotation, "annotation");
                    m132024f(eVarMo146482a, annotation);
                }
                Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                C35645f0.m144275o(parameterAnnotations, "parameterAnnotations");
                if (parameterAnnotations.length == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    int length2 = constructor.getParameterTypes().length - parameterAnnotations.length;
                    int length3 = parameterAnnotations.length;
                    for (int i14 = 0; i14 < length3; i14++) {
                        Annotation[] annotations = parameterAnnotations[i14];
                        C35645f0.m144275o(annotations, "annotations");
                        int length4 = annotations.length;
                        int i15 = 0;
                        while (i15 < length4) {
                            Annotation annotation2 = annotations[i15];
                            Class<?> clsM158879e = C38917b.m158879e(C38917b.m158875a(annotation2));
                            Constructor<?>[] constructorArr2 = declaredConstructors;
                            int i16 = length;
                            C36202b c36202bM145792a = ReflectClassUtilKt.m145792a(clsM158879e);
                            int i17 = i13;
                            C35645f0.m144275o(annotation2, "annotation");
                            InterfaceC36116p.a aVarMo146484b = eVarMo146482a.mo146484b(i14 + length2, c36202bM145792a, new C32402b(annotation2));
                            if (aVarMo146484b != null) {
                                f125407a.m132026h(aVarMo146484b, annotation2, clsM158879e);
                            }
                            i15++;
                            declaredConstructors = constructorArr2;
                            length = i16;
                            i13 = i17;
                        }
                    }
                }
                constructorArr = declaredConstructors;
                i11 = length;
                i12 = i13;
                eVarMo146482a.mo146485a();
            }
            i13 = i12 + 1;
            declaredConstructors = constructorArr;
            length = i11;
        }
    }

    /* renamed from: d */
    public final void m132022d(Class<?> cls, InterfaceC36116p.d dVar) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Field[] declaredFields = cls.getDeclaredFields();
        C35645f0.m144275o(declaredFields, "klass.declaredFields");
        for (Field field : declaredFields) {
            C36206f c36206fM147335h = C36206f.m147335h(field.getName());
            C35645f0.m144275o(c36206fM147335h, "identifier(field.name)");
            C32413m c32413m = C32413m.f125421a;
            C35645f0.m144275o(field, "field");
            InterfaceC36116p.c cVarMo146483b = dVar.mo146483b(c36206fM147335h, c32413m.m132055b(field), null);
            if (cVarMo146483b != null) {
                Annotation[] declaredAnnotations = field.getDeclaredAnnotations();
                C35645f0.m144275o(declaredAnnotations, "field.declaredAnnotations");
                for (Annotation annotation : declaredAnnotations) {
                    C35645f0.m144275o(annotation, "annotation");
                    m132024f(cVarMo146483b, annotation);
                }
                cVarMo146483b.mo146485a();
            }
        }
    }

    /* renamed from: e */
    public final void m132023e(Class<?> cls, InterfaceC36116p.d dVar) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method[] methodArr;
        Method[] declaredMethods = cls.getDeclaredMethods();
        C35645f0.m144275o(declaredMethods, "klass.declaredMethods");
        int length = declaredMethods.length;
        int i11 = 0;
        while (i11 < length) {
            Method method = declaredMethods[i11];
            C36206f c36206fM147335h = C36206f.m147335h(method.getName());
            C35645f0.m144275o(c36206fM147335h, "identifier(method.name)");
            C32413m c32413m = C32413m.f125421a;
            C35645f0.m144275o(method, "method");
            InterfaceC36116p.e eVarMo146482a = dVar.mo146482a(c36206fM147335h, c32413m.m132056c(method));
            if (eVarMo146482a == null) {
                methodArr = declaredMethods;
            } else {
                Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                C35645f0.m144275o(declaredAnnotations, "method.declaredAnnotations");
                for (Annotation annotation : declaredAnnotations) {
                    C35645f0.m144275o(annotation, "annotation");
                    m132024f(eVarMo146482a, annotation);
                }
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                C35645f0.m144275o(parameterAnnotations, "method.parameterAnnotations");
                Annotation[][] annotationArr = parameterAnnotations;
                int length2 = annotationArr.length;
                for (int i12 = 0; i12 < length2; i12++) {
                    Annotation[] annotations = annotationArr[i12];
                    C35645f0.m144275o(annotations, "annotations");
                    int length3 = annotations.length;
                    int i13 = 0;
                    while (i13 < length3) {
                        Annotation annotation2 = annotations[i13];
                        Class<?> clsM158879e = C38917b.m158879e(C38917b.m158875a(annotation2));
                        C36202b c36202bM145792a = ReflectClassUtilKt.m145792a(clsM158879e);
                        Method[] methodArr2 = declaredMethods;
                        C35645f0.m144275o(annotation2, "annotation");
                        InterfaceC36116p.a aVarMo146484b = eVarMo146482a.mo146484b(i12, c36202bM145792a, new C32402b(annotation2));
                        if (aVarMo146484b != null) {
                            f125407a.m132026h(aVarMo146484b, annotation2, clsM158879e);
                        }
                        i13++;
                        declaredMethods = methodArr2;
                    }
                }
                methodArr = declaredMethods;
                eVarMo146482a.mo146485a();
            }
            i11++;
            declaredMethods = methodArr;
        }
    }

    /* renamed from: f */
    public final void m132024f(InterfaceC36116p.c cVar, Annotation annotation) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> clsM158879e = C38917b.m158879e(C38917b.m158875a(annotation));
        InterfaceC36116p.a aVarMo146486c = cVar.mo146486c(ReflectClassUtilKt.m145792a(clsM158879e), new C32402b(annotation));
        if (aVarMo146486c != null) {
            f125407a.m132026h(aVarMo146486c, annotation, clsM158879e);
        }
    }

    /* renamed from: g */
    public final void m132025g(InterfaceC36116p.a aVar, C36206f c36206f, Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> enclosingClass = obj.getClass();
        if (C35645f0.m144267g(enclosingClass, Class.class)) {
            C35645f0.m144274n(obj, "null cannot be cast to non-null type java.lang.Class<*>");
            aVar.mo146549d(c36206f, m132019a((Class) obj));
            return;
        }
        if (C32409i.f125414a.contains(enclosingClass)) {
            aVar.mo146550e(c36206f, obj);
            return;
        }
        if (ReflectClassUtilKt.m145799h(enclosingClass)) {
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            C35645f0.m144275o(enclosingClass, "if (clazz.isEnum) clazz else clazz.enclosingClass");
            C36202b c36202bM145792a = ReflectClassUtilKt.m145792a(enclosingClass);
            C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
            C36206f c36206fM147335h = C36206f.m147335h(((Enum) obj).name());
            C35645f0.m144275o(c36206fM147335h, "identifier((value as Enum<*>).name)");
            aVar.mo146547b(c36206f, c36202bM145792a, c36206fM147335h);
            return;
        }
        if (Annotation.class.isAssignableFrom(enclosingClass)) {
            Class<?>[] interfaces = enclosingClass.getInterfaces();
            C35645f0.m144275o(interfaces, "clazz.interfaces");
            Class<?> annotationClass = (Class) C35340a0.m142147rt(interfaces);
            C35645f0.m144275o(annotationClass, "annotationClass");
            InterfaceC36116p.a aVarMo146548c = aVar.mo146548c(c36206f, ReflectClassUtilKt.m145792a(annotationClass));
            if (aVarMo146548c != null) {
                C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlin.Annotation");
                m132026h(aVarMo146548c, (Annotation) obj, annotationClass);
                return;
            }
            return;
        }
        if (enclosingClass.isArray()) {
            InterfaceC36116p.b bVarMo146551f = aVar.mo146551f(c36206f);
            if (bVarMo146551f == null) {
                return;
            }
            Class<?> componentType = enclosingClass.getComponentType();
            int i11 = 0;
            if (componentType.isEnum()) {
                C35645f0.m144275o(componentType, "componentType");
                C36202b c36202bM145792a2 = ReflectClassUtilKt.m145792a(componentType);
                C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlin.Array<*>");
                Object[] objArr = (Object[]) obj;
                int length = objArr.length;
                while (i11 < length) {
                    Object obj2 = objArr[i11];
                    C35645f0.m144274n(obj2, "null cannot be cast to non-null type kotlin.Enum<*>");
                    C36206f c36206fM147335h2 = C36206f.m147335h(((Enum) obj2).name());
                    C35645f0.m144275o(c36206fM147335h2, "identifier((element as Enum<*>).name)");
                    bVarMo146551f.mo146559d(c36202bM145792a2, c36206fM147335h2);
                    i11++;
                }
            } else if (C35645f0.m144267g(componentType, Class.class)) {
                C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlin.Array<*>");
                Object[] objArr2 = (Object[]) obj;
                int length2 = objArr2.length;
                while (i11 < length2) {
                    Object obj3 = objArr2[i11];
                    C35645f0.m144274n(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                    bVarMo146551f.mo146560e(m132019a((Class) obj3));
                    i11++;
                }
            } else if (Annotation.class.isAssignableFrom(componentType)) {
                C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlin.Array<*>");
                Object[] objArr3 = (Object[]) obj;
                int length3 = objArr3.length;
                while (i11 < length3) {
                    Object obj4 = objArr3[i11];
                    C35645f0.m144275o(componentType, "componentType");
                    InterfaceC36116p.a aVarMo146558c = bVarMo146551f.mo146558c(ReflectClassUtilKt.m145792a(componentType));
                    if (aVarMo146558c != null) {
                        C35645f0.m144274n(obj4, "null cannot be cast to non-null type kotlin.Annotation");
                        m132026h(aVarMo146558c, (Annotation) obj4, componentType);
                    }
                    i11++;
                }
            } else {
                C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlin.Array<*>");
                Object[] objArr4 = (Object[]) obj;
                int length4 = objArr4.length;
                while (i11 < length4) {
                    bVarMo146551f.mo146557b(objArr4[i11]);
                    i11++;
                }
            }
            bVarMo146551f.mo146556a();
            return;
        }
        throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + obj);
    }

    /* renamed from: h */
    public final void m132026h(InterfaceC36116p.a aVar, Annotation annotation, Class<?> cls) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method[] declaredMethods = cls.getDeclaredMethods();
        C35645f0.m144275o(declaredMethods, "annotationType.declaredMethods");
        for (Method method : declaredMethods) {
            try {
                Object objInvoke = method.invoke(annotation, null);
                C35645f0.m144273m(objInvoke);
                C36206f c36206fM147335h = C36206f.m147335h(method.getName());
                C35645f0.m144275o(c36206fM147335h, "identifier(method.name)");
                m132025g(aVar, c36206fM147335h, objInvoke);
            } catch (IllegalAccessException unused) {
            }
        }
        aVar.mo146554a();
    }
}
