package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.AbstractC35802g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35863g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nStarProjectionImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StarProjectionImpl.kt\norg/jetbrains/kotlin/types/StarProjectionImplKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,101:1\n1549#2:102\n1620#2,3:103\n1549#2:106\n1620#2,3:107\n*S KotlinDebug\n*F\n+ 1 StarProjectionImpl.kt\norg/jetbrains/kotlin/types/StarProjectionImplKt\n*L\n66#1:102\n66#1:103,3\n73#1:106\n73#1:107,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36500p0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.p0$a */
    public static final class a extends AbstractC36431a1 {

        /* renamed from: d */
        public final /* synthetic */ List<InterfaceC36526z0> f136121d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends InterfaceC36526z0> list) {
            this.f136121d = list;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36431a1
        @Nullable
        /* renamed from: k */
        public InterfaceC36437c1 mo148730k(@NotNull InterfaceC36526z0 key) {
            C35645f0.m144276p(key, "key");
            if (!this.f136121d.contains(key)) {
                return null;
            }
            InterfaceC35860f interfaceC35860fMo486c = key.mo486c();
            C35645f0.m144274n(interfaceC35860fMo486c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
            return C36482i1.m148934s((InterfaceC35967y0) interfaceC35860fMo486c);
        }
    }

    /* renamed from: a */
    public static final AbstractC36466d0 m148971a(List<? extends InterfaceC36526z0> list, List<? extends AbstractC36466d0> list2, AbstractC35802g abstractC35802g) {
        AbstractC36466d0 abstractC36466d0M148710p = TypeSubstitutor.m148701g(new a(list)).m148710p((AbstractC36466d0) C35411r0.m143185G2(list2), Variance.OUT_VARIANCE);
        if (abstractC36466d0M148710p == null) {
            abstractC36466d0M148710p = abstractC35802g.m145240y();
        }
        C35645f0.m144275o(abstractC36466d0M148710p, "typeParameters: List<Typ… ?: builtIns.defaultBound");
        return abstractC36466d0M148710p;
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC36466d0 m148972b(@NotNull InterfaceC35967y0 interfaceC35967y0) {
        C35645f0.m144276p(interfaceC35967y0, "<this>");
        InterfaceC35911k interfaceC35911kMo468b = interfaceC35967y0.mo468b();
        C35645f0.m144275o(interfaceC35911kMo468b, "this.containingDeclaration");
        if (interfaceC35911kMo468b instanceof InterfaceC35863g) {
            List<InterfaceC35967y0> parameters = ((InterfaceC35863g) interfaceC35911kMo468b).mo477q().getParameters();
            C35645f0.m144275o(parameters, "descriptor.typeConstructor.parameters");
            List<InterfaceC35967y0> list = parameters;
            ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                InterfaceC36526z0 interfaceC36526z0Mo477q = ((InterfaceC35967y0) it.next()).mo477q();
                C35645f0.m144275o(interfaceC36526z0Mo477q, "it.typeConstructor");
                arrayList.add(interfaceC36526z0Mo477q);
            }
            List<AbstractC36466d0> upperBounds = interfaceC35967y0.getUpperBounds();
            C35645f0.m144275o(upperBounds, "upperBounds");
            return m148971a(arrayList, upperBounds, DescriptorUtilsKt.m148117j(interfaceC35967y0));
        }
        if (!(interfaceC35911kMo468b instanceof InterfaceC35962w)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List<InterfaceC35967y0> typeParameters = ((InterfaceC35962w) interfaceC35911kMo468b).getTypeParameters();
        C35645f0.m144275o(typeParameters, "descriptor.typeParameters");
        List<InterfaceC35967y0> list2 = typeParameters;
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            InterfaceC36526z0 interfaceC36526z0Mo477q2 = ((InterfaceC35967y0) it2.next()).mo477q();
            C35645f0.m144275o(interfaceC36526z0Mo477q2, "it.typeConstructor");
            arrayList2.add(interfaceC36526z0Mo477q2);
        }
        List<AbstractC36466d0> upperBounds2 = interfaceC35967y0.getUpperBounds();
        C35645f0.m144275o(upperBounds2, "upperBounds");
        return m148971a(arrayList2, upperBounds2, DescriptorUtilsKt.m148117j(interfaceC35967y0));
    }
}
