package w10;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w10.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41105c extends AbstractC41103a implements Animatable, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: e */
    public ValueAnimator f149263e;

    /* renamed from: b */
    public int f149260b = 0;

    /* renamed from: c */
    public int f149261c = 0;

    /* renamed from: d */
    public int f149262d = 0;

    /* renamed from: f */
    public Path f149264f = new Path();

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f149263e.isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f149263e.isRunning()) {
            return;
        }
        this.f149263e.addUpdateListener(this);
        this.f149263e.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f149263e.isRunning()) {
            this.f149263e.removeAllListeners();
            this.f149263e.removeAllUpdateListeners();
            this.f149263e.cancel();
        }
    }

    public C41105c() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(30, 3600);
        this.f149263e = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(10000L);
        this.f149263e.setInterpolator(null);
        this.f149263e.setRepeatCount(-1);
        this.f149263e.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        float f11 = iWidth;
        float fMax = Math.max(1.0f, f11 / 22.0f);
        if (this.f149260b != iWidth || this.f149261c != iHeight) {
            this.f149264f.reset();
            Path path = this.f149264f;
            float f12 = f11 - fMax;
            float f13 = iHeight / 2.0f;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(f12, f13, fMax, direction);
            float f14 = f11 - (5.0f * fMax);
            this.f149264f.addRect(f14, f13 - fMax, f12, f13 + fMax, direction);
            this.f149264f.addCircle(f14, f13, fMax, direction);
            this.f149260b = iWidth;
            this.f149261c = iHeight;
        }
        canvas.save();
        float f15 = f11 / 2.0f;
        float f16 = iHeight / 2.0f;
        canvas.rotate(this.f149262d, f15, f16);
        for (int i11 = 0; i11 < 12; i11++) {
            this.f149245a.setAlpha((i11 + 5) * 17);
            canvas.rotate(30.0f, f15, f16);
            canvas.drawPath(this.f149264f, this.f149245a);
        }
        canvas.restore();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f149262d = (((Integer) valueAnimator.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }
}
