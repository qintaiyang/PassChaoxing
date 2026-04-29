package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.C35384i0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36431a1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36491l1;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC36437c1;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nNewCapturedType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewCapturedType.kt\norg/jetbrains/kotlin/types/checker/NewCapturedTypeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,290:1\n1#2:291\n1#2:310\n1655#3,8:292\n1603#3,9:300\n1855#3:309\n1856#3:311\n1612#3:312\n1726#3,3:313\n1549#3:316\n1620#3,3:317\n1620#3,3:320\n1549#3:323\n1620#3,3:324\n*S KotlinDebug\n*F\n+ 1 NewCapturedType.kt\norg/jetbrains/kotlin/types/checker/NewCapturedTypeKt\n*L\n122#1:310\n117#1:292,8\n122#1:300,9\n122#1:309\n122#1:311\n122#1:312\n154#1:313,3\n156#1:316\n156#1:317,3\n176#1:320,3\n81#1:323\n81#1:324,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36451i {
    @Nullable
    /* renamed from: b */
    public static final AbstractC36484j0 m148858b(@NotNull AbstractC36484j0 type, @NotNull CaptureStatus status) {
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(status, "status");
        List<InterfaceC36437c1> listM148857a = m148857a(type, status);
        if (listM148857a != null) {
            return m148859c(type, listM148857a);
        }
        return null;
    }

    /* renamed from: a */
    public static final List<InterfaceC36437c1> m148857a(AbstractC36491l1 abstractC36491l1, CaptureStatus captureStatus) {
        AbstractC36491l1 abstractC36491l1Mo148888M0;
        if (abstractC36491l1.mo148011H0().size() != abstractC36491l1.mo148013J0().getParameters().size()) {
            return null;
        }
        List<InterfaceC36437c1> listMo148011H0 = abstractC36491l1.mo148011H0();
        List<InterfaceC36437c1> list = listMo148011H0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((InterfaceC36437c1) it.next()).mo148664c() != Variance.INVARIANT) {
                    List<InterfaceC35967y0> parameters = abstractC36491l1.mo148013J0().getParameters();
                    C35645f0.m144275o(parameters, "type.constructor.parameters");
                    List<Pair> listM143358o6 = C35411r0.m143358o6(list, parameters);
                    ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM143358o6, 10));
                    for (Pair pair : listM143358o6) {
                        InterfaceC36437c1 interfaceC36437c1M149006a = (InterfaceC36437c1) pair.component1();
                        InterfaceC35967y0 parameter = (InterfaceC35967y0) pair.component2();
                        if (interfaceC36437c1M149006a.mo148664c() != Variance.INVARIANT) {
                            if (!interfaceC36437c1M149006a.mo148663b() && interfaceC36437c1M149006a.mo148664c() == Variance.IN_VARIANCE) {
                                abstractC36491l1Mo148888M0 = interfaceC36437c1M149006a.getType().mo148888M0();
                            } else {
                                abstractC36491l1Mo148888M0 = null;
                            }
                            C35645f0.m144275o(parameter, "parameter");
                            interfaceC36437c1M149006a = TypeUtilsKt.m149006a(new C36450h(captureStatus, abstractC36491l1Mo148888M0, interfaceC36437c1M149006a, parameter));
                        }
                        arrayList.add(interfaceC36437c1M149006a);
                    }
                    TypeSubstitutor typeSubstitutorM148896c = AbstractC36431a1.f136040c.m148733b(abstractC36491l1.mo148013J0(), arrayList).m148896c();
                    int size = listMo148011H0.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        InterfaceC36437c1 interfaceC36437c1 = listMo148011H0.get(i11);
                        InterfaceC36437c1 interfaceC36437c12 = (InterfaceC36437c1) arrayList.get(i11);
                        if (interfaceC36437c1.mo148664c() != Variance.INVARIANT) {
                            List<AbstractC36466d0> upperBounds = abstractC36491l1.mo148013J0().getParameters().get(i11).getUpperBounds();
                            C35645f0.m144275o(upperBounds, "type.constructor.parameters[index].upperBounds");
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it2 = upperBounds.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(KotlinTypePreparator.C36438a.f136049a.mo148751a(typeSubstitutorM148896c.m148709n((AbstractC36466d0) it2.next(), Variance.INVARIANT).mo148888M0()));
                            }
                            if (!interfaceC36437c1.mo148663b() && interfaceC36437c1.mo148664c() == Variance.OUT_VARIANCE) {
                                arrayList2.add(KotlinTypePreparator.C36438a.f136049a.mo148751a(interfaceC36437c1.getType().mo148888M0()));
                            }
                            AbstractC36466d0 type = interfaceC36437c12.getType();
                            C35645f0.m144274n(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                            ((C36450h) type).mo148013J0().m148757h(arrayList2);
                        }
                    }
                    return arrayList;
                }
            }
        }
        return null;
    }

    /* renamed from: c */
    public static final AbstractC36484j0 m148859c(AbstractC36491l1 abstractC36491l1, List<? extends InterfaceC36437c1> list) {
        return KotlinTypeFactory.m148650l(abstractC36491l1.mo148012I0(), abstractC36491l1.mo148013J0(), list, abstractC36491l1.mo146399K0(), null, 16, null);
    }
}
