package com.umeng.message.proguard;

import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.message.entity.UInAppMessage;
import com.umeng.message.inapp.InAppMessageManager;
import com.umeng.message.inapp.UmengSplashMessageActivity;
import java.io.File;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.bn */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31052bn implements InterfaceC30998a6 {

    /* renamed from: a */
    public final /* synthetic */ UmengSplashMessageActivity f119817a;

    public C31052bn(UmengSplashMessageActivity umengSplashMessageActivity) {
        this.f119817a = umengSplashMessageActivity;
    }

    @Override // com.umeng.message.proguard.InterfaceC30998a6
    /* renamed from: a */
    public final void mo126648a(UInAppMessage uInAppMessage) {
        UInAppMessage uInAppMessage2;
        String strM126871a = C31286x0.m126871a(InAppMessageManager.getInstance(this.f119817a.f119647a).f119627d.m126875a("KEY_LAST_SPLASH_ID"), "");
        if (TextUtils.isEmpty(strM126871a)) {
            uInAppMessage2 = null;
        } else {
            try {
                uInAppMessage2 = new UInAppMessage(new JSONObject(strM126871a));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        if (uInAppMessage != null) {
            if (uInAppMessage2 != null && !uInAppMessage.msg_id.equals(uInAppMessage2.msg_id)) {
                File file = new File(AbstractC31273v9.m126863a(this.f119817a.f119647a, uInAppMessage2.msg_id));
                InAppMessageManager.getInstance(this.f119817a.f119647a).getClass();
                AbstractC31173m8.m126779a(new RunnableC31001a9(file));
            }
            this.f119817a.f119656j = uInAppMessage;
        } else if (uInAppMessage2 == null) {
            return;
        } else {
            this.f119817a.f119656j = uInAppMessage2;
        }
        UmengSplashMessageActivity umengSplashMessageActivity = this.f119817a;
        if (umengSplashMessageActivity.f119656j.show_type == 1) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(Long.parseLong(C31286x0.m126871a(InAppMessageManager.getInstance(umengSplashMessageActivity.f119647a).f119627d.m126875a("KEY_LAST_SHOW_SPLASH_TS"), "0")));
            Calendar calendar2 = Calendar.getInstance();
            if (calendar.get(6) != calendar2.get(6) || calendar.get(1) != calendar2.get(1)) {
                InAppMessageManager.getInstance(this.f119817a.f119647a).m126636a(0, this.f119817a.f119656j.msg_id);
            }
        }
        InAppMessageManager inAppMessageManager = InAppMessageManager.getInstance(this.f119817a.f119647a);
        UInAppMessage uInAppMessage3 = this.f119817a.f119656j;
        inAppMessageManager.getClass();
        if (InAppMessageManager.m126634a(uInAppMessage3)) {
            InAppMessageManager inAppMessageManager2 = InAppMessageManager.getInstance(this.f119817a.f119647a);
            UInAppMessage uInAppMessage4 = this.f119817a.f119656j;
            inAppMessageManager2.getClass();
            if (uInAppMessage4.show_times != 0) {
                if (Integer.parseInt(C31286x0.m126871a(inAppMessageManager2.f119627d.m126875a(uInAppMessage4.msg_id), "0")) >= uInAppMessage4.show_times) {
                    return;
                }
            }
            if (this.f119817a.f119656j.msg_type == 0) {
                int i11 = UmengSplashMessageActivity.f119646t;
                UMLog.mutlInfo("com.umeng.message.inapp.UmengSplashMessageActivity", 2, "SPLASH_A");
                UmengSplashMessageActivity umengSplashMessageActivity2 = this.f119817a;
                UmengSplashMessageActivity umengSplashMessageActivity3 = this.f119817a;
                umengSplashMessageActivity2.f119648b = new AsyncTaskC31058c3(umengSplashMessageActivity3.f119647a, umengSplashMessageActivity3.f119656j);
                UmengSplashMessageActivity umengSplashMessageActivity4 = this.f119817a;
                AsyncTaskC31058c3 asyncTaskC31058c3 = umengSplashMessageActivity4.f119648b;
                asyncTaskC31058c3.f119834a = umengSplashMessageActivity4.f119664r;
                asyncTaskC31058c3.execute(umengSplashMessageActivity4.f119656j.image_url);
            }
            if (this.f119817a.f119656j.msg_type == 1) {
                int i12 = UmengSplashMessageActivity.f119646t;
                UMLog.mutlInfo("com.umeng.message.inapp.UmengSplashMessageActivity", 2, "SPLASH_B");
                UmengSplashMessageActivity umengSplashMessageActivity5 = this.f119817a;
                UmengSplashMessageActivity umengSplashMessageActivity6 = this.f119817a;
                umengSplashMessageActivity5.f119648b = new AsyncTaskC31058c3(umengSplashMessageActivity6.f119647a, umengSplashMessageActivity6.f119656j);
                UmengSplashMessageActivity umengSplashMessageActivity7 = this.f119817a;
                AsyncTaskC31058c3 asyncTaskC31058c32 = umengSplashMessageActivity7.f119648b;
                asyncTaskC31058c32.f119834a = umengSplashMessageActivity7.f119664r;
                UInAppMessage uInAppMessage5 = umengSplashMessageActivity7.f119656j;
                asyncTaskC31058c32.execute(uInAppMessage5.image_url, uInAppMessage5.bottom_image_url);
            }
        }
    }
}
