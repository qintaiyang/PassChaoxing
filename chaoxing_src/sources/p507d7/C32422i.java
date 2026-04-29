package p507d7;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.chaoxing.aivoiceui.image.crop.AiCameraOverlay;
import com.chaoxing.aivoiceui.image.crop.AiCropOverlay;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d7.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32422i {

    /* renamed from: a */
    public ValueAnimator f125430a;

    /* renamed from: b */
    public ValueAnimator f125431b;

    /* renamed from: c */
    public View[] f125432c;

    /* renamed from: d */
    public AiCameraOverlay f125433d;

    /* renamed from: e */
    public final ValueAnimator[] f125434e = new ValueAnimator[4];

    /* renamed from: g */
    public void m132063g(View... viewArr) {
        this.f125432c = viewArr;
        if (viewArr != null) {
            for (View view : viewArr) {
                if (view instanceof AiCameraOverlay) {
                    this.f125433d = (AiCameraOverlay) view;
                }
            }
        }
    }

    /* renamed from: h */
    public ValueAnimator m132064h(int i11, int i12) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(new LinearInterpolator());
        valueAnimator.setDuration(200L);
        valueAnimator.setIntValues(i11, i12);
        return valueAnimator;
    }

    /* renamed from: i */
    public void m132065i(int i11, int i12) {
        if (this.f125430a == null) {
            this.f125430a = new ValueAnimator();
        }
        this.f125430a.setInterpolator(new LinearInterpolator());
        this.f125430a.setDuration(200L);
        this.f125430a.removeAllUpdateListeners();
        this.f125430a.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d7.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C32422i.m132062f(this.f125424a, valueAnimator);
            }
        });
        this.f125430a.setIntValues(i11, i12);
        this.f125430a.start();
    }

    /* renamed from: j */
    public void m132066j(int i11) {
        if (this.f125433d == null) {
            return;
        }
        if (this.f125431b == null) {
            this.f125431b = new ValueAnimator();
        }
        this.f125431b.setInterpolator(new LinearInterpolator());
        this.f125431b.setDuration(200L);
        this.f125431b.removeAllUpdateListeners();
        this.f125431b.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d7.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C32422i.m132061e(this.f125425a, valueAnimator);
            }
        });
        AiCameraOverlay aiCameraOverlay = this.f125433d;
        this.f125431b.setIntValues(i11 == 0 ? aiCameraOverlay.getVerticalWidth() : aiCameraOverlay.getHorizontalWidth(), i11 == 0 ? this.f125433d.getHorizontalWidth() : this.f125433d.getVerticalWidth());
        this.f125431b.start();
    }

    /* renamed from: k */
    public void m132067k(final AiCropOverlay aiCropOverlay, Rect rect, Rect rect2) {
        ValueAnimator[] valueAnimatorArr = this.f125434e;
        if (valueAnimatorArr[0] == null) {
            valueAnimatorArr[0] = m132064h(rect.left, rect2.left);
        }
        this.f125434e[0].removeAllUpdateListeners();
        this.f125434e[0].addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d7.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C32422i.m132058b(aiCropOverlay, valueAnimator);
            }
        });
        this.f125434e[0].start();
        ValueAnimator[] valueAnimatorArr2 = this.f125434e;
        if (valueAnimatorArr2[1] == null) {
            valueAnimatorArr2[1] = m132064h(rect.top, rect2.top);
        }
        this.f125434e[1].removeAllUpdateListeners();
        this.f125434e[1].addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d7.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C32422i.m132059c(aiCropOverlay, valueAnimator);
            }
        });
        this.f125434e[1].start();
        ValueAnimator[] valueAnimatorArr3 = this.f125434e;
        if (valueAnimatorArr3[2] == null) {
            valueAnimatorArr3[2] = m132064h(rect.right, rect2.right);
        }
        this.f125434e[2].removeAllUpdateListeners();
        this.f125434e[2].addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d7.g
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C32422i.m132057a(aiCropOverlay, valueAnimator);
            }
        });
        this.f125434e[2].start();
        ValueAnimator[] valueAnimatorArr4 = this.f125434e;
        if (valueAnimatorArr4[3] == null) {
            valueAnimatorArr4[3] = m132064h(rect.bottom, rect2.bottom);
        }
        this.f125434e[3].removeAllUpdateListeners();
        this.f125434e[3].addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: d7.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C32422i.m132060d(aiCropOverlay, valueAnimator);
            }
        });
        this.f125434e[3].start();
    }

    /* renamed from: a */
    public static /* synthetic */ void m132057a(AiCropOverlay aiCropOverlay, ValueAnimator valueAnimator) {
        aiCropOverlay.getCropRect().right = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        aiCropOverlay.postInvalidate();
    }

    /* renamed from: b */
    public static /* synthetic */ void m132058b(AiCropOverlay aiCropOverlay, ValueAnimator valueAnimator) {
        aiCropOverlay.getCropRect().left = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        aiCropOverlay.postInvalidate();
    }

    /* renamed from: c */
    public static /* synthetic */ void m132059c(AiCropOverlay aiCropOverlay, ValueAnimator valueAnimator) {
        aiCropOverlay.getCropRect().top = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        aiCropOverlay.postInvalidate();
    }

    /* renamed from: d */
    public static /* synthetic */ void m132060d(AiCropOverlay aiCropOverlay, ValueAnimator valueAnimator) {
        aiCropOverlay.getCropRect().bottom = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        aiCropOverlay.postInvalidate();
    }

    /* renamed from: e */
    public static /* synthetic */ void m132061e(C32422i c32422i, ValueAnimator valueAnimator) {
        c32422i.getClass();
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        AiCameraOverlay aiCameraOverlay = c32422i.f125433d;
        if (aiCameraOverlay != null) {
            aiCameraOverlay.setCropWidth(iIntValue);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m132062f(C32422i c32422i, ValueAnimator valueAnimator) {
        c32422i.getClass();
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        View[] viewArr = c32422i.f125432c;
        if (viewArr != null) {
            for (View view : viewArr) {
                view.setRotation(iIntValue);
            }
        }
    }
}
