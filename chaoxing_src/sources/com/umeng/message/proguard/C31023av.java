package com.umeng.message.proguard;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import com.umeng.message.entity.UInAppMessage;
import com.umeng.message.inapp.IUmengInAppMsgCloseCallback;
import com.umeng.message.inapp.InAppMessageManager;
import com.umeng.message.inapp.UmengCardMessage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.av */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31023av implements InterfaceC30998a6, InterfaceC31057c2 {

    /* renamed from: a */
    public final Activity f119749a;

    /* renamed from: b */
    public final String f119750b;

    /* renamed from: c */
    public UInAppMessage f119751c;

    /* renamed from: d */
    public final IUmengInAppMsgCloseCallback f119752d;

    @Override // com.umeng.message.proguard.InterfaceC30998a6
    /* renamed from: a */
    public final void mo126648a(UInAppMessage uInAppMessage) {
    }

    @Override // com.umeng.message.proguard.InterfaceC31057c2
    /* renamed from: a */
    public final void mo126663a(Bitmap[] bitmapArr) {
        Bitmap bitmap = bitmapArr[0];
        if (bitmap != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                UmengCardMessage umengCardMessage = new UmengCardMessage();
                umengCardMessage.f119637j = this.f119752d;
                Bundle bundle = new Bundle();
                bundle.putString("label", this.f119750b);
                bundle.putString("msg", this.f119751c.getRaw().toString());
                bundle.putByteArray("bitmapByte", byteArray);
                umengCardMessage.setArguments(bundle);
                umengCardMessage.show(this.f119749a.getFragmentManager(), this.f119750b);
                InAppMessageManager.getInstance(this.f119749a).m126636a(1, this.f119751c.msg_id);
                InAppMessageManager inAppMessageManager = InAppMessageManager.getInstance(this.f119749a);
                String str = this.f119750b;
                inAppMessageManager.getClass();
                AbstractC31173m8.m126779a(new RunnableC31000a8(inAppMessageManager, "KEY_LAST_SHOW_CARD_TS_" + str, System.currentTimeMillis() + ""));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        InAppMessageManager.getInstance(this.f119749a).m126637a(this.f119751c, this.f119750b);
    }

    /* renamed from: b */
    public final void m126664b(UInAppMessage uInAppMessage) {
        UInAppMessage uInAppMessage2;
        InAppMessageManager inAppMessageManager = InAppMessageManager.getInstance(this.f119749a);
        String str = this.f119750b;
        inAppMessageManager.getClass();
        String strM126871a = C31286x0.m126871a(inAppMessageManager.f119627d.m126875a("KEY_LAST_CARD_ID_" + str), "");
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
                File file = new File(AbstractC31273v9.m126863a(this.f119749a, uInAppMessage2.msg_id));
                InAppMessageManager.getInstance(this.f119749a).getClass();
                AbstractC31173m8.m126779a(new RunnableC31001a9(file));
            }
            this.f119751c = uInAppMessage;
        } else if (uInAppMessage2 == null) {
            return;
        } else {
            this.f119751c = uInAppMessage2;
        }
        if (this.f119751c.show_type == 1) {
            String str2 = this.f119750b;
            Calendar calendar = Calendar.getInstance();
            InAppMessageManager inAppMessageManager2 = InAppMessageManager.getInstance(this.f119749a);
            inAppMessageManager2.getClass();
            calendar.setTimeInMillis(Long.parseLong(C31286x0.m126871a(inAppMessageManager2.f119627d.m126875a("KEY_LAST_SHOW_CARD_TS_" + str2), "0")));
            Calendar calendar2 = Calendar.getInstance();
            if (calendar.get(6) != calendar2.get(6) || calendar.get(1) != calendar2.get(1)) {
                InAppMessageManager.getInstance(this.f119749a).m126636a(0, this.f119751c.msg_id);
            }
        }
        InAppMessageManager inAppMessageManager3 = InAppMessageManager.getInstance(this.f119749a);
        UInAppMessage uInAppMessage3 = this.f119751c;
        inAppMessageManager3.getClass();
        if (InAppMessageManager.m126634a(uInAppMessage3)) {
            InAppMessageManager inAppMessageManager4 = InAppMessageManager.getInstance(this.f119749a);
            UInAppMessage uInAppMessage4 = this.f119751c;
            inAppMessageManager4.getClass();
            if (uInAppMessage4.show_times != 0) {
                if (Integer.parseInt(C31286x0.m126871a(inAppMessageManager4.f119627d.m126875a(uInAppMessage4.msg_id), "0")) >= uInAppMessage4.show_times) {
                    return;
                }
            }
            int i11 = this.f119751c.msg_type;
            if (i11 != 5 && i11 != 6) {
                AsyncTaskC31058c3 asyncTaskC31058c3 = new AsyncTaskC31058c3(this.f119749a, this.f119751c);
                asyncTaskC31058c3.f119834a = this;
                asyncTaskC31058c3.execute(this.f119751c.image_url);
                return;
            }
            InAppMessageManager.getInstance(this.f119749a).m126637a(this.f119751c, this.f119750b);
            try {
                UmengCardMessage umengCardMessage = new UmengCardMessage();
                umengCardMessage.f119637j = this.f119752d;
                Bundle bundle = new Bundle();
                bundle.putString("label", this.f119750b);
                bundle.putString("msg", this.f119751c.getRaw().toString());
                umengCardMessage.setArguments(bundle);
                umengCardMessage.show(this.f119749a.getFragmentManager(), this.f119750b);
                InAppMessageManager.getInstance(this.f119749a).m126636a(1, this.f119751c.msg_id);
                InAppMessageManager inAppMessageManager5 = InAppMessageManager.getInstance(this.f119749a);
                String str3 = this.f119750b;
                inAppMessageManager5.getClass();
                AbstractC31173m8.m126779a(new RunnableC31000a8(inAppMessageManager5, "KEY_LAST_SHOW_CARD_TS_" + str3, System.currentTimeMillis() + ""));
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    public C31023av(Activity activity, String str, IUmengInAppMsgCloseCallback iUmengInAppMsgCloseCallback) {
        this.f119749a = activity;
        this.f119750b = str;
        this.f119752d = iUmengInAppMsgCloseCallback;
    }
}
