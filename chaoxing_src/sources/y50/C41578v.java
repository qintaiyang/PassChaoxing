package y50;

import j50.C35077t;
import java.util.Iterator;
import kotlin.C36649t1;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.5")
/* renamed from: y50.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41578v implements Iterable<C36649t1>, InterfaceC39452a {

    /* renamed from: d */
    @NotNull
    public static final a f150999d = new a(null);

    /* renamed from: a */
    public final int f151000a;

    /* renamed from: b */
    public final int f151001b;

    /* renamed from: c */
    public final int f151002c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y50.v$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C41578v m168406a(int i11, int i12, int i13) {
            return new C41578v(i11, i12, i13, null);
        }
    }

    public /* synthetic */ C41578v(int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13);
    }

    public C41578v(int i11, int i12, int i13) {
        if (i13 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i13 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f151000a = i11;
        this.f151001b = C35077t.m139126d(i11, i12, i13);
        this.f151002c = i13;
    }

    /* renamed from: d */
    public final int m168403d() {
        return this.f151000a;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41578v)) {
            return false;
        }
        if (isEmpty() && ((C41578v) obj).isEmpty()) {
            return true;
        }
        C41578v c41578v = (C41578v) obj;
        return this.f151000a == c41578v.f151000a && this.f151001b == c41578v.f151001b && this.f151002c == c41578v.f151002c;
    }

    /* renamed from: h */
    public final int m168404h() {
        return this.f151001b;
    }

    /* renamed from: i */
    public final int m168405i() {
        return this.f151002c;
    }

    public boolean isEmpty() {
        return this.f151002c > 0 ? Integer.compare(this.f151000a ^ Integer.MIN_VALUE, this.f151001b ^ Integer.MIN_VALUE) > 0 : Integer.compare(this.f151000a ^ Integer.MIN_VALUE, this.f151001b ^ Integer.MIN_VALUE) < 0;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<C36649t1> iterator() {
        return new C41579w(this.f151000a, this.f151001b, this.f151002c, null);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2;
        int i11;
        if (this.f151002c > 0) {
            sb2 = new StringBuilder();
            sb2.append((Object) C36649t1.m149671l0(this.f151000a));
            sb2.append("..");
            sb2.append((Object) C36649t1.m149671l0(this.f151001b));
            sb2.append(" step ");
            i11 = this.f151002c;
        } else {
            sb2 = new StringBuilder();
            sb2.append((Object) C36649t1.m149671l0(this.f151000a));
            sb2.append(" downTo ");
            sb2.append((Object) C36649t1.m149671l0(this.f151001b));
            sb2.append(" step ");
            i11 = -this.f151002c;
        }
        sb2.append(i11);
        return sb2.toString();
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f151000a * 31) + this.f151001b) * 31) + this.f151002c;
    }
}
