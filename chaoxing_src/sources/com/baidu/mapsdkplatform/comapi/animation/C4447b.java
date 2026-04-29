package com.baidu.mapsdkplatform.comapi.animation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.AlphaAnimation;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.animation.RotateAnimation;
import com.baidu.mapapi.animation.ScaleAnimation;
import com.baidu.mapapi.animation.SingleScaleAnimation;
import com.baidu.mapapi.animation.Transformation;
import com.baidu.mapapi.map.Marker;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.animation.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4447b extends BDAnimation {

    /* renamed from: a */
    private Animator f12152a = null;

    /* renamed from: b */
    private long f12153b = 0;

    /* renamed from: c */
    private Interpolator f12154c = null;

    /* renamed from: d */
    private Animation.AnimationListener f12155d = null;

    /* renamed from: e */
    private int f12156e = 0;

    /* renamed from: f */
    private ArrayList<Animation> f12157f = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.animation.b$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4447b.this.f12155d != null) {
                C4447b.this.f12155d.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4447b.this.f12155d != null) {
                C4447b.this.f12155d.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4447b.this.f12155d != null) {
                C4447b.this.f12155d.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4447b.this.f12155d != null) {
                C4447b.this.f12155d.onAnimationStart();
            }
        }
    }

    /* renamed from: a */
    public void m11557a(Animation animation) {
        if (this.f12157f.contains(animation)) {
            return;
        }
        this.f12157f.add(animation);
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
        Animator animator = this.f12152a;
        if (animator != null) {
            animator.cancel();
            this.f12152a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM11555a;
        this.f12152a = new AnimatorSet();
        ArrayList<Animation> arrayList = this.f12157f;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.clear();
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            Animation animation2 = arrayList.get(i9);
            if (animation2 != null && (objectAnimatorM11555a = m11555a(marker, animation2)) != null) {
                arrayList2.add(objectAnimatorM11555a);
            }
        }
        long j9 = this.f12153b;
        if (j9 != 0) {
            this.f12152a.setDuration(j9);
        }
        Interpolator interpolator = this.f12154c;
        if (interpolator != null) {
            this.f12152a.setInterpolator(interpolator);
        }
        if (arrayList2.size() != 0) {
            int i10 = this.f12156e;
            if (i10 == 0) {
                ((AnimatorSet) this.f12152a).playTogether(arrayList2);
            } else if (i10 == 1) {
                ((AnimatorSet) this.f12152a).playSequentially(arrayList2);
            }
        }
        addAnimationListener(this.f12152a);
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f12155d = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i9) {
        this.f12156e = i9;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j9) {
        if (j9 < 0) {
            j9 = 0;
        }
        this.f12153b = j9;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f12154c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f12152a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    @TargetApi(11)
    /* renamed from: a */
    private ObjectAnimator m11555a(Marker marker, Animation animation) {
        if (animation instanceof AlphaAnimation) {
            return ((C4446a) animation.bdAnimation).m11554a(marker);
        }
        if (animation instanceof RotateAnimation) {
            return ((C4448c) animation.bdAnimation).m11560a(marker);
        }
        if (animation instanceof Transformation) {
            return ((C4451f) animation.bdAnimation).m11569a(marker);
        }
        if (animation instanceof ScaleAnimation) {
            return ((C4449d) animation.bdAnimation).m11563a(marker);
        }
        if (animation instanceof SingleScaleAnimation) {
            return ((C4450e) animation.bdAnimation).m11566a(marker);
        }
        return null;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i9) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i9) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
    }
}
