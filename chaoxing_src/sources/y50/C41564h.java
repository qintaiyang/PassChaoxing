package y50;

import java.lang.Comparable;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y50.InterfaceC41574r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41564h<T extends Comparable<? super T>> implements InterfaceC41574r<T> {

    /* renamed from: a */
    @NotNull
    public final T f150971a;

    /* renamed from: b */
    @NotNull
    public final T f150972b;

    public C41564h(@NotNull T start, @NotNull T endExclusive) {
        C35645f0.m144276p(start, "start");
        C35645f0.m144276p(endExclusive, "endExclusive");
        this.f150971a = start;
        this.f150972b = endExclusive;
    }

    @Override // y50.InterfaceC41574r
    @NotNull
    /* renamed from: c */
    public T mo168126c() {
        return this.f150972b;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41564h)) {
            return false;
        }
        if (isEmpty() && ((C41564h) obj).isEmpty()) {
            return true;
        }
        C41564h c41564h = (C41564h) obj;
        return C35645f0.m144267g(getStart(), c41564h.getStart()) && C35645f0.m144267g(mo168126c(), c41564h.mo168126c());
    }

    @Override // y50.InterfaceC41574r
    @NotNull
    public T getStart() {
        return this.f150971a;
    }

    @NotNull
    public String toString() {
        return getStart() + "..<" + mo168126c();
    }

    @Override // y50.InterfaceC41574r
    public boolean contains(@NotNull T t11) {
        return InterfaceC41574r.a.m168237a(this, t11);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (getStart().hashCode() * 31) + mo168126c().hashCode();
    }

    @Override // y50.InterfaceC41574r
    public boolean isEmpty() {
        return InterfaceC41574r.a.m168238b(this);
    }
}
