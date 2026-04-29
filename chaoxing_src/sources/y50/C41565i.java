package y50;

import java.lang.Comparable;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y50.InterfaceC41563g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41565i<T extends Comparable<? super T>> implements InterfaceC41563g<T> {

    /* renamed from: a */
    @NotNull
    public final T f150973a;

    /* renamed from: b */
    @NotNull
    public final T f150974b;

    public C41565i(@NotNull T start, @NotNull T endInclusive) {
        C35645f0.m144276p(start, "start");
        C35645f0.m144276p(endInclusive, "endInclusive");
        this.f150973a = start;
        this.f150974b = endInclusive;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41565i)) {
            return false;
        }
        if (isEmpty() && ((C41565i) obj).isEmpty()) {
            return true;
        }
        C41565i c41565i = (C41565i) obj;
        return C35645f0.m144267g(getStart(), c41565i.getStart()) && C35645f0.m144267g(getEndInclusive(), c41565i.getEndInclusive());
    }

    @Override // y50.InterfaceC41563g
    @NotNull
    public T getEndInclusive() {
        return this.f150974b;
    }

    @Override // y50.InterfaceC41563g
    @NotNull
    public T getStart() {
        return this.f150973a;
    }

    @NotNull
    public String toString() {
        return getStart() + ".." + getEndInclusive();
    }

    @Override // y50.InterfaceC41563g
    public boolean contains(@NotNull T t11) {
        return InterfaceC41563g.a.m168201a(this, t11);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (getStart().hashCode() * 31) + getEndInclusive().hashCode();
    }

    @Override // y50.InterfaceC41563g
    public boolean isEmpty() {
        return InterfaceC41563g.a.m168202b(this);
    }
}
