package com.hyphenate.notification.core;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import anet.channel.util.HttpConstant;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMPushManager;
import com.hyphenate.notification.EMNotificationMessage;
import com.hyphenate.util.EMLog;
import com.ksyun.media.streamer.logstats.StatsConstant;
import com.umeng.analytics.pro.C30836f;
import java.util.Iterator;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMNotificationIntentReceiver extends BroadcastReceiver {
    private static final String TAG = "em_notification";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.notification.core.EMNotificationIntentReceiver$a */
    public class C28157a implements EMCallBack {
        public C28157a() {
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int i11, String str) {
            EMLog.m113210d(EMNotificationIntentReceiver.TAG, "report failed: " + i11 + " : " + str);
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            EMLog.m113210d(EMNotificationIntentReceiver.TAG, "report success");
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int i11, String str) {
        }
    }

    public void onNotifyMessageArrived(Context context, EMNotificationMessage eMNotificationMessage) {
        EMLog.m113210d(TAG, "onNotifyMessageArrived");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        EMLog.m113210d(TAG, "onReceive");
        if (intent == null) {
            return;
        }
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                int i11 = extras.getInt(StatsConstant.EVENT_TYPE);
                String string = extras.getString("task_id");
                EMNotificationMessage eMNotificationMessage = (EMNotificationMessage) extras.getParcelable("message");
                if (i11 == 0) {
                    onNotifyMessageArrived(context, eMNotificationMessage);
                }
                if (i11 == 1) {
                    JSONObject jSONObject = new JSONObject();
                    if (!string.isEmpty()) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("task_id", string);
                        jSONObject.put(AgooConstants.MESSAGE_REPORT, jSONObject2);
                    }
                    jSONObject.put(C30836f.f118320M, "EASEMOB");
                    EMClient.getInstance().pushManager().reportPushAction(jSONObject, EMPushManager.EMPushAction.CLICK, new C28157a());
                    onNotificationClick(context, eMNotificationMessage);
                }
            }
        } catch (Exception e11) {
            EMLog.m113210d(TAG, e11.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onNotificationClick(Context context, EMNotificationMessage eMNotificationMessage) {
        Intent launchIntentForPackage;
        try {
            if (eMNotificationMessage.getOpenType() == 1) {
                if (!TextUtils.isEmpty(eMNotificationMessage.getOpenUrl()) && (eMNotificationMessage.getOpenUrl().startsWith("http:") || eMNotificationMessage.getOpenUrl().startsWith("https:"))) {
                    launchIntentForPackage = new Intent("android.intent.action.VIEW", Uri.parse(eMNotificationMessage.getOpenUrl()));
                } else {
                    launchIntentForPackage = null;
                }
            } else if (eMNotificationMessage.getOpenType() == 2) {
                if (!TextUtils.isEmpty(eMNotificationMessage.getOpenAction())) {
                    if (eMNotificationMessage.getOpenAction().contains(HttpConstant.SCHEME_SPLIT)) {
                        launchIntentForPackage = new Intent("android.intent.action.VIEW", Uri.parse(eMNotificationMessage.getOpenAction()));
                    } else {
                        launchIntentForPackage = new Intent(eMNotificationMessage.getOpenAction());
                    }
                } else if (!TextUtils.isEmpty(eMNotificationMessage.getOpenActivity())) {
                    launchIntentForPackage = new Intent();
                    launchIntentForPackage.setComponent(new ComponentName(context, eMNotificationMessage.getOpenActivity()));
                }
            } else {
                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            }
            if (!TextUtils.isEmpty(eMNotificationMessage.getExtras()) && launchIntentForPackage != null) {
                JSONObject jSONObject = new JSONObject(eMNotificationMessage.getExtras());
                Iterator itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String str = (String) itKeys.next();
                    launchIntentForPackage.putExtra(str, jSONObject.getString(str));
                }
            }
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setFlags(337641472);
                context.startActivity(launchIntentForPackage);
            }
        } catch (Exception e11) {
            EMLog.m113210d(TAG, "onNotificationClick:" + e11.getMessage());
        }
    }
}
