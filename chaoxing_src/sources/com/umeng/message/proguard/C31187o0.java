package com.umeng.message.proguard;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import com.rongkecloud.chat.RKCloudChatErrorCode;
import com.umeng.message.push.C31318R;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31187o0 extends AbstractC31101g2 {
    @Override // com.umeng.message.proguard.AbstractC31101g2
    /* renamed from: a */
    public final C31119h9 mo126730a() throws C31237s6 {
        C31119h9 c31119h9Mo126732a = AbstractC31104g5.m126733a(this.f119915b).mo126732a(this.f119914a);
        if (c31119h9Mo126732a == null) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("type:", this.f119915b, " request ad failed."));
            throw new C31237s6("request ad failed. code:2000");
        }
        if (c31119h9Mo126732a.f119947d == 0) {
            return c31119h9Mo126732a;
        }
        throw new C31237s6(c31119h9Mo126732a.f119946c);
    }

    public C31187o0(C31093f5 c31093f5) {
        super(c31093f5);
    }

    @Override // com.umeng.message.proguard.AbstractC31101g2
    /* renamed from: a */
    public final AbstractC31096f8 mo126729a(C31119h9 c31119h9) throws C31237s6 {
        Bitmap bitmapM126798a = AbstractC31216q7.m126798a(AbstractC31236s5.m126817a(), c31119h9.f119945b.optString("image"));
        if (bitmapM126798a != null) {
            AtomicReference atomicReference = new AtomicReference();
            C31180n4 c31180n4 = new C31180n4(this, c31119h9, bitmapM126798a, atomicReference);
            atomicReference.set(c31180n4);
            return c31180n4;
        }
        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("material download failed. sid:" + c31119h9.f119945b.optString("sid")));
        C31132j0.m126755a().getClass();
        AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, 2001));
        throw new C31237s6("material download failed.");
    }

    /* renamed from: a */
    public static void m126791a(C31187o0 c31187o0, Activity activity, C31119h9 c31119h9, Bitmap bitmap, AbstractC31096f8 abstractC31096f8) {
        if (activity.isFinishing()) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("activity has finished skip."));
            C31132j0.m126755a().getClass();
            AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, RKCloudChatErrorCode.CHAT_GROUP_NOT_EXIST));
            return;
        }
        if (AbstractC31231s0.m126815a(activity)) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("activity window not match skipped."));
            C31132j0.m126755a().getClass();
            AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, RKCloudChatErrorCode.CHAT_GROUP_USER_NUMBER_EXCEED_LIMIT));
            return;
        }
        if (C31118h8.m126746b().m126748a(activity.getClass())) {
            C31132j0.m126755a().getClass();
            AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, RKCloudChatErrorCode.CHAT_GROUP_USER_NOT_EXIST));
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("current activity not allow show ad:", activity.getClass().getName()));
            return;
        }
        C31190o3 c31190o3 = new C31190o3();
        C31183n7 c31183n7 = new C31183n7(c31190o3, c31119h9, abstractC31096f8);
        View viewFindViewById = activity.findViewById(C31318R.id.umeng_fi_close);
        if (viewFindViewById != null) {
            Object tag = viewFindViewById.getTag();
            if (tag instanceof View.OnClickListener) {
                ((View.OnClickListener) tag).onClick(viewFindViewById);
            }
        }
        if (c31190o3.f120116a == null) {
            c31190o3.f120116a = new C31193o6(AbstractC31236s5.m126817a());
        }
        c31190o3.f120116a.setAdImage(bitmap);
        c31190o3.f120116a.setIconClickListener(new ViewOnClickListenerC31188o1(c31190o3));
        c31190o3.f120116a.setCloseClickListener(new ViewOnClickListenerC31189o2(c31190o3));
        c31190o3.f120116a.setAdMarkVisibility(c31119h9.f119945b.optInt("ic", 0) == 1);
        c31190o3.m126792a(activity);
        if (c31190o3.f120118c == null) {
            C31192o5 c31192o5 = new C31192o5(c31190o3);
            c31190o3.f120118c = c31192o5;
            C31063c8.f119840g.m126696b().f119839a.add(c31192o5);
        }
        C31193o6 c31193o6 = c31190o3.f120116a;
        if (c31193o6 != null) {
            c31193o6.setOnStatusListener(c31183n7);
        }
        c31190o3.f120117b = new C31185n9(c31190o3, c31119h9, c31183n7, abstractC31096f8, bitmap);
    }
}
