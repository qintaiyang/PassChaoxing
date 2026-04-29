package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35345b1<T> implements Iterator<C35435z0<? extends T>>, InterfaceC39452a {

    /* renamed from: a */
    @NotNull
    public final Iterator<T> f133392a;

    /* renamed from: b */
    public int f133393b;

    /* JADX WARN: Multi-variable type inference failed */
    public C35345b1(@NotNull Iterator<? extends T> iterator) {
        C35645f0.m144276p(iterator, "iterator");
        this.f133392a = iterator;
    }

    @Override // java.util.Iterator
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C35435z0<T> next() {
        int i11 = this.f133393b;
        this.f133393b = i11 + 1;
        if (i11 < 0) {
            C35381h0.m142553b0();
        }
        return new C35435z0<>(i11, this.f133392a.next());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f133392a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
