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
public class C4973b extends BDAnimation {

    /* renamed from: a */
    private Animator f13879a = null;

    /* renamed from: b */
    private long f13880b = 0;

    /* renamed from: c */
    private Interpolator f13881c = null;

    /* renamed from: d */
    private Animation.AnimationListener f13882d = null;

    /* renamed from: e */
    private int f13883e = 0;

    /* renamed from: f */
    private ArrayList<Animation> f13884f = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.animation.b$a */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (C4973b.this.f13882d != null) {
                C4973b.this.f13882d.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C4973b.this.f13882d != null) {
                C4973b.this.f13882d.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (C4973b.this.f13882d != null) {
                C4973b.this.f13882d.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C4973b.this.f13882d != null) {
                C4973b.this.f13882d.onAnimationStart();
            }
        }
    }

    /* renamed from: a */
    public void m14838a(Animation animation) {
        if (this.f13884f.contains(animation)) {
            return;
        }
        this.f13884f.add(animation);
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
        Animator animator = this.f13879a;
        if (animator != null) {
            animator.cancel();
            this.f13879a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator objectAnimatorM14836a;
        this.f13879a = new AnimatorSet();
        ArrayList<Animation> arrayList = this.f13884f;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.clear();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            Animation animation2 = arrayList.get(i11);
            if (animation2 != null && (objectAnimatorM14836a = m14836a(marker, animation2)) != null) {
                arrayList2.add(objectAnimatorM14836a);
            }
        }
        long j11 = this.f13880b;
        if (j11 != 0) {
            this.f13879a.setDuration(j11);
        }
        Interpolator interpolator = this.f13881c;
        if (interpolator != null) {
            this.f13879a.setInterpolator(interpolator);
        }
        if (arrayList2.size() != 0) {
            int i12 = this.f13883e;
            if (i12 == 0) {
                ((AnimatorSet) this.f13879a).playTogether(arrayList2);
            } else if (i12 == 1) {
                ((AnimatorSet) this.f13879a).playSequentially(arrayList2);
            }
        }
        addAnimationListener(this.f13879a);
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.f13882d = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i11) {
        this.f13883e = i11;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j11) {
        if (j11 < 0) {
            j11 = 0;
        }
        this.f13880b = j11;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.f13881c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f13879a;
        if (animator == null) {
            return;
        }
        animator.start();
    }

    @TargetApi(11)
    /* renamed from: a */
    private ObjectAnimator m14836a(Marker marker, Animation animation) {
        if (animation instanceof AlphaAnimation) {
            return ((C4972a) animation.bdAnimation).m14835a(marker);
        }
        if (animation instanceof RotateAnimation) {
            return ((C4974c) animation.bdAnimation).m14841a(marker);
        }
        if (animation instanceof Transformation) {
            return ((C4977f) animation.bdAnimation).m14850a(marker);
        }
        if (animation instanceof ScaleAnimation) {
            return ((C4975d) animation.bdAnimation).m14844a(marker);
        }
        if (animation instanceof SingleScaleAnimation) {
            return ((C4976e) animation.bdAnimation).m14847a(marker);
        }
        return null;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i11) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i11) {
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
    }
}
