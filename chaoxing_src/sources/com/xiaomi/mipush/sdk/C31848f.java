package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.chat.p437db.table.ChatTableChatUsers;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.C31889au;
import com.xiaomi.push.C31891aw;
import com.xiaomi.push.C31896ba;
import com.xiaomi.push.C32059hb;
import com.xiaomi.push.C32103p;
import com.xiaomi.push.C32106r;
import com.xiaomi.push.C32107s;
import com.xiaomi.push.service.C32154ah;
import et.C32902c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.mipush.sdk.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31848f {
    /* renamed from: a */
    public static void m128418a(Context context, EnumC31846d enumC31846d, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iM128409a = m128409a(context, enumC31846d, str);
        if (iM128409a == 0) {
            AbstractC31818b.m128227a("ASSEMBLE_PUSH : do not need to send token");
            return;
        }
        AbstractC31818b.m128227a("ASSEMBLE_PUSH : send token upload, check:" + iM128409a);
        m128419a(context, str);
        EnumC31864v enumC31864vM128435a = C31849g.m128435a(enumC31846d);
        if (enumC31864vM128435a == null) {
            return;
        }
        C31863u.m128507a(context).m128547a((String) null, enumC31864vM128435a, enumC31846d, C32902c.c.f126783a);
    }

    /* renamed from: b */
    public static void m128429b(final Context context, final EnumC31846d enumC31846d, final String str) {
        C31873ae.m128579a(context).m128584a(new Runnable() { // from class: com.xiaomi.mipush.sdk.f.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                String strSubstring;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!TextUtils.isEmpty(str)) {
                    String[] strArrSplit = str.split(Constants.WAVE_SEPARATOR);
                    int length = strArrSplit.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 < length) {
                            String str2 = strArrSplit[i11];
                            if (!TextUtils.isEmpty(str2) && str2.startsWith("token:")) {
                                strSubstring = str2.substring(str2.indexOf(Constants.COLON_SEPARATOR) + 1);
                                break;
                            }
                            i11++;
                        } else {
                            strSubstring = "";
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(strSubstring)) {
                        AbstractC31818b.m128227a("ASSEMBLE_PUSH : receive correct token");
                        C31848f.m128433d(context, enumC31846d, strSubstring);
                        C31848f.m128416a(context);
                    } else {
                        AbstractC31818b.m128227a("ASSEMBLE_PUSH : receive incorrect token");
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.mipush.sdk.f$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a */
        static final /* synthetic */ int[] f121831a;

        static {
            int[] iArr = new int[EnumC31846d.values().length];
            f121831a = iArr;
            try {
                iArr[EnumC31846d.ASSEMBLE_PUSH_HUAWEI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f121831a[EnumC31846d.ASSEMBLE_PUSH_FCM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f121831a[EnumC31846d.ASSEMBLE_PUSH_COS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f121831a[EnumC31846d.ASSEMBLE_PUSH_FTOS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: b */
    public static void m128428b(Context context) {
        C31847e.m128398a(context).register();
    }

    /* renamed from: c */
    public static void m128431c(Context context) {
        C31847e.m128398a(context).unregister();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static synchronized void m128433d(Context context, EnumC31846d enumC31846d, String str) {
        String strM128414a = m128414a(enumC31846d);
        if (TextUtils.isEmpty(strM128414a)) {
            AbstractC31818b.m128227a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putString(strM128414a, str).putString("last_check_token", C31844b.m128356a(context).m128375c());
        if (m128424a(enumC31846d)) {
            editorEdit.putInt(m128427b(enumC31846d), m128408a());
        }
        editorEdit.putString("syncingToken", "");
        C32103p.m130592a(editorEdit);
        AbstractC31818b.m128227a("ASSEMBLE_PUSH : update sp file success!  " + str);
    }

    /* renamed from: b */
    public static String m128427b(EnumC31846d enumC31846d) {
        return m128414a(enumC31846d) + "_version";
    }

    /* renamed from: c */
    public static String m128430c(EnumC31846d enumC31846d) {
        int i11 = AnonymousClass2.f121831a[enumC31846d.ordinal()];
        if (i11 == 1) {
            return "hms_push_error";
        }
        if (i11 == 2) {
            return "fcm_push_error";
        }
        if (i11 == 3) {
            return "cos_push_error";
        }
        if (i11 != 4) {
            return null;
        }
        return "ftos_push_error";
    }

    /* renamed from: a */
    private static int m128409a(Context context, EnumC31846d enumC31846d, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        String strM128414a = m128414a(enumC31846d);
        String string = sharedPreferences.getString(strM128414a, "");
        String strM128375c = C31844b.m128356a(context).m128375c();
        String string2 = sharedPreferences.getString("last_check_token", "");
        if (TextUtils.isEmpty(strM128414a)) {
            AbstractC31818b.m128227a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
            return 0;
        }
        if (TextUtils.isEmpty(string)) {
            return 1;
        }
        if (!string.equals(str)) {
            return 2;
        }
        if (!TextUtils.equals(strM128375c, string2)) {
            return 3;
        }
        if (m128424a(enumC31846d)) {
            if (m128408a() != sharedPreferences.getInt(m128427b(enumC31846d), 0)) {
                return 4;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static String m128412a(Context context, EnumC31846d enumC31846d) {
        return m128413a(context, enumC31846d, false);
    }

    /* renamed from: a */
    public static boolean m128425a(C32059hb c32059hb, EnumC31846d enumC31846d) {
        String str;
        if (c32059hb == null || c32059hb.m130145a() == null || c32059hb.m130145a().m129978a() == null) {
            return false;
        }
        if (enumC31846d == EnumC31846d.ASSEMBLE_PUSH_FCM) {
            str = "FCM";
        } else {
            str = "";
        }
        return str.equalsIgnoreCase(c32059hb.m130145a().m129978a().get("assemble_push_type"));
    }

    /* renamed from: a */
    public static byte[] m128426a(Context context, C32059hb c32059hb, EnumC31846d enumC31846d) {
        if (m128425a(c32059hb, enumC31846d)) {
            return C31896ba.m128757a(m128412a(context, enumC31846d));
        }
        return null;
    }

    /* renamed from: a */
    public static void m128416a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        String strM128414a = m128414a(EnumC31846d.ASSEMBLE_PUSH_HUAWEI);
        String strM128414a2 = m128414a(EnumC31846d.ASSEMBLE_PUSH_FCM);
        if (TextUtils.isEmpty(sharedPreferences.getString(strM128414a, "")) || !TextUtils.isEmpty(sharedPreferences.getString(strM128414a2, ""))) {
            return;
        }
        C31863u.m128507a(context).m128533a(2, strM128414a);
    }

    /* renamed from: a */
    public static void m128417a(Context context, EnumC31846d enumC31846d) {
        String strM128414a = m128414a(enumC31846d);
        if (TextUtils.isEmpty(strM128414a)) {
            return;
        }
        C32103p.m130592a(context.getSharedPreferences("mipush_extra", 0).edit().putString(strM128414a, ""));
    }

    /* renamed from: a */
    public static boolean m128423a(Context context, EnumC31846d enumC31846d) {
        if (C31849g.m128436a(enumC31846d) != null) {
            return C32154ah.m130805a(context).m130817a(C31849g.m128436a(enumC31846d).m129895a(), true);
        }
        return false;
    }

    /* renamed from: a */
    public static void m128421a(String str, int i11) {
        MiTinyDataClient.upload("hms_push_error", str, 1L, "error code = " + i11);
    }

    /* renamed from: a */
    public static boolean m128422a(Context context) {
        if (context == null) {
            return false;
        }
        return C31889au.m128680a(context);
    }

    /* renamed from: a */
    private static synchronized void m128419a(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_extra", 0).edit();
        editorEdit.putString("syncingToken", str);
        editorEdit.apply();
    }

    /* renamed from: a */
    public static synchronized String m128413a(Context context, EnumC31846d enumC31846d, boolean z11) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        if (z11) {
            String string = sharedPreferences.getString("syncingToken", "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        }
        String strM128414a = m128414a(enumC31846d);
        if (!TextUtils.isEmpty(strM128414a)) {
            return sharedPreferences.getString(strM128414a, "");
        }
        return "";
    }

    /* renamed from: a */
    public static PushMessageReceiver m128411a(Context context) {
        ResolveInfo next;
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (listQueryBroadcastReceivers != null) {
                Iterator<ResolveInfo> it = listQueryBroadcastReceivers.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    ActivityInfo activityInfo = next.activityInfo;
                    if (activityInfo != null && activityInfo.packageName.equals(context.getPackageName())) {
                        break;
                    }
                }
                next = null;
            } else {
                next = null;
            }
            if (next != null) {
                return (PushMessageReceiver) C32106r.m130597a(context, next.activityInfo.name).newInstance();
            }
            return null;
        } catch (Exception e11) {
            AbstractC31818b.m128241d(e11.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static void m128420a(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null || !extras.containsKey("pushMsg")) {
            return;
        }
        intent.putExtra(PushMessageHelper.KEY_MESSAGE, m128410a(extras.getString("pushMsg")));
    }

    /* renamed from: a */
    public static MiPushMessage m128410a(String str) {
        MiPushMessage miPushMessage = new MiPushMessage();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("messageId")) {
                    miPushMessage.setMessageId(jSONObject.getString("messageId"));
                }
                if (jSONObject.has("description")) {
                    miPushMessage.setDescription(jSONObject.getString("description"));
                }
                if (jSONObject.has("title")) {
                    miPushMessage.setTitle(jSONObject.getString("title"));
                }
                if (jSONObject.has("content")) {
                    miPushMessage.setContent(jSONObject.getString("content"));
                }
                if (jSONObject.has("passThrough")) {
                    miPushMessage.setPassThrough(jSONObject.getInt("passThrough"));
                }
                if (jSONObject.has("notifyType")) {
                    miPushMessage.setNotifyType(jSONObject.getInt("notifyType"));
                }
                if (jSONObject.has("messageType")) {
                    miPushMessage.setMessageType(jSONObject.getInt("messageType"));
                }
                if (jSONObject.has("alias")) {
                    miPushMessage.setAlias(jSONObject.getString("alias"));
                }
                if (jSONObject.has("topic")) {
                    miPushMessage.setTopic(jSONObject.getString("topic"));
                }
                if (jSONObject.has(ChatTableChatUsers.USER_ACCOUNT)) {
                    miPushMessage.setUserAccount(jSONObject.getString(ChatTableChatUsers.USER_ACCOUNT));
                }
                if (jSONObject.has(RemoteMessageConst.Notification.NOTIFY_ID)) {
                    miPushMessage.setNotifyId(jSONObject.getInt(RemoteMessageConst.Notification.NOTIFY_ID));
                }
                if (jSONObject.has("category")) {
                    miPushMessage.setCategory(jSONObject.getString("category"));
                }
                if (jSONObject.has("isNotified")) {
                    miPushMessage.setNotified(jSONObject.getBoolean("isNotified"));
                }
                if (jSONObject.has(PushConstants.EXTRA)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(PushConstants.EXTRA);
                    Iterator itKeys = jSONObject2.keys();
                    HashMap map = new HashMap();
                    while (itKeys != null && itKeys.hasNext()) {
                        String str2 = (String) itKeys.next();
                        map.put(str2, jSONObject2.getString(str2));
                    }
                    if (map.size() > 0) {
                        miPushMessage.setExtra(map);
                        return miPushMessage;
                    }
                }
            } catch (Exception e11) {
                AbstractC31818b.m128241d(e11.toString());
            }
        }
        return miPushMessage;
    }

    /* renamed from: a */
    public static HashMap<String, String> m128415a(Context context, EnumC31846d enumC31846d) throws PackageManager.NameNotFoundException {
        HashMap<String, String> map = new HashMap<>();
        int i11 = AnonymousClass2.f121831a[enumC31846d.ordinal()];
        String string = null;
        ApplicationInfo applicationInfo = null;
        if (i11 == 1) {
            try {
                applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            } catch (Exception e11) {
                AbstractC31818b.m128241d(e11.toString());
            }
            string = new C32107s.a(Constants.COLON_SEPARATOR, Constants.WAVE_SEPARATOR).m130611a("brand", EnumC31859q.HUAWEI.name()).m130611a("token", m128413a(context, enumC31846d, true)).m130611a("package_name", context.getPackageName()).m130611a("app_id", Integer.valueOf(applicationInfo != null ? applicationInfo.metaData.getInt(Constants.HUAWEI_HMS_CLIENT_APPID) : -1)).toString();
        } else if (i11 == 2) {
            C32107s.a aVarM130611a = new C32107s.a(Constants.COLON_SEPARATOR, Constants.WAVE_SEPARATOR).m130611a("brand", EnumC31859q.FCM.name()).m130611a("token", m128413a(context, enumC31846d, false)).m130611a("package_name", context.getPackageName());
            int iM128408a = m128408a();
            if (iM128408a != 0) {
                aVarM130611a.m130611a("version", Integer.valueOf(iM128408a));
            } else {
                aVarM130611a.m130611a("version", Integer.valueOf(BuildConfig.VERSION_CODE));
            }
            string = aVarM130611a.toString();
        } else if (i11 == 3) {
            string = new C32107s.a(Constants.COLON_SEPARATOR, Constants.WAVE_SEPARATOR).m130611a("brand", EnumC31859q.OPPO.name()).m130611a("token", m128413a(context, enumC31846d, true)).m130611a("package_name", context.getPackageName()).toString();
        } else if (i11 == 4) {
            C32107s.a aVarM130611a2 = new C32107s.a(Constants.COLON_SEPARATOR, Constants.WAVE_SEPARATOR).m130611a("brand", EnumC31859q.VIVO.name()).m130611a("token", m128413a(context, enumC31846d, true)).m130611a("package_name", context.getPackageName());
            int iM128408a2 = m128408a();
            if (iM128408a2 != 0) {
                aVarM130611a2.m130611a("version", Integer.valueOf(iM128408a2));
            }
            string = aVarM130611a2.toString();
        }
        map.put(Constants.ASSEMBLE_PUSH_REG_INFO, string);
        return map;
    }

    /* renamed from: a */
    public static int m128408a() {
        Integer num = (Integer) C31891aw.m128704a("com.xiaomi.assemble.control.AssembleConstants", "ASSEMBLE_VERSION_CODE");
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: a */
    public static boolean m128424a(EnumC31846d enumC31846d) {
        return enumC31846d == EnumC31846d.ASSEMBLE_PUSH_FTOS || enumC31846d == EnumC31846d.ASSEMBLE_PUSH_FCM;
    }

    /* renamed from: a */
    public static String m128414a(EnumC31846d enumC31846d) {
        int i11 = AnonymousClass2.f121831a[enumC31846d.ordinal()];
        if (i11 == 1) {
            return "hms_push_token";
        }
        if (i11 == 2) {
            return "fcm_push_token_v2";
        }
        if (i11 == 3) {
            return "cos_push_token";
        }
        if (i11 != 4) {
            return null;
        }
        return "ftos_push_token";
    }
}
