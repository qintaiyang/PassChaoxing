package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.collections.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35341a1<T> implements Iterable<C35435z0<? extends T>>, InterfaceC39452a {

    /* renamed from: a */
    @NotNull
    public final InterfaceC39199a<Iterator<T>> f133391a;

    /* JADX WARN: Multi-variable type inference failed */
    public C35341a1(@NotNull InterfaceC39199a<? extends Iterator<? extends T>> iteratorFactory) {
        C35645f0.m144276p(iteratorFactory, "iteratorFactory");
        this.f133391a = iteratorFactory;
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<C35435z0<T>> iterator() {
        return new C35345b1(this.f133391a.invoke());
    }
}
