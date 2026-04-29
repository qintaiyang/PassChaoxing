package com.toofifi.mobile.p456ui.activity;

import android.view.animation.Animation;
import com.toofifi.mobile.utils.C30685a;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.activity.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AnimationAnimationListenerC30671y implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ ServerScreenNewActivity f117289a;

    public AnimationAnimationListenerC30671y(ServerScreenNewActivity serverScreenNewActivity) {
        this.f117289a = serverScreenNewActivity;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) throws IOException {
        this.f117289a.f117135S.setVisibility(8);
        this.f117289a.f117116J.setVisibility(0);
        this.f117289a.f117116J.startAnimation(this.f117289a.f117185x1);
        C30685a.m124438h("ServerScreenNewActivity", "hideMenu --top_out.onAnimationEnd , showBtn visiable");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) throws IOException {
        this.f117289a.f117135S.setVisibility(8);
        C30685a.m124438h("ServerScreenNewActivity", "hideMenu --top_out.onAnimationRepeat");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) throws IOException {
        this.f117289a.f117135S.setVisibility(8);
        C30685a.m124438h("ServerScreenNewActivity", "hideMenu --top_out.onAnimationStart");
    }
}
