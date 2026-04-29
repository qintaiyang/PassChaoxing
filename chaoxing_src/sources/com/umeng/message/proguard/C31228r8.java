package com.umeng.message.proguard;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.r8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31228r8 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup.LayoutParams f120210a;

    /* renamed from: b */
    public final /* synthetic */ ViewOnTouchListenerC31229r9 f120211b;

    public C31228r8(ViewOnTouchListenerC31229r9 viewOnTouchListenerC31229r9, ViewGroup.LayoutParams layoutParams) {
        this.f120211b = viewOnTouchListenerC31229r9;
        this.f120210a = layoutParams;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f120210a.width = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        this.f120211b.f120216e.setLayoutParams(this.f120210a);
    }
}
