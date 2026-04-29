package com.umeng.message;

import android.app.Application;
import android.content.Intent;
import android.text.TextUtils;
import com.taobao.agoo.BaseNotifyClick;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UMessage;
import com.umeng.message.proguard.AbstractC31150k7;
import com.umeng.message.proguard.AbstractC31313z5;
import com.umeng.message.proguard.C31286x0;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class UmengNotifyClick extends BaseNotifyClick {
    private static final String TAG = "NotifyClickActivity";

    /* JADX WARN: Removed duplicated region for block: B:32:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.taobao.agoo.BaseNotifyClick
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMessage(Intent intent) {
        String stringExtra;
        try {
            onMessageReceived(intent);
        } catch (Throwable th2) {
            UPLog.m126625e(TAG, th2);
        }
        UMessage uMessage = null;
        try {
            stringExtra = intent.getStringExtra("body");
            UPLog.m126627i(TAG, "msg:", stringExtra, "source:", intent.getStringExtra(AgooConstants.MESSAGE_SOURCE));
        } catch (Throwable th3) {
            th = th3;
        }
        if (stringExtra != null && !stringExtra.isEmpty()) {
            String stringExtra2 = intent.getStringExtra("id");
            String stringExtra3 = intent.getStringExtra("task_id");
            int intExtra = intent.getIntExtra("channel", -1);
            JSONObject jSONObject = new JSONObject(stringExtra);
            jSONObject.put("agoo_msg_id", stringExtra2);
            jSONObject.put("agoo_task_id", stringExtra3);
            UMessage uMessage2 = new UMessage(jSONObject);
            try {
                UTrack.getInstance().trackMfrPushMsgClick(uMessage2, intExtra);
                onChangeBadgeNumber(uMessage2);
            } catch (Throwable th4) {
                th = th4;
                uMessage = uMessage2;
                UPLog.m126625e(TAG, th);
                uMessage2 = uMessage;
                if (uMessage2 == null) {
                }
                onMessage(uMessage2);
            }
            if (uMessage2 == null) {
                try {
                    uMessage2 = new UMessage(new JSONObject());
                } catch (Throwable th5) {
                    UPLog.m126625e(TAG, th5);
                    return;
                }
            }
            onMessage(uMessage2);
        }
    }

    public abstract void onMessage(UMessage uMessage);

    public void onChangeBadgeNumber(UMessage uMessage) {
        Application applicationM126914a = AbstractC31313z5.m126914a();
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(applicationM126914a);
        if (TextUtils.equals(uMessage.getMsgId(), C31286x0.m126871a(messageSharedPrefs.f119613b.m126875a("last_click_msg_id"), ""))) {
            return;
        }
        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("last_click_msg_id"), String.valueOf(uMessage.getMsgId()));
        AbstractC31150k7.m126765a(-1, applicationM126914a);
    }

    public void onMessageReceived(Intent intent) {
    }
}
