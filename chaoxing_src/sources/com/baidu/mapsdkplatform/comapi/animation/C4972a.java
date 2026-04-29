package com.baidu.mapsdkplatform.comapi.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.Marker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.animation.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4972a extends BDAnimation {

    /* renamed from: a */
    private Animator f13871a = null;

    /* renamed from: b */
    private long f13872b = 0;

    /* renamed from: c */
    private Interpolator f13873c = null;

    /* renamed from: d */
    private Animation.AnimationListener f13874d = null;

    /* renamed from: e */
    private int f13875e = 1;

    /* renamed from: f */
    private int f13876f = 0;

    /* renamed from: g */
    private float[] f13877g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.animation.a$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4972a.this.f13874d != null) {
                C4972a.this.f13874d.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4972a.this.f13874d != null) {
                C4972a.this.f13874d.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4972a.this.f13874d != null) {
                C4972a.this.f13874d.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4972a.this.f13874d != null) {
                C4972a.this.f13874d.onAnimationStart();
            }
        }
    }

    /* renamed from: a */
    public int m14834a() {
        return this.f13875e;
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
        Animator animator = this.f13871a;
        if (animator != null) {
            animator.cancel();
            this.f13871a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f13874d = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j11) {
        if (j11 < 0) {
            j11 = 0;
        }
        this.f13872b = j11;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f13873c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i11) {
        if (i11 > 0 || i11 == -1) {
            this.f13876f = i11;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i11) {
        this.f13875e = i11;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f13871a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    public C4972a(float... fArr) {
        this.f13877g = fArr;
    }

    @TargetApi(11)
    /* renamed from: a */
    public ObjectAnimator m14835a(Marker marker) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(marker, "alpha", this.f13877g);
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setRepeatCount(this.f13876f);
            objectAnimatorOfFloat.setRepeatMode(m14834a());
            objectAnimatorOfFloat.setDuration(this.f13872b);
            Interpolator interpolator = this.f13873c;
            if (interpolator != null) {
                objectAnimatorOfFloat.setInterpolator(interpolator);
            }
        }
        return objectAnimatorOfFloat;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM14835a = m14835a(marker);
        this.f13871a = objectAnimatorM14835a;
        addAnimationListener(objectAnimatorM14835a);
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i11) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
    }
}
