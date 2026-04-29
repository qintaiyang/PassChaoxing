package y50;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41573q implements InterfaceC41574r<Float> {

    /* renamed from: a */
    public final float f150997a;

    /* renamed from: b */
    public final float f150998b;

    /* renamed from: e */
    private final boolean m168233e(float f11, float f12) {
        return f11 <= f12;
    }

    /* renamed from: a */
    public boolean m168234a(float f11) {
        return f11 >= this.f150997a && f11 < this.f150998b;
    }

    @Override // y50.InterfaceC41574r
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float mo168126c() {
        return Float.valueOf(this.f150998b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y50.InterfaceC41574r
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m168234a(((Number) comparable).floatValue());
    }

    @Override // y50.InterfaceC41574r
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Float getStart() {
        return Float.valueOf(this.f150997a);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41573q)) {
            return false;
        }
        if (isEmpty() && ((C41573q) obj).isEmpty()) {
            return true;
        }
        C41573q c41573q = (C41573q) obj;
        return this.f150997a == c41573q.f150997a && this.f150998b == c41573q.f150998b;
    }

    @Override // y50.InterfaceC41574r
    public boolean isEmpty() {
        return this.f150997a >= this.f150998b;
    }

    @NotNull
    public String toString() {
        return this.f150997a + "..<" + this.f150998b;
    }

    public C41573q(float f11, float f12) {
        this.f150997a = f11;
        this.f150998b = f12;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (Float.floatToIntBits(this.f150997a) * 31) + Float.floatToIntBits(this.f150998b);
    }
}
