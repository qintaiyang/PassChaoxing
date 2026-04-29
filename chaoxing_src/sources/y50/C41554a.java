package y50;

import j50.C35072o;
import kotlin.collections.AbstractC35372e0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39452a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y50.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41554a implements Iterable<Character>, InterfaceC39452a {

    /* renamed from: d */
    @NotNull
    public static final a f150955d = new a(null);

    /* renamed from: a */
    public final char f150956a;

    /* renamed from: b */
    public final char f150957b;

    /* renamed from: c */
    public final int f150958c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y50.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C41554a m168123a(char c11, char c12, int i11) {
            return new C41554a(c11, c12, i11);
        }
    }

    /* renamed from: d */
    public final char m168119d() {
        return this.f150956a;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof C41554a)) {
            return false;
        }
        if (isEmpty() && ((C41554a) obj).isEmpty()) {
            return true;
        }
        C41554a c41554a = (C41554a) obj;
        return this.f150956a == c41554a.f150956a && this.f150957b == c41554a.f150957b && this.f150958c == c41554a.f150958c;
    }

    /* renamed from: h */
    public final char m168120h() {
        return this.f150957b;
    }

    /* renamed from: i */
    public final int m168121i() {
        return this.f150958c;
    }

    public boolean isEmpty() {
        return this.f150958c > 0 ? C35645f0.m144280t(this.f150956a, this.f150957b) > 0 : C35645f0.m144280t(this.f150956a, this.f150957b) < 0;
    }

    @Override // java.lang.Iterable
    @NotNull
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC35372e0 iterator() {
        return new C41556b(this.f150956a, this.f150957b, this.f150958c);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2;
        int i11;
        if (this.f150958c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f150956a);
            sb2.append("..");
            sb2.append(this.f150957b);
            sb2.append(" step ");
            i11 = this.f150958c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f150956a);
            sb2.append(" downTo ");
            sb2.append(this.f150957b);
            sb2.append(" step ");
            i11 = -this.f150958c;
        }
        sb2.append(i11);
        return sb2.toString();
    }

    public C41554a(char c11, char c12, int i11) {
        if (i11 != 0) {
            if (i11 != Integer.MIN_VALUE) {
                this.f150956a = c11;
                this.f150957b = (char) C35072o.m139118c(c11, c12, i11);
                this.f150958c = i11;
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
        return (((this.f150956a * 31) + this.f150957b) * 31) + this.f150958c;
    }
}
