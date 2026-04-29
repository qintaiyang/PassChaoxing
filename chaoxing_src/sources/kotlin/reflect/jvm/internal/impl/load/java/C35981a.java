package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.C35632j1;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35391k1;
import kotlin.collections.C35424v1;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.C36079f;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35981a {

    /* renamed from: a */
    @NotNull
    public static final C36203c f134585a = new C36203c("javax.annotation.meta.TypeQualifierNickname");

    /* renamed from: b */
    @NotNull
    public static final C36203c f134586b = new C36203c("javax.annotation.meta.TypeQualifier");

    /* renamed from: c */
    @NotNull
    public static final C36203c f134587c = new C36203c("javax.annotation.meta.TypeQualifierDefault");

    /* renamed from: d */
    @NotNull
    public static final C36203c f134588d = new C36203c("kotlin.annotations.jvm.UnderMigration");

    /* renamed from: e */
    @NotNull
    public static final List<AnnotationQualifierApplicabilityType> f134589e;

    /* renamed from: f */
    @NotNull
    public static final Map<C36203c, C36006l> f134590f;

    /* renamed from: g */
    @NotNull
    public static final Map<C36203c, C36006l> f134591g;

    /* renamed from: h */
    @NotNull
    public static final Set<C36203c> f134592h;

    static {
        AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType = AnnotationQualifierApplicabilityType.VALUE_PARAMETER;
        List<AnnotationQualifierApplicabilityType> listM142542Q = C35381h0.m142542Q(AnnotationQualifierApplicabilityType.FIELD, AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE, annotationQualifierApplicabilityType, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, AnnotationQualifierApplicabilityType.TYPE_USE);
        f134589e = listM142542Q;
        C36203c c36203cM146453l = C36087u.m146453l();
        NullabilityQualifier nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        Map<C36203c, C36006l> mapM142631W = C35391k1.m142631W(C35632j1.m144207a(c36203cM146453l, new C36006l(new C36079f(nullabilityQualifier, false, 2, null), listM142542Q, false)), C35632j1.m144207a(C36087u.m146450i(), new C36006l(new C36079f(nullabilityQualifier, false, 2, null), listM142542Q, false)));
        f134590f = mapM142631W;
        f134591g = C35391k1.m142648n0(C35391k1.m142631W(C35632j1.m144207a(new C36203c("javax.annotation.ParametersAreNullableByDefault"), new C36006l(new C36079f(NullabilityQualifier.NULLABLE, false, 2, null), C35378g0.m142517l(annotationQualifierApplicabilityType), false, 4, null)), C35632j1.m144207a(new C36203c("javax.annotation.ParametersAreNonnullByDefault"), new C36006l(new C36079f(nullabilityQualifier, false, 2, null), C35378g0.m142517l(annotationQualifierApplicabilityType), false, 4, null))), mapM142631W);
        f134592h = C35424v1.m143446u(C36087u.m146447f(), C36087u.m146446e());
    }

    @NotNull
    /* renamed from: a */
    public static final Map<C36203c, C36006l> m145938a() {
        return f134591g;
    }

    @NotNull
    /* renamed from: b */
    public static final Set<C36203c> m145939b() {
        return f134592h;
    }

    @NotNull
    /* renamed from: c */
    public static final Map<C36203c, C36006l> m145940c() {
        return f134590f;
    }

    @NotNull
    /* renamed from: d */
    public static final C36203c m145941d() {
        return f134588d;
    }

    @NotNull
    /* renamed from: e */
    public static final C36203c m145942e() {
        return f134587c;
    }

    @NotNull
    /* renamed from: f */
    public static final C36203c m145943f() {
        return f134586b;
    }

    @NotNull
    /* renamed from: g */
    public static final C36203c m145944g() {
        return f134585a;
    }
}
