package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCacheByClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheByClass.kt\nkotlin/reflect/jvm/internal/ClassValueCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35786e<V> extends AbstractC35770a<V> {

    /* renamed from: a */
    @NotNull
    public volatile C35787f<V> f133941a;

    public C35786e(@NotNull InterfaceC39210l<? super Class<?>, ? extends V> compute) {
        C35645f0.m144276p(compute, "compute");
        this.f133941a = new C35787f<>(compute);
    }

    @Override // kotlin.reflect.jvm.internal.AbstractC35770a
    /* renamed from: a */
    public void mo145070a() {
        this.f133941a = this.f133941a.m145113b();
    }

    @Override // kotlin.reflect.jvm.internal.AbstractC35770a
    /* renamed from: b */
    public V mo145071b(@NotNull Class<?> key) {
        C35645f0.m144276p(key, "key");
        C35787f<V> c35787f = this.f133941a;
        V v11 = (V) ((SoftReference) c35787f.get(key)).get();
        if (v11 != null) {
            return v11;
        }
        c35787f.remove(key);
        V v12 = (V) ((SoftReference) c35787f.get(key)).get();
        return v12 != null ? v12 : c35787f.f133942a.invoke(key);
    }
}
