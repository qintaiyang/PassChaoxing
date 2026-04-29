package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35787f<V> extends ClassValue<SoftReference<V>> {

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public final InterfaceC39210l<Class<?>, V> f133942a;

    /* JADX WARN: Multi-variable type inference failed */
    public C35787f(@NotNull InterfaceC39210l<? super Class<?>, ? extends V> compute) {
        C35645f0.m144276p(compute, "compute");
        this.f133942a = compute;
    }

    @Override // java.lang.ClassValue
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SoftReference<V> computeValue(@NotNull Class<?> type) {
        C35645f0.m144276p(type, "type");
        return new SoftReference<>(this.f133942a.invoke(type));
    }

    @NotNull
    /* renamed from: b */
    public final C35787f<V> m145113b() {
        return new C35787f<>(this.f133942a);
    }
}
