package a50;

import j50.InterfaceC35063f;
import java.util.Map;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "CollectionsJDK8Kt")
/* renamed from: a50.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C0099b {
    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: a */
    public static final <K, V> V m438a(Map<? extends K, ? extends V> map, K k11, V v11) {
        C35645f0.m144276p(map, "<this>");
        return (V) map.getOrDefault(k11, v11);
    }

    @InterfaceC35332b1(version = "1.2")
    @InterfaceC35063f
    /* renamed from: b */
    public static final <K, V> boolean m439b(Map<? extends K, ? extends V> map, K k11, V v11) {
        C35645f0.m144276p(map, "<this>");
        return C35679w0.m144480k(map).remove(k11, v11);
    }
}
