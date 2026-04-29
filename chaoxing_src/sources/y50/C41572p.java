package y50;

import com.efs.sdk.memleaksdk.monitor.internal.C25571a0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41572p implements InterfaceC41574r<Double> {

    /* renamed from: a */
    public final double f150995a;

    /* renamed from: b */
    public final double f150996b;

    /* renamed from: e */
    private final boolean m168229e(double d11, double d12) {
        return d11 <= d12;
    }

    /* renamed from: a */
    public boolean m168230a(double d11) {
        return d11 >= this.f150995a && d11 < this.f150996b;
    }

    @Override // y50.InterfaceC41574r
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Double mo168126c() {
        return Double.valueOf(this.f150996b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y50.InterfaceC41574r
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m168230a(((Number) comparable).doubleValue());
    }

    @Override // y50.InterfaceC41574r
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Double getStart() {
        return Double.valueOf(this.f150995a);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41572p)) {
            return false;
        }
        if (isEmpty() && ((C41572p) obj).isEmpty()) {
            return true;
        }
        C41572p c41572p = (C41572p) obj;
        return this.f150995a == c41572p.f150995a && this.f150996b == c41572p.f150996b;
    }

    @Override // y50.InterfaceC41574r
    public boolean isEmpty() {
        return this.f150995a >= this.f150996b;
    }

    @NotNull
    public String toString() {
        return this.f150995a + "..<" + this.f150996b;
    }

    public C41572p(double d11, double d12) {
        this.f150995a = d11;
        this.f150996b = d12;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (C25571a0.m104445a(this.f150995a) * 31) + C25571a0.m104445a(this.f150996b);
    }
}
