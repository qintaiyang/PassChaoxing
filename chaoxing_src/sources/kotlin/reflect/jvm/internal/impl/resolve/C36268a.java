package kotlin.reflect.jvm.internal.impl.resolve;

import c50.C3132g;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.C35381h0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35864g0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.C36322d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.InterfaceC36326h;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSealedClassInheritorsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SealedClassInheritorsProvider.kt\norg/jetbrains/kotlin/resolve/CliSealedClassInheritorsProvider\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n179#2,2:87\n1045#3:89\n*S KotlinDebug\n*F\n+ 1 SealedClassInheritorsProvider.kt\norg/jetbrains/kotlin/resolve/CliSealedClassInheritorsProvider\n*L\n73#1:87,2\n82#1:89\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36268a extends AbstractC36313l {

    /* renamed from: a */
    @NotNull
    public static final C36268a f135630a = new C36268a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SealedClassInheritorsProvider.kt\norg/jetbrains/kotlin/resolve/CliSealedClassInheritorsProvider\n*L\n1#1,328:1\n82#2:329\n*E\n"})
    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.a$a */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return C3132g.m5184l(DescriptorUtilsKt.m148119l((InterfaceC35854d) t11).m147303b(), DescriptorUtilsKt.m148119l((InterfaceC35854d) t12).m147303b());
        }
    }

    /* renamed from: b */
    public static final void m147984b(InterfaceC35854d interfaceC35854d, LinkedHashSet<InterfaceC35854d> linkedHashSet, MemberScope memberScope, boolean z11) {
        for (InterfaceC35911k interfaceC35911k : InterfaceC36326h.a.m148293a(memberScope, C36322d.f135729t, null, 2, null)) {
            if (interfaceC35911k instanceof InterfaceC35854d) {
                InterfaceC35854d interfaceC35854dMo145857m = (InterfaceC35854d) interfaceC35911k;
                if (interfaceC35854dMo145857m.mo479r0()) {
                    C36206f name = interfaceC35854dMo145857m.getName();
                    C35645f0.m144275o(name, "descriptor.name");
                    InterfaceC35860f interfaceC35860fMo146093h = memberScope.mo146093h(name, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
                    interfaceC35854dMo145857m = interfaceC35860fMo146093h instanceof InterfaceC35854d ? (InterfaceC35854d) interfaceC35860fMo146093h : interfaceC35860fMo146093h instanceof InterfaceC35965x0 ? ((InterfaceC35965x0) interfaceC35860fMo146093h).mo145857m() : null;
                }
                if (interfaceC35854dMo145857m != null) {
                    if (C36302d.m148107z(interfaceC35854dMo145857m, interfaceC35854d)) {
                        linkedHashSet.add(interfaceC35854dMo145857m);
                    }
                    if (z11) {
                        MemberScope memberScopeMo145416I = interfaceC35854dMo145857m.mo145416I();
                        C35645f0.m144275o(memberScopeMo145416I, "refinedDescriptor.unsubstitutedInnerClassesScope");
                        m147984b(interfaceC35854d, linkedHashSet, memberScopeMo145416I, z11);
                    }
                }
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public Collection<InterfaceC35854d> m147985a(@NotNull InterfaceC35854d sealedClass, boolean z11) {
        InterfaceC35911k next;
        InterfaceC35911k interfaceC35911kMo468b;
        C35645f0.m144276p(sealedClass, "sealedClass");
        if (sealedClass.mo472i() != Modality.SEALED) {
            return C35381h0.m142535J();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z11) {
            Iterator<InterfaceC35911k> it = DescriptorUtilsKt.m148124q(sealedClass).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next instanceof InterfaceC35864g0) {
                    break;
                }
            }
            interfaceC35911kMo468b = next;
        } else {
            interfaceC35911kMo468b = sealedClass.mo468b();
        }
        if (interfaceC35911kMo468b instanceof InterfaceC35864g0) {
            m147984b(sealedClass, linkedHashSet, ((InterfaceC35864g0) interfaceC35911kMo468b).mo145299t(), z11);
        }
        MemberScope memberScopeMo145416I = sealedClass.mo145416I();
        C35645f0.m144275o(memberScopeMo145416I, "sealedClass.unsubstitutedInnerClassesScope");
        m147984b(sealedClass, linkedHashSet, memberScopeMo145416I, true);
        return C35411r0.m143409z5(linkedHashSet, new a());
    }
}
