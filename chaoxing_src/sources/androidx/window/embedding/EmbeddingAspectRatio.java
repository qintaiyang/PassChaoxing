package androidx.window.embedding;

import androidx.annotation.FloatRange;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class EmbeddingAspectRatio {

    @NotNull
    private final String description;
    private final float value;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @InterfaceC38922g
    @NotNull
    public static final EmbeddingAspectRatio ALWAYS_ALLOW = new EmbeddingAspectRatio("ALWAYS_ALLOW", 0.0f);

    @InterfaceC38922g
    @NotNull
    public static final EmbeddingAspectRatio ALWAYS_DISALLOW = new EmbeddingAspectRatio("ALWAYS_DISALLOW", -1.0f);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nEmbeddingAspectRatio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbeddingAspectRatio.kt\nandroidx/window/embedding/EmbeddingAspectRatio$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final EmbeddingAspectRatio buildAspectRatioFromValue$window_release(float f11) {
            EmbeddingAspectRatio embeddingAspectRatio = EmbeddingAspectRatio.ALWAYS_ALLOW;
            if (f11 == embeddingAspectRatio.getValue$window_release()) {
                return embeddingAspectRatio;
            }
            EmbeddingAspectRatio embeddingAspectRatio2 = EmbeddingAspectRatio.ALWAYS_DISALLOW;
            return f11 == embeddingAspectRatio2.getValue$window_release() ? embeddingAspectRatio2 : ratio(f11);
        }

        @InterfaceC38930o
        @NotNull
        public final EmbeddingAspectRatio ratio(@FloatRange(from = 1.0d, fromInclusive = false) float f11) {
            if (f11 <= 1.0f) {
                throw new IllegalArgumentException("Ratio must be greater than 1.");
            }
            return new EmbeddingAspectRatio("ratio:" + f11, f11, null);
        }
    }

    public /* synthetic */ EmbeddingAspectRatio(String str, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f11);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EmbeddingAspectRatio)) {
            return false;
        }
        EmbeddingAspectRatio embeddingAspectRatio = (EmbeddingAspectRatio) obj;
        return this.value == embeddingAspectRatio.value && C35645f0.m144267g(this.description, embeddingAspectRatio.description);
    }

    private EmbeddingAspectRatio(String str, float f11) {
        this.description = str;
        this.value = f11;
    }

    @InterfaceC38930o
    @NotNull
    public static final EmbeddingAspectRatio ratio(@FloatRange(from = 1.0d, fromInclusive = false) float f11) {
        return Companion.ratio(f11);
    }

    @NotNull
    public final String getDescription$window_release() {
        return this.description;
    }

    public final float getValue$window_release() {
        return this.value;
    }

    public int hashCode() {
        return this.description.hashCode() + (Float.floatToIntBits(this.value) * 31);
    }

    @NotNull
    public String toString() {
        return "EmbeddingAspectRatio(" + this.description + ')';
    }
}
