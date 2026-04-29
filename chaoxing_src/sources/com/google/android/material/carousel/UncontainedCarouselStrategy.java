package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.KeylineState;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class UncontainedCarouselStrategy extends CarouselStrategy {
    private static final float MEDIUM_LARGE_ITEM_PERCENTAGE_THRESHOLD = 0.85f;

    @Override // com.google.android.material.carousel.CarouselStrategy
    public boolean isContained() {
        return false;
    }

    private float calculateMediumChildSize(float f11, float f12, float f13) {
        float fMax = Math.max(1.5f * f13, f11);
        float f14 = MEDIUM_LARGE_ITEM_PERCENTAGE_THRESHOLD * f12;
        if (fMax > f14) {
            fMax = Math.max(f14, f13 * 1.2f);
        }
        return Math.min(f12, fMax);
    }

    private KeylineState createCenterAlignedKeylineState(float f11, float f12, float f13, int i11, float f14, float f15, float f16) {
        float fMin = Math.min(f15, f13);
        float childMaskPercentage = CarouselStrategy.getChildMaskPercentage(fMin, f13, f12);
        float childMaskPercentage2 = CarouselStrategy.getChildMaskPercentage(f14, f13, f12);
        float f17 = f14 / 2.0f;
        float f18 = (f16 + 0.0f) - f17;
        float f19 = f18 + f17;
        float f21 = fMin / 2.0f;
        float f22 = (i11 * f13) + f19;
        KeylineState.Builder builderAddKeylineRange = new KeylineState.Builder(f13, f11).addAnchorKeyline((f18 - f17) - f21, childMaskPercentage, fMin).addKeyline(f18, childMaskPercentage2, f14, false).addKeylineRange((f13 / 2.0f) + f19, 0.0f, f13, i11, true);
        builderAddKeylineRange.addKeyline(f17 + f22, childMaskPercentage2, f14, false);
        builderAddKeylineRange.addAnchorKeyline(f22 + f14 + f21, childMaskPercentage, fMin);
        return builderAddKeylineRange.build();
    }

    private KeylineState createLeftAlignedKeylineState(Context context, float f11, float f12, float f13, int i11, float f14, int i12, float f15) {
        float fMin = Math.min(f15, f13);
        float fMax = Math.max(fMin, 0.5f * f14);
        float childMaskPercentage = CarouselStrategy.getChildMaskPercentage(fMax, f13, f11);
        float childMaskPercentage2 = CarouselStrategy.getChildMaskPercentage(fMin, f13, f11);
        float childMaskPercentage3 = CarouselStrategy.getChildMaskPercentage(f14, f13, f11);
        float f16 = (i11 * f13) + 0.0f;
        KeylineState.Builder builderAddKeylineRange = new KeylineState.Builder(f13, f12).addAnchorKeyline(0.0f - (fMax / 2.0f), childMaskPercentage, fMax).addKeylineRange(f13 / 2.0f, 0.0f, f13, i11, true);
        if (i12 > 0) {
            float f17 = (f14 / 2.0f) + f16;
            f16 += f14;
            builderAddKeylineRange.addKeyline(f17, childMaskPercentage3, f14, false);
        }
        builderAddKeylineRange.addAnchorKeyline(f16 + (CarouselStrategyHelper.getExtraSmallSize(context) / 2.0f), childMaskPercentage2, fMin);
        return builderAddKeylineRange.build();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public UncontainedCarouselStrategy() {
    }

    @Override // com.google.android.material.carousel.CarouselStrategy
    @NonNull
    public KeylineState onFirstChildMeasuredWithMargins(@NonNull Carousel carousel, @NonNull View view) {
        int containerHeight;
        int i11;
        if (carousel.isHorizontal()) {
            containerHeight = carousel.getContainerWidth();
        } else {
            containerHeight = carousel.getContainerHeight();
        }
        float f11 = containerHeight;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        float f12 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (carousel.isHorizontal()) {
            f12 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float f13 = measuredHeight;
        float f14 = f12;
        float f15 = f13 + f14;
        float extraSmallSize = CarouselStrategyHelper.getExtraSmallSize(view.getContext()) + f14;
        float extraSmallSize2 = CarouselStrategyHelper.getExtraSmallSize(view.getContext()) + f14;
        int iMax = Math.max(1, (int) Math.floor(f11 / f15));
        float f16 = f11 - (iMax * f15);
        if (carousel.getCarouselAlignment() == 1) {
            float f17 = f16 / 2.0f;
            return createCenterAlignedKeylineState(f11, f14, f15, iMax, Math.max(Math.min(3.0f * f17, f15), getSmallItemSizeMin() + f14), extraSmallSize2, f17);
        }
        if (f16 > 0.0f) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        return createLeftAlignedKeylineState(view.getContext(), f14, f11, f15, iMax, calculateMediumChildSize(extraSmallSize, f15, f16), i11, extraSmallSize2);
    }
}
