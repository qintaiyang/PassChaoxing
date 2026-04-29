package r30;

import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r30.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C39399a0 {

    /* renamed from: c */
    public static final int f143138c = 64;

    /* renamed from: a */
    public final float f143139a;

    /* renamed from: b */
    public final boolean f143140b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: r30.a0$a */
    public static class a {

        /* renamed from: a */
        public final int f143141a;

        /* renamed from: b */
        public final int f143142b;

        public boolean equals(Object obj) {
            if (obj != null && getClass() == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f143141a == aVar.f143141a && this.f143142b == aVar.f143142b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f143141a), Integer.valueOf(this.f143142b));
        }

        public String toString() {
            return "Size{width=" + this.f143141a + ", height=" + this.f143142b + '}';
        }

        public a(int i11, int i12) {
            this.f143141a = i11;
            this.f143142b = i12;
        }
    }

    public C39399a0(float f11) {
        this(f11, false);
    }

    /* renamed from: b */
    public boolean m160189b(int i11, int i12) {
        return m160188a((float) i12) == 0 || m160188a((float) i11) == 0;
    }

    /* renamed from: d */
    public a m160191d(int i11, int i12) {
        return new a(m160190c(m160188a(i11)), (int) Math.ceil(i12 / (r3 / r0)));
    }

    public C39399a0(float f11, boolean z11) {
        this.f143139a = f11;
        this.f143140b = z11;
    }

    /* renamed from: a */
    public final int m160188a(float f11) {
        return (int) Math.ceil(f11 / this.f143139a);
    }

    /* renamed from: c */
    public final int m160190c(int i11) {
        int i12;
        return (this.f143140b || (i12 = i11 % 64) == 0) ? i11 : (i11 - i12) + 64;
    }

    /* renamed from: e */
    public a m160192e(a aVar) {
        return m160191d(aVar.f143141a, aVar.f143142b);
    }
}
