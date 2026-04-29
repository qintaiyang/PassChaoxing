package c60;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35865g1;
import kotlin.reflect.jvm.internal.impl.descriptors.C35862f1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c60.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C3143a {

    /* renamed from: a */
    @NotNull
    public static final C3143a f3772a = new C3143a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c60.a$a */
    public static final class a extends AbstractC35865g1 {

        /* renamed from: c */
        @NotNull
        public static final a f3773c = new a();

        public a() {
            super("package", false);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35865g1
        @Nullable
        /* renamed from: a */
        public Integer mo5290a(@NotNull AbstractC35865g1 visibility) {
            C35645f0.m144276p(visibility, "visibility");
            if (this == visibility) {
                return 0;
            }
            return C35862f1.f134217a.m145435b(visibility) ? 1 : -1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35865g1
        @NotNull
        /* renamed from: b */
        public String mo5291b() {
            return "public/*package*/";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35865g1
        @NotNull
        /* renamed from: d */
        public AbstractC35865g1 mo5292d() {
            return C35862f1.g.f134226c;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c60.a$b */
    public static final class b extends AbstractC35865g1 {

        /* renamed from: c */
        @NotNull
        public static final b f3774c = new b();

        public b() {
            super("protected_and_package", true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35865g1
        @Nullable
        /* renamed from: a */
        public Integer mo5290a(@NotNull AbstractC35865g1 visibility) {
            C35645f0.m144276p(visibility, "visibility");
            if (C35645f0.m144267g(this, visibility)) {
                return 0;
            }
            if (visibility == C35862f1.b.f134221c) {
                return null;
            }
            return C35862f1.f134217a.m145435b(visibility) ? 1 : -1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35865g1
        @NotNull
        /* renamed from: b */
        public String mo5291b() {
            return "protected/*protected and package*/";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35865g1
        @NotNull
        /* renamed from: d */
        public AbstractC35865g1 mo5292d() {
            return C35862f1.g.f134226c;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c60.a$c */
    public static final class c extends AbstractC35865g1 {

        /* renamed from: c */
        @NotNull
        public static final c f3775c = new c();

        public c() {
            super("protected_static", true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35865g1
        @NotNull
        /* renamed from: b */
        public String mo5291b() {
            return "protected/*protected static*/";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.AbstractC35865g1
        @NotNull
        /* renamed from: d */
        public AbstractC35865g1 mo5292d() {
            return C35862f1.g.f134226c;
        }
    }
}
