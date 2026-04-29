package com.umeng.message.proguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.r7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31227r7 extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup.LayoutParams f120207a;

    /* renamed from: b */
    public final /* synthetic */ int f120208b;

    /* renamed from: c */
    public final /* synthetic */ ViewOnTouchListenerC31229r9 f120209c;

    public C31227r7(ViewOnTouchListenerC31229r9 viewOnTouchListenerC31229r9, ViewGroup.LayoutParams layoutParams, int i11) {
        this.f120209c = viewOnTouchListenerC31229r9;
        this.f120207a = layoutParams;
        this.f120208b = i11;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewOnTouchListenerC31229r9 viewOnTouchListenerC31229r9 = this.f120209c;
        viewOnTouchListenerC31229r9.f120217f.onClick(viewOnTouchListenerC31229r9.f120216e);
        this.f120209c.f120216e.setAlpha(1.0f);
        this.f120209c.f120216e.setTranslationY(0.0f);
        ViewGroup.LayoutParams layoutParams = this.f120207a;
        layoutParams.width = this.f120208b;
        this.f120209c.f120216e.setLayoutParams(layoutParams);
    }
}
