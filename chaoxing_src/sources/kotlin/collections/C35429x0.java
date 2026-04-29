package kotlin.collections;

import j50.InterfaceC35063f;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nGroupingJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupingJVM.kt\nkotlin/collections/GroupingKt__GroupingJVMKt\n+ 2 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n143#2:53\n80#2,4:54\n85#2:59\n1#3:58\n1869#4,2:60\n*S KotlinDebug\n*F\n+ 1 GroupingJVM.kt\nkotlin/collections/GroupingKt__GroupingJVMKt\n*L\n22#1:53\n22#1:54,4\n22#1:59\n48#1:60,2\n*E\n"})
/* renamed from: kotlin.collections.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35429x0 {
    @InterfaceC35332b1(version = "1.1")
    @NotNull
    /* renamed from: a */
    public static final <T, K> Map<K, Integer> m143459a(@NotNull InterfaceC35423v0<T, ? extends K> interfaceC35423v0) {
        C35645f0.m144276p(interfaceC35423v0, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> itMo142411b = interfaceC35423v0.mo142411b();
        while (itMo142411b.hasNext()) {
            K kMo142410a = interfaceC35423v0.mo142410a(itMo142411b.next());
            Object intRef = linkedHashMap.get(kMo142410a);
            if (intRef == null && !linkedHashMap.containsKey(kMo142410a)) {
                intRef = new Ref.IntRef();
            }
            Ref.IntRef intRef2 = (Ref.IntRef) intRef;
            intRef2.element++;
            linkedHashMap.put(kMo142410a, intRef2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            C35645f0.m144274n(entry, "null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace, R of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace>");
            C35679w0.m144482m(entry).setValue(Integer.valueOf(((Ref.IntRef) entry.getValue()).element));
        }
        return C35679w0.m144480k(linkedHashMap);
    }

    @InterfaceC36762y0
    @InterfaceC35063f
    /* renamed from: b */
    public static final <K, V, R> Map<K, R> m143460b(Map<K, V> map, InterfaceC39210l<? super Map.Entry<? extends K, ? extends V>, ? extends R> f11) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(f11, "f");
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            C35645f0.m144274n(entry, "null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace, R of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace>");
            C35679w0.m144482m(entry).setValue(f11.invoke(entry));
        }
        return C35679w0.m144480k(map);
    }
}
