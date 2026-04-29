package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.collections.C35388j1;
import kotlin.collections.C35391k1;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.builtins.C35803h;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36204d;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import p865pv.C39136a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nBuiltinSpecialProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltinSpecialProperties.kt\norg/jetbrains/kotlin/load/java/BuiltinSpecialProperties\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,42:1\n1549#2:43\n1620#2,3:44\n1490#2:47\n1520#2,3:48\n1523#2,3:58\n1238#2,4:63\n1549#2:67\n1620#2,3:68\n361#3,7:51\n442#3:61\n392#3:62\n*S KotlinDebug\n*F\n+ 1 BuiltinSpecialProperties.kt\norg/jetbrains/kotlin/load/java/BuiltinSpecialProperties\n*L\n27#1:43\n27#1:44,3\n28#1:47\n28#1:48,3\n28#1:58,3\n29#1:63,4\n34#1:67\n34#1:68,3\n28#1:51,7\n29#1:61\n29#1:62\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35983c {

    /* renamed from: a */
    @NotNull
    public static final C35983c f134593a = new C35983c();

    /* renamed from: b */
    @NotNull
    public static final Map<C36203c, C36206f> f134594b;

    /* renamed from: c */
    @NotNull
    public static final Map<C36206f, List<C36206f>> f134595c;

    /* renamed from: d */
    @NotNull
    public static final Set<C36203c> f134596d;

    /* renamed from: e */
    @NotNull
    public static final Set<C36206f> f134597e;

    static {
        C36204d c36204d = C35803h.a.f134089s;
        Pair pairM144207a = C35632j1.m144207a(C35989d.m145995d(c36204d, "name"), C36206f.m147335h("name"));
        Pair pairM144207a2 = C35632j1.m144207a(C35989d.m145995d(c36204d, "ordinal"), C36206f.m147335h("ordinal"));
        Pair pairM144207a3 = C35632j1.m144207a(C35989d.m145994c(C35803h.a.f134048V, "size"), C36206f.m147335h("size"));
        C36203c c36203c = C35803h.a.f134052Z;
        Map<C36203c, C36206f> mapM142631W = C35391k1.m142631W(pairM144207a, pairM144207a2, pairM144207a3, C35632j1.m144207a(C35989d.m145994c(c36203c, "size"), C36206f.m147335h("size")), C35632j1.m144207a(C35989d.m145995d(C35803h.a.f134065g, C39136a.f142301d), C36206f.m147335h(C39136a.f142301d)), C35632j1.m144207a(C35989d.m145994c(c36203c, "keys"), C36206f.m147335h("keySet")), C35632j1.m144207a(C35989d.m145994c(c36203c, "values"), C36206f.m147335h("values")), C35632j1.m144207a(C35989d.m145994c(c36203c, "entries"), C36206f.m147335h("entrySet")));
        f134594b = mapM142631W;
        Set<Map.Entry<C36203c, C36206f>> setEntrySet = mapM142631W.entrySet();
        ArrayList<Pair> arrayList = new ArrayList(C35384i0.m142570d0(setEntrySet, 10));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            arrayList.add(new Pair(((C36203c) entry.getKey()).m147308g(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair : arrayList) {
            C36206f c36206f = (C36206f) pair.getSecond();
            Object arrayList2 = linkedHashMap.get(c36206f);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(c36206f, arrayList2);
            }
            ((List) arrayList2).add((C36206f) pair.getFirst());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C35388j1.m142584j(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), C35411r0.m143304e2((Iterable) entry2.getValue()));
        }
        f134595c = linkedHashMap2;
        Set<C36203c> setKeySet = f134594b.keySet();
        f134596d = setKeySet;
        ArrayList arrayList3 = new ArrayList(C35384i0.m142570d0(setKeySet, 10));
        Iterator<T> it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((C36203c) it2.next()).m147308g());
        }
        f134597e = C35411r0.m143313f6(arrayList3);
    }

    @NotNull
    /* renamed from: a */
    public final Map<C36203c, C36206f> m145950a() {
        return f134594b;
    }

    @NotNull
    /* renamed from: b */
    public final List<C36206f> m145951b(@NotNull C36206f name1) {
        C35645f0.m144276p(name1, "name1");
        List<C36206f> list = f134595c.get(name1);
        return list == null ? C35381h0.m142535J() : list;
    }

    @NotNull
    /* renamed from: c */
    public final Set<C36203c> m145952c() {
        return f134596d;
    }

    @NotNull
    /* renamed from: d */
    public final Set<C36206f> m145953d() {
        return f134597e;
    }
}
