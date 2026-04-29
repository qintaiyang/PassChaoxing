package kotlin.collections;

import j50.InterfaceC35063f;
import java.util.Map;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC36574n;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "MapAccessorsKt")
/* renamed from: kotlin.collections.e1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35373e1 {
    @InterfaceC35063f
    /* renamed from: a */
    public static final <V, V1 extends V> V1 m142488a(Map<? super String, ? extends V> map, Object obj, InterfaceC36574n<?> property) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(property, "property");
        return (V1) C35385i1.m142574a(map, property.getName());
    }

    @InterfaceC38925j(name = "getVar")
    @InterfaceC35063f
    /* renamed from: b */
    public static final <V, V1 extends V> V1 m142489b(Map<? super String, ? extends V> map, Object obj, InterfaceC36574n<?> property) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(property, "property");
        return (V1) C35385i1.m142574a(map, property.getName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35063f
    /* renamed from: c */
    public static final <V> void m142490c(Map<? super String, ? super V> map, Object obj, InterfaceC36574n<?> property, V v11) {
        C35645f0.m144276p(map, "<this>");
        C35645f0.m144276p(property, "property");
        map.put(property.getName(), v11);
    }
}
