package com.baidu.mapsdkplatform.comapi.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.Marker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.animation.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4976e extends BDAnimation {

    /* renamed from: a */
    private Animator f13902a = null;

    /* renamed from: b */
    private long f13903b = 0;

    /* renamed from: c */
    private Interpolator f13904c = null;

    /* renamed from: d */
    private Animation.AnimationListener f13905d = null;

    /* renamed from: e */
    private int f13906e = 1;

    /* renamed from: f */
    private int f13907f = 0;

    /* renamed from: g */
    private float[] f13908g;

    /* renamed from: h */
    private int f13909h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.animation.e$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4976e.this.f13905d != null) {
                C4976e.this.f13905d.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4976e.this.f13905d != null) {
                C4976e.this.f13905d.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4976e.this.f13905d != null) {
                C4976e.this.f13905d.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4976e.this.f13905d != null) {
                C4976e.this.f13905d.onAnimationStart();
            }
        }
    }

    /* renamed from: a */
    public int m14846a() {
        return this.f13906e;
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
        Animator animator = this.f13902a;
        if (animator != null) {
            animator.cancel();
            this.f13902a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f13905d = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j11) {
        if (j11 < 0) {
            j11 = 0;
        }
        this.f13903b = j11;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f13904c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i11) {
        if (i11 > 0 || i11 == -1) {
            this.f13907f = i11;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i11) {
        this.f13906e = i11;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f13902a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    public C4976e(int i11, float... fArr) {
        this.f13908g = fArr;
        this.f13909h = i11;
    }

    @TargetApi(11)
    /* renamed from: a */
    public ObjectAnimator m14847a(Marker marker) {
        ObjectAnimator objectAnimatorOfFloat;
        int i11 = this.f13909h;
        if (i11 == 1) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(marker, "scaleX", this.f13908g);
        } else {
            objectAnimatorOfFloat = i11 == 2 ? ObjectAnimator.ofFloat(marker, "scaleY", this.f13908g) : null;
        }
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setRepeatCount(this.f13907f);
            objectAnimatorOfFloat.setRepeatMode(m14846a());
            objectAnimatorOfFloat.setDuration(this.f13903b);
            Interpolator interpolator = this.f13904c;
            if (interpolator != null) {
                objectAnimatorOfFloat.setInterpolator(interpolator);
            }
        }
        return objectAnimatorOfFloat;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM14847a = m14847a(marker);
        this.f13902a = objectAnimatorM14847a;
        addAnimationListener(objectAnimatorM14847a);
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i11) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
    }
}
