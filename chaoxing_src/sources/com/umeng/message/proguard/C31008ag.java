package com.umeng.message.proguard;

import android.app.Application;
import android.app.Notification;
import android.content.ContentProviderOperation;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.agoo.TaobaoRegister;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.UTrack;
import com.umeng.message.api.UPushAliasCallback;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UMessage;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.ag */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31008ag extends UTrack {

    /* renamed from: d */
    public static volatile boolean f119732d;

    /* renamed from: a */
    public final C31009ah f119734a = new C31009ah();

    /* renamed from: b */
    public long f119735b;

    /* renamed from: c */
    public static final C31008ag f119731c = new C31008ag();

    /* renamed from: e */
    public static boolean f119733e = false;

    /* renamed from: a */
    public static void m126650a(C31008ag c31008ag, String str, String str2, String str3) {
        synchronized (c31008ag) {
            try {
                if ("8".equals(str3)) {
                    TaobaoRegister.clickMessage(AbstractC31313z5.m126914a(), str, str2);
                } else {
                    TaobaoRegister.dismissMessage(AbstractC31313z5.m126914a(), str, str2);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("sendMsgLogForAgoo msgId:");
                sb2.append(str);
                if (!TextUtils.isEmpty(str2)) {
                    sb2.append(" taskId:");
                    sb2.append(str2);
                }
                sb2.append(" status:");
                sb2.append(str3);
                UPLog.m126627i("Track", sb2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.umeng.message.UTrack
    public final void addAlias(String str, String str2, UPushAliasCallback uPushAliasCallback) {
        AbstractC31173m8.m126781b(new RunnableC31005ad(this, uPushAliasCallback, str, str2));
    }

    @Override // com.umeng.message.UTrack
    public final void deleteAlias(String str, String str2, UPushAliasCallback uPushAliasCallback) {
        AbstractC31173m8.m126781b(new RunnableC31007af(this, uPushAliasCallback, str, str2));
    }

    @Override // com.umeng.message.UTrack
    public final void setAlias(String str, String str2, UPushAliasCallback uPushAliasCallback) {
        AbstractC31173m8.m126781b(new RunnableC31006ae(this, uPushAliasCallback, str, str2));
    }

    @Override // com.umeng.message.UTrack
    public final void trackInAppNotifyClick(UMessage uMessage) {
        if (uMessage == null || TextUtils.isEmpty(uMessage.getMsgId())) {
            return;
        }
        m126653a(11, uMessage.getMsgId());
    }

    @Override // com.umeng.message.UTrack
    public final void trackInAppNotifyShow(UMessage uMessage) {
        if (uMessage == null || TextUtils.isEmpty(uMessage.getMsgId())) {
            return;
        }
        m126653a(10, uMessage.getMsgId());
    }

    @Override // com.umeng.message.UTrack
    public final void trackMsgArrival(UMessage uMessage) {
        if (uMessage == null) {
            return;
        }
        m126653a(0, uMessage.getMsgId());
    }

    @Override // com.umeng.message.UTrack
    public final void trackMsgClick(UMessage uMessage) {
        if (uMessage != null && !TextUtils.isEmpty(uMessage.getMsgId())) {
            m126653a(1, uMessage.getMsgId());
        }
        if (uMessage == null || TextUtils.isEmpty(uMessage.getAgooMsgId())) {
            return;
        }
        AbstractC31173m8.m126779a(new RunnableC31002aa(this, uMessage.getAgooMsgId(), uMessage.getTaskId(), "8"));
    }

    @Override // com.umeng.message.UTrack
    public final void trackMsgDismissed(UMessage uMessage) {
        if (uMessage != null && !TextUtils.isEmpty(uMessage.getMsgId())) {
            m126653a(2, uMessage.getMsgId());
        }
        if (uMessage == null || TextUtils.isEmpty(uMessage.getAgooMsgId())) {
            return;
        }
        AbstractC31173m8.m126779a(new RunnableC31002aa(this, uMessage.getAgooMsgId(), uMessage.getTaskId(), "9"));
    }

    @Override // com.umeng.message.UTrack
    public final void trackMsgRepost(UMessage uMessage, Notification notification) {
        if (uMessage == null || TextUtils.isEmpty(uMessage.getMsgId())) {
            return;
        }
        C31259u6 c31259u6M126899a = C31299y2.m126898a().m126899a(uMessage.getMsgId());
        if (c31259u6M126899a == null) {
            UPLog.m126627i("Track", "sendMsgRepost item null, msgId:", uMessage.getMsgId());
            return;
        }
        try {
            this.f119734a.m126656a(c31259u6M126899a.f120275c, uMessage.getMsgId(), (Build.VERSION.SDK_INT < 26 || notification == null) ? null : notification.getChannelId());
        } catch (Throwable th2) {
            UPLog.m126625e("Track", th2);
        }
    }

    @Override // com.umeng.message.UTrack
    public final void trackMsgShow(UMessage uMessage, Notification notification) {
        int i11;
        if (uMessage == null || TextUtils.isEmpty(uMessage.getMsgId())) {
            return;
        }
        if (TextUtils.equals(uMessage.getDisplayType(), "notification")) {
            i11 = 6;
        } else if (!TextUtils.equals(uMessage.getDisplayType(), "custom")) {
            return;
        } else {
            i11 = 7;
        }
        try {
            this.f119734a.m126660b(i11, uMessage.getMsgId(), (Build.VERSION.SDK_INT < 26 || notification == null) ? null : notification.getChannelId());
        } catch (Throwable th2) {
            UPLog.m126629w("Track", "trackMsgShow error:", th2.getMessage());
        }
    }

    @Override // com.umeng.message.UTrack
    public final void trackMfrPushMsgClick(UMessage uMessage, int i11) {
        try {
            if (!m126652a() && uMessage != null && !TextUtils.isEmpty(uMessage.getMsgId())) {
                this.f119734a.m126655a(i11, uMessage.getMsgId());
            }
        } catch (Throwable th2) {
            UPLog.m126625e("Track", th2);
        }
    }

    /* renamed from: a */
    public final void m126653a(int i11, String str) {
        if (m126652a()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            UPLog.m126626e("Track", "trackMsgLog skipped, msgId empty!");
            return;
        }
        try {
            this.f119734a.m126659b(i11, str);
        } catch (Throwable th2) {
            UPLog.m126625e("Track", th2);
        }
    }

    /* renamed from: a */
    public static void m126651a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        try {
            Application applicationM126914a = AbstractC31313z5.m126914a();
            ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
            if (jSONArray.length() > 0) {
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObject = (JSONObject) jSONArray.get(i11);
                    arrayList.add(ContentProviderOperation.newDelete(AbstractC31303y6.m126906d(applicationM126914a)).withSelection("MsgId=? And ActionType=?", new String[]{jSONObject.optString("msg_id"), String.valueOf(jSONObject.optInt("action_type"))}).build());
                }
            }
            applicationM126914a.getContentResolver().applyBatch(AbstractC31303y6.m126904b(applicationM126914a), arrayList);
        } catch (Throwable th2) {
            UPLog.m126625e("Track", th2);
        }
    }

    /* renamed from: a */
    public static String m126649a(C31008ag c31008ag, String str, String str2) {
        if (AbstractC31273v9.m126868b()) {
            UPLog.m126627i("Track", "checkAlias failed, silent mode!");
            return "checkAlias failed, silent mode!";
        }
        try {
            byte[] bytes = str.getBytes("UTF-8");
            byte[] bytes2 = str2.getBytes("UTF-8");
            boolean z11 = bytes.length <= 128;
            boolean z12 = bytes2.length <= 64;
            if (z11 && z12) {
                return null;
            }
            return "alias length must be <= 128 and aliasType length must be <= 64";
        } catch (Throwable th2) {
            UPLog.m126625e("Track", th2);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m126652a() {
        if (AbstractC31273v9.m126868b()) {
            UPLog.m126627i("Track", "track failed, silent mode!");
            return true;
        }
        Application applicationM126914a = AbstractC31313z5.m126914a();
        if (TextUtils.isEmpty(MessageSharedPrefs.getInstance(applicationM126914a).m126609a())) {
            return true;
        }
        return TextUtils.isEmpty(AbstractC31268v4.m126857g(applicationM126914a));
    }
}
