package s20;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageView;
import com.theartofdev.edmodo.cropper.CropOverlayView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s20.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class AnimationAnimationListenerC39974c extends Animation implements Animation.AnimationListener {

    /* renamed from: a */
    public final ImageView f145772a;

    /* renamed from: b */
    public final CropOverlayView f145773b;

    /* renamed from: c */
    public final float[] f145774c = new float[8];

    /* renamed from: d */
    public final float[] f145775d = new float[8];

    /* renamed from: e */
    public final RectF f145776e = new RectF();

    /* renamed from: f */
    public final RectF f145777f = new RectF();

    /* renamed from: g */
    public final float[] f145778g = new float[9];

    /* renamed from: h */
    public final float[] f145779h = new float[9];

    /* renamed from: i */
    public final RectF f145780i = new RectF();

    /* renamed from: j */
    public final float[] f145781j = new float[8];

    /* renamed from: k */
    public final float[] f145782k = new float[9];

    /* renamed from: a */
    public void m162570a(float[] fArr, Matrix matrix) {
        System.arraycopy(fArr, 0, this.f145775d, 0, 8);
        this.f145777f.set(this.f145773b.getCropWindowRect());
        matrix.getValues(this.f145779h);
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f11, Transformation transformation) {
        float[] fArr;
        RectF rectF = this.f145780i;
        RectF rectF2 = this.f145776e;
        float f12 = rectF2.left;
        RectF rectF3 = this.f145777f;
        rectF.left = f12 + ((rectF3.left - f12) * f11);
        float f13 = rectF2.top;
        rectF.top = f13 + ((rectF3.top - f13) * f11);
        float f14 = rectF2.right;
        rectF.right = f14 + ((rectF3.right - f14) * f11);
        float f15 = rectF2.bottom;
        rectF.bottom = f15 + ((rectF3.bottom - f15) * f11);
        this.f145773b.setCropWindowRect(rectF);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            fArr = this.f145781j;
            if (i12 >= fArr.length) {
                break;
            }
            float f16 = this.f145774c[i12];
            fArr[i12] = f16 + ((this.f145775d[i12] - f16) * f11);
            i12++;
        }
        this.f145773b.m123481t(fArr, this.f145772a.getWidth(), this.f145772a.getHeight());
        while (true) {
            float[] fArr2 = this.f145782k;
            if (i11 >= fArr2.length) {
                Matrix imageMatrix = this.f145772a.getImageMatrix();
                imageMatrix.setValues(this.f145782k);
                this.f145772a.setImageMatrix(imageMatrix);
                this.f145772a.invalidate();
                this.f145773b.invalidate();
                return;
            }
            float f17 = this.f145778g[i11];
            fArr2[i11] = f17 + ((this.f145779h[i11] - f17) * f11);
            i11++;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f145772a.clearAnimation();
    }

    public AnimationAnimationListenerC39974c(ImageView imageView, CropOverlayView cropOverlayView) {
        this.f145772a = imageView;
        this.f145773b = cropOverlayView;
        setDuration(300L);
        setFillAfter(true);
        setInterpolator(new AccelerateDecelerateInterpolator());
        setAnimationListener(this);
    }

    /* renamed from: b */
    public void m162571b(float[] fArr, Matrix matrix) {
        reset();
        System.arraycopy(fArr, 0, this.f145774c, 0, 8);
        this.f145776e.set(this.f145773b.getCropWindowRect());
        matrix.getValues(this.f145778g);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
