package com.umeng.message.proguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31274w extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ ViewOnTouchListenerC30992a0 f120313a;

    public C31274w(ViewOnTouchListenerC30992a0 viewOnTouchListenerC30992a0) {
        this.f120313a = viewOnTouchListenerC30992a0;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewOnTouchListenerC30992a0.m126640a(this.f120313a);
    }
}
