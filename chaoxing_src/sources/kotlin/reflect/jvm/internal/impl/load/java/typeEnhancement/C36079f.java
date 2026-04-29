package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36079f {

    /* renamed from: a */
    @NotNull
    public final NullabilityQualifier f134890a;

    /* renamed from: b */
    public final boolean f134891b;

    public C36079f(@NotNull NullabilityQualifier qualifier, boolean z11) {
        C35645f0.m144276p(qualifier, "qualifier");
        this.f134890a = qualifier;
        this.f134891b = z11;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C36079f)) {
            return false;
        }
        C36079f c36079f = (C36079f) obj;
        return this.f134890a == c36079f.f134890a && this.f134891b == c36079f.f134891b;
    }

    /* renamed from: b */
    public static /* synthetic */ C36079f m146408b(C36079f c36079f, NullabilityQualifier nullabilityQualifier, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            nullabilityQualifier = c36079f.f134890a;
        }
        if ((i11 & 2) != 0) {
            z11 = c36079f.f134891b;
        }
        return c36079f.m146409a(nullabilityQualifier, z11);
    }

    @NotNull
    /* renamed from: a */
    public final C36079f m146409a(@NotNull NullabilityQualifier qualifier, boolean z11) {
        C35645f0.m144276p(qualifier, "qualifier");
        return new C36079f(qualifier, z11);
    }

    @NotNull
    /* renamed from: c */
    public final NullabilityQualifier m146410c() {
        return this.f134890a;
    }

    /* renamed from: d */
    public final boolean m146411d() {
        return this.f134891b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = this.f134890a.hashCode() * 31;
        boolean z11 = this.f134891b;
        int i11 = z11;
        if (z11 != 0) {
            i11 = 1;
        }
        return iHashCode + i11;
    }

    @NotNull
    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.f134890a + ", isForWarningOnly=" + this.f134891b + ')';
    }

    public /* synthetic */ C36079f(NullabilityQualifier nullabilityQualifier, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifier, (i11 & 2) != 0 ? false : z11);
    }
}
