package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HWPushHelper {

    /* renamed from: a */
    private static boolean f121766a;

    public static boolean isHmsTokenSynced(Context context) {
        String strM128413a = C31848f.m128413a(context, EnumC31846d.ASSEMBLE_PUSH_HUAWEI, false);
        String strM128469a = C31858p.m128467a(context).m128469a(EnumC31864v.UPLOAD_HUAWEI_TOKEN);
        return (TextUtils.isEmpty(strM128413a) || TextUtils.isEmpty(strM128469a) || !"synced".equals(strM128469a)) ? false : true;
    }

    public static boolean needConnect() {
        return f121766a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        r2 = r3.getString("pushMsg");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void notifyHmsNotificationMessageClicked(Context context, String str) {
        String string = "";
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() > 0) {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= jSONArray.length()) {
                            break;
                        }
                        JSONObject jSONObject = jSONArray.getJSONObject(i11);
                        if (jSONObject.has("pushMsg")) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
            } catch (Exception e11) {
                AbstractC31818b.m128241d(e11.toString());
            }
        }
        PushMessageReceiver pushMessageReceiverM128411a = C31848f.m128411a(context);
        if (pushMessageReceiverM128411a != null) {
            MiPushMessage miPushMessageM128410a = C31848f.m128410a(string);
            if (miPushMessageM128410a.getExtra().containsKey("notify_effect")) {
                return;
            }
            pushMessageReceiverM128411a.onNotificationMessageClicked(context, miPushMessageM128410a);
        }
    }

    public static void notifyHmsPassThoughMessageArrived(Context context, String str) {
        String string = "";
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("content")) {
                    string = jSONObject.getString("content");
                }
            }
        } catch (Exception e11) {
            AbstractC31818b.m128241d(e11.toString());
        }
        PushMessageReceiver pushMessageReceiverM128411a = C31848f.m128411a(context);
        if (pushMessageReceiverM128411a != null) {
            pushMessageReceiverM128411a.onReceivePassThroughMessage(context, C31848f.m128410a(string));
        }
    }

    public static synchronized void setConnectTime(Context context) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("last_connect_time", System.currentTimeMillis()).commit();
    }

    public static synchronized void setGetTokenTime(Context context) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("last_get_token_time", System.currentTimeMillis()).commit();
    }

    public static void setNeedConnect(boolean z11) {
        f121766a = z11;
    }

    public static synchronized boolean shouldGetToken(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_get_token_time", -1L)) > 172800000;
    }

    public static synchronized boolean shouldTryConnect(Context context) {
        return Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_connect_time", -1L)) > 5000;
    }

    public static void uploadToken(Context context, String str) {
        C31848f.m128418a(context, EnumC31846d.ASSEMBLE_PUSH_HUAWEI, str);
    }

    public static void convertMessage(Intent intent) {
        C31848f.m128420a(intent);
    }

    public static boolean hasNetwork(Context context) {
        return C31848f.m128422a(context);
    }

    public static boolean isUserOpenHmsPush(Context context) {
        return MiPushClient.getOpenHmsPush(context);
    }

    public static void registerHuaWeiAssemblePush(Context context) {
        AbstractPushManager abstractPushManagerM128402a = C31847e.m128398a(context).m128402a(EnumC31846d.ASSEMBLE_PUSH_HUAWEI);
        if (abstractPushManagerM128402a != null) {
            abstractPushManagerM128402a.register();
        }
    }

    public static void reportError(String str, int i11) {
        C31848f.m128421a(str, i11);
    }
}
