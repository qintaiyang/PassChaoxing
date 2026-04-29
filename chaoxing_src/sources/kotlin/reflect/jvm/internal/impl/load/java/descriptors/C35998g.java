package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35850b1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nutil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 util.kt\norg/jetbrains/kotlin/load/java/descriptors/UtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n1549#2:69\n1620#2,3:70\n*S KotlinDebug\n*F\n+ 1 util.kt\norg/jetbrains/kotlin/load/java/descriptors/UtilKt\n*L\n40#1:69\n40#1:70,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.descriptors.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35998g {
    @NotNull
    /* renamed from: a */
    public static final List<InterfaceC35850b1> m146009a(@NotNull Collection<? extends AbstractC36466d0> newValueParameterTypes, @NotNull Collection<? extends InterfaceC35850b1> oldValueParameters, @NotNull InterfaceC35834a interfaceC35834a) {
        C35645f0.m144276p(newValueParameterTypes, "newValueParameterTypes");
        C35645f0.m144276p(oldValueParameters, "oldValueParameters");
        InterfaceC35834a newOwner = interfaceC35834a;
        C35645f0.m144276p(newOwner, "newOwner");
        newValueParameterTypes.size();
        oldValueParameters.size();
        List<Pair> listM143358o6 = C35411r0.m143358o6(newValueParameterTypes, oldValueParameters);
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM143358o6, 10));
        for (Pair pair : listM143358o6) {
            AbstractC36466d0 abstractC36466d0 = (AbstractC36466d0) pair.component1();
            InterfaceC35850b1 interfaceC35850b1 = (InterfaceC35850b1) pair.component2();
            int index = interfaceC35850b1.getIndex();
            InterfaceC35844e annotations = interfaceC35850b1.getAnnotations();
            C36206f name = interfaceC35850b1.getName();
            C35645f0.m144275o(name, "oldParameter.name");
            boolean zMo145411S = interfaceC35850b1.mo145411S();
            boolean zMo145413x0 = interfaceC35850b1.mo145413x0();
            boolean zMo145412v0 = interfaceC35850b1.mo145412v0();
            AbstractC36466d0 abstractC36466d0M145226k = interfaceC35850b1.mo145409A0() != null ? DescriptorUtilsKt.m148123p(newOwner).mo145426s().m145226k(abstractC36466d0) : null;
            InterfaceC35957t0 source = interfaceC35850b1.getSource();
            C35645f0.m144275o(source, "oldParameter.source");
            arrayList.add(new ValueParameterDescriptorImpl(newOwner, null, index, annotations, name, abstractC36466d0, zMo145411S, zMo145413x0, zMo145412v0, abstractC36466d0M145226k, source));
            newOwner = interfaceC35834a;
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: b */
    public static final LazyJavaStaticClassScope m146010b(@NotNull InterfaceC35854d interfaceC35854d) {
        C35645f0.m144276p(interfaceC35854d, "<this>");
        InterfaceC35854d interfaceC35854dM148127t = DescriptorUtilsKt.m148127t(interfaceC35854d);
        if (interfaceC35854dM148127t == null) {
            return null;
        }
        MemberScope memberScopeMo480s0 = interfaceC35854dM148127t.mo480s0();
        LazyJavaStaticClassScope lazyJavaStaticClassScope = memberScopeMo480s0 instanceof LazyJavaStaticClassScope ? (LazyJavaStaticClassScope) memberScopeMo480s0 : null;
        return lazyJavaStaticClassScope == null ? m146010b(interfaceC35854dM148127t) : lazyJavaStaticClassScope;
    }
}
