package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.EnumMap;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36040r {

    /* renamed from: a */
    @NotNull
    public final EnumMap<AnnotationQualifierApplicabilityType, C36006l> f134838a;

    public C36040r(@NotNull EnumMap<AnnotationQualifierApplicabilityType, C36006l> defaultQualifiers) {
        C35645f0.m144276p(defaultQualifiers, "defaultQualifiers");
        this.f134838a = defaultQualifiers;
    }

    @Nullable
    /* renamed from: a */
    public final C36006l m146325a(@Nullable AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType) {
        return this.f134838a.get(annotationQualifierApplicabilityType);
    }

    @NotNull
    /* renamed from: b */
    public final EnumMap<AnnotationQualifierApplicabilityType, C36006l> m146326b() {
        return this.f134838a;
    }
}
