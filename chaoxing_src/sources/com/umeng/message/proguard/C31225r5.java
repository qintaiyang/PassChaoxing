package com.umeng.message.proguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.r5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31225r5 extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ ViewOnTouchListenerC31229r9 f120201a;

    public C31225r5(ViewOnTouchListenerC31229r9 viewOnTouchListenerC31229r9) {
        this.f120201a = viewOnTouchListenerC31229r9;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewOnTouchListenerC31229r9.m126809a(this.f120201a);
    }
}
