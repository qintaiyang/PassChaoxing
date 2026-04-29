package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.resolve.C36302d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36526z0;
import kotlin.sequences.InterfaceC36625m;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import t60.C40218h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\ntypeParameterUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 typeParameterUtils.kt\norg/jetbrains/kotlin/descriptors/TypeParameterUtilsKt\n+ 2 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n15#2,2:101\n1549#3:103\n1620#3,3:104\n*S KotlinDebug\n*F\n+ 1 typeParameterUtils.kt\norg/jetbrains/kotlin/descriptors/TypeParameterUtilsKt\n*L\n37#1:101,2\n42#1:103\n42#1:104,3\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TypeParameterUtilsKt {
    /* renamed from: b */
    public static final C35916m0 m145376b(AbstractC36466d0 abstractC36466d0, InterfaceC35863g interfaceC35863g, int i11) {
        if (interfaceC35863g == null || C40218h.m163387m(interfaceC35863g)) {
            return null;
        }
        int size = interfaceC35863g.mo482v().size() + i11;
        if (interfaceC35863g.mo474k()) {
            List<InterfaceC36437c1> listSubList = abstractC36466d0.mo148011H0().subList(i11, size);
            InterfaceC35911k interfaceC35911kMo468b = interfaceC35863g.mo468b();
            return new C35916m0(interfaceC35863g, listSubList, m145376b(abstractC36466d0, interfaceC35911kMo468b instanceof InterfaceC35863g ? (InterfaceC35863g) interfaceC35911kMo468b : null, size));
        }
        if (size != abstractC36466d0.mo148011H0().size()) {
            C36302d.m148073E(interfaceC35863g);
        }
        return new C35916m0(interfaceC35863g, abstractC36466d0.mo148011H0().subList(i11, abstractC36466d0.mo148011H0().size()), null);
    }

    @Nullable
    /* renamed from: a */
    public static final C35916m0 m145375a(@NotNull AbstractC36466d0 abstractC36466d0) {
        C35645f0.m144276p(abstractC36466d0, "<this>");
        InterfaceC35860f interfaceC35860fMo486c = abstractC36466d0.mo148013J0().mo486c();
        return m145376b(abstractC36466d0, interfaceC35860fMo486c instanceof InterfaceC35863g ? (InterfaceC35863g) interfaceC35860fMo486c : null, 0);
    }

    /* renamed from: c */
    public static final C35848b m145377c(InterfaceC35967y0 interfaceC35967y0, InterfaceC35911k interfaceC35911k, int i11) {
        return new C35848b(interfaceC35967y0, interfaceC35911k, i11);
    }

    @NotNull
    /* renamed from: d */
    public static final List<InterfaceC35967y0> m145378d(@NotNull InterfaceC35863g interfaceC35863g) {
        List<InterfaceC35967y0> listM142535J;
        InterfaceC35911k next;
        InterfaceC36526z0 interfaceC36526z0Mo477q;
        C35645f0.m144276p(interfaceC35863g, "<this>");
        List<InterfaceC35967y0> declaredTypeParameters = interfaceC35863g.mo482v();
        C35645f0.m144275o(declaredTypeParameters, "declaredTypeParameters");
        if (!interfaceC35863g.mo474k() && !(interfaceC35863g.mo468b() instanceof InterfaceC35834a)) {
            return declaredTypeParameters;
        }
        List listM149335I3 = SequencesKt___SequencesKt.m149335I3(SequencesKt___SequencesKt.m149444k1(SequencesKt___SequencesKt.m149360P0(SequencesKt___SequencesKt.m149323F3(DescriptorUtilsKt.m148124q(interfaceC35863g), new InterfaceC39210l<InterfaceC35911k, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt$computeConstructorTypeParameters$parametersFromContainingFunctions$1
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull InterfaceC35911k it) {
                C35645f0.m144276p(it, "it");
                return Boolean.valueOf(it instanceof InterfaceC35834a);
            }
        }), new InterfaceC39210l<InterfaceC35911k, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt$computeConstructorTypeParameters$parametersFromContainingFunctions$2
            @Override // q50.InterfaceC39210l
            @NotNull
            public final Boolean invoke(@NotNull InterfaceC35911k it) {
                C35645f0.m144276p(it, "it");
                return Boolean.valueOf(!(it instanceof InterfaceC35909j));
            }
        }), new InterfaceC39210l<InterfaceC35911k, InterfaceC36625m<? extends InterfaceC35967y0>>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt$computeConstructorTypeParameters$parametersFromContainingFunctions$3
            @Override // q50.InterfaceC39210l
            @NotNull
            public final InterfaceC36625m<InterfaceC35967y0> invoke(@NotNull InterfaceC35911k it) {
                C35645f0.m144276p(it, "it");
                List<InterfaceC35967y0> typeParameters = ((InterfaceC35834a) it).getTypeParameters();
                C35645f0.m144275o(typeParameters, "it as CallableDescriptor).typeParameters");
                return C35411r0.m143174E1(typeParameters);
            }
        }));
        Iterator<InterfaceC35911k> it = DescriptorUtilsKt.m148124q(interfaceC35863g).iterator();
        while (true) {
            listM142535J = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next instanceof InterfaceC35854d) {
                break;
            }
        }
        InterfaceC35854d interfaceC35854d = (InterfaceC35854d) next;
        if (interfaceC35854d != null && (interfaceC36526z0Mo477q = interfaceC35854d.mo477q()) != null) {
            listM142535J = interfaceC36526z0Mo477q.getParameters();
        }
        if (listM142535J == null) {
            listM142535J = C35381h0.m142535J();
        }
        if (listM149335I3.isEmpty() && listM142535J.isEmpty()) {
            List<InterfaceC35967y0> declaredTypeParameters2 = interfaceC35863g.mo482v();
            C35645f0.m144275o(declaredTypeParameters2, "declaredTypeParameters");
            return declaredTypeParameters2;
        }
        List<InterfaceC35967y0> listM143197I4 = C35411r0.m143197I4(listM149335I3, listM142535J);
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM143197I4, 10));
        for (InterfaceC35967y0 it2 : listM143197I4) {
            C35645f0.m144275o(it2, "it");
            arrayList.add(m145377c(it2, interfaceC35863g, declaredTypeParameters.size()));
        }
        return C35411r0.m143197I4(declaredTypeParameters, arrayList);
    }
}
