package com.baidu.mapsdkplatform.comapi.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.Marker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.animation.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4975d extends BDAnimation {

    /* renamed from: a */
    private Animator f13894a = null;

    /* renamed from: b */
    private long f13895b = 0;

    /* renamed from: c */
    private Interpolator f13896c = null;

    /* renamed from: d */
    private Animation.AnimationListener f13897d = null;

    /* renamed from: e */
    private int f13898e = 1;

    /* renamed from: f */
    private int f13899f = 0;

    /* renamed from: g */
    private float[] f13900g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.animation.d$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4975d.this.f13897d != null) {
                C4975d.this.f13897d.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4975d.this.f13897d != null) {
                C4975d.this.f13897d.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4975d.this.f13897d != null) {
                C4975d.this.f13897d.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4975d.this.f13897d != null) {
                C4975d.this.f13897d.onAnimationStart();
            }
        }
    }

    /* renamed from: a */
    public int m14843a() {
        return this.f13898e;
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
        Animator animator = this.f13894a;
        if (animator != null) {
            animator.cancel();
            this.f13894a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f13897d = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j11) {
        if (j11 < 0) {
            j11 = 0;
        }
        this.f13895b = j11;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f13896c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i11) {
        if (i11 > 0 || i11 == -1) {
            this.f13899f = i11;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i11) {
        this.f13898e = i11;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f13894a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    public C4975d(float... fArr) {
        this.f13900g = fArr;
    }

    @TargetApi(11)
    /* renamed from: a */
    public ObjectAnimator m14844a(Marker marker) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(marker, "scale", this.f13900g);
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setRepeatCount(this.f13899f);
            objectAnimatorOfFloat.setRepeatMode(m14843a());
            objectAnimatorOfFloat.setDuration(this.f13895b);
            Interpolator interpolator = this.f13896c;
            if (interpolator != null) {
                objectAnimatorOfFloat.setInterpolator(interpolator);
            }
        }
        return objectAnimatorOfFloat;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM14844a = m14844a(marker);
        this.f13894a = objectAnimatorM14844a;
        addAnimationListener(objectAnimatorM14844a);
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i11) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
    }
}
