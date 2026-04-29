package y50;

import j50.C35077t;
import java.util.Iterator;
import kotlin.C36760x1;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.5")
/* renamed from: y50.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41581y implements Iterable<C36760x1>, InterfaceC39452a {

    /* renamed from: d */
    @NotNull
    public static final a f151009d = new a(null);

    /* renamed from: a */
    public final long f151010a;

    /* renamed from: b */
    public final long f151011b;

    /* renamed from: c */
    public final long f151012c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y50.y$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C41581y m168418a(long j11, long j12, long j13) {
            return new C41581y(j11, j12, j13, null);
        }
    }

    public /* synthetic */ C41581y(long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12, j13);
    }

    public C41581y(long j11, long j12, long j13) {
        if (j13 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j13 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.f151010a = j11;
        this.f151011b = C35077t.m139125c(j11, j12, j13);
        this.f151012c = j13;
    }

    /* renamed from: d */
    public final long m168415d() {
        return this.f151010a;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41581y)) {
            return false;
        }
        if (isEmpty() && ((C41581y) obj).isEmpty()) {
            return true;
        }
        C41581y c41581y = (C41581y) obj;
        return this.f151010a == c41581y.f151010a && this.f151011b == c41581y.f151011b && this.f151012c == c41581y.f151012c;
    }

    /* renamed from: h */
    public final long m168416h() {
        return this.f151011b;
    }

    /* renamed from: i */
    public final long m168417i() {
        return this.f151012c;
    }

    public boolean isEmpty() {
        long j11 = this.f151012c;
        int iCompare = Long.compare(this.f151010a ^ Long.MIN_VALUE, this.f151011b ^ Long.MIN_VALUE);
        return j11 > 0 ? iCompare > 0 : iCompare < 0;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<C36760x1> iterator() {
        return new C41582z(this.f151010a, this.f151011b, this.f151012c, null);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2;
        long j11;
        if (this.f151012c > 0) {
            sb2 = new StringBuilder();
            sb2.append((Object) C36760x1.m150959l0(this.f151010a));
            sb2.append("..");
            sb2.append((Object) C36760x1.m150959l0(this.f151011b));
            sb2.append(" step ");
            j11 = this.f151012c;
        } else {
            sb2 = new StringBuilder();
            sb2.append((Object) C36760x1.m150959l0(this.f151010a));
            sb2.append(" downTo ");
            sb2.append((Object) C36760x1.m150959l0(this.f151011b));
            sb2.append(" step ");
            j11 = -this.f151012c;
        }
        sb2.append(j11);
        return sb2.toString();
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j11 = this.f151010a;
        int iM150955j = ((int) C36760x1.m150955j(j11 ^ C36760x1.m150955j(j11 >>> 32))) * 31;
        long j12 = this.f151011b;
        int iM150955j2 = (iM150955j + ((int) C36760x1.m150955j(j12 ^ C36760x1.m150955j(j12 >>> 32)))) * 31;
        long j13 = this.f151012c;
        return iM150955j2 + ((int) (j13 ^ (j13 >>> 32)));
    }
}
