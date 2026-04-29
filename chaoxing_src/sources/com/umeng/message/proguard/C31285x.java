package com.umeng.message.proguard;

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31285x implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ float f120342a;

    /* renamed from: b */
    public final /* synthetic */ float f120343b;

    /* renamed from: c */
    public final /* synthetic */ float f120344c;

    /* renamed from: d */
    public final /* synthetic */ float f120345d;

    /* renamed from: e */
    public final /* synthetic */ ViewOnTouchListenerC30992a0 f120346e;

    public C31285x(ViewOnTouchListenerC30992a0 viewOnTouchListenerC30992a0, float f11, float f12, float f13, float f14) {
        this.f120346e = viewOnTouchListenerC30992a0;
        this.f120342a = f11;
        this.f120343b = f12;
        this.f120344c = f13;
        this.f120345d = f14;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = (valueAnimator.getAnimatedFraction() * this.f120343b) + this.f120342a;
        float animatedFraction2 = (valueAnimator.getAnimatedFraction() * this.f120345d) + this.f120344c;
        this.f120346e.f119672e.setTranslationY(animatedFraction);
        this.f120346e.f119672e.setAlpha(animatedFraction2);
    }
}
