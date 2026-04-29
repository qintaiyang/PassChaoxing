package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C35632j1;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36209i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFakePureImplementationsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FakePureImplementationsProvider.kt\norg/jetbrains/kotlin/load/java/FakePureImplementationsProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,38:1\n1285#2,4:39\n11335#3:43\n11670#3,3:44\n125#4:47\n152#4,3:48\n*S KotlinDebug\n*F\n+ 1 FakePureImplementationsProvider.kt\norg/jetbrains/kotlin/load/java/FakePureImplementationsProvider\n*L\n18#1:39,4\n36#1:43\n36#1:44,3\n32#1:47\n32#1:48,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36001g {

    /* renamed from: a */
    @NotNull
    public static final C36001g f134647a;

    /* renamed from: b */
    @NotNull
    public static final Map<C36202b, C36202b> f134648b;

    /* renamed from: c */
    @NotNull
    public static final Map<C36203c, C36203c> f134649c;

    static {
        C36001g c36001g = new C36001g();
        f134647a = c36001g;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f134648b = linkedHashMap;
        C36209i c36209i = C36209i.f135353a;
        c36001g.m146019c(c36209i.m147357l(), c36001g.m146017a("java.util.ArrayList", "java.util.LinkedList"));
        c36001g.m146019c(c36209i.m147359n(), c36001g.m146017a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        c36001g.m146019c(c36209i.m147358m(), c36001g.m146017a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        C36202b c36202bM147291m = C36202b.m147291m(new C36203c("java.util.function.Function"));
        C35645f0.m144275o(c36202bM147291m, "topLevel(FqName(\"java.util.function.Function\"))");
        c36001g.m146019c(c36202bM147291m, c36001g.m146017a("java.util.function.UnaryOperator"));
        C36202b c36202bM147291m2 = C36202b.m147291m(new C36203c("java.util.function.BiFunction"));
        C35645f0.m144275o(c36202bM147291m2, "topLevel(FqName(\"java.util.function.BiFunction\"))");
        c36001g.m146019c(c36202bM147291m2, c36001g.m146017a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(C35632j1.m144207a(((C36202b) entry.getKey()).m147292b(), ((C36202b) entry.getValue()).m147292b()));
        }
        f134649c = C35391k1.m142601B0(arrayList);
    }

    /* renamed from: a */
    public final List<C36202b> m146017a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(C36202b.m147291m(new C36203c(str)));
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: b */
    public final C36203c m146018b(@NotNull C36203c classFqName) {
        C35645f0.m144276p(classFqName, "classFqName");
        return f134649c.get(classFqName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final void m146019c(C36202b c36202b, List<C36202b> list) {
        Map<C36202b, C36202b> map = f134648b;
        for (Object obj : list) {
            map.put(obj, c36202b);
        }
    }
}
