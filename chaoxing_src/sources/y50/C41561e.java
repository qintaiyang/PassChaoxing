package y50;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C41561e implements InterfaceC41562f<Float> {

    /* renamed from: a */
    public final float f150969a;

    /* renamed from: b */
    public final float f150970b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y50.InterfaceC41562f
    /* renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo168190a(Comparable comparable, Comparable comparable2) {
        return m168198e(((Number) comparable).floatValue(), ((Number) comparable2).floatValue());
    }

    /* renamed from: b */
    public boolean m168195b(float f11) {
        return f11 >= this.f150969a && f11 <= this.f150970b;
    }

    @Override // y50.InterfaceC41563g
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Float getEndInclusive() {
        return Float.valueOf(this.f150970b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y50.InterfaceC41562f, y50.InterfaceC41563g
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m168195b(((Number) comparable).floatValue());
    }

    @Override // y50.InterfaceC41563g
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Float getStart() {
        return Float.valueOf(this.f150969a);
    }

    /* renamed from: e */
    public boolean m168198e(float f11, float f12) {
        return f11 <= f12;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41561e)) {
            return false;
        }
        if (isEmpty() && ((C41561e) obj).isEmpty()) {
            return true;
        }
        C41561e c41561e = (C41561e) obj;
        return this.f150969a == c41561e.f150969a && this.f150970b == c41561e.f150970b;
    }

    @Override // y50.InterfaceC41562f, y50.InterfaceC41563g
    public boolean isEmpty() {
        return this.f150969a > this.f150970b;
    }

    @NotNull
    public String toString() {
        return this.f150969a + ".." + this.f150970b;
    }

    public C41561e(float f11, float f12) {
        this.f150969a = f11;
        this.f150970b = f12;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (Float.floatToIntBits(this.f150969a) * 31) + Float.floatToIntBits(this.f150970b);
    }
}
