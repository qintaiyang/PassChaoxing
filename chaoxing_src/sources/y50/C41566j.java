package y50;

import j50.C35072o;
import kotlin.collections.AbstractC35366c1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41566j implements Iterable<Integer>, InterfaceC39452a {

    /* renamed from: d */
    @NotNull
    public static final a f150975d = new a(null);

    /* renamed from: a */
    public final int f150976a;

    /* renamed from: b */
    public final int f150977b;

    /* renamed from: c */
    public final int f150978c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y50.j$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C41566j m168207a(int i11, int i12, int i13) {
            return new C41566j(i11, i12, i13);
        }
    }

    /* renamed from: d */
    public final int m168203d() {
        return this.f150976a;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41566j)) {
            return false;
        }
        if (isEmpty() && ((C41566j) obj).isEmpty()) {
            return true;
        }
        C41566j c41566j = (C41566j) obj;
        return this.f150976a == c41566j.f150976a && this.f150977b == c41566j.f150977b && this.f150978c == c41566j.f150978c;
    }

    /* renamed from: h */
    public final int m168204h() {
        return this.f150977b;
    }

    /* renamed from: i */
    public final int m168205i() {
        return this.f150978c;
    }

    public boolean isEmpty() {
        return this.f150978c > 0 ? this.f150976a > this.f150977b : this.f150976a < this.f150977b;
    }

    @Override // java.lang.Iterable
    @NotNull
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC35366c1 iterator() {
        return new C41567k(this.f150976a, this.f150977b, this.f150978c);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2;
        int i11;
        if (this.f150978c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f150976a);
            sb2.append("..");
            sb2.append(this.f150977b);
            sb2.append(" step ");
            i11 = this.f150978c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f150976a);
            sb2.append(" downTo ");
            sb2.append(this.f150977b);
            sb2.append(" step ");
            i11 = -this.f150978c;
        }
        sb2.append(i11);
        return sb2.toString();
    }

    public C41566j(int i11, int i12, int i13) {
        if (i13 != 0) {
            if (i13 != Integer.MIN_VALUE) {
                this.f150976a = i11;
                this.f150977b = C35072o.m139118c(i11, i12, i13);
                this.f150978c = i13;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f150976a * 31) + this.f150977b) * 31) + this.f150978c;
    }
}
