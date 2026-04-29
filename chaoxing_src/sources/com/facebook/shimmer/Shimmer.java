package com.facebook.shimmer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.Px;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Shimmer {
    private static final int COMPONENT_COUNT = 4;
    long repeatDelay;
    final float[] positions = new float[4];
    final int[] colors = new int[4];
    final RectF bounds = new RectF();
    int direction = 0;

    @ColorInt
    int highlightColor = -1;

    @ColorInt
    int baseColor = 1291845631;
    int shape = 0;
    int fixedWidth = 0;
    int fixedHeight = 0;
    float widthRatio = 1.0f;
    float heightRatio = 1.0f;
    float intensity = 0.0f;
    float dropoff = 0.5f;
    float tilt = 20.0f;
    boolean clipToChildren = true;
    boolean autoStart = true;
    boolean alphaShimmer = true;
    int repeatCount = -1;
    int repeatMode = 1;
    long animationDuration = 1000;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class Builder<T extends Builder<T>> {
        final Shimmer mShimmer = new Shimmer();

        public T consumeAttributes(Context context, AttributeSet attributeSet) {
            return (T) consumeAttributes(context.obtainStyledAttributes(attributeSet, C25725R.styleable.ShimmerFrameLayout, 0, 0));
        }

        public abstract T getThis();

        public T setBaseAlpha(@FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
            int iClamp = (int) (clamp(0.0f, 1.0f, f11) * 255.0f);
            Shimmer shimmer = this.mShimmer;
            shimmer.baseColor = (iClamp << 24) | (shimmer.baseColor & 16777215);
            return (T) getThis();
        }

        public T setDropoff(float f11) {
            if (f11 >= 0.0f) {
                this.mShimmer.dropoff = f11;
                return (T) getThis();
            }
            throw new IllegalArgumentException("Given invalid dropoff value: " + f11);
        }

        public T setHeightRatio(float f11) {
            if (f11 >= 0.0f) {
                this.mShimmer.heightRatio = f11;
                return (T) getThis();
            }
            throw new IllegalArgumentException("Given invalid height ratio: " + f11);
        }

        public T setHighlightAlpha(@FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
            int iClamp = (int) (clamp(0.0f, 1.0f, f11) * 255.0f);
            Shimmer shimmer = this.mShimmer;
            shimmer.highlightColor = (iClamp << 24) | (shimmer.highlightColor & 16777215);
            return (T) getThis();
        }

        public T setIntensity(float f11) {
            if (f11 >= 0.0f) {
                this.mShimmer.intensity = f11;
                return (T) getThis();
            }
            throw new IllegalArgumentException("Given invalid intensity value: " + f11);
        }

        public T setWidthRatio(float f11) {
            if (f11 >= 0.0f) {
                this.mShimmer.widthRatio = f11;
                return (T) getThis();
            }
            throw new IllegalArgumentException("Given invalid width ratio: " + f11);
        }

        public Shimmer build() {
            this.mShimmer.updateColors();
            this.mShimmer.updatePositions();
            return this.mShimmer;
        }

        public T copyFrom(Shimmer shimmer) {
            setDirection(shimmer.direction);
            setShape(shimmer.shape);
            setFixedWidth(shimmer.fixedWidth);
            setFixedHeight(shimmer.fixedHeight);
            setWidthRatio(shimmer.widthRatio);
            setHeightRatio(shimmer.heightRatio);
            setIntensity(shimmer.intensity);
            setDropoff(shimmer.dropoff);
            setTilt(shimmer.tilt);
            setClipToChildren(shimmer.clipToChildren);
            setAutoStart(shimmer.autoStart);
            setRepeatCount(shimmer.repeatCount);
            setRepeatMode(shimmer.repeatMode);
            setRepeatDelay(shimmer.repeatDelay);
            setDuration(shimmer.animationDuration);
            Shimmer shimmer2 = this.mShimmer;
            shimmer2.baseColor = shimmer.baseColor;
            shimmer2.highlightColor = shimmer.highlightColor;
            return (T) getThis();
        }

        public T setAutoStart(boolean z11) {
            this.mShimmer.autoStart = z11;
            return (T) getThis();
        }

        public T setClipToChildren(boolean z11) {
            this.mShimmer.clipToChildren = z11;
            return (T) getThis();
        }

        public T setDirection(int i11) {
            this.mShimmer.direction = i11;
            return (T) getThis();
        }

        public T setDuration(long j11) {
            if (j11 >= 0) {
                this.mShimmer.animationDuration = j11;
                return (T) getThis();
            }
            throw new IllegalArgumentException("Given a negative duration: " + j11);
        }

        public T setFixedHeight(@Px int i11) {
            if (i11 >= 0) {
                this.mShimmer.fixedHeight = i11;
                return (T) getThis();
            }
            throw new IllegalArgumentException("Given invalid height: " + i11);
        }

        public T setFixedWidth(@Px int i11) {
            if (i11 >= 0) {
                this.mShimmer.fixedWidth = i11;
                return (T) getThis();
            }
            throw new IllegalArgumentException("Given invalid width: " + i11);
        }

        public T setRepeatCount(int i11) {
            this.mShimmer.repeatCount = i11;
            return (T) getThis();
        }

        public T setRepeatDelay(long j11) {
            if (j11 >= 0) {
                this.mShimmer.repeatDelay = j11;
                return (T) getThis();
            }
            throw new IllegalArgumentException("Given a negative repeat delay: " + j11);
        }

        public T setRepeatMode(int i11) {
            this.mShimmer.repeatMode = i11;
            return (T) getThis();
        }

        public T setShape(int i11) {
            this.mShimmer.shape = i11;
            return (T) getThis();
        }

        public T setTilt(float f11) {
            this.mShimmer.tilt = f11;
            return (T) getThis();
        }

        private static float clamp(float f11, float f12, float f13) {
            return Math.min(f12, Math.max(f11, f13));
        }

        public T consumeAttributes(TypedArray typedArray) {
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_clip_to_children)) {
                setClipToChildren(typedArray.getBoolean(C25725R.styleable.ShimmerFrameLayout_shimmer_clip_to_children, this.mShimmer.clipToChildren));
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_auto_start)) {
                setAutoStart(typedArray.getBoolean(C25725R.styleable.ShimmerFrameLayout_shimmer_auto_start, this.mShimmer.autoStart));
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_base_alpha)) {
                setBaseAlpha(typedArray.getFloat(C25725R.styleable.ShimmerFrameLayout_shimmer_base_alpha, 0.3f));
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_highlight_alpha)) {
                setHighlightAlpha(typedArray.getFloat(C25725R.styleable.ShimmerFrameLayout_shimmer_highlight_alpha, 1.0f));
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_duration)) {
                setDuration(typedArray.getInt(C25725R.styleable.ShimmerFrameLayout_shimmer_duration, (int) this.mShimmer.animationDuration));
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_repeat_count)) {
                setRepeatCount(typedArray.getInt(C25725R.styleable.ShimmerFrameLayout_shimmer_repeat_count, this.mShimmer.repeatCount));
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_repeat_delay)) {
                setRepeatDelay(typedArray.getInt(C25725R.styleable.ShimmerFrameLayout_shimmer_repeat_delay, (int) this.mShimmer.repeatDelay));
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_repeat_mode)) {
                setRepeatMode(typedArray.getInt(C25725R.styleable.ShimmerFrameLayout_shimmer_repeat_mode, this.mShimmer.repeatMode));
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_direction)) {
                int i11 = typedArray.getInt(C25725R.styleable.ShimmerFrameLayout_shimmer_direction, this.mShimmer.direction);
                if (i11 == 1) {
                    setDirection(1);
                } else if (i11 == 2) {
                    setDirection(2);
                } else if (i11 != 3) {
                    setDirection(0);
                } else {
                    setDirection(3);
                }
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_shape)) {
                if (typedArray.getInt(C25725R.styleable.ShimmerFrameLayout_shimmer_shape, this.mShimmer.shape) != 1) {
                    setShape(0);
                } else {
                    setShape(1);
                }
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_dropoff)) {
                setDropoff(typedArray.getFloat(C25725R.styleable.ShimmerFrameLayout_shimmer_dropoff, this.mShimmer.dropoff));
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_fixed_width)) {
                setFixedWidth(typedArray.getDimensionPixelSize(C25725R.styleable.ShimmerFrameLayout_shimmer_fixed_width, this.mShimmer.fixedWidth));
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_fixed_height)) {
                setFixedHeight(typedArray.getDimensionPixelSize(C25725R.styleable.ShimmerFrameLayout_shimmer_fixed_height, this.mShimmer.fixedHeight));
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_intensity)) {
                setIntensity(typedArray.getFloat(C25725R.styleable.ShimmerFrameLayout_shimmer_intensity, this.mShimmer.intensity));
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_width_ratio)) {
                setWidthRatio(typedArray.getFloat(C25725R.styleable.ShimmerFrameLayout_shimmer_width_ratio, this.mShimmer.widthRatio));
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_height_ratio)) {
                setHeightRatio(typedArray.getFloat(C25725R.styleable.ShimmerFrameLayout_shimmer_height_ratio, this.mShimmer.heightRatio));
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_tilt)) {
                setTilt(typedArray.getFloat(C25725R.styleable.ShimmerFrameLayout_shimmer_tilt, this.mShimmer.tilt));
            }
            return (T) getThis();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ColorHighlightBuilder extends Builder<ColorHighlightBuilder> {
        @Override // com.facebook.shimmer.Shimmer.Builder
        public ColorHighlightBuilder getThis() {
            return this;
        }

        @Override // com.facebook.shimmer.Shimmer.Builder
        public ColorHighlightBuilder consumeAttributes(TypedArray typedArray) {
            super.consumeAttributes(typedArray);
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_base_color)) {
                setBaseColor(typedArray.getColor(C25725R.styleable.ShimmerFrameLayout_shimmer_base_color, this.mShimmer.baseColor));
            }
            if (typedArray.hasValue(C25725R.styleable.ShimmerFrameLayout_shimmer_highlight_color)) {
                setHighlightColor(typedArray.getColor(C25725R.styleable.ShimmerFrameLayout_shimmer_highlight_color, this.mShimmer.highlightColor));
            }
            return getThis();
        }

        public ColorHighlightBuilder setBaseColor(@ColorInt int i11) {
            Shimmer shimmer = this.mShimmer;
            shimmer.baseColor = (i11 & 16777215) | (shimmer.baseColor & (-16777216));
            return getThis();
        }

        public ColorHighlightBuilder setHighlightColor(@ColorInt int i11) {
            this.mShimmer.highlightColor = i11;
            return getThis();
        }

        public ColorHighlightBuilder() {
            this.mShimmer.alphaShimmer = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Direction {
        public static final int BOTTOM_TO_TOP = 3;
        public static final int LEFT_TO_RIGHT = 0;
        public static final int RIGHT_TO_LEFT = 2;
        public static final int TOP_TO_BOTTOM = 1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Shape {
        public static final int LINEAR = 0;
        public static final int RADIAL = 1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AlphaHighlightBuilder extends Builder<AlphaHighlightBuilder> {
        @Override // com.facebook.shimmer.Shimmer.Builder
        public AlphaHighlightBuilder getThis() {
            return this;
        }

        public AlphaHighlightBuilder() {
            this.mShimmer.alphaShimmer = true;
        }
    }

    public int height(int i11) {
        int i12 = this.fixedHeight;
        return i12 > 0 ? i12 : Math.round(this.heightRatio * i11);
    }

    public void updateColors() {
        if (this.shape != 1) {
            int[] iArr = this.colors;
            int i11 = this.baseColor;
            iArr[0] = i11;
            int i12 = this.highlightColor;
            iArr[1] = i12;
            iArr[2] = i12;
            iArr[3] = i11;
            return;
        }
        int[] iArr2 = this.colors;
        int i13 = this.highlightColor;
        iArr2[0] = i13;
        iArr2[1] = i13;
        int i14 = this.baseColor;
        iArr2[2] = i14;
        iArr2[3] = i14;
    }

    public void updatePositions() {
        if (this.shape != 1) {
            this.positions[0] = Math.max(((1.0f - this.intensity) - this.dropoff) / 2.0f, 0.0f);
            this.positions[1] = Math.max(((1.0f - this.intensity) - 0.001f) / 2.0f, 0.0f);
            this.positions[2] = Math.min(((this.intensity + 1.0f) + 0.001f) / 2.0f, 1.0f);
            this.positions[3] = Math.min(((this.intensity + 1.0f) + this.dropoff) / 2.0f, 1.0f);
            return;
        }
        float[] fArr = this.positions;
        fArr[0] = 0.0f;
        fArr[1] = Math.min(this.intensity, 1.0f);
        this.positions[2] = Math.min(this.intensity + this.dropoff, 1.0f);
        this.positions[3] = 1.0f;
    }

    public int width(int i11) {
        int i12 = this.fixedWidth;
        return i12 > 0 ? i12 : Math.round(this.widthRatio * i11);
    }

    public void updateBounds(int i11, int i12) {
        double dMax = Math.max(i11, i12);
        float f11 = -(Math.round(((float) ((dMax / Math.sin(1.5707963267948966d - Math.toRadians(this.tilt % 90.0f))) - dMax)) / 2.0f) * 3);
        this.bounds.set(f11, f11, width(i11) + r0, height(i12) + r0);
    }
}
