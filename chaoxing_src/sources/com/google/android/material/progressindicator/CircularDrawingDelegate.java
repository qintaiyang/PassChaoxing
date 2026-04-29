package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Px;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.math.MathUtils;
import com.google.android.material.progressindicator.DrawingDelegate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class CircularDrawingDelegate extends DrawingDelegate<CircularProgressIndicatorSpec> {
    private static final float ROUND_CAP_RAMP_DOWN_THRESHHOLD = 0.01f;
    private float adjustedRadius;
    private float displayedCornerRadius;
    private float displayedTrackThickness;

    @FloatRange(from = 0.0d, m969to = 1.0d)
    private float totalTrackLengthFraction;
    private boolean useStrokeCap;

    private void drawRoundedBlock(@NonNull Canvas canvas, @NonNull Paint paint, float f11, float f12, float f13) {
        drawRoundedBlock(canvas, paint, f11, f12, f13, 1.0f);
    }

    private void drawArc(@NonNull Canvas canvas, @NonNull Paint paint, float f11, float f12, @ColorInt int i11, @Px int i12, @Px int i13) {
        float f13 = f12 >= f11 ? f12 - f11 : (f12 + 1.0f) - f11;
        float f14 = f11 % 1.0f;
        if (this.totalTrackLengthFraction < 1.0f) {
            float f15 = f14 + f13;
            if (f15 > 1.0f) {
                drawArc(canvas, paint, f14, 1.0f, i11, i12, 0);
                drawArc(canvas, paint, 1.0f, f15, i11, 0, i13);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.displayedCornerRadius / this.adjustedRadius);
        if (f14 == 0.0f && f13 >= 0.99f) {
            f13 += ((f13 - 0.99f) * ((degrees * 2.0f) / 360.0f)) / 0.01f;
        }
        float fLerp = MathUtils.lerp(1.0f - this.totalTrackLengthFraction, 1.0f, f14);
        float fLerp2 = MathUtils.lerp(0.0f, this.totalTrackLengthFraction, f13);
        float degrees2 = (float) Math.toDegrees(i12 / this.adjustedRadius);
        float degrees3 = ((fLerp2 * 360.0f) - degrees2) - ((float) Math.toDegrees(i13 / this.adjustedRadius));
        float f16 = (fLerp * 360.0f) + degrees2;
        if (degrees3 <= 0.0f) {
            return;
        }
        paint.setAntiAlias(true);
        paint.setColor(i11);
        paint.setStrokeWidth(this.displayedTrackThickness);
        float f17 = degrees * 2.0f;
        if (degrees3 < f17) {
            float f18 = degrees3 / f17;
            paint.setStyle(Paint.Style.FILL);
            drawRoundedBlock(canvas, paint, f16 + (degrees * f18), this.displayedCornerRadius * 2.0f, this.displayedTrackThickness, f18);
            return;
        }
        float f19 = this.adjustedRadius;
        RectF rectF = new RectF(-f19, -f19, f19, f19);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(this.useStrokeCap ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        float f21 = f16 + degrees;
        canvas.drawArc(rectF, f21, degrees3 - f17, false, paint);
        if (this.useStrokeCap || this.displayedCornerRadius <= 0.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        drawRoundedBlock(canvas, paint, f21, this.displayedCornerRadius * 2.0f, this.displayedTrackThickness);
        drawRoundedBlock(canvas, paint, (f16 + degrees3) - degrees, this.displayedCornerRadius * 2.0f, this.displayedTrackThickness);
    }

    private void drawRoundedBlock(@NonNull Canvas canvas, @NonNull Paint paint, float f11, float f12, float f13, float f14) {
        float fMin = (int) Math.min(f13, this.displayedTrackThickness);
        float f15 = f12 / 2.0f;
        float fMin2 = Math.min(f15, (this.displayedCornerRadius * fMin) / this.displayedTrackThickness);
        RectF rectF = new RectF((-fMin) / 2.0f, (-f12) / 2.0f, fMin / 2.0f, f15);
        canvas.save();
        double d11 = f11;
        canvas.translate((float) (this.adjustedRadius * Math.cos(Math.toRadians(d11))), (float) (this.adjustedRadius * Math.sin(Math.toRadians(d11))));
        canvas.rotate(f11);
        canvas.scale(f14, f14);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    private int getSize() {
        S s11 = this.spec;
        return ((CircularProgressIndicatorSpec) s11).indicatorSize + (((CircularProgressIndicatorSpec) s11).indicatorInset * 2);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void fillIndicator(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull DrawingDelegate.ActiveIndicator activeIndicator, @IntRange(from = 0, m970to = 255) int i11) {
        int iCompositeARGBWithAlpha = MaterialColors.compositeARGBWithAlpha(activeIndicator.color, i11);
        float f11 = activeIndicator.startFraction;
        float f12 = activeIndicator.endFraction;
        int i12 = activeIndicator.gapSize;
        drawArc(canvas, paint, f11, f12, iCompositeARGBWithAlpha, i12, i12);
    }

    public CircularDrawingDelegate(@NonNull CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(circularProgressIndicatorSpec);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void adjustCanvas(@NonNull Canvas canvas, @NonNull Rect rect, @FloatRange(from = 0.0d, m969to = 1.0d) float f11, boolean z11, boolean z12) {
        boolean z13;
        float fWidth = rect.width() / getPreferredWidth();
        float fHeight = rect.height() / getPreferredHeight();
        S s11 = this.spec;
        float f12 = (((CircularProgressIndicatorSpec) s11).indicatorSize / 2.0f) + ((CircularProgressIndicatorSpec) s11).indicatorInset;
        canvas.translate((f12 * fWidth) + rect.left, (f12 * fHeight) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(fWidth, fHeight);
        if (((CircularProgressIndicatorSpec) this.spec).indicatorDirection != 0) {
            canvas.scale(1.0f, -1.0f);
        }
        float f13 = -f12;
        canvas.clipRect(f13, f13, f12, f12);
        S s12 = this.spec;
        if (((CircularProgressIndicatorSpec) s12).trackThickness / 2 <= ((CircularProgressIndicatorSpec) s12).trackCornerRadius) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.useStrokeCap = z13;
        this.displayedTrackThickness = ((CircularProgressIndicatorSpec) s12).trackThickness * f11;
        this.displayedCornerRadius = Math.min(((CircularProgressIndicatorSpec) s12).trackThickness / 2, ((CircularProgressIndicatorSpec) s12).trackCornerRadius) * f11;
        S s13 = this.spec;
        float f14 = (((CircularProgressIndicatorSpec) s13).indicatorSize - ((CircularProgressIndicatorSpec) s13).trackThickness) / 2.0f;
        this.adjustedRadius = f14;
        if (z11 || z12) {
            if ((z11 && ((CircularProgressIndicatorSpec) s13).showAnimationBehavior == 2) || (z12 && ((CircularProgressIndicatorSpec) s13).hideAnimationBehavior == 1)) {
                this.adjustedRadius = f14 + (((1.0f - f11) * ((CircularProgressIndicatorSpec) s13).trackThickness) / 2.0f);
            } else if ((z11 && ((CircularProgressIndicatorSpec) s13).showAnimationBehavior == 1) || (z12 && ((CircularProgressIndicatorSpec) s13).hideAnimationBehavior == 2)) {
                this.adjustedRadius = f14 - (((1.0f - f11) * ((CircularProgressIndicatorSpec) s13).trackThickness) / 2.0f);
            }
        }
        if (z12 && ((CircularProgressIndicatorSpec) s13).hideAnimationBehavior == 3) {
            this.totalTrackLengthFraction = f11;
        } else {
            this.totalTrackLengthFraction = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void fillTrack(@NonNull Canvas canvas, @NonNull Paint paint, float f11, float f12, @ColorInt int i11, @IntRange(from = 0, m970to = 255) int i12, int i13) {
        drawArc(canvas, paint, f11, f12, MaterialColors.compositeARGBWithAlpha(i11, i12), i13, i13);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public int getPreferredHeight() {
        return getSize();
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public int getPreferredWidth() {
        return getSize();
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void drawStopIndicator(@NonNull Canvas canvas, @NonNull Paint paint, @ColorInt int i11, @IntRange(from = 0, m970to = 255) int i12) {
    }
}
