package com.umeng.message.proguard;

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.r6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31226r6 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ float f120202a;

    /* renamed from: b */
    public final /* synthetic */ float f120203b;

    /* renamed from: c */
    public final /* synthetic */ float f120204c;

    /* renamed from: d */
    public final /* synthetic */ float f120205d;

    /* renamed from: e */
    public final /* synthetic */ ViewOnTouchListenerC31229r9 f120206e;

    public C31226r6(ViewOnTouchListenerC31229r9 viewOnTouchListenerC31229r9, float f11, float f12, float f13, float f14) {
        this.f120206e = viewOnTouchListenerC31229r9;
        this.f120202a = f11;
        this.f120203b = f12;
        this.f120204c = f13;
        this.f120205d = f14;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = (valueAnimator.getAnimatedFraction() * this.f120203b) + this.f120202a;
        float animatedFraction2 = (valueAnimator.getAnimatedFraction() * this.f120205d) + this.f120204c;
        this.f120206e.f120216e.setTranslationY(animatedFraction);
        this.f120206e.f120216e.setAlpha(animatedFraction2);
    }
}
