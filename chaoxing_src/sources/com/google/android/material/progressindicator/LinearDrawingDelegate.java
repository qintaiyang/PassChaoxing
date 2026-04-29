package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.math.MathUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.progressindicator.DrawingDelegate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class LinearDrawingDelegate extends DrawingDelegate<LinearProgressIndicatorSpec> {
    private float displayedCornerRadius;
    private float displayedTrackThickness;

    @FloatRange(from = 0.0d, m969to = 1.0d)
    private float totalTrackLengthFraction;
    private float trackLength;
    private boolean useStrokeCap;

    private void drawLine(@NonNull Canvas canvas, @NonNull Paint paint, float f11, float f12, @ColorInt int i11, @Px int i12, @Px int i13) {
        float f13;
        float fClamp = MathUtils.clamp(f11, 0.0f, 1.0f);
        float fClamp2 = MathUtils.clamp(f12, 0.0f, 1.0f);
        float fLerp = com.google.android.material.math.MathUtils.lerp(1.0f - this.totalTrackLengthFraction, 1.0f, fClamp);
        float fLerp2 = com.google.android.material.math.MathUtils.lerp(1.0f - this.totalTrackLengthFraction, 1.0f, fClamp2);
        int iClamp = (int) ((i12 * MathUtils.clamp(fLerp, 0.0f, 0.01f)) / 0.01f);
        int iClamp2 = (int) ((i13 * (1.0f - MathUtils.clamp(fLerp2, 0.99f, 1.0f))) / 0.01f);
        float f14 = this.trackLength;
        int i14 = (int) ((fLerp * f14) + iClamp);
        int i15 = (int) ((fLerp2 * f14) - iClamp2);
        float f15 = (-f14) / 2.0f;
        if (i14 <= i15) {
            float f16 = this.displayedCornerRadius;
            float f17 = i14 + f16;
            float f18 = i15 - f16;
            float f19 = f16 * 2.0f;
            paint.setColor(i11);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.displayedTrackThickness);
            if (f17 >= f18) {
                drawRoundedBlock(canvas, paint, new PointF(f17 + f15, 0.0f), new PointF(f18 + f15, 0.0f), f19, this.displayedTrackThickness);
                return;
            }
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(this.useStrokeCap ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            float f21 = f17 + f15;
            float f22 = f18 + f15;
            canvas.drawLine(f21, 0.0f, f22, 0.0f, paint);
            if (this.useStrokeCap || this.displayedCornerRadius <= 0.0f) {
                return;
            }
            paint.setStyle(Paint.Style.FILL);
            if (f17 > 0.0f) {
                f13 = f19;
                drawRoundedBlock(canvas, paint, new PointF(f21, 0.0f), f13, this.displayedTrackThickness);
            } else {
                f13 = f19;
            }
            if (f18 < this.trackLength) {
                drawRoundedBlock(canvas, paint, new PointF(f22, 0.0f), f13, this.displayedTrackThickness);
            }
        }
    }

    private void drawRoundedBlock(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull PointF pointF, float f11, float f12) {
        drawRoundedBlock(canvas, paint, pointF, null, f11, f12);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public int getPreferredWidth() {
        return -1;
    }

    private void drawRoundedBlock(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull PointF pointF, @Nullable PointF pointF2, float f11, float f12) {
        float fMin = Math.min(f12, this.displayedTrackThickness);
        float f13 = f11 / 2.0f;
        float fMin2 = Math.min(f13, (this.displayedCornerRadius * fMin) / this.displayedTrackThickness);
        RectF rectF = new RectF((-f11) / 2.0f, (-fMin) / 2.0f, f13, fMin / 2.0f);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (pointF2 != null) {
            canvas.translate(pointF2.x, pointF2.y);
            Path path = new Path();
            path.addRoundRect(rectF, fMin2, fMin2, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.translate(-pointF2.x, -pointF2.y);
        }
        canvas.translate(pointF.x, pointF.y);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void fillIndicator(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull DrawingDelegate.ActiveIndicator activeIndicator, int i11) {
        int iCompositeARGBWithAlpha = MaterialColors.compositeARGBWithAlpha(activeIndicator.color, i11);
        float f11 = activeIndicator.startFraction;
        float f12 = activeIndicator.endFraction;
        int i12 = activeIndicator.gapSize;
        drawLine(canvas, paint, f11, f12, iCompositeARGBWithAlpha, i12, i12);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public int getPreferredHeight() {
        return ((LinearProgressIndicatorSpec) this.spec).trackThickness;
    }

    public LinearDrawingDelegate(@NonNull LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(linearProgressIndicatorSpec);
        this.trackLength = 300.0f;
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void adjustCanvas(@NonNull Canvas canvas, @NonNull Rect rect, @FloatRange(from = 0.0d, m969to = 1.0d) float f11, boolean z11, boolean z12) {
        boolean z13;
        this.trackLength = rect.width();
        float f12 = ((LinearProgressIndicatorSpec) this.spec).trackThickness;
        canvas.translate(rect.left + (rect.width() / 2.0f), rect.top + (rect.height() / 2.0f) + Math.max(0.0f, (rect.height() - f12) / 2.0f));
        if (((LinearProgressIndicatorSpec) this.spec).drawHorizontallyInverse) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f13 = this.trackLength / 2.0f;
        float f14 = f12 / 2.0f;
        canvas.clipRect(-f13, -f14, f13, f14);
        S s11 = this.spec;
        if (((LinearProgressIndicatorSpec) s11).trackThickness / 2 == ((LinearProgressIndicatorSpec) s11).trackCornerRadius) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.useStrokeCap = z13;
        this.displayedTrackThickness = ((LinearProgressIndicatorSpec) s11).trackThickness * f11;
        this.displayedCornerRadius = Math.min(((LinearProgressIndicatorSpec) s11).trackThickness / 2, ((LinearProgressIndicatorSpec) s11).trackCornerRadius) * f11;
        if (z11 || z12) {
            if ((z11 && ((LinearProgressIndicatorSpec) this.spec).showAnimationBehavior == 2) || (z12 && ((LinearProgressIndicatorSpec) this.spec).hideAnimationBehavior == 1)) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z11 || (z12 && ((LinearProgressIndicatorSpec) this.spec).hideAnimationBehavior != 3)) {
                canvas.translate(0.0f, (((LinearProgressIndicatorSpec) this.spec).trackThickness * (1.0f - f11)) / 2.0f);
            }
        }
        if (z12 && ((LinearProgressIndicatorSpec) this.spec).hideAnimationBehavior == 3) {
            this.totalTrackLengthFraction = f11;
        } else {
            this.totalTrackLengthFraction = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void drawStopIndicator(@NonNull Canvas canvas, @NonNull Paint paint, @ColorInt int i11, @IntRange(from = 0, m970to = 255) int i12) {
        int iCompositeARGBWithAlpha = MaterialColors.compositeARGBWithAlpha(i11, i12);
        if (((LinearProgressIndicatorSpec) this.spec).trackStopIndicatorSize > 0 && iCompositeARGBWithAlpha != 0) {
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(iCompositeARGBWithAlpha);
            PointF pointF = new PointF((this.trackLength / 2.0f) - (this.displayedTrackThickness / 2.0f), 0.0f);
            S s11 = this.spec;
            drawRoundedBlock(canvas, paint, pointF, ((LinearProgressIndicatorSpec) s11).trackStopIndicatorSize, ((LinearProgressIndicatorSpec) s11).trackStopIndicatorSize);
        }
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    public void fillTrack(@NonNull Canvas canvas, @NonNull Paint paint, float f11, float f12, int i11, int i12, @Px int i13) {
        drawLine(canvas, paint, f11, f12, MaterialColors.compositeARGBWithAlpha(i11, i12), i13, i13);
    }
}
