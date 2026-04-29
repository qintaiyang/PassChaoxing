package com.chaoxing.mobile.study.home.mainpage.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import androidx.appcompat.widget.AppCompatImageButton;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class HomePageFloatButton extends AppCompatImageButton {

    /* renamed from: a */
    public AlphaAnimation f82185a;

    /* renamed from: b */
    public AlphaAnimation f82186b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.HomePageFloatButton$a */
    public class AnimationAnimationListenerC22305a implements Animation.AnimationListener {
        public AnimationAnimationListenerC22305a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            HomePageFloatButton.this.setVisibility(0);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.view.HomePageFloatButton$b */
    public class AnimationAnimationListenerC22306b implements Animation.AnimationListener {
        public AnimationAnimationListenerC22306b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            HomePageFloatButton.this.setVisibility(8);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public HomePageFloatButton(Context context) {
        this(context, null);
    }

    public HomePageFloatButton(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    private void m88798b() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.f82185a = alphaAnimation;
        alphaAnimation.setDuration(300L);
        this.f82185a.setFillAfter(true);
        this.f82185a.setAnimationListener(new AnimationAnimationListenerC22305a());
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.f82186b = alphaAnimation2;
        alphaAnimation2.setDuration(300L);
        this.f82186b.setFillAfter(true);
        this.f82186b.setAnimationListener(new AnimationAnimationListenerC22306b());
    }

    public HomePageFloatButton(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m88798b();
    }

    /* renamed from: a */
    public void m88799a() {
        if (getVisibility() == 0) {
            setAnimation(this.f82186b);
            startAnimation(this.f82186b);
        }
    }

    /* renamed from: c */
    public void m88800c() {
        if (getVisibility() == 8) {
            setAnimation(this.f82185a);
            startAnimation(this.f82185a);
        }
    }
}
