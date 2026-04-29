package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.C36079f;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36006l {

    /* renamed from: a */
    @NotNull
    public final C36079f f134654a;

    /* renamed from: b */
    @NotNull
    public final Collection<AnnotationQualifierApplicabilityType> f134655b;

    /* renamed from: c */
    public final boolean f134656c;

    /* JADX WARN: Multi-variable type inference failed */
    public C36006l(@NotNull C36079f nullabilityQualifier, @NotNull Collection<? extends AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes, boolean z11) {
        C35645f0.m144276p(nullabilityQualifier, "nullabilityQualifier");
        C35645f0.m144276p(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        this.f134654a = nullabilityQualifier;
        this.f134655b = qualifierApplicabilityTypes;
        this.f134656c = z11;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C36006l)) {
            return false;
        }
        C36006l c36006l = (C36006l) obj;
        return C35645f0.m144267g(this.f134654a, c36006l.f134654a) && C35645f0.m144267g(this.f134655b, c36006l.f134655b) && this.f134656c == c36006l.f134656c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ C36006l m146023b(C36006l c36006l, C36079f c36079f, Collection collection, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            c36079f = c36006l.f134654a;
        }
        if ((i11 & 2) != 0) {
            collection = c36006l.f134655b;
        }
        if ((i11 & 4) != 0) {
            z11 = c36006l.f134656c;
        }
        return c36006l.m146024a(c36079f, collection, z11);
    }

    @NotNull
    /* renamed from: a */
    public final C36006l m146024a(@NotNull C36079f nullabilityQualifier, @NotNull Collection<? extends AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes, boolean z11) {
        C35645f0.m144276p(nullabilityQualifier, "nullabilityQualifier");
        C35645f0.m144276p(qualifierApplicabilityTypes, "qualifierApplicabilityTypes");
        return new C36006l(nullabilityQualifier, qualifierApplicabilityTypes, z11);
    }

    /* renamed from: c */
    public final boolean m146025c() {
        return this.f134656c;
    }

    @NotNull
    /* renamed from: d */
    public final C36079f m146026d() {
        return this.f134654a;
    }

    @NotNull
    /* renamed from: e */
    public final Collection<AnnotationQualifierApplicabilityType> m146027e() {
        return this.f134655b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((this.f134654a.hashCode() * 31) + this.f134655b.hashCode()) * 31;
        boolean z11 = this.f134656c;
        int i11 = z11;
        if (z11 != 0) {
            i11 = 1;
        }
        return iHashCode + i11;
    }

    @NotNull
    public String toString() {
        return "JavaDefaultQualifiers(nullabilityQualifier=" + this.f134654a + ", qualifierApplicabilityTypes=" + this.f134655b + ", definitelyNotNull=" + this.f134656c + ')';
    }

    public /* synthetic */ C36006l(C36079f c36079f, Collection collection, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c36079f, collection, (i11 & 4) != 0 ? c36079f.m146410c() == NullabilityQualifier.NOT_NULL : z11);
    }
}
