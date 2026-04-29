package kotlin.collections;

import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMapWithDefault.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MapsKt__MapWithDefaultKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,111:1\n348#2,6:112\n*S KotlinDebug\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MapsKt__MapWithDefaultKt\n*L\n24#1:112,6\n*E\n"})
/* renamed from: kotlin.collections.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35385i1 {
    @InterfaceC36762y0
    @InterfaceC38925j(name = "getOrImplicitDefaultNullable")
    /* renamed from: a */
    public static final <K, V> V m142574a(@NotNull Map<K, ? extends V> map, K k11) {
        C35645f0.m144276p(map, "<this>");
        if (map instanceof InterfaceC35376f1) {
            return (V) ((InterfaceC35376f1) map).mo142505f(k11);
        }
        V v11 = map.get(k11);
        if (v11 != null || map.containsKey(k11)) {
            return v11;
        }
        throw new NoSuchElementException("Key " + k11 + " is missing in the map.");
    }

    @NotNull
    /* renamed from: b */
    public static final <K, V> Map<K, V> m142575b(@NotNull Map<K, ? extends V> map, @NotNull InterfaceC39210l<? super K, ? extends V> defaultValue) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return map instanceof InterfaceC35376f1 ? m142575b(((InterfaceC35376f1) map).mo142504e(), defaultValue) : new C35379g1(map, defaultValue);
    }

    @InterfaceC38925j(name = "withDefaultMutable")
    @NotNull
    /* renamed from: c */
    public static final <K, V> Map<K, V> m142576c(@NotNull Map<K, V> map, @NotNull InterfaceC39210l<? super K, ? extends V> defaultValue) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(defaultValue, "defaultValue");
        return map instanceof InterfaceC35403o1 ? m142576c(((InterfaceC35403o1) map).mo142504e(), defaultValue) : new C35406p1(map, defaultValue);
    }
}
