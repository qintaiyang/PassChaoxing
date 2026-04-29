package kotlinx.coroutines.internal;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.InterfaceC36799c3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.internal.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37075v0<T> implements InterfaceC36799c3<T> {

    /* renamed from: a */
    public final T f137230a;

    /* renamed from: b */
    @NotNull
    public final ThreadLocal<T> f137231b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC35450i.c<?> f137232c;

    @Override // kotlin.coroutines.InterfaceC35450i.b
    @NotNull
    public InterfaceC35450i.c<?> getKey() {
        return this.f137232c;
    }

    @Override // kotlinx.coroutines.InterfaceC36799c3
    /* renamed from: i0 */
    public T mo151171i0(@NotNull InterfaceC35450i interfaceC35450i) {
        T t11 = this.f137231b.get();
        this.f137231b.set(this.f137230a);
        return t11;
    }

    @Override // kotlinx.coroutines.InterfaceC36799c3
    /* renamed from: p */
    public void mo151172p(@NotNull InterfaceC35450i interfaceC35450i, T t11) {
        this.f137231b.set(t11);
    }

    @NotNull
    public String toString() {
        return "ThreadLocal(value=" + this.f137230a + ", threadLocal = " + this.f137231b + ')';
    }

    public C37075v0(T t11, @NotNull ThreadLocal<T> threadLocal) {
        this.f137230a = t11;
        this.f137231b = threadLocal;
        this.f137232c = new C37077w0(threadLocal);
    }

    @Override // kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    public <R> R fold(R r11, @NotNull InterfaceC39214p<? super R, ? super InterfaceC35450i.b, ? extends R> interfaceC39214p) {
        return (R) InterfaceC36799c3.a.m151173a(this, r11, interfaceC39214p);
    }

    @Override // kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    @Nullable
    public <E extends InterfaceC35450i.b> E get(@NotNull InterfaceC35450i.c<E> cVar) {
        if (C35645f0.m144267g(getKey(), cVar)) {
            C35645f0.m144274n(this, "null cannot be cast to non-null type E of kotlinx.coroutines.internal.ThreadLocalElement.get");
            return this;
        }
        return null;
    }

    @Override // kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    @NotNull
    public InterfaceC35450i minusKey(@NotNull InterfaceC35450i.c<?> cVar) {
        if (C35645f0.m144267g(getKey(), cVar)) {
            return EmptyCoroutineContext.INSTANCE;
        }
        return this;
    }

    @Override // kotlin.coroutines.InterfaceC35450i
    @NotNull
    public InterfaceC35450i plus(@NotNull InterfaceC35450i interfaceC35450i) {
        return InterfaceC36799c3.a.m151176d(this, interfaceC35450i);
    }
}
