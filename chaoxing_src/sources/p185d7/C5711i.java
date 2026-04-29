package p185d7;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.chaoxing.aivoiceui.image.crop.AiCameraOverlay;
import com.chaoxing.aivoiceui.image.crop.AiCropOverlay;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d7.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5711i {

    /* renamed from: a */
    public ValueAnimator f17745a;

    /* renamed from: b */
    public ValueAnimator f17746b;

    /* renamed from: c */
    public View[] f17747c;

    /* renamed from: d */
    public AiCameraOverlay f17748d;

    /* renamed from: e */
    public final ValueAnimator[] f17749e = new ValueAnimator[4];

    /* renamed from: g */
    public void m19228g(View... viewArr) {
        this.f17747c = viewArr;
        if (viewArr != null) {
            for (View view : viewArr) {
                if (view instanceof AiCameraOverlay) {
                    this.f17748d = (AiCameraOverlay) view;
                }
            }
        }
    }

    /* renamed from: h */
    public ValueAnimator m19229h(int i9, int i10) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(new LinearInterpolator());
        valueAnimator.setDuration(200L);
        valueAnimator.setIntValues(i9, i10);
        return valueAnimator;
    }

    /* renamed from: i */
    public void m19230i(int i9, int i10) {
        if (this.f17745a == null) {
            this.f17745a = new ValueAnimator();
        }
        this.f17745a.setInterpolator(new LinearInterpolator());
        this.f17745a.setDuration(200L);
        this.f17745a.removeAllUpdateListeners();
        this.f17745a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d7.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5711i.m19227f(this.f17739a, valueAnimator);
            }
        });
        this.f17745a.setIntValues(i9, i10);
        this.f17745a.start();
    }

    /* renamed from: j */
    public void m19231j(int i9) {
        if (this.f17748d == null) {
            return;
        }
        if (this.f17746b == null) {
            this.f17746b = new ValueAnimator();
        }
        this.f17746b.setInterpolator(new LinearInterpolator());
        this.f17746b.setDuration(200L);
        this.f17746b.removeAllUpdateListeners();
        this.f17746b.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d7.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5711i.m19226e(this.f17740a, valueAnimator);
            }
        });
        AiCameraOverlay aiCameraOverlay = this.f17748d;
        this.f17746b.setIntValues(i9 == 0 ? aiCameraOverlay.getVerticalWidth() : aiCameraOverlay.getHorizontalWidth(), i9 == 0 ? this.f17748d.getHorizontalWidth() : this.f17748d.getVerticalWidth());
        this.f17746b.start();
    }

    /* renamed from: k */
    public void m19232k(final AiCropOverlay aiCropOverlay, Rect rect, Rect rect2) {
        ValueAnimator[] valueAnimatorArr = this.f17749e;
        if (valueAnimatorArr[0] == null) {
            valueAnimatorArr[0] = m19229h(rect.left, rect2.left);
        }
        this.f17749e[0].removeAllUpdateListeners();
        this.f17749e[0].addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d7.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5711i.m19223b(aiCropOverlay, valueAnimator);
            }
        });
        this.f17749e[0].start();
        ValueAnimator[] valueAnimatorArr2 = this.f17749e;
        if (valueAnimatorArr2[1] == null) {
            valueAnimatorArr2[1] = m19229h(rect.top, rect2.top);
        }
        this.f17749e[1].removeAllUpdateListeners();
        this.f17749e[1].addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d7.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5711i.m19224c(aiCropOverlay, valueAnimator);
            }
        });
        this.f17749e[1].start();
        ValueAnimator[] valueAnimatorArr3 = this.f17749e;
        if (valueAnimatorArr3[2] == null) {
            valueAnimatorArr3[2] = m19229h(rect.right, rect2.right);
        }
        this.f17749e[2].removeAllUpdateListeners();
        this.f17749e[2].addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d7.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5711i.m19222a(aiCropOverlay, valueAnimator);
            }
        });
        this.f17749e[2].start();
        ValueAnimator[] valueAnimatorArr4 = this.f17749e;
        if (valueAnimatorArr4[3] == null) {
            valueAnimatorArr4[3] = m19229h(rect.bottom, rect2.bottom);
        }
        this.f17749e[3].removeAllUpdateListeners();
        this.f17749e[3].addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d7.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C5711i.m19225d(aiCropOverlay, valueAnimator);
            }
        });
        this.f17749e[3].start();
    }

    /* renamed from: a */
    public static /* synthetic */ void m19222a(AiCropOverlay aiCropOverlay, ValueAnimator valueAnimator) {
        aiCropOverlay.getCropRect().right = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        aiCropOverlay.postInvalidate();
    }

    /* renamed from: b */
    public static /* synthetic */ void m19223b(AiCropOverlay aiCropOverlay, ValueAnimator valueAnimator) {
        aiCropOverlay.getCropRect().left = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        aiCropOverlay.postInvalidate();
    }

    /* renamed from: c */
    public static /* synthetic */ void m19224c(AiCropOverlay aiCropOverlay, ValueAnimator valueAnimator) {
        aiCropOverlay.getCropRect().top = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        aiCropOverlay.postInvalidate();
    }

    /* renamed from: d */
    public static /* synthetic */ void m19225d(AiCropOverlay aiCropOverlay, ValueAnimator valueAnimator) {
        aiCropOverlay.getCropRect().bottom = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        aiCropOverlay.postInvalidate();
    }

    /* renamed from: e */
    public static /* synthetic */ void m19226e(C5711i c5711i, ValueAnimator valueAnimator) {
        c5711i.getClass();
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        AiCameraOverlay aiCameraOverlay = c5711i.f17748d;
        if (aiCameraOverlay != null) {
            aiCameraOverlay.setCropWidth(iIntValue);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m19227f(C5711i c5711i, ValueAnimator valueAnimator) {
        c5711i.getClass();
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        View[] viewArr = c5711i.f17747c;
        if (viewArr != null) {
            for (View view : viewArr) {
                view.setRotation(iIntValue);
            }
        }
    }
}
