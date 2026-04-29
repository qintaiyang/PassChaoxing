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
public class C4450e extends BDAnimation {

    /* renamed from: a */
    private Animator f12175a = null;

    /* renamed from: b */
    private long f12176b = 0;

    /* renamed from: c */
    private Interpolator f12177c = null;

    /* renamed from: d */
    private Animation.AnimationListener f12178d = null;

    /* renamed from: e */
    private int f12179e = 1;

    /* renamed from: f */
    private int f12180f = 0;

    /* renamed from: g */
    private float[] f12181g;

    /* renamed from: h */
    private int f12182h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.animation.e$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4450e.this.f12178d != null) {
                C4450e.this.f12178d.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4450e.this.f12178d != null) {
                C4450e.this.f12178d.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4450e.this.f12178d != null) {
                C4450e.this.f12178d.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4450e.this.f12178d != null) {
                C4450e.this.f12178d.onAnimationStart();
            }
        }
    }

    /* renamed from: a */
    public int m11565a() {
        return this.f12179e;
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
        Animator animator = this.f12175a;
        if (animator != null) {
            animator.cancel();
            this.f12175a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f12178d = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j9) {
        if (j9 < 0) {
            j9 = 0;
        }
        this.f12176b = j9;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f12177c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i9) {
        if (i9 > 0 || i9 == -1) {
            this.f12180f = i9;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i9) {
        this.f12179e = i9;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f12175a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    public C4450e(int i9, float... fArr) {
        this.f12181g = fArr;
        this.f12182h = i9;
    }

    @TargetApi(11)
    /* renamed from: a */
    public ObjectAnimator m11566a(Marker marker) {
        ObjectAnimator objectAnimatorOfFloat;
        int i9 = this.f12182h;
        if (i9 == 1) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(marker, "scaleX", this.f12181g);
        } else {
            objectAnimatorOfFloat = i9 == 2 ? ObjectAnimator.ofFloat(marker, "scaleY", this.f12181g) : null;
        }
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setRepeatCount(this.f12180f);
            objectAnimatorOfFloat.setRepeatMode(m11565a());
            objectAnimatorOfFloat.setDuration(this.f12176b);
            Interpolator interpolator = this.f12177c;
            if (interpolator != null) {
                objectAnimatorOfFloat.setInterpolator(interpolator);
            }
        }
        return objectAnimatorOfFloat;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM11566a = m11566a(marker);
        this.f12175a = objectAnimatorM11566a;
        addAnimationListener(objectAnimatorM11566a);
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i9) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
    }
}
