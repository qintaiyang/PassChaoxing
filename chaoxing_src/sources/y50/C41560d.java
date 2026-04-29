package y50;

import com.efs.sdk.memleaksdk.monitor.internal.C25571a0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41560d implements InterfaceC41562f<Double> {

    /* renamed from: a */
    public final double f150967a;

    /* renamed from: b */
    public final double f150968b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y50.InterfaceC41562f
    /* renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo168190a(Comparable comparable, Comparable comparable2) {
        return m168194e(((Number) comparable).doubleValue(), ((Number) comparable2).doubleValue());
    }

    /* renamed from: b */
    public boolean m168191b(double d11) {
        return d11 >= this.f150967a && d11 <= this.f150968b;
    }

    @Override // y50.InterfaceC41563g
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Double getEndInclusive() {
        return Double.valueOf(this.f150968b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y50.InterfaceC41562f, y50.InterfaceC41563g
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m168191b(((Number) comparable).doubleValue());
    }

    @Override // y50.InterfaceC41563g
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Double getStart() {
        return Double.valueOf(this.f150967a);
    }

    /* renamed from: e */
    public boolean m168194e(double d11, double d12) {
        return d11 <= d12;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41560d)) {
            return false;
        }
        if (isEmpty() && ((C41560d) obj).isEmpty()) {
            return true;
        }
        C41560d c41560d = (C41560d) obj;
        return this.f150967a == c41560d.f150967a && this.f150968b == c41560d.f150968b;
    }

    @Override // y50.InterfaceC41562f, y50.InterfaceC41563g
    public boolean isEmpty() {
        return this.f150967a > this.f150968b;
    }

    @NotNull
    public String toString() {
        return this.f150967a + ".." + this.f150968b;
    }

    public C41560d(double d11, double d12) {
        this.f150967a = d11;
        this.f150968b = d12;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (C25571a0.m104445a(this.f150967a) * 31) + C25571a0.m104445a(this.f150968b);
    }
}
