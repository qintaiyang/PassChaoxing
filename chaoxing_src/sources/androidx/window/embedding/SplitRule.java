package androidx.window.embedding;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowMetrics;
import androidx.annotation.DoNotInline;
import androidx.annotation.IntRange;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SplitRule extends EmbeddingRule {
    public static final int SPLIT_MIN_DIMENSION_ALWAYS_ALLOW = 0;
    public static final int SPLIT_MIN_DIMENSION_DP_DEFAULT = 600;

    @NotNull
    private final SplitAttributes defaultSplitAttributes;

    @NotNull
    private final EmbeddingAspectRatio maxAspectRatioInLandscape;

    @NotNull
    private final EmbeddingAspectRatio maxAspectRatioInPortrait;
    private final int minHeightDp;
    private final int minSmallestWidthDp;
    private final int minWidthDp;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @InterfaceC38922g
    @NotNull
    public static final EmbeddingAspectRatio SPLIT_MAX_ASPECT_RATIO_PORTRAIT_DEFAULT = EmbeddingAspectRatio.Companion.ratio(1.4f);

    @InterfaceC38922g
    @NotNull
    public static final EmbeddingAspectRatio SPLIT_MAX_ASPECT_RATIO_LANDSCAPE_DEFAULT = EmbeddingAspectRatio.ALWAYS_ALLOW;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(30)
    public static final class Api30Impl {

        @NotNull
        public static final Api30Impl INSTANCE = new Api30Impl();

        @DoNotInline
        @NotNull
        public final Rect getBounds(@NotNull WindowMetrics windowMetrics) {
            C35645f0.m144276p(windowMetrics, "windowMetrics");
            Rect bounds = windowMetrics.getBounds();
            C35645f0.m144275o(bounds, "windowMetrics.bounds");
            return bounds;
        }

        private Api30Impl() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(34)
    public static final class Api34Impl {

        @NotNull
        public static final Api34Impl INSTANCE = new Api34Impl();

        @DoNotInline
        public final float getDensity(@NotNull WindowMetrics windowMetrics, @NotNull Context context) {
            C35645f0.m144276p(windowMetrics, "windowMetrics");
            C35645f0.m144276p(context, "context");
            try {
                return windowMetrics.getDensity();
            } catch (NoSuchMethodError unused) {
                return context.getResources().getDisplayMetrics().density;
            }
        }

        private Api34Impl() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FinishBehavior {

        @NotNull
        private final String description;
        private final int value;

        @NotNull
        public static final Companion Companion = new Companion(null);

        @InterfaceC38922g
        @NotNull
        public static final FinishBehavior NEVER = new FinishBehavior("NEVER", 0);

        @InterfaceC38922g
        @NotNull
        public static final FinishBehavior ALWAYS = new FinishBehavior("ALWAYS", 1);

        @InterfaceC38922g
        @NotNull
        public static final FinishBehavior ADJACENT = new FinishBehavior("ADJACENT", 2);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @InterfaceC38930o
            @NotNull
            public final FinishBehavior getFinishBehaviorFromValue$window_release(@IntRange(from = 0, m970to = 2) int i11) {
                FinishBehavior finishBehavior = FinishBehavior.NEVER;
                if (i11 == finishBehavior.getValue$window_release()) {
                    return finishBehavior;
                }
                FinishBehavior finishBehavior2 = FinishBehavior.ALWAYS;
                if (i11 == finishBehavior2.getValue$window_release()) {
                    return finishBehavior2;
                }
                FinishBehavior finishBehavior3 = FinishBehavior.ADJACENT;
                if (i11 == finishBehavior3.getValue$window_release()) {
                    return finishBehavior3;
                }
                throw new IllegalArgumentException("Unknown finish behavior:" + i11);
            }
        }

        public final int getValue$window_release() {
            return this.value;
        }

        @NotNull
        public String toString() {
            return this.description;
        }

        private FinishBehavior(String str, int i11) {
            this.description = str;
            this.value = i11;
        }
    }

    public /* synthetic */ SplitRule(String str, int i11, int i12, int i13, EmbeddingAspectRatio embeddingAspectRatio, EmbeddingAspectRatio embeddingAspectRatio2, SplitAttributes splitAttributes, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? 600 : i11, (i14 & 4) != 0 ? 600 : i12, (i14 & 8) != 0 ? 600 : i13, (i14 & 16) != 0 ? SPLIT_MAX_ASPECT_RATIO_PORTRAIT_DEFAULT : embeddingAspectRatio, (i14 & 32) != 0 ? SPLIT_MAX_ASPECT_RATIO_LANDSCAPE_DEFAULT : embeddingAspectRatio2, splitAttributes);
    }

    private final int convertDpToPx(float f11, @IntRange(from = 0) int i11) {
        return (int) ((i11 * f11) + 0.5f);
    }

    @Override // androidx.window.embedding.EmbeddingRule
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitRule) || !super.equals(obj)) {
            return false;
        }
        SplitRule splitRule = (SplitRule) obj;
        return this.minWidthDp == splitRule.minWidthDp && this.minHeightDp == splitRule.minHeightDp && this.minSmallestWidthDp == splitRule.minSmallestWidthDp && C35645f0.m144267g(this.maxAspectRatioInPortrait, splitRule.maxAspectRatioInPortrait) && C35645f0.m144267g(this.maxAspectRatioInLandscape, splitRule.maxAspectRatioInLandscape) && C35645f0.m144267g(this.defaultSplitAttributes, splitRule.defaultSplitAttributes);
    }

    public final boolean checkParentBounds$window_release(float f11, @NotNull Rect bounds) {
        C35645f0.m144276p(bounds, "bounds");
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (iWidth != 0 && iHeight != 0) {
            int iConvertDpToPx = convertDpToPx(f11, this.minWidthDp);
            int iConvertDpToPx2 = convertDpToPx(f11, this.minHeightDp);
            int iConvertDpToPx3 = convertDpToPx(f11, this.minSmallestWidthDp);
            boolean z11 = this.minWidthDp == 0 || iWidth >= iConvertDpToPx;
            boolean z12 = this.minHeightDp == 0 || iHeight >= iConvertDpToPx2;
            boolean z13 = this.minSmallestWidthDp == 0 || Math.min(iWidth, iHeight) >= iConvertDpToPx3;
            boolean z14 = iHeight < iWidth ? C35645f0.m144267g(this.maxAspectRatioInLandscape, EmbeddingAspectRatio.ALWAYS_ALLOW) || (((float) iWidth) * 1.0f) / ((float) iHeight) <= this.maxAspectRatioInLandscape.getValue$window_release() : C35645f0.m144267g(this.maxAspectRatioInPortrait, EmbeddingAspectRatio.ALWAYS_ALLOW) || (((float) iHeight) * 1.0f) / ((float) iWidth) <= this.maxAspectRatioInPortrait.getValue$window_release();
            if (z11 && z12 && z13 && z14) {
                return true;
            }
        }
        return false;
    }

    public final boolean checkParentMetrics$window_release(@NotNull Context context, @NotNull WindowMetrics parentMetrics) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(parentMetrics, "parentMetrics");
        int i11 = Build.VERSION.SDK_INT;
        if (i11 <= 30) {
            return false;
        }
        return checkParentBounds$window_release(i11 <= 33 ? context.getResources().getDisplayMetrics().density : Api34Impl.INSTANCE.getDensity(parentMetrics, context), Api30Impl.INSTANCE.getBounds(parentMetrics));
    }

    @NotNull
    public final SplitAttributes getDefaultSplitAttributes() {
        return this.defaultSplitAttributes;
    }

    @NotNull
    public final EmbeddingAspectRatio getMaxAspectRatioInLandscape() {
        return this.maxAspectRatioInLandscape;
    }

    @NotNull
    public final EmbeddingAspectRatio getMaxAspectRatioInPortrait() {
        return this.maxAspectRatioInPortrait;
    }

    public final int getMinHeightDp() {
        return this.minHeightDp;
    }

    public final int getMinSmallestWidthDp() {
        return this.minSmallestWidthDp;
    }

    public final int getMinWidthDp() {
        return this.minWidthDp;
    }

    @NotNull
    public String toString() {
        return SplitRule.class.getSimpleName() + "{ tag=" + getTag() + ", defaultSplitAttributes=" + this.defaultSplitAttributes + ", minWidthDp=" + this.minWidthDp + ", minHeightDp=" + this.minHeightDp + ", minSmallestWidthDp=" + this.minSmallestWidthDp + ", maxAspectRatioInPortrait=" + this.maxAspectRatioInPortrait + ", maxAspectRatioInLandscape=" + this.maxAspectRatioInLandscape + '}';
    }

    @Override // androidx.window.embedding.EmbeddingRule
    public int hashCode() {
        return (((((((((((super.hashCode() * 31) + this.minWidthDp) * 31) + this.minHeightDp) * 31) + this.minSmallestWidthDp) * 31) + this.maxAspectRatioInPortrait.hashCode()) * 31) + this.maxAspectRatioInLandscape.hashCode()) * 31) + this.defaultSplitAttributes.hashCode();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitRule(@Nullable String str, @IntRange(from = 0) int i11, @IntRange(from = 0) int i12, @IntRange(from = 0) int i13, @NotNull EmbeddingAspectRatio maxAspectRatioInPortrait, @NotNull EmbeddingAspectRatio maxAspectRatioInLandscape, @NotNull SplitAttributes defaultSplitAttributes) {
        super(str);
        C35645f0.m144276p(maxAspectRatioInPortrait, "maxAspectRatioInPortrait");
        C35645f0.m144276p(maxAspectRatioInLandscape, "maxAspectRatioInLandscape");
        C35645f0.m144276p(defaultSplitAttributes, "defaultSplitAttributes");
        this.minWidthDp = i11;
        this.minHeightDp = i12;
        this.minSmallestWidthDp = i13;
        this.maxAspectRatioInPortrait = maxAspectRatioInPortrait;
        this.maxAspectRatioInLandscape = maxAspectRatioInLandscape;
        this.defaultSplitAttributes = defaultSplitAttributes;
        Preconditions.checkArgumentNonnegative(i11, "minWidthDp must be non-negative");
        Preconditions.checkArgumentNonnegative(i12, "minHeightDp must be non-negative");
        Preconditions.checkArgumentNonnegative(i13, "minSmallestWidthDp must be non-negative");
    }
}
