package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.C31844b;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.C31897bb;
import com.xiaomi.push.C32030g;
import com.xiaomi.push.C32049gs;
import com.xiaomi.push.C32052gv;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.C32063hf;
import com.xiaomi.push.C32064hg;
import com.xiaomi.push.C32069hl;
import com.xiaomi.push.C32070hm;
import com.xiaomi.push.C32073hp;
import com.xiaomi.push.C32084i;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.EnumC31980ed;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.EnumC32046gp;
import com.xiaomi.push.EnumC32050gt;
import com.xiaomi.push.service.C32156aj;
import com.xiaomi.push.service.C32167au;
import com.xiaomi.push.service.C32211x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MiPushClient4Hybrid {
    private static MiPushCallback sCallback;
    private static Map<String, C31844b.a> dataMap = new HashMap();
    private static Map<String, Long> sRegisterTimeMap = new HashMap();

    private static void addPullNotificationTime(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("last_pull_notification_" + str, System.currentTimeMillis()).commit();
    }

    public static void onReceiveUnregisterResult(Context context, C32070hm c32070hm) {
        MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(EnumC31980ed.COMMAND_UNREGISTER.f122505a, null, c32070hm.f123685a, c32070hm.f123693d, null, null);
        String strM130396a = c32070hm.m130396a();
        MiPushCallback miPushCallback = sCallback;
        if (miPushCallback != null) {
            miPushCallback.onReceiveUnregisterResult(strM130396a, miPushCommandMessageGenerateCommandMessage);
        }
    }

    public static void reportMessageArrived(Context context, MiPushMessage miPushMessage, boolean z11) {
        if (miPushMessage == null || miPushMessage.getExtra() == null) {
            AbstractC31818b.m128227a("do not ack message, message is null");
            return;
        }
        try {
            C32052gv c32052gv = new C32052gv();
            c32052gv.m130034b(C31844b.m128356a(context).m128360a());
            c32052gv.m130028a(miPushMessage.getMessageId());
            c32052gv.m130027a(Long.valueOf(miPushMessage.getExtra().get(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS)).longValue());
            c32052gv.m130029a(getDeviceStatus(miPushMessage, z11));
            if (!TextUtils.isEmpty(miPushMessage.getTopic())) {
                c32052gv.m130037c(miPushMessage.getTopic());
            }
            C31863u.m128507a(context).m128541a((C31863u) c32052gv, EnumC32036gf.AckMessage, false, C32167au.m130893a(PushMessageHelper.generateMessage(miPushMessage)));
            AbstractC31818b.m128236b("MiPushClient4Hybrid ack mina message, messageId is " + miPushMessage.getMessageId());
        } catch (Throwable th2) {
            try {
                AbstractC31818b.m128231a(th2);
            } finally {
                miPushMessage.getExtra().remove(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS);
                miPushMessage.getExtra().remove(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS);
            }
        }
    }

    public static void setCallback(MiPushCallback miPushCallback) {
        sCallback = miPushCallback;
    }

    private static boolean shouldPullNotification(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("last_pull_notification_");
        sb2.append(str);
        return Math.abs(System.currentTimeMillis() - sharedPreferences.getLong(sb2.toString(), -1L)) > 300000;
    }

    public static void unregisterPush(Context context, String str) {
        sRegisterTimeMap.remove(str);
        C31844b.a aVarM128359a = C31844b.m128356a(context).m128359a(str);
        if (aVarM128359a == null) {
            return;
        }
        C32069hl c32069hl = new C32069hl();
        c32069hl.m130374a(C32156aj.m130823a());
        c32069hl.m130384d(str);
        c32069hl.m130379b(aVarM128359a.f121805a);
        c32069hl.m130382c(aVarM128359a.f121809c);
        c32069hl.m130386e(aVarM128359a.f121807b);
        C32062he c32062he = new C32062he();
        c32062he.m130199c(EnumC32046gp.HybridUnregister.f123192a);
        c32062he.m130195b(C31844b.m128356a(context).m128360a());
        c32062he.m130203d(context.getPackageName());
        c32062he.m130186a(C32073hp.m130448a(c32069hl));
        c32062he.m130182a(C32156aj.m130823a());
        C31863u.m128507a(context).m128539a((C31863u) c32062he, EnumC32036gf.Notification, (C32049gs) null);
        C31844b.m128356a(context).m128372b(str);
    }

    private static short getDeviceStatus(MiPushMessage miPushMessage, boolean z11) {
        String str;
        int iM129825a;
        if (miPushMessage.getExtra() == null) {
            str = "";
        } else {
            str = miPushMessage.getExtra().get(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS);
        }
        if (!TextUtils.isEmpty(str)) {
            iM129825a = Integer.valueOf(str).intValue();
        } else {
            iM129825a = 0;
        }
        if (!z11) {
            iM129825a = (iM129825a & (-4)) + C32030g.b.NOT_ALLOWED.m129825a();
        }
        return (short) iM129825a;
    }

    public static boolean isRegistered(Context context, String str) {
        if (C31844b.m128356a(context).m128359a(str) != null) {
            return true;
        }
        return false;
    }

    public static void onReceiveRegisterResult(Context context, C32064hg c32064hg) {
        ArrayList arrayList;
        C31844b.a aVar;
        String strM130284c = c32064hg.m130284c();
        if (c32064hg.m130274a() == 0 && (aVar = dataMap.get(strM130284c)) != null) {
            aVar.m128388a(c32064hg.f123562e, c32064hg.f123563f);
            C31844b.m128356a(context).m128364a(strM130284c, aVar);
        }
        if (!TextUtils.isEmpty(c32064hg.f123562e)) {
            arrayList = new ArrayList();
            arrayList.add(c32064hg.f123562e);
        } else {
            arrayList = null;
        }
        MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(EnumC31980ed.COMMAND_REGISTER.f122505a, arrayList, c32064hg.f123550a, c32064hg.f123561d, null, null);
        MiPushCallback miPushCallback = sCallback;
        if (miPushCallback != null) {
            miPushCallback.onReceiveRegisterResult(strM130284c, miPushCommandMessageGenerateCommandMessage);
        }
    }

    public static void registerPush(Context context, String str, String str2, String str3) {
        long jLongValue;
        if (C31844b.m128356a(context).m128369a(str2, str3, str)) {
            ArrayList arrayList = new ArrayList();
            C31844b.a aVarM128359a = C31844b.m128356a(context).m128359a(str);
            if (aVarM128359a != null) {
                arrayList.add(aVarM128359a.f121809c);
                MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(EnumC31980ed.COMMAND_REGISTER.f122505a, arrayList, 0L, null, null, null);
                MiPushCallback miPushCallback = sCallback;
                if (miPushCallback != null) {
                    miPushCallback.onReceiveRegisterResult(str, miPushCommandMessageGenerateCommandMessage);
                }
            }
            if (shouldPullNotification(context, str)) {
                C32062he c32062he = new C32062he();
                c32062he.m130195b(str2);
                c32062he.m130199c(EnumC32046gp.PullOfflineMessage.f123192a);
                c32062he.m130182a(C32156aj.m130823a());
                c32062he.m130185a(false);
                C31863u.m128507a(context).m128544a(c32062he, EnumC32036gf.Notification, false, true, null, false, str, str2);
                AbstractC31818b.m128236b("MiPushClient4Hybrid pull offline pass through message");
                addPullNotificationTime(context, str);
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (sRegisterTimeMap.get(str) != null) {
            jLongValue = sRegisterTimeMap.get(str).longValue();
        } else {
            jLongValue = 0;
        }
        if (Math.abs(jCurrentTimeMillis - jLongValue) < 5000) {
            AbstractC31818b.m128227a("MiPushClient4Hybrid  Could not send register message within 5s repeatedly.");
            return;
        }
        sRegisterTimeMap.put(str, Long.valueOf(jCurrentTimeMillis));
        String strM128759a = C31897bb.m128759a(6);
        C31844b.a aVar = new C31844b.a(context);
        aVar.m128395c(str2, str3, strM128759a);
        dataMap.put(str, aVar);
        C32063hf c32063hf = new C32063hf();
        c32063hf.m130223a(C32156aj.m130823a());
        c32063hf.m130230b(str2);
        c32063hf.m130242e(str3);
        c32063hf.m130239d(str);
        c32063hf.m130245f(strM128759a);
        c32063hf.m130235c(C32030g.m129812a(context, context.getPackageName()));
        c32063hf.m130229b(C32030g.m129806a(context, context.getPackageName()));
        c32063hf.m130251h(BuildConfig.VERSION_NAME);
        c32063hf.m130221a(BuildConfig.VERSION_CODE);
        c32063hf.m130222a(EnumC32050gt.Init);
        if (!C32097j.m130572d()) {
            String strM130531d = C32084i.m130531d(context);
            if (!TextUtils.isEmpty(strM130531d)) {
                c32063hf.m130254i(C31897bb.m128760a(strM130531d));
            }
        }
        int iM130511a = C32084i.m130511a();
        if (iM130511a >= 0) {
            c32063hf.m130234c(iM130511a);
        }
        C32062he c32062he2 = new C32062he();
        c32062he2.m130199c(EnumC32046gp.HybridRegister.f123192a);
        c32062he2.m130195b(C31844b.m128356a(context).m128360a());
        c32062he2.m130203d(context.getPackageName());
        c32062he2.m130186a(C32073hp.m130448a(c32063hf));
        c32062he2.m130182a(C32156aj.m130823a());
        C31863u.m128507a(context).m128539a((C31863u) c32062he2, EnumC32036gf.Notification, (C32049gs) null);
    }

    public static void removeDuplicateCache(Context context, MiPushMessage miPushMessage) {
        String messageId;
        if (miPushMessage.getExtra() != null) {
            messageId = miPushMessage.getExtra().get("jobkey");
        } else {
            messageId = null;
        }
        if (TextUtils.isEmpty(messageId)) {
            messageId = miPushMessage.getMessageId();
        }
        C31862t.m128488a(context, messageId);
    }

    public static void reportMessageClicked(Context context, MiPushMessage miPushMessage) {
        MiPushClient.reportMessageClicked(context, miPushMessage);
    }

    public static void uploadClearMessageData(Context context, LinkedList<? extends Object> linkedList) {
        C32211x.m131208a(context, linkedList);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class MiPushCallback {
        public void onCommandResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        public void onReceiveRegisterResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        public void onReceiveUnregisterResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }
    }
}
