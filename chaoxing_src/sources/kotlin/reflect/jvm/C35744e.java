package kotlin.reflect.jvm;

import d60.C32406f;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.InterfaceC35724c;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.InterfaceC35737h;
import kotlin.reflect.InterfaceC35738i;
import kotlin.reflect.InterfaceC35739j;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.InterfaceC36576p;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.TypesJVMKt;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.internal.C36569v;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KPackageImpl;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.calls.InterfaceC35778c;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.C38917b;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectJvmMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJvmMapping.kt\nkotlin/reflect/jvm/ReflectJvmMapping\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,148:1\n800#2,11:149\n288#2,2:160\n288#2,2:162\n800#2,11:164\n288#2,2:175\n288#2,2:177\n288#2,2:180\n288#2,2:182\n1#3:179\n*S KotlinDebug\n*F\n+ 1 ReflectJvmMapping.kt\nkotlin/reflect/jvm/ReflectJvmMapping\n*L\n99#1:149,11\n99#1:160,2\n102#1:162,2\n122#1:164,11\n122#1:175,2\n128#1:177,2\n136#1:180,2\n146#1:182,2\n*E\n"})
@InterfaceC38925j(name = "ReflectJvmMapping")
/* renamed from: kotlin.reflect.jvm.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35744e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f133789a;

        static {
            int[] iArr = new int[KotlinClassHeader.Kind.values().length];
            try {
                iArr[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f133789a = iArr;
        }
    }

    @Nullable
    /* renamed from: a */
    public static final <T> Constructor<T> m144909a(@NotNull InterfaceC35738i<? extends T> interfaceC35738i) {
        InterfaceC35778c<?> interfaceC35778cMo144935G;
        C35645f0.m144276p(interfaceC35738i, "<this>");
        KCallableImpl<?> kCallableImplM149215b = C36569v.m149215b(interfaceC35738i);
        Member memberMo145075b = (kCallableImplM149215b == null || (interfaceC35778cMo144935G = kCallableImplM149215b.mo144935G()) == null) ? null : interfaceC35778cMo144935G.mo145075b();
        if (memberMo145075b instanceof Constructor) {
            return (Constructor) memberMo145075b;
        }
        return null;
    }

    @Nullable
    /* renamed from: c */
    public static final Field m144911c(@NotNull InterfaceC36574n<?> interfaceC36574n) {
        C35645f0.m144276p(interfaceC36574n, "<this>");
        KPropertyImpl<?> kPropertyImplM149217d = C36569v.m149217d(interfaceC36574n);
        if (kPropertyImplM149217d != null) {
            return kPropertyImplM149217d.m145047S();
        }
        return null;
    }

    @Nullable
    /* renamed from: d */
    public static final Method m144912d(@NotNull InterfaceC36574n<?> interfaceC36574n) {
        C35645f0.m144276p(interfaceC36574n, "<this>");
        return m144913e(interfaceC36574n.getGetter());
    }

    @Nullable
    /* renamed from: e */
    public static final Method m144913e(@NotNull InterfaceC35738i<?> interfaceC35738i) {
        InterfaceC35778c<?> interfaceC35778cMo144935G;
        C35645f0.m144276p(interfaceC35738i, "<this>");
        KCallableImpl<?> kCallableImplM149215b = C36569v.m149215b(interfaceC35738i);
        Member memberMo145075b = (kCallableImplM149215b == null || (interfaceC35778cMo144935G = kCallableImplM149215b.mo144935G()) == null) ? null : interfaceC35778cMo144935G.mo145075b();
        if (memberMo145075b instanceof Method) {
            return (Method) memberMo145075b;
        }
        return null;
    }

    @Nullable
    /* renamed from: f */
    public static final Method m144914f(@NotNull InterfaceC35739j<?> interfaceC35739j) {
        C35645f0.m144276p(interfaceC35739j, "<this>");
        return m144913e(interfaceC35739j.getSetter());
    }

    @NotNull
    /* renamed from: g */
    public static final Type m144915g(@NotNull InterfaceC36578r interfaceC36578r) {
        C35645f0.m144276p(interfaceC36578r, "<this>");
        Type typeMo144288b = ((KTypeImpl) interfaceC36578r).mo144288b();
        return typeMo144288b == null ? TypesJVMKt.m144788f(interfaceC36578r) : typeMo144288b;
    }

    /* renamed from: h */
    public static final InterfaceC35737h m144916h(Member member) {
        KotlinClassHeader kotlinClassHeaderMo132033b;
        C32406f.a aVar = C32406f.f125409c;
        Class<?> declaringClass = member.getDeclaringClass();
        C35645f0.m144275o(declaringClass, "declaringClass");
        C32406f c32406fM132037a = aVar.m132037a(declaringClass);
        KotlinClassHeader.Kind kindM146578c = (c32406fM132037a == null || (kotlinClassHeaderMo132033b = c32406fM132037a.mo132033b()) == null) ? null : kotlinClassHeaderMo132033b.m146578c();
        int i11 = kindM146578c == null ? -1 : a.f133789a[kindM146578c.ordinal()];
        if (i11 != 1 && i11 != 2 && i11 != 3) {
            return null;
        }
        Class<?> declaringClass2 = member.getDeclaringClass();
        C35645f0.m144275o(declaringClass2, "declaringClass");
        return new KPackageImpl(declaringClass2);
    }

    @Nullable
    /* renamed from: i */
    public static final <T> InterfaceC35738i<T> m144917i(@NotNull Constructor<T> constructor) {
        T next;
        C35645f0.m144276p(constructor, "<this>");
        Class<T> declaringClass = constructor.getDeclaringClass();
        C35645f0.m144275o(declaringClass, "declaringClass");
        Iterator<T> it = C38917b.m158883i(declaringClass).mo144419f().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C35645f0.m144267g(m144909a((InterfaceC35738i) next), constructor)) {
                break;
            }
        }
        return (InterfaceC35738i) next;
    }

    @Nullable
    /* renamed from: j */
    public static final InterfaceC35738i<?> m144918j(@NotNull Method method) {
        Object next;
        C35645f0.m144276p(method, "<this>");
        Object obj = null;
        if (Modifier.isStatic(method.getModifiers())) {
            InterfaceC35737h interfaceC35737hM144916h = m144916h(method);
            if (interfaceC35737hM144916h != null) {
                Collection<InterfaceC35724c<?>> collectionMo144320s = interfaceC35737hM144916h.mo144320s();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : collectionMo144320s) {
                    if (obj2 instanceof InterfaceC35738i) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next2 = it.next();
                    if (C35645f0.m144267g(m144913e((InterfaceC35738i) next2), method)) {
                        obj = next2;
                        break;
                    }
                }
                return (InterfaceC35738i) obj;
            }
            Class<?> declaringClass = method.getDeclaringClass();
            C35645f0.m144275o(declaringClass, "declaringClass");
            InterfaceC35725d<?> interfaceC35725dM144859j = KClasses.m144859j(C38917b.m158883i(declaringClass));
            if (interfaceC35725dM144859j != null) {
                Iterator<T> it2 = KClasses.m144826B(interfaceC35725dM144859j).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    Method methodM144913e = m144913e((InterfaceC35738i) next);
                    if (methodM144913e != null && C35645f0.m144267g(methodM144913e.getName(), method.getName()) && Arrays.equals(methodM144913e.getParameterTypes(), method.getParameterTypes()) && C35645f0.m144267g(methodM144913e.getReturnType(), method.getReturnType())) {
                        break;
                    }
                }
                InterfaceC35738i<?> interfaceC35738i = (InterfaceC35738i) next;
                if (interfaceC35738i != null) {
                    return interfaceC35738i;
                }
            }
        }
        Class<?> declaringClass2 = method.getDeclaringClass();
        C35645f0.m144275o(declaringClass2, "declaringClass");
        Iterator<T> it3 = KClasses.m144826B(C38917b.m158883i(declaringClass2)).iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (C35645f0.m144267g(m144913e((InterfaceC35738i) next3), method)) {
                obj = next3;
                break;
            }
        }
        return (InterfaceC35738i) obj;
    }

    @Nullable
    /* renamed from: k */
    public static final InterfaceC36574n<?> m144919k(@NotNull Field field) {
        C35645f0.m144276p(field, "<this>");
        Object obj = null;
        if (field.isSynthetic()) {
            return null;
        }
        InterfaceC35737h interfaceC35737hM144916h = m144916h(field);
        if (interfaceC35737hM144916h == null) {
            Class<?> declaringClass = field.getDeclaringClass();
            C35645f0.m144275o(declaringClass, "declaringClass");
            Iterator it = KClasses.m144834J(C38917b.m158883i(declaringClass)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (C35645f0.m144267g(m144911c((InterfaceC36576p) next), field)) {
                    obj = next;
                    break;
                }
            }
            return (InterfaceC36574n) obj;
        }
        Collection<InterfaceC35724c<?>> collectionMo144320s = interfaceC35737hM144916h.mo144320s();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : collectionMo144320s) {
            if (obj2 instanceof InterfaceC36574n) {
                arrayList.add(obj2);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (C35645f0.m144267g(m144911c((InterfaceC36574n) next2), field)) {
                obj = next2;
                break;
            }
        }
        return (InterfaceC36574n) obj;
    }

    /* renamed from: b */
    public static /* synthetic */ void m144910b(InterfaceC35738i interfaceC35738i) {
    }
}
