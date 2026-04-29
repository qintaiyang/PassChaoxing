package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.message.api.UPushThirdTokenCallback;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C32059hb;
import com.xiaomi.push.C32066hi;
import com.xiaomi.push.C32073hp;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.service.AbstractC32160an;
import com.xiaomi.push.service.C32197l;
import com.xiaomi.push.service.C32208u;
import com.xiaomi.push.service.C32211x;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FCMPushHelper {
    /* renamed from: a */
    private static void m128303a(Context context, C32059hb c32059hb) {
        try {
            MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage((C32066hi) C31860r.m128478a(context, c32059hb), c32059hb.m130145a(), false);
            PushMessageReceiver pushMessageReceiverM128411a = C31848f.m128411a(context);
            if (pushMessageReceiverM128411a != null) {
                pushMessageReceiverM128411a.onNotificationMessageArrived(context, miPushMessageGenerateMessage);
            }
        } catch (Throwable th2) {
            AbstractC31818b.m128229a("fcm broadcast notification come error ", th2);
        }
    }

    /* renamed from: b */
    private static boolean m128306b(Context context) {
        return context.getSharedPreferences("mipush_extra", 0).getBoolean("is_xmsf_sup_decrypt", false);
    }

    public static void clearToken(Context context) {
        C31848f.m128417a(context, EnumC31846d.ASSEMBLE_PUSH_FCM);
    }

    public static boolean isFCMSwitchOpen(Context context) {
        return C31848f.m128423a(context, EnumC31846d.ASSEMBLE_PUSH_FCM) && MiPushClient.getOpenFCMPush(context);
    }

    public static void notifyFCMNotificationCome(Context context, Map<String, String> map) {
        PushMessageReceiver pushMessageReceiverM128411a;
        String str = map.get("pushMsg");
        if (TextUtils.isEmpty(str) || (pushMessageReceiverM128411a = C31848f.m128411a(context)) == null) {
            return;
        }
        pushMessageReceiverM128411a.onNotificationMessageArrived(context, C31848f.m128410a(str));
    }

    public static Map<String, String> notifyFCMPassThoughMessageCome(Context context, Map<String, String> map) {
        PushMessageReceiver pushMessageReceiverM128411a;
        String str = map.get("pushMsg");
        if (!TextUtils.isEmpty(str) && (pushMessageReceiverM128411a = C31848f.m128411a(context)) != null) {
            pushMessageReceiverM128411a.onReceivePassThroughMessage(context, C31848f.m128410a(str));
        }
        String str2 = map.get("mipushContainer");
        if (TextUtils.isEmpty(str2)) {
            return new HashMap();
        }
        try {
            byte[] bArrDecode = Base64.decode(str2, 2);
            m128303a(context, C32208u.m131129a(bArrDecode));
            m128304a(context, bArrDecode);
        } catch (Throwable th2) {
            AbstractC31818b.m128229a("fcm notify notification error ", th2);
        }
        return m128302a(context);
    }

    public static void persistIfXmsfSupDecrypt(Context context) {
        context.getSharedPreferences("mipush_extra", 0).edit().putBoolean("is_xmsf_sup_decrypt", ((long) C32097j.m130564b(context)) >= 50002000).apply();
    }

    public static void reportFCMMessageDelete() {
        MiTinyDataClient.upload(C31848f.m128430c(EnumC31846d.ASSEMBLE_PUSH_FCM), UPushThirdTokenCallback.TYPE_FCM, 1L, "some fcm messages was deleted ");
    }

    public static void uploadToken(Context context, String str) {
        C31848f.m128418a(context, EnumC31846d.ASSEMBLE_PUSH_FCM, str);
    }

    public static void convertMessage(Intent intent) {
        C31848f.m128420a(intent);
    }

    /* renamed from: a */
    private static Map<String, String> m128302a(Context context) {
        HashMap map = new HashMap();
        map.put("actionType", String.valueOf(EnumC32036gf.AckMessage.m129849a()));
        map.put("deviceStatus", String.valueOf((int) C32073hp.m130445a(context, context.getPackageName())));
        map.put("mat", Long.toString(System.currentTimeMillis()));
        return map;
    }

    /* renamed from: a */
    private static void m128304a(Context context, byte[] bArr) throws PackageManager.NameNotFoundException, NumberFormatException {
        boolean zM128551a = C31863u.m128507a(context).m128551a();
        boolean zEquals = "com.xiaomi.xmsf".equals(context.getPackageName());
        boolean z11 = !zEquals;
        boolean zM128305a = m128305a(context);
        boolean z12 = false;
        if (zM128551a && !zEquals && zM128305a) {
            bArr = C32197l.m131010a(bArr, C31844b.m128356a(context).m128377d());
            if (bArr == null) {
                AbstractC31818b.m128227a("fcm message encrypt failed");
            } else {
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                if (TextUtils.isEmpty(strEncodeToString)) {
                    AbstractC31818b.m128227a("fcm message buf base64 encode failed");
                } else {
                    Intent intent = new Intent(AbstractC32160an.f124035n);
                    intent.setPackage("com.xiaomi.xmsf");
                    intent.setClassName("com.xiaomi.xmsf", "com.xiaomi.push.service.XMPushService");
                    intent.putExtra("ext_fcm_container_buffer", strEncodeToString);
                    intent.putExtra("mipush_app_package", context.getPackageName());
                    context.startService(intent);
                    AbstractC31818b.m128227a("fcm message reroute to xmsf");
                    z12 = true;
                }
            }
        } else {
            AbstractC31818b.m128227a(String.format("xmsf can not receive fcm msg - shouldUseMIUIPush=%s;isNotXmsf=%s;xmsfSupport=%s", Boolean.valueOf(zM128551a), Boolean.valueOf(z11), Boolean.valueOf(zM128305a)));
        }
        if (z12) {
            return;
        }
        AbstractC31818b.m128236b("fcm message post local");
        C32211x.m131197a(context, C32208u.m131129a(bArr), bArr);
    }

    /* renamed from: a */
    private static boolean m128305a(Context context) {
        return ((long) C32097j.m130564b(context)) >= 50002000 && m128306b(context);
    }
}
