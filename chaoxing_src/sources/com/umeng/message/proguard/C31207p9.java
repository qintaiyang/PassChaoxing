package com.umeng.message.proguard;

import android.app.Activity;
import android.app.Application;
import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.baidu.platform.comapi.UIMsg;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.p9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31207p9 extends AbstractC31101g2 {

    /* renamed from: f */
    public static WeakReference f120155f;

    @Override // com.umeng.message.proguard.AbstractC31101g2
    /* renamed from: a */
    public final C31119h9 mo126730a() throws C31237s6 {
        C31119h9 c31119h9Mo126732a = AbstractC31104g5.m126733a(this.f119915b).mo126732a(this.f119914a);
        if (c31119h9Mo126732a == null) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a("type:", this.f119915b, " request failed."));
            throw new C31237s6("request failed. code:2000");
        }
        if (c31119h9Mo126732a.f119947d != 0) {
            throw new C31237s6(c31119h9Mo126732a.f119946c);
        }
        if (!c31119h9Mo126732a.f119948e || AbstractC31121i0.m126749a(c31119h9Mo126732a.f119945b.optInt("style", -1)) == 6) {
            return c31119h9Mo126732a;
        }
        throw new C31237s6("interstitial style error:" + c31119h9Mo126732a.f119945b.optInt("style", -1));
    }

    public C31207p9(C31093f5 c31093f5) {
        super(c31093f5);
    }

    @Override // com.umeng.message.proguard.AbstractC31101g2
    /* renamed from: a */
    public final AbstractC31096f8 mo126729a(C31119h9 c31119h9) throws C31237s6 {
        Bitmap bitmapM126798a;
        Application applicationM126817a = AbstractC31236s5.m126817a();
        if (c31119h9.f119948e) {
            String strOptString = c31119h9.f119945b.optString("v_url");
            AtomicBoolean atomicBoolean = new AtomicBoolean(true);
            C31249t7.m126827a(true, strOptString, new C31195o8(atomicBoolean));
            if (!atomicBoolean.get()) {
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a("video download failed. sid:" + c31119h9.f119945b.optString("sid")));
                C31132j0.m126755a().getClass();
                AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, 2001));
                throw new C31237s6("video download failed.");
            }
            bitmapM126798a = null;
        } else {
            bitmapM126798a = AbstractC31216q7.m126798a(applicationM126817a, c31119h9.f119945b.optString("image"));
            if (bitmapM126798a == null) {
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a("image download failed. sid:" + c31119h9.f119945b.optString("sid")));
                C31132j0.m126755a().getClass();
                AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, 2001));
                throw new C31237s6("image download failed.");
            }
        }
        C31107g8 c31107g8 = new C31107g8(c31119h9);
        if (c31119h9.f119948e) {
            c31107g8.f119926b = new C31117h7(applicationM126817a, c31107g8);
        } else {
            c31107g8.f119926b = new C31108g9(applicationM126817a, c31107g8);
        }
        AbstractC31110h0 abstractC31110h0 = c31107g8.f119926b;
        if (abstractC31110h0 != null) {
            abstractC31110h0.mo126736a(bitmapM126798a);
        }
        AbstractC31110h0 abstractC31110h02 = c31107g8.f119926b;
        if (abstractC31110h02 != null) {
            abstractC31110h02.mo126738c();
        }
        return new C31199p1(this, c31119h9, c31107g8);
    }

    /* renamed from: a */
    public static void m126795a(C31207p9 c31207p9, Activity activity, C31119h9 c31119h9, C31199p1 c31199p1, C31107g8 c31107g8) {
        if (activity.isFinishing()) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a("activity has finished skip."));
            C31132j0.m126755a().getClass();
            AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, UIMsg.MsgDefine.MSG_ONLINE_DOWNLOAD));
            return;
        }
        if (AbstractC31231s0.m126815a(activity)) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a("activity window not match skipped."));
            C31132j0.m126755a().getClass();
            AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, 2011));
            return;
        }
        DialogC31211q2 dialogC31211q2 = new DialogC31211q2(activity, c31107g8);
        C31202p4 c31202p4 = new C31202p4(dialogC31211q2, c31119h9, c31199p1);
        C31214q5 c31214q5 = dialogC31211q2.f120161a;
        if (c31214q5 != null) {
            c31214q5.setOnStatusListener(c31202p4);
        }
        dialogC31211q2.setOnDismissListener(new DialogInterfaceOnDismissListenerC31203p5(c31199p1, c31107g8));
        ViewOnClickListenerC31205p7 viewOnClickListenerC31205p7 = new ViewOnClickListenerC31205p7(c31119h9, c31202p4, c31107g8, c31199p1, dialogC31211q2);
        LinearLayout linearLayout = dialogC31211q2.f120164d;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(viewOnClickListenerC31205p7);
        }
        ViewOnClickListenerC31206p8 viewOnClickListenerC31206p8 = new ViewOnClickListenerC31206p8(dialogC31211q2, c31119h9, c31202p4, c31199p1);
        ImageView imageView = dialogC31211q2.f120162b;
        if (imageView != null) {
            imageView.setOnClickListener(viewOnClickListenerC31206p8);
        }
        dialogC31211q2.f120167g = viewOnClickListenerC31206p8;
        if (f120155f != null) {
            C31295x9 c31295x9 = C31295x9.f120368d;
            c31295x9.mo2398i(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a("sDialogRef not null"));
            DialogC31211q2 dialogC31211q22 = (DialogC31211q2) f120155f.get();
            if (dialogC31211q22 != null && dialogC31211q22.isShowing()) {
                c31295x9.mo2398i(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a("dismiss last"));
                ViewOnClickListenerC31206p8 viewOnClickListenerC31206p82 = dialogC31211q22.f120167g;
                if (viewOnClickListenerC31206p82 != null) {
                    viewOnClickListenerC31206p82.onClick(null);
                }
            }
        }
        dialogC31211q2.show();
        f120155f = new WeakReference(dialogC31211q2);
    }
}
