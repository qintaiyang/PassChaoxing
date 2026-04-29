package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.C35335c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36039q {

    /* renamed from: d */
    @NotNull
    public static final a f134833d = new a(null);

    /* renamed from: e */
    @NotNull
    public static final C36039q f134834e = new C36039q(ReportLevel.STRICT, null, null, 6, null);

    /* renamed from: a */
    @NotNull
    public final ReportLevel f134835a;

    /* renamed from: b */
    @Nullable
    public final C35335c0 f134836b;

    /* renamed from: c */
    @NotNull
    public final ReportLevel f134837c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.q$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C36039q m146324a() {
            return C36039q.f134834e;
        }
    }

    public C36039q(@NotNull ReportLevel reportLevelBefore, @Nullable C35335c0 c35335c0, @NotNull ReportLevel reportLevelAfter) {
        C35645f0.m144276p(reportLevelBefore, "reportLevelBefore");
        C35645f0.m144276p(reportLevelAfter, "reportLevelAfter");
        this.f134835a = reportLevelBefore;
        this.f134836b = c35335c0;
        this.f134837c = reportLevelAfter;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C36039q)) {
            return false;
        }
        C36039q c36039q = (C36039q) obj;
        return this.f134835a == c36039q.f134835a && C35645f0.m144267g(this.f134836b, c36039q.f134836b) && this.f134837c == c36039q.f134837c;
    }

    @NotNull
    /* renamed from: b */
    public final ReportLevel m146321b() {
        return this.f134837c;
    }

    @NotNull
    /* renamed from: c */
    public final ReportLevel m146322c() {
        return this.f134835a;
    }

    @Nullable
    /* renamed from: d */
    public final C35335c0 m146323d() {
        return this.f134836b;
    }

    public int hashCode() {
        int iHashCode = this.f134835a.hashCode() * 31;
        C35335c0 c35335c0 = this.f134836b;
        return ((iHashCode + (c35335c0 == null ? 0 : c35335c0.hashCode())) * 31) + this.f134837c.hashCode();
    }

    @NotNull
    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f134835a + ", sinceVersion=" + this.f134836b + ", reportLevelAfter=" + this.f134837c + ')';
    }

    public /* synthetic */ C36039q(ReportLevel reportLevel, C35335c0 c35335c0, ReportLevel reportLevel2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i11 & 2) != 0 ? new C35335c0(1, 0) : c35335c0, (i11 & 4) != 0 ? reportLevel : reportLevel2);
    }
}
