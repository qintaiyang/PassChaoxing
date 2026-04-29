package com.umeng.message.proguard;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31307z implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup.LayoutParams f120388a;

    /* renamed from: b */
    public final /* synthetic */ ViewOnTouchListenerC30992a0 f120389b;

    public C31307z(ViewOnTouchListenerC30992a0 viewOnTouchListenerC30992a0, ViewGroup.LayoutParams layoutParams) {
        this.f120389b = viewOnTouchListenerC30992a0;
        this.f120388a = layoutParams;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f120388a.width = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        this.f120389b.f119672e.setLayoutParams(this.f120388a);
    }
}
