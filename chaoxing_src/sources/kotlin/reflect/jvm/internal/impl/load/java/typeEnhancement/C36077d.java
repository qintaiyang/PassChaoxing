package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36077d {

    /* renamed from: e */
    @NotNull
    public static final a f134883e = new a(null);

    /* renamed from: f */
    @NotNull
    public static final C36077d f134884f = new C36077d(null, null, false, false, 8, null);

    /* renamed from: a */
    @Nullable
    public final NullabilityQualifier f134885a;

    /* renamed from: b */
    @Nullable
    public final MutabilityQualifier f134886b;

    /* renamed from: c */
    public final boolean f134887c;

    /* renamed from: d */
    public final boolean f134888d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C36077d m146397a() {
            return C36077d.f134884f;
        }
    }

    public C36077d(@Nullable NullabilityQualifier nullabilityQualifier, @Nullable MutabilityQualifier mutabilityQualifier, boolean z11, boolean z12) {
        this.f134885a = nullabilityQualifier;
        this.f134886b = mutabilityQualifier;
        this.f134887c = z11;
        this.f134888d = z12;
    }

    /* renamed from: b */
    public final boolean m146393b() {
        return this.f134887c;
    }

    @Nullable
    /* renamed from: c */
    public final MutabilityQualifier m146394c() {
        return this.f134886b;
    }

    @Nullable
    /* renamed from: d */
    public final NullabilityQualifier m146395d() {
        return this.f134885a;
    }

    /* renamed from: e */
    public final boolean m146396e() {
        return this.f134888d;
    }

    public /* synthetic */ C36077d(NullabilityQualifier nullabilityQualifier, MutabilityQualifier mutabilityQualifier, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifier, mutabilityQualifier, z11, (i11 & 8) != 0 ? false : z12);
    }
}
