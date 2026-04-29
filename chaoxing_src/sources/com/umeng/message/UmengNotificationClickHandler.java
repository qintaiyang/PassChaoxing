package com.umeng.message;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.umeng.message.api.UPushMessageHandler;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UMessage;
import com.umeng.message.proguard.AbstractC31150k7;
import com.umeng.message.proguard.C31286x0;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UmengNotificationClickHandler implements UPushMessageHandler {
    /* renamed from: a */
    public static void m126621a(Intent intent, UMessage uMessage) {
        if (uMessage == null || uMessage.getExtra() == null) {
            return;
        }
        for (Map.Entry<String, String> entry : uMessage.getExtra().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null) {
                intent.putExtra(key, value);
            }
        }
    }

    @Override // com.umeng.message.api.UPushMessageHandler
    public void handleMessage(Context context, UMessage uMessage) {
        try {
            if (uMessage.dismiss) {
                dismissNotification(context, uMessage);
                return;
            }
            String action = uMessage.getAction();
            if (TextUtils.equals("go_app", action)) {
                launchApp(context, uMessage);
            } else if (TextUtils.equals("go_url", action)) {
                openUrl(context, uMessage);
            } else if (TextUtils.equals("go_activity", action)) {
                openActivity(context, uMessage);
            } else if (TextUtils.equals(UMessage.NOTIFICATION_GO_CUSTOM, action)) {
                dealWithCustomAction(context, uMessage);
            } else if (uMessage.getDeeplink() != null && !TextUtils.isEmpty(uMessage.getDeeplink().trim())) {
                openUrl(context, uMessage);
            } else if (uMessage.getActivity() != null && !TextUtils.isEmpty(uMessage.getActivity().trim())) {
                openActivity(context, uMessage);
            } else if (uMessage.getCustom() == null || TextUtils.isEmpty(uMessage.getContent().trim())) {
                launchApp(context, uMessage);
            } else {
                dealWithCustomAction(context, uMessage);
            }
            changeBadgeNum(context, uMessage);
        } catch (Throwable th2) {
            UPLog.m126625e("MsgClkHandler", th2);
        }
    }

    public void launchApp(Context context, UMessage uMessage) {
        try {
            Intent mainIntent = getMainIntent(context);
            if (mainIntent == null) {
                UPLog.m126626e("MsgClkHandler", "can't find launchIntent:", context.getPackageName());
                return;
            }
            mainIntent.addFlags(268435456);
            m126621a(mainIntent, uMessage);
            UPLog.m126627i("MsgClkHandler", "open app:", context.getPackageName());
            context.startActivity(mainIntent);
        } catch (Throwable th2) {
            UPLog.m126625e("MsgClkHandler", th2);
        }
    }

    public void openActivity(Context context, UMessage uMessage) {
        try {
            String activity = uMessage.getActivity();
            if (activity == null) {
                return;
            }
            String strTrim = activity.trim();
            if (TextUtils.isEmpty(strTrim)) {
                return;
            }
            UPLog.m126627i("MsgClkHandler", "open activity:", strTrim);
            Intent intent = new Intent();
            m126621a(intent, uMessage);
            intent.setClassName(context, strTrim);
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Throwable th2) {
            UPLog.m126625e("MsgClkHandler", th2);
        }
    }

    public void openUrl(Context context, UMessage uMessage) {
        try {
            String deeplink = uMessage.getDeeplink();
            if (deeplink == null) {
                return;
            }
            String strTrim = deeplink.trim();
            if (TextUtils.isEmpty(strTrim)) {
                return;
            }
            UPLog.m126627i("MsgClkHandler", "open deeplink:" + strTrim);
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strTrim));
            m126621a(intent, uMessage);
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Throwable th2) {
            UPLog.m126625e("MsgClkHandler", th2);
        }
    }

    public void changeBadgeNum(Context context, UMessage uMessage) {
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(context);
        if (TextUtils.equals(uMessage.getMsgId(), C31286x0.m126871a(messageSharedPrefs.f119613b.m126875a("last_click_msg_id"), ""))) {
            return;
        }
        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("last_click_msg_id"), String.valueOf(uMessage.getMsgId()));
        AbstractC31150k7.m126765a(-1, context);
    }

    public Intent getMainIntent(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage == null) {
            return null;
        }
        launchIntentForPackage.setFlags(67108864);
        return launchIntentForPackage;
    }

    public void dealWithCustomAction(Context context, UMessage uMessage) {
    }

    public void dismissNotification(Context context, UMessage uMessage) {
    }
}
