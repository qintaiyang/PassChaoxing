package p714kc;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageView;
import com.chaoxing.imageeditlibrary.coper.CropOverlayView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kc.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class AnimationAnimationListenerC35299b extends Animation implements Animation.AnimationListener {

    /* renamed from: a */
    public final ImageView f133302a;

    /* renamed from: b */
    public final CropOverlayView f133303b;

    /* renamed from: c */
    public final float[] f133304c = new float[8];

    /* renamed from: d */
    public final float[] f133305d = new float[8];

    /* renamed from: e */
    public final RectF f133306e = new RectF();

    /* renamed from: f */
    public final RectF f133307f = new RectF();

    /* renamed from: g */
    public final float[] f133308g = new float[9];

    /* renamed from: h */
    public final float[] f133309h = new float[9];

    /* renamed from: i */
    public final RectF f133310i = new RectF();

    /* renamed from: j */
    public final float[] f133311j = new float[8];

    /* renamed from: k */
    public final float[] f133312k = new float[9];

    /* renamed from: a */
    public void m140466a(float[] fArr, Matrix matrix) {
        System.arraycopy(fArr, 0, this.f133305d, 0, 8);
        this.f133307f.set(this.f133303b.getCropWindowRect());
        matrix.getValues(this.f133309h);
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f11, Transformation transformation) {
        float[] fArr;
        RectF rectF = this.f133310i;
        RectF rectF2 = this.f133306e;
        float f12 = rectF2.left;
        RectF rectF3 = this.f133307f;
        rectF.left = f12 + ((rectF3.left - f12) * f11);
        float f13 = rectF2.top;
        rectF.top = f13 + ((rectF3.top - f13) * f11);
        float f14 = rectF2.right;
        rectF.right = f14 + ((rectF3.right - f14) * f11);
        float f15 = rectF2.bottom;
        rectF.bottom = f15 + ((rectF3.bottom - f15) * f11);
        this.f133303b.setCropWindowRect(rectF);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            fArr = this.f133311j;
            if (i12 >= fArr.length) {
                break;
            }
            float f16 = this.f133304c[i12];
            fArr[i12] = f16 + ((this.f133305d[i12] - f16) * f11);
            i12++;
        }
        this.f133303b.m28014t(fArr, this.f133302a.getWidth(), this.f133302a.getHeight());
        while (true) {
            float[] fArr2 = this.f133312k;
            if (i11 >= fArr2.length) {
                Matrix imageMatrix = this.f133302a.getImageMatrix();
                imageMatrix.setValues(this.f133312k);
                this.f133302a.setImageMatrix(imageMatrix);
                this.f133302a.invalidate();
                this.f133303b.invalidate();
                return;
            }
            float f17 = this.f133308g[i11];
            fArr2[i11] = f17 + ((this.f133309h[i11] - f17) * f11);
            i11++;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f133302a.clearAnimation();
    }

    public AnimationAnimationListenerC35299b(ImageView imageView, CropOverlayView cropOverlayView) {
        this.f133302a = imageView;
        this.f133303b = cropOverlayView;
        setDuration(300L);
        setFillAfter(true);
        setInterpolator(new AccelerateDecelerateInterpolator());
        setAnimationListener(this);
    }

    /* renamed from: b */
    public void m140467b(float[] fArr, Matrix matrix) {
        reset();
        System.arraycopy(fArr, 0, this.f133304c, 0, 8);
        this.f133306e.set(this.f133303b.getCropWindowRect());
        matrix.getValues(this.f133308g);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
