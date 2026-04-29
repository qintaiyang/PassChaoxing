package com.baidu.mapsdkplatform.comapi.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.Marker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.animation.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4448c extends BDAnimation {

    /* renamed from: a */
    private Animator f12159a = null;

    /* renamed from: b */
    private long f12160b = 0;

    /* renamed from: c */
    private Interpolator f12161c = null;

    /* renamed from: d */
    private Animation.AnimationListener f12162d = null;

    /* renamed from: e */
    private int f12163e = 1;

    /* renamed from: f */
    private int f12164f = 0;

    /* renamed from: g */
    private float[] f12165g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.animation.c$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4448c.this.f12162d != null) {
                C4448c.this.f12162d.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4448c.this.f12162d != null) {
                C4448c.this.f12162d.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4448c.this.f12162d != null) {
                C4448c.this.f12162d.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4448c.this.f12162d != null) {
                C4448c.this.f12162d.onAnimationStart();
            }
        }
    }

    /* renamed from: a */
    public int m11559a() {
        return this.f12163e;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void addAnimationListener(Animator animator) {
        if (animator == null) {
            return;
        }
        animator.addListener(new a());
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void cancelAnimation() {
        Animator animator = this.f12159a;
        if (animator != null) {
            animator.cancel();
            this.f12159a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f12162d = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j9) {
        if (j9 < 0) {
            j9 = 0;
        }
        this.f12160b = j9;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f12161c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i9) {
        if (i9 > 0 || i9 == -1) {
            this.f12164f = i9;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i9) {
        this.f12163e = i9;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f12159a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    public C4448c(float... fArr) {
        this.f12165g = fArr;
    }

    @TargetApi(11)
    /* renamed from: a */
    public ObjectAnimator m11560a(Marker marker) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(marker, "rotate", this.f12165g);
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setRepeatCount(this.f12164f);
            objectAnimatorOfFloat.setRepeatMode(m11559a());
            objectAnimatorOfFloat.setDuration(this.f12160b);
            Interpolator interpolator = this.f12161c;
            if (interpolator != null) {
                objectAnimatorOfFloat.setInterpolator(interpolator);
            }
        }
        return objectAnimatorOfFloat;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM11560a = m11560a(marker);
        this.f12159a = objectAnimatorM11560a;
        addAnimationListener(objectAnimatorM11560a);
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i9) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
    }
}
