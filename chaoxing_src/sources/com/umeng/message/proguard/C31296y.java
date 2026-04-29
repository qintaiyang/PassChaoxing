package com.umeng.message.proguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31296y extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup.LayoutParams f120372a;

    /* renamed from: b */
    public final /* synthetic */ int f120373b;

    /* renamed from: c */
    public final /* synthetic */ ViewOnTouchListenerC30992a0 f120374c;

    public C31296y(ViewOnTouchListenerC30992a0 viewOnTouchListenerC30992a0, ViewGroup.LayoutParams layoutParams, int i11) {
        this.f120374c = viewOnTouchListenerC30992a0;
        this.f120372a = layoutParams;
        this.f120373b = i11;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewOnTouchListenerC30992a0 viewOnTouchListenerC30992a0 = this.f120374c;
        C31219r c31219r = viewOnTouchListenerC30992a0.f119673f;
        c31219r.f120186a.onClick(viewOnTouchListenerC30992a0.f119672e);
        this.f120374c.f119672e.setAlpha(1.0f);
        this.f120374c.f119672e.setTranslationY(0.0f);
        ViewGroup.LayoutParams layoutParams = this.f120372a;
        layoutParams.width = this.f120373b;
        this.f120374c.f119672e.setLayoutParams(layoutParams);
    }
}
