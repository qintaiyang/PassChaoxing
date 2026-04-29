package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35384i0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36431a1;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nmappingUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 mappingUtil.kt\norg/jetbrains/kotlin/builtins/jvm/MappingUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,24:1\n1549#2:25\n1620#2,3:26\n1549#2:29\n1620#2,3:30\n*S KotlinDebug\n*F\n+ 1 mappingUtil.kt\norg/jetbrains/kotlin/builtins/jvm/MappingUtilKt\n*L\n20#1:25\n20#1:26,3\n21#1:29\n21#1:30,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35824i {
    @NotNull
    /* renamed from: a */
    public static final AbstractC36431a1 m145346a(@NotNull InterfaceC35854d from, @NotNull InterfaceC35854d to2) {
        C35645f0.m144276p(from, "from");
        C35645f0.m144276p(to2, "to");
        from.mo482v().size();
        to2.mo482v().size();
        AbstractC36431a1.a aVar = AbstractC36431a1.f136040c;
        List<InterfaceC35967y0> listMo482v = from.mo482v();
        C35645f0.m144275o(listMo482v, "from.declaredTypeParameters");
        List<InterfaceC35967y0> list = listMo482v;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC35967y0) it.next()).mo477q());
        }
        List<InterfaceC35967y0> listMo482v2 = to2.mo482v();
        C35645f0.m144275o(listMo482v2, "to.declaredTypeParameters");
        List<InterfaceC35967y0> list2 = listMo482v2;
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            AbstractC36484j0 abstractC36484j0Mo145407u = ((InterfaceC35967y0) it2.next()).mo145407u();
            C35645f0.m144275o(abstractC36484j0Mo145407u, "it.defaultType");
            arrayList2.add(TypeUtilsKt.m149006a(abstractC36484j0Mo145407u));
        }
        return AbstractC36431a1.a.m148731e(aVar, C35391k1.m142601B0(C35411r0.m143358o6(arrayList, arrayList2)), false, 2, null);
    }
}
