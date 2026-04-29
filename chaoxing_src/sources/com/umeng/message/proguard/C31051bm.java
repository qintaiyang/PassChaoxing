package com.umeng.message.proguard;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import com.umeng.message.entity.UInAppMessage;
import com.umeng.message.inapp.InAppMessageManager;
import com.umeng.message.inapp.UmengSplashMessageActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.bm */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31051bm implements InterfaceC31057c2 {

    /* renamed from: a */
    public final /* synthetic */ UmengSplashMessageActivity f119816a;

    public C31051bm(UmengSplashMessageActivity umengSplashMessageActivity) {
        this.f119816a = umengSplashMessageActivity;
    }

    @Override // com.umeng.message.proguard.InterfaceC31057c2
    /* renamed from: a */
    public final void mo126663a(Bitmap[] bitmapArr) {
        boolean z11;
        UmengSplashMessageActivity umengSplashMessageActivity = this.f119816a;
        int i11 = UmengSplashMessageActivity.f119646t;
        synchronized (umengSplashMessageActivity) {
            z11 = umengSplashMessageActivity.f119661o;
            umengSplashMessageActivity.f119661o = true;
        }
        if (z11) {
            return;
        }
        C31053bo c31053bo = this.f119816a.f119654h;
        if (c31053bo != null) {
            c31053bo.m126675a();
            this.f119816a.f119654h = null;
        }
        try {
            if (bitmapArr.length == 1) {
                this.f119816a.f119649c.setOnClickListener(new ViewOnClickListenerC31047bi(this));
                this.f119816a.f119650d.setVisibility(8);
                this.f119816a.f119649c.setImageBitmap(bitmapArr[0]);
                ImageView imageView = this.f119816a.f119649c;
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.3f, 1.0f);
                alphaAnimation.setDuration(500L);
                imageView.startAnimation(alphaAnimation);
            }
            if (bitmapArr.length == 2) {
                this.f119816a.f119649c.setOnClickListener(new ViewOnClickListenerC31048bj(this));
                this.f119816a.f119650d.setOnClickListener(new ViewOnClickListenerC31049bk(this));
                this.f119816a.f119649c.setImageBitmap(bitmapArr[0]);
                this.f119816a.f119650d.setImageBitmap(bitmapArr[1]);
                ImageView imageView2 = this.f119816a.f119649c;
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.3f, 1.0f);
                alphaAnimation2.setDuration(500L);
                imageView2.startAnimation(alphaAnimation2);
                ImageView imageView3 = this.f119816a.f119650d;
                AlphaAnimation alphaAnimation3 = new AlphaAnimation(0.3f, 1.0f);
                alphaAnimation3.setDuration(500L);
                imageView3.startAnimation(alphaAnimation3);
            }
            this.f119816a.f119662p = SystemClock.elapsedRealtime();
            UmengSplashMessageActivity umengSplashMessageActivity2 = this.f119816a;
            if (umengSplashMessageActivity2.f119656j.display_button) {
                umengSplashMessageActivity2.f119651e.setVisibility(0);
                this.f119816a.f119651e.setOnClickListener(new ViewOnClickListenerC31050bl(this));
            } else {
                umengSplashMessageActivity2.f119651e.setVisibility(8);
            }
            InAppMessageManager inAppMessageManager = InAppMessageManager.getInstance(this.f119816a.f119647a);
            UInAppMessage uInAppMessage = this.f119816a.f119656j;
            inAppMessageManager.getClass();
            if (uInAppMessage == null) {
                AbstractC31173m8.m126779a(new RunnableC31000a8(inAppMessageManager, "KEY_LAST_SPLASH_ID", ""));
            } else if (uInAppMessage.getRaw() != null) {
                AbstractC31173m8.m126779a(new RunnableC31000a8(inAppMessageManager, "KEY_LAST_SPLASH_ID", uInAppMessage.getRaw().toString()));
            }
            InAppMessageManager.getInstance(this.f119816a.f119647a).m126636a(1, this.f119816a.f119656j.msg_id);
            InAppMessageManager inAppMessageManager2 = InAppMessageManager.getInstance(this.f119816a.f119647a);
            inAppMessageManager2.getClass();
            AbstractC31173m8.m126779a(new RunnableC31000a8(inAppMessageManager2, "KEY_LAST_SHOW_SPLASH_TS", System.currentTimeMillis() + ""));
            UmengSplashMessageActivity umengSplashMessageActivity3 = this.f119816a;
            umengSplashMessageActivity3.f119652f = false;
            umengSplashMessageActivity3.f119655i = new C31053bo(umengSplashMessageActivity3, (long) (umengSplashMessageActivity3.f119656j.display_time * 1000), (long) 1000);
            this.f119816a.f119655i.m126680e();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
