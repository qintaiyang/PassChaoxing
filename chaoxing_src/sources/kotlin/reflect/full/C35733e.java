package kotlin.reflect.full;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.InterfaceC35332b1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.C36580t;
import kotlin.reflect.InterfaceC35736g;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.InterfaceC36559l;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.C36470e1;
import kotlin.reflect.jvm.internal.impl.types.C36520w0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import v60.InterfaceC40674l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKClassifiers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KClassifiers.kt\nkotlin/reflect/full/KClassifiers\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n1559#2:98\n1590#2,4:99\n1549#2:103\n1620#2,3:104\n*S KotlinDebug\n*F\n+ 1 KClassifiers.kt\nkotlin/reflect/full/KClassifiers\n*L\n69#1:98\n69#1:99,4\n95#1:103\n95#1:104,3\n*E\n"})
@InterfaceC38925j(name = "KClassifiers")
/* renamed from: kotlin.reflect.full.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35733e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.full.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f133788a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.f133776IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f133788a = iArr;
        }
    }

    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: b */
    public static final InterfaceC36578r m144888b(@NotNull InterfaceC35736g interfaceC35736g, @NotNull List<C36580t> arguments, boolean z11, @NotNull List<? extends Annotation> annotations) {
        InterfaceC35860f interfaceC35860fMo144957d;
        C35645f0.m144276p(interfaceC35736g, "<this>");
        C35645f0.m144276p(arguments, "arguments");
        C35645f0.m144276p(annotations, "annotations");
        InterfaceC36559l interfaceC36559l = interfaceC35736g instanceof InterfaceC36559l ? (InterfaceC36559l) interfaceC35736g : null;
        if (interfaceC36559l == null || (interfaceC35860fMo144957d = interfaceC36559l.mo144957d()) == null) {
            throw new KotlinReflectionInternalError("Cannot create type for an unsupported classifier: " + interfaceC35736g + " (" + interfaceC35736g.getClass() + ')');
        }
        InterfaceC36526z0 interfaceC36526z0Mo477q = interfaceC35860fMo144957d.mo477q();
        C35645f0.m144275o(interfaceC36526z0Mo477q, "descriptor.typeConstructor");
        List<InterfaceC35967y0> parameters = interfaceC36526z0Mo477q.getParameters();
        C35645f0.m144275o(parameters, "typeConstructor.parameters");
        if (parameters.size() == arguments.size()) {
            return new KTypeImpl(m144887a(annotations.isEmpty() ? C36520w0.f136148b.m149062h() : C36520w0.f136148b.m149062h(), interfaceC36526z0Mo477q, arguments, z11), null, 2, null);
        }
        throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC36578r m144889c(InterfaceC35736g interfaceC35736g, List list, boolean z11, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = C35381h0.m142535J();
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            list2 = C35381h0.m142535J();
        }
        return m144888b(interfaceC35736g, list, z11, list2);
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC36578r m144890d(@NotNull InterfaceC35736g interfaceC35736g) {
        InterfaceC35860f interfaceC35860fMo144957d;
        C35645f0.m144276p(interfaceC35736g, "<this>");
        InterfaceC36559l interfaceC36559l = interfaceC35736g instanceof InterfaceC36559l ? (InterfaceC36559l) interfaceC35736g : null;
        if (interfaceC36559l == null || (interfaceC35860fMo144957d = interfaceC36559l.mo144957d()) == null) {
            return m144889c(interfaceC35736g, null, false, null, 7, null);
        }
        List<InterfaceC35967y0> parameters = interfaceC35860fMo144957d.mo477q().getParameters();
        C35645f0.m144275o(parameters, "descriptor.typeConstructor.parameters");
        if (parameters.isEmpty()) {
            return m144889c(interfaceC35736g, null, false, null, 7, null);
        }
        List<InterfaceC35967y0> list = parameters;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        for (InterfaceC35967y0 interfaceC35967y0 : list) {
            arrayList.add(C36580t.f136299c.m149250c());
        }
        return m144889c(interfaceC35736g, arrayList, false, null, 6, null);
    }

    /* renamed from: a */
    public static final AbstractC36484j0 m144887a(C36520w0 c36520w0, InterfaceC36526z0 interfaceC36526z0, List<C36580t> list, boolean z11) {
        AbstractC36466d0 abstractC36466d0M145055g;
        int i11;
        InterfaceC40674l starProjectionImpl;
        List<InterfaceC35967y0> parameters = interfaceC36526z0.getParameters();
        C35645f0.m144275o(parameters, "typeConstructor.parameters");
        List<C36580t> list2 = list;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list2, 10));
        int i12 = 0;
        for (Object obj : list2) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                C35381h0.m142553b0();
            }
            C36580t c36580t = (C36580t) obj;
            KTypeImpl kTypeImpl = (KTypeImpl) c36580t.m149245g();
            if (kTypeImpl != null) {
                abstractC36466d0M145055g = kTypeImpl.m145055g();
            } else {
                abstractC36466d0M145055g = null;
            }
            KVariance kVarianceM149246h = c36580t.m149246h();
            if (kVarianceM149246h == null) {
                i11 = -1;
            } else {
                i11 = a.f133788a[kVarianceM149246h.ordinal()];
            }
            if (i11 != -1) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 == 3) {
                            Variance variance = Variance.OUT_VARIANCE;
                            C35645f0.m144273m(abstractC36466d0M145055g);
                            starProjectionImpl = new C36470e1(variance, abstractC36466d0M145055g);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        Variance variance2 = Variance.IN_VARIANCE;
                        C35645f0.m144273m(abstractC36466d0M145055g);
                        starProjectionImpl = new C36470e1(variance2, abstractC36466d0M145055g);
                    }
                } else {
                    Variance variance3 = Variance.INVARIANT;
                    C35645f0.m144273m(abstractC36466d0M145055g);
                    starProjectionImpl = new C36470e1(variance3, abstractC36466d0M145055g);
                }
            } else {
                InterfaceC35967y0 interfaceC35967y0 = parameters.get(i12);
                C35645f0.m144275o(interfaceC35967y0, "parameters[index]");
                starProjectionImpl = new StarProjectionImpl(interfaceC35967y0);
            }
            arrayList.add(starProjectionImpl);
            i12 = i13;
        }
        return KotlinTypeFactory.m148650l(c36520w0, interfaceC36526z0, arrayList, z11, null, 16, null);
    }

    @InterfaceC35332b1(version = "1.1")
    /* renamed from: e */
    public static /* synthetic */ void m144891e(InterfaceC35736g interfaceC35736g) {
    }
}
