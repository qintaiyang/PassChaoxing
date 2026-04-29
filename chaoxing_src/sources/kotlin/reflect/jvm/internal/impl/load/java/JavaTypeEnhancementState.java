package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class JavaTypeEnhancementState {

    /* renamed from: d */
    @NotNull
    public static final C35978a f134557d = new C35978a(null);

    /* renamed from: e */
    @NotNull
    public static final JavaTypeEnhancementState f134558e = new JavaTypeEnhancementState(C36038p.m146313b(null, 1, null), JavaTypeEnhancementState$Companion$DEFAULT$1.INSTANCE);

    /* renamed from: a */
    @NotNull
    public final Jsr305Settings f134559a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<C36203c, ReportLevel> f134560b;

    /* renamed from: c */
    public final boolean f134561c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState$a */
    public static final class C35978a {
        public /* synthetic */ C35978a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C35978a() {
        }

        @NotNull
        /* renamed from: a */
        public final JavaTypeEnhancementState m145900a() {
            return JavaTypeEnhancementState.f134558e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JavaTypeEnhancementState(@NotNull Jsr305Settings jsr305, @NotNull InterfaceC39210l<? super C36203c, ? extends ReportLevel> getReportLevelForAnnotation) {
        C35645f0.m144276p(jsr305, "jsr305");
        C35645f0.m144276p(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f134559a = jsr305;
        this.f134560b = getReportLevelForAnnotation;
        this.f134561c = jsr305.m145904d() || getReportLevelForAnnotation.invoke(C36038p.m146316e()) == ReportLevel.IGNORE;
    }

    /* renamed from: b */
    public final boolean m145897b() {
        return this.f134561c;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC39210l<C36203c, ReportLevel> m145898c() {
        return this.f134560b;
    }

    @NotNull
    /* renamed from: d */
    public final Jsr305Settings m145899d() {
        return this.f134559a;
    }

    @NotNull
    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f134559a + ", getReportLevelForAnnotation=" + this.f134560b + ')';
    }
}
