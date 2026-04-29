package com.scwang.smart.refresh.header;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.scwang.smart.refresh.header.flyrefresh.MountainSceneView;
import e20.InterfaceC32700d;
import e20.InterfaceC32702f;
import e20.InterfaceC32703g;
import k20.InterpolatorC35245b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FlyRefreshHeader extends FalsifyHeader implements InterfaceC32700d {

    /* renamed from: e */
    public View f114084e;

    /* renamed from: f */
    public AnimatorSet f114085f;

    /* renamed from: g */
    public InterfaceC32703g f114086g;

    /* renamed from: h */
    public InterfaceC32702f f114087h;

    /* renamed from: i */
    public MountainSceneView f114088i;

    /* renamed from: j */
    public int f114089j;

    /* renamed from: k */
    public float f114090k;

    /* renamed from: l */
    public boolean f114091l;

    /* renamed from: m */
    public int f114092m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.FlyRefreshHeader$a */
    public class C30094a implements ValueAnimator.AnimatorUpdateListener {
        public C30094a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            FlyRefreshHeader.this.mo121674j(true, ((Float) valueAnimator.getAnimatedValue()).floatValue(), 0, 0, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.FlyRefreshHeader$b */
    public class C30095b extends AnimatorListenerAdapter {
        public C30095b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            View view = FlyRefreshHeader.this.f114084e;
            if (view != null) {
                view.setRotationY(180.0f);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.FlyRefreshHeader$c */
    public class C30096c extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ AnimatorListenerAdapter f114095a;

        public C30096c(AnimatorListenerAdapter animatorListenerAdapter) {
            this.f114095a = animatorListenerAdapter;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            InterfaceC32703g interfaceC32703g = FlyRefreshHeader.this.f114086g;
            if (interfaceC32703g != null) {
                interfaceC32703g.mo121881n0(true);
            }
            AnimatorListenerAdapter animatorListenerAdapter = this.f114095a;
            if (animatorListenerAdapter != null) {
                animatorListenerAdapter.onAnimationEnd(animator);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            View view = FlyRefreshHeader.this.f114084e;
            if (view != null) {
                view.setRotationY(0.0f);
            }
        }
    }

    public FlyRefreshHeader(Context context) {
        super(context);
        this.f114089j = 0;
        this.f114091l = false;
        this.f114092m = 0;
    }

    /* renamed from: b */
    public void m121719b() {
        m121720l(null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        MountainSceneView mountainSceneView;
        if (iArr.length <= 0 || (mountainSceneView = this.f114088i) == null) {
            return;
        }
        mountainSceneView.setPrimaryColor(iArr[0]);
    }

    @Override // com.scwang.smart.refresh.header.FalsifyHeader, com.scwang.smart.refresh.header.falsify.FalsifyAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: c */
    public void mo121649c(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        float f11 = this.f114090k;
        if (f11 > 0.0f) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, 0.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addUpdateListener(new C30094a());
            valueAnimatorOfFloat.start();
            this.f114090k = 0.0f;
        }
        if (this.f114084e == null || this.f114091l) {
            return;
        }
        AnimatorSet animatorSet = this.f114085f;
        if (animatorSet != null) {
            animatorSet.end();
            this.f114084e.clearAnimation();
        }
        this.f114091l = true;
        interfaceC32703g.mo121881n0(false);
        int width = ((View) this.f114086g).getWidth() - this.f114084e.getLeft();
        int i13 = ((-(this.f114084e.getTop() - this.f114089j)) * 2) / 3;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f114084e, "translationX", 0.0f, width);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f114084e, "translationY", 0.0f, i13);
        objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.7f, 1.0f));
        View view = this.f114084e;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "rotation", view.getRotation(), 0.0f);
        objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator());
        View view2 = this.f114084e;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, "rotationX", view2.getRotationX(), 50.0f);
        objectAnimatorOfFloat4.setInterpolator(new DecelerateInterpolator());
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(800L);
        View view3 = this.f114084e;
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view3, "scaleX", view3.getScaleX(), 0.5f);
        View view4 = this.f114084e;
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, ObjectAnimator.ofFloat(view4, "scaleY", view4.getScaleY(), 0.5f));
        this.f114085f = animatorSet2;
        animatorSet2.start();
    }

    @Override // com.scwang.smart.refresh.header.falsify.FalsifyAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: d */
    public void mo121650d(@NonNull InterfaceC32702f interfaceC32702f, int i11, int i12) {
        if (this.f114087h == null) {
            this.f114087h = interfaceC32702f;
            InterfaceC32703g interfaceC32703gMo121902c = interfaceC32702f.mo121902c();
            this.f114086g = interfaceC32703gMo121902c;
            interfaceC32703gMo121902c.mo121878m(false);
            this.f114086g.mo121853Z(0);
            this.f114086g.mo121888r(this.f114092m);
            this.f114086g.mo121839L(this.f114092m * 2.5f);
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        if (this.f114091l) {
            m121719b();
        }
        return super.mo121651i(interfaceC32703g, z11);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: j */
    public void mo121674j(boolean z11, float f11, int i11, int i12, int i13) {
        if (z11 || !this.f114091l) {
            if (i11 < 0) {
                if (this.f114089j <= 0) {
                    return;
                }
                i11 = 0;
                f11 = 0.0f;
            }
            this.f114089j = i11;
            this.f114090k = f11;
            MountainSceneView mountainSceneView = this.f114088i;
            if (mountainSceneView != null) {
                mountainSceneView.m121786c(f11);
                this.f114088i.postInvalidate();
            }
            View view = this.f114084e;
            if (view != null) {
                int i14 = i12 + i13;
                if (i14 > 0) {
                    view.setRotation((i11 * (-45.0f)) / i14);
                } else {
                    view.setRotation(f11 * (-45.0f));
                }
            }
        }
    }

    /* renamed from: l */
    public void m121720l(AnimatorListenerAdapter animatorListenerAdapter) {
        if (this.f114084e == null || !this.f114091l || this.f114086g == null) {
            return;
        }
        AnimatorSet animatorSet = this.f114085f;
        if (animatorSet != null) {
            animatorSet.end();
            this.f114084e.clearAnimation();
        }
        this.f114091l = false;
        this.f114086g.mo121836I(0);
        int i11 = -this.f114084e.getRight();
        int i12 = -InterpolatorC35245b.m140257c(10.0f);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(800L);
        View view = this.f114084e;
        float f11 = i11;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", view.getTranslationX(), f11);
        View view2 = this.f114084e;
        float f12 = i12;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "translationY", view2.getTranslationY(), f12);
        objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.1f, 1.0f));
        View view3 = this.f114084e;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view3, "rotation", view3.getRotation(), 0.0f);
        View view4 = this.f114084e;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view4, "rotationX", view4.getRotationX(), 30.0f);
        objectAnimatorOfFloat3.setInterpolator(new AccelerateInterpolator());
        View view5 = this.f114084e;
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view5, "scaleX", view5.getScaleX(), 0.9f);
        View view6 = this.f114084e;
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, ObjectAnimator.ofFloat(view6, "scaleY", view6.getScaleY(), 0.9f));
        animatorSet2.addListener(new C30095b());
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.setDuration(800L);
        animatorSet3.setInterpolator(new DecelerateInterpolator());
        animatorSet3.playTogether(ObjectAnimator.ofFloat(this.f114084e, "translationX", f11, 0.0f), ObjectAnimator.ofFloat(this.f114084e, "translationY", f12, 0.0f), ObjectAnimator.ofFloat(this.f114084e, "rotationX", 30.0f, 0.0f), ObjectAnimator.ofFloat(this.f114084e, "scaleX", 0.9f, 1.0f), ObjectAnimator.ofFloat(this.f114084e, "scaleY", 0.9f, 1.0f));
        animatorSet3.setStartDelay(100L);
        animatorSet3.addListener(new C30096c(animatorListenerAdapter));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f114085f = animatorSet4;
        animatorSet4.playSequentially(animatorSet2, animatorSet3);
        this.f114085f.start();
    }

    /* renamed from: m */
    public void m121721m(@Nullable MountainSceneView mountainSceneView, @Nullable View view) {
        this.f114084e = view;
        this.f114088i = mountainSceneView;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        if (this.f114092m == 0) {
            super.onMeasure(i11, i12);
            this.f114092m = super.getMeasuredHeight();
        }
        super.setMeasuredDimension(View.resolveSize(View.MeasureSpec.getSize(i11), i11), 0);
    }

    public FlyRefreshHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f114089j = 0;
        this.f114091l = false;
        this.f114092m = 0;
    }
}
