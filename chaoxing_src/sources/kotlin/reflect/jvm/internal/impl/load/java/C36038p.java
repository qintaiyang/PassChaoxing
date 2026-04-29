package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.C35335c0;
import kotlin.C35632j1;
import kotlin.Pair;
import kotlin.collections.C35391k1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.load.java.C36039q;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nJavaNullabilityAnnotationSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaNullabilityAnnotationSettings.kt\norg/jetbrains/kotlin/load/java/JavaNullabilityAnnotationSettingsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1#2:120\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36038p {

    /* renamed from: a */
    @NotNull
    public static final C36203c f134825a;

    /* renamed from: b */
    @NotNull
    public static final C36203c f134826b;

    /* renamed from: c */
    @NotNull
    public static final C36203c f134827c;

    /* renamed from: d */
    @NotNull
    public static final C36203c f134828d;

    /* renamed from: e */
    @NotNull
    public static final String f134829e;

    /* renamed from: f */
    @NotNull
    public static final C36203c[] f134830f;

    /* renamed from: g */
    @NotNull
    public static final InterfaceC36088v<C36039q> f134831g;

    /* renamed from: h */
    @NotNull
    public static final C36039q f134832h;

    static {
        C36203c c36203c = new C36203c("org.jspecify.nullness");
        f134825a = c36203c;
        C36203c c36203c2 = new C36203c("org.jspecify.annotations");
        f134826b = c36203c2;
        C36203c c36203c3 = new C36203c("io.reactivex.rxjava3.annotations");
        f134827c = c36203c3;
        C36203c c36203c4 = new C36203c("org.checkerframework.checker.nullness.compatqual");
        f134828d = c36203c4;
        String strM147303b = c36203c3.m147303b();
        C35645f0.m144275o(strM147303b, "RXJAVA3_ANNOTATIONS_PACKAGE.asString()");
        f134829e = strM147303b;
        f134830f = new C36203c[]{new C36203c(strM147303b + ".Nullable"), new C36203c(strM147303b + ".NonNull")};
        C36203c c36203c5 = new C36203c("org.jetbrains.annotations");
        C36039q.a aVar = C36039q.f134833d;
        Pair pairM144207a = C35632j1.m144207a(c36203c5, aVar.m146324a());
        Pair pairM144207a2 = C35632j1.m144207a(new C36203c("androidx.annotation"), aVar.m146324a());
        Pair pairM144207a3 = C35632j1.m144207a(new C36203c("android.support.annotation"), aVar.m146324a());
        Pair pairM144207a4 = C35632j1.m144207a(new C36203c("android.annotation"), aVar.m146324a());
        Pair pairM144207a5 = C35632j1.m144207a(new C36203c("com.android.annotations"), aVar.m146324a());
        Pair pairM144207a6 = C35632j1.m144207a(new C36203c("org.eclipse.jdt.annotation"), aVar.m146324a());
        Pair pairM144207a7 = C35632j1.m144207a(new C36203c("org.checkerframework.checker.nullness.qual"), aVar.m146324a());
        Pair pairM144207a8 = C35632j1.m144207a(c36203c4, aVar.m146324a());
        Pair pairM144207a9 = C35632j1.m144207a(new C36203c("javax.annotation"), aVar.m146324a());
        Pair pairM144207a10 = C35632j1.m144207a(new C36203c("edu.umd.cs.findbugs.annotations"), aVar.m146324a());
        Pair pairM144207a11 = C35632j1.m144207a(new C36203c("io.reactivex.annotations"), aVar.m146324a());
        C36203c c36203c6 = new C36203c("androidx.annotation.RecentlyNullable");
        ReportLevel reportLevel = ReportLevel.WARN;
        Pair pairM144207a12 = C35632j1.m144207a(c36203c6, new C36039q(reportLevel, null, null, 4, null));
        Pair pairM144207a13 = C35632j1.m144207a(new C36203c("androidx.annotation.RecentlyNonNull"), new C36039q(reportLevel, null, null, 4, null));
        Pair pairM144207a14 = C35632j1.m144207a(new C36203c("lombok"), aVar.m146324a());
        C35335c0 c35335c0 = new C35335c0(1, 9);
        ReportLevel reportLevel2 = ReportLevel.STRICT;
        f134831g = new NullabilityAnnotationStatesImpl(C35391k1.m142631W(pairM144207a, pairM144207a2, pairM144207a3, pairM144207a4, pairM144207a5, pairM144207a6, pairM144207a7, pairM144207a8, pairM144207a9, pairM144207a10, pairM144207a11, pairM144207a12, pairM144207a13, pairM144207a14, C35632j1.m144207a(c36203c, new C36039q(reportLevel, c35335c0, reportLevel2)), C35632j1.m144207a(c36203c2, new C36039q(reportLevel, new C35335c0(1, 9), reportLevel2)), C35632j1.m144207a(c36203c3, new C36039q(reportLevel, new C35335c0(1, 8), reportLevel2))));
        f134832h = new C36039q(reportLevel, null, null, 4, null);
    }

    @NotNull
    /* renamed from: a */
    public static final Jsr305Settings m146312a(@NotNull C35335c0 configuredKotlinVersion) {
        C35645f0.m144276p(configuredKotlinVersion, "configuredKotlinVersion");
        C36039q c36039q = f134832h;
        ReportLevel reportLevelM146322c = (c36039q.m146323d() == null || c36039q.m146323d().compareTo(configuredKotlinVersion) > 0) ? c36039q.m146322c() : c36039q.m146321b();
        return new Jsr305Settings(reportLevelM146322c, m146314c(reportLevelM146322c), null, 4, null);
    }

    /* renamed from: b */
    public static /* synthetic */ Jsr305Settings m146313b(C35335c0 c35335c0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            c35335c0 = C35335c0.f133360g;
        }
        return m146312a(c35335c0);
    }

    @Nullable
    /* renamed from: c */
    public static final ReportLevel m146314c(@NotNull ReportLevel globalReportLevel) {
        C35645f0.m144276p(globalReportLevel, "globalReportLevel");
        if (globalReportLevel == ReportLevel.WARN) {
            return null;
        }
        return globalReportLevel;
    }

    @NotNull
    /* renamed from: d */
    public static final ReportLevel m146315d(@NotNull C36203c annotationFqName) {
        C35645f0.m144276p(annotationFqName, "annotationFqName");
        return m146319h(annotationFqName, InterfaceC36088v.f134928a.m146458a(), null, 4, null);
    }

    @NotNull
    /* renamed from: e */
    public static final C36203c m146316e() {
        return f134826b;
    }

    @NotNull
    /* renamed from: f */
    public static final C36203c[] m146317f() {
        return f134830f;
    }

    @NotNull
    /* renamed from: g */
    public static final ReportLevel m146318g(@NotNull C36203c annotation, @NotNull InterfaceC36088v<? extends ReportLevel> configuredReportLevels, @NotNull C35335c0 configuredKotlinVersion) {
        C35645f0.m144276p(annotation, "annotation");
        C35645f0.m144276p(configuredReportLevels, "configuredReportLevels");
        C35645f0.m144276p(configuredKotlinVersion, "configuredKotlinVersion");
        ReportLevel reportLevelMo145905a = configuredReportLevels.mo145905a(annotation);
        if (reportLevelMo145905a != null) {
            return reportLevelMo145905a;
        }
        C36039q c36039qMo145905a = f134831g.mo145905a(annotation);
        return c36039qMo145905a == null ? ReportLevel.IGNORE : (c36039qMo145905a.m146323d() == null || c36039qMo145905a.m146323d().compareTo(configuredKotlinVersion) > 0) ? c36039qMo145905a.m146322c() : c36039qMo145905a.m146321b();
    }

    /* renamed from: h */
    public static /* synthetic */ ReportLevel m146319h(C36203c c36203c, InterfaceC36088v interfaceC36088v, C35335c0 c35335c0, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            c35335c0 = new C35335c0(1, 7, 20);
        }
        return m146318g(c36203c, interfaceC36088v, c35335c0);
    }
}
