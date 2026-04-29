package com.toofifi.mobile.p456ui.activity;

import android.view.animation.Animation;
import com.toofifi.mobile.utils.C30685a;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.activity.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AnimationAnimationListenerC30672z implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ ServerScreenNewActivity f117290a;

    public AnimationAnimationListenerC30672z(ServerScreenNewActivity serverScreenNewActivity) {
        this.f117290a = serverScreenNewActivity;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) throws IOException {
        this.f117290a.f117116J.setVisibility(8);
        C30685a.m124438h("ServerScreenNewActivity", "showMenu --fade_out.onAnimationEnd , showBtn gone!!");
        this.f117290a.f117135S.setVisibility(0);
        this.f117290a.f117135S.startAnimation(this.f117290a.f117177t1);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) throws IOException {
        this.f117290a.f117116J.setVisibility(8);
        C30685a.m124438h("ServerScreenNewActivity", "showMenu --fade_out.onAnimationRepeat , showBtn gone!!");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) throws IOException {
        this.f117290a.f117116J.setVisibility(8);
        C30685a.m124438h("ServerScreenNewActivity", "showMenu --fade_out.onAnimationStart , showBtn gone!!");
    }
}
