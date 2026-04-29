package y50;

import j50.C35072o;
import kotlin.collections.AbstractC35370d1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41569m implements Iterable<Long>, InterfaceC39452a {

    /* renamed from: d */
    @NotNull
    public static final a f150985d = new a(null);

    /* renamed from: a */
    public final long f150986a;

    /* renamed from: b */
    public final long f150987b;

    /* renamed from: c */
    public final long f150988c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y50.m$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C41569m m168220a(long j11, long j12, long j13) {
            return new C41569m(j11, j12, j13);
        }
    }

    /* renamed from: d */
    public final long m168216d() {
        return this.f150986a;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41569m)) {
            return false;
        }
        if (isEmpty() && ((C41569m) obj).isEmpty()) {
            return true;
        }
        C41569m c41569m = (C41569m) obj;
        return this.f150986a == c41569m.f150986a && this.f150987b == c41569m.f150987b && this.f150988c == c41569m.f150988c;
    }

    /* renamed from: h */
    public final long m168217h() {
        return this.f150987b;
    }

    /* renamed from: i */
    public final long m168218i() {
        return this.f150988c;
    }

    public boolean isEmpty() {
        long j11 = this.f150988c;
        long j12 = this.f150986a;
        long j13 = this.f150987b;
        return j11 > 0 ? j12 > j13 : j12 < j13;
    }

    @Override // java.lang.Iterable
    @NotNull
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC35370d1 iterator() {
        return new C41570n(this.f150986a, this.f150987b, this.f150988c);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2;
        long j11;
        if (this.f150988c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f150986a);
            sb2.append("..");
            sb2.append(this.f150987b);
            sb2.append(" step ");
            j11 = this.f150988c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f150986a);
            sb2.append(" downTo ");
            sb2.append(this.f150987b);
            sb2.append(" step ");
            j11 = -this.f150988c;
        }
        sb2.append(j11);
        return sb2.toString();
    }

    public C41569m(long j11, long j12, long j13) {
        if (j13 != 0) {
            if (j13 != Long.MIN_VALUE) {
                this.f150986a = j11;
                this.f150987b = C35072o.m139119d(j11, j12, j13);
                this.f150988c = j13;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j11 = 31;
        long j12 = this.f150986a;
        long j13 = this.f150987b;
        long j14 = j11 * (((j12 ^ (j12 >>> 32)) * j11) + (j13 ^ (j13 >>> 32)));
        long j15 = this.f150988c;
        return (int) (j14 + (j15 ^ (j15 >>> 32)));
    }
}
