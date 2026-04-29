package kotlin.reflect.jvm.internal;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCacheByClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheByClass.kt\nkotlin/reflect/jvm/internal/ConcurrentHashMapCache\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n73#2,2:97\n1#3:99\n*S KotlinDebug\n*F\n+ 1 CacheByClass.kt\nkotlin/reflect/jvm/internal/ConcurrentHashMapCache\n*L\n90#1:97,2\n90#1:99\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35788g<V> extends AbstractC35770a<V> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC39210l<Class<?>, V> f133943a;

    /* renamed from: b */
    @NotNull
    public final ConcurrentHashMap<Class<?>, V> f133944b;

    /* JADX WARN: Multi-variable type inference failed */
    public C35788g(@NotNull InterfaceC39210l<? super Class<?>, ? extends V> compute) {
        C35645f0.m144276p(compute, "compute");
        this.f133943a = compute;
        this.f133944b = new ConcurrentHashMap<>();
    }

    @Override // kotlin.reflect.jvm.internal.AbstractC35770a
    /* renamed from: a */
    public void mo145070a() {
        this.f133944b.clear();
    }

    @Override // kotlin.reflect.jvm.internal.AbstractC35770a
    /* renamed from: b */
    public V mo145071b(@NotNull Class<?> key) {
        C35645f0.m144276p(key, "key");
        ConcurrentHashMap<Class<?>, V> concurrentHashMap = this.f133944b;
        V v11 = (V) concurrentHashMap.get(key);
        if (v11 != null) {
            return v11;
        }
        V vInvoke = this.f133943a.invoke(key);
        V v12 = (V) concurrentHashMap.putIfAbsent(key, vInvoke);
        return v12 == null ? vInvoke : v12;
    }
}
