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
public class C4974c extends BDAnimation {

    /* renamed from: a */
    private Animator f13886a = null;

    /* renamed from: b */
    private long f13887b = 0;

    /* renamed from: c */
    private Interpolator f13888c = null;

    /* renamed from: d */
    private Animation.AnimationListener f13889d = null;

    /* renamed from: e */
    private int f13890e = 1;

    /* renamed from: f */
    private int f13891f = 0;

    /* renamed from: g */
    private float[] f13892g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.animation.c$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4974c.this.f13889d != null) {
                C4974c.this.f13889d.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4974c.this.f13889d != null) {
                C4974c.this.f13889d.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4974c.this.f13889d != null) {
                C4974c.this.f13889d.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4974c.this.f13889d != null) {
                C4974c.this.f13889d.onAnimationStart();
            }
        }
    }

    /* renamed from: a */
    public int m14840a() {
        return this.f13890e;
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
        Animator animator = this.f13886a;
        if (animator != null) {
            animator.cancel();
            this.f13886a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f13889d = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j11) {
        if (j11 < 0) {
            j11 = 0;
        }
        this.f13887b = j11;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f13888c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i11) {
        if (i11 > 0 || i11 == -1) {
            this.f13891f = i11;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i11) {
        this.f13890e = i11;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f13886a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    public C4974c(float... fArr) {
        this.f13892g = fArr;
    }

    @TargetApi(11)
    /* renamed from: a */
    public ObjectAnimator m14841a(Marker marker) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(marker, "rotate", this.f13892g);
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setRepeatCount(this.f13891f);
            objectAnimatorOfFloat.setRepeatMode(m14840a());
            objectAnimatorOfFloat.setDuration(this.f13887b);
            Interpolator interpolator = this.f13888c;
            if (interpolator != null) {
                objectAnimatorOfFloat.setInterpolator(interpolator);
            }
        }
        return objectAnimatorOfFloat;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM14841a = m14841a(marker);
        this.f13886a = objectAnimatorM14841a;
        addAnimationListener(objectAnimatorM14841a);
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i11) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
    }
}
