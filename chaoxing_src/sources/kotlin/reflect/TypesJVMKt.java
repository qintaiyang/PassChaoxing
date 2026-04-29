package kotlin.reflect;

import j50.InterfaceC35066i;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36742u;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35647g0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.C36670g0;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import p50.C38917b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTypesJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypesJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,230:1\n1#2:231\n1563#3:232\n1634#3,3:233\n1563#3:236\n1634#3,3:237\n1563#3:240\n1634#3,3:241\n*S KotlinDebug\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/TypesJVMKt\n*L\n69#1:232\n69#1:233,3\n71#1:236\n71#1:237,3\n77#1:240\n77#1:241,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TypesJVMKt {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.TypesJVMKt$a */
    public static final /* synthetic */ class C35721a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f133780a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.f133776IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f133780a = iArr;
        }
    }

    /* renamed from: d */
    public static /* synthetic */ Type m144786d(InterfaceC36578r interfaceC36578r, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return m144785c(interfaceC36578r, z11);
    }

    @NotNull
    /* renamed from: f */
    public static final Type m144788f(@NotNull InterfaceC36578r interfaceC36578r) {
        Type typeMo144288b;
        C35645f0.m144276p(interfaceC36578r, "<this>");
        return (!(interfaceC36578r instanceof InterfaceC35647g0) || (typeMo144288b = ((InterfaceC35647g0) interfaceC36578r).mo144288b()) == null) ? m144786d(interfaceC36578r, false, 1, null) : typeMo144288b;
    }

    /* renamed from: j */
    public static final String m144792j(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            String name = cls.getName();
            C35645f0.m144275o(name, "getName(...)");
            return name;
        }
        InterfaceC36625m interfaceC36625mM149293t = SequencesKt__SequencesKt.m149293t(type, TypesJVMKt$typeToString$unwrap$1.INSTANCE);
        return ((Class) SequencesKt___SequencesKt.m149333I1(interfaceC36625mM149293t)).getName() + C36670g0.m149940v2(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, SequencesKt___SequencesKt.m149316E0(interfaceC36625mM149293t));
    }

    @InterfaceC36742u
    /* renamed from: c */
    public static final Type m144785c(InterfaceC36578r interfaceC36578r, boolean z11) {
        Class clsM158879e;
        int i11;
        InterfaceC35736g interfaceC35736gMo144524n = interfaceC36578r.mo144524n();
        if (interfaceC35736gMo144524n instanceof InterfaceC36579s) {
            return new C36583w((InterfaceC36579s) interfaceC35736gMo144524n);
        }
        if (interfaceC35736gMo144524n instanceof InterfaceC35725d) {
            InterfaceC35725d interfaceC35725d = (InterfaceC35725d) interfaceC35736gMo144524n;
            if (z11) {
                clsM158879e = C38917b.m158881g(interfaceC35725d);
            } else {
                clsM158879e = C38917b.m158879e(interfaceC35725d);
            }
            List<C36580t> arguments = interfaceC36578r.getArguments();
            if (arguments.isEmpty()) {
                return clsM158879e;
            }
            if (clsM158879e.isArray()) {
                if (!clsM158879e.getComponentType().isPrimitive()) {
                    C36580t c36580t = (C36580t) C35411r0.m143362p5(arguments);
                    if (c36580t != null) {
                        KVariance kVarianceM149242a = c36580t.m149242a();
                        InterfaceC36578r interfaceC36578rM149243b = c36580t.m149243b();
                        if (kVarianceM149242a == null) {
                            i11 = -1;
                        } else {
                            i11 = C35721a.f133780a[kVarianceM149242a.ordinal()];
                        }
                        if (i11 != -1 && i11 != 1) {
                            if (i11 != 2 && i11 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            C35645f0.m144273m(interfaceC36578rM149243b);
                            Type typeM144786d = m144786d(interfaceC36578rM149243b, false, 1, null);
                            if (!(typeM144786d instanceof Class)) {
                                return new C35722a(typeM144786d);
                            }
                            return clsM158879e;
                        }
                        return clsM158879e;
                    }
                    throw new IllegalArgumentException("kotlin.Array must have exactly one type argument: " + interfaceC36578r);
                }
                return clsM158879e;
            }
            return m144787e(clsM158879e, arguments);
        }
        throw new UnsupportedOperationException("Unsupported type classifier: " + interfaceC36578r);
    }

    @InterfaceC36742u
    /* renamed from: e */
    public static final Type m144787e(Class<?> cls, List<C36580t> list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            List<C36580t> list2 = list;
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(m144789g((C36580t) it.next()));
            }
            return new ParameterizedTypeImpl(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            List<C36580t> list3 = list;
            ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list3, 10));
            Iterator<T> it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(m144789g((C36580t) it2.next()));
            }
            return new ParameterizedTypeImpl(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        Type typeM144787e = m144787e(declaringClass, list.subList(length, list.size()));
        List<C36580t> listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(listSubList, 10));
        Iterator<T> it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(m144789g((C36580t) it3.next()));
        }
        return new ParameterizedTypeImpl(cls, typeM144787e, arrayList3);
    }

    /* renamed from: g */
    public static final Type m144789g(C36580t c36580t) {
        KVariance kVarianceM149246h = c36580t.m149246h();
        if (kVarianceM149246h == null) {
            return C36584x.f136305c.m149257a();
        }
        InterfaceC36578r interfaceC36578rM149245g = c36580t.m149245g();
        C35645f0.m144273m(interfaceC36578rM149245g);
        int i11 = C35721a.f133780a[kVarianceM149246h.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 == 3) {
                    return new C36584x(m144785c(interfaceC36578rM149245g, true), null);
                }
                throw new NoWhenBranchMatchedException();
            }
            return m144785c(interfaceC36578rM149245g, true);
        }
        return new C36584x(null, m144785c(interfaceC36578rM149245g, true));
    }

    @InterfaceC35066i
    @InterfaceC35332b1(version = "1.4")
    @InterfaceC36742u
    /* renamed from: h */
    public static /* synthetic */ void m144790h(InterfaceC36578r interfaceC36578r) {
    }

    @InterfaceC36742u
    /* renamed from: i */
    public static /* synthetic */ void m144791i(C36580t c36580t) {
    }
}
