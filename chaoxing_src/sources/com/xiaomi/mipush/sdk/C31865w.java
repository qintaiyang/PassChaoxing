package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.AbstractC32099l;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.C31882an;
import com.xiaomi.push.C31897bb;
import com.xiaomi.push.C32030g;
import com.xiaomi.push.C32049gs;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.C32084i;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.C32220z;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.EnumC32041gk;
import com.xiaomi.push.EnumC32046gp;
import com.xiaomi.push.service.C32154ah;
import com.xiaomi.push.service.C32156aj;
import java.security.NoSuchAlgorithmException;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.mipush.sdk.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31865w {
    /* renamed from: a */
    public static void m128561a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        long j11 = sharedPreferences.getLong("last_sync_info", -1L);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long jM130809a = C32154ah.m130805a(context).m130809a(EnumC32041gk.SyncInfoFrequency.m129895a(), 1209600);
        if (j11 == -1) {
            sharedPreferences.edit().putLong("last_sync_info", jCurrentTimeMillis).commit();
        } else if (Math.abs(jCurrentTimeMillis - j11) > jM130809a) {
            m128563a(context, true);
            sharedPreferences.edit().putLong("last_sync_info", jCurrentTimeMillis).commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static String m128565c(List<String> list) throws NoSuchAlgorithmException {
        String strM128760a = C31897bb.m128760a(m128566d(list));
        if (!TextUtils.isEmpty(strM128760a) && strM128760a.length() > 4) {
            return strM128760a.substring(0, 4).toLowerCase();
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static String m128566d(List<String> list) {
        String str = "";
        if (C32220z.m131263a(list)) {
            return "";
        }
        ArrayList<String> arrayList = new ArrayList(list);
        Collections.sort(arrayList, Collator.getInstance(Locale.CHINA));
        for (String str2 : arrayList) {
            if (!TextUtils.isEmpty(str)) {
                str = str + ",";
            }
            str = str + str2;
        }
        return str;
    }

    /* renamed from: a */
    public static void m128563a(final Context context, final boolean z11) {
        C31873ae.m128579a(context).m128584a(new Runnable() { // from class: com.xiaomi.mipush.sdk.w.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws NoSuchAlgorithmException {
                NBSRunnableInstrumentation.preRunMethod(this);
                AbstractC31818b.m128227a("do sync info");
                C32062he c32062he = new C32062he(C32156aj.m130823a(), false);
                C31844b c31844bM128356a = C31844b.m128356a(context);
                c32062he.m130199c(EnumC32046gp.SyncInfo.f123192a);
                c32062he.m130195b(c31844bM128356a.m128360a());
                c32062he.m130203d(context.getPackageName());
                HashMap map = new HashMap();
                c32062he.f123457a = map;
                Context context2 = context;
                AbstractC32099l.m130578a(map, "app_version", C32030g.m129812a(context2, context2.getPackageName()));
                Map<String, String> map2 = c32062he.f123457a;
                Context context3 = context;
                AbstractC32099l.m130578a(map2, "app_version_code", Integer.toString(C32030g.m129806a(context3, context3.getPackageName())));
                AbstractC32099l.m130578a(c32062he.f123457a, "push_sdk_vn", BuildConfig.VERSION_NAME);
                AbstractC32099l.m130578a(c32062he.f123457a, "push_sdk_vc", Integer.toString(BuildConfig.VERSION_CODE));
                AbstractC32099l.m130578a(c32062he.f123457a, "token", c31844bM128356a.m128370b());
                if (!C32097j.m130572d()) {
                    String strM128760a = C31897bb.m128760a(C32084i.m130528c(context));
                    String strM130532e = C32084i.m130532e(context);
                    if (!TextUtils.isEmpty(strM130532e)) {
                        strM128760a = strM128760a + "," + strM130532e;
                    }
                    if (!TextUtils.isEmpty(strM128760a)) {
                        AbstractC32099l.m130578a(c32062he.f123457a, Constants.EXTRA_KEY_IMEI_MD5, strM128760a);
                    }
                }
                C31882an.m128636a(context).m128639a(c32062he.f123457a);
                AbstractC32099l.m130578a(c32062he.f123457a, Constants.EXTRA_KEY_REG_ID, c31844bM128356a.m128375c());
                AbstractC32099l.m130578a(c32062he.f123457a, Constants.EXTRA_KEY_REG_SECRET, c31844bM128356a.m128377d());
                AbstractC32099l.m130578a(c32062he.f123457a, Constants.EXTRA_KEY_ACCEPT_TIME, MiPushClient.getAcceptTime(context).replace(",", Constants.ACCEPT_TIME_SEPARATOR_SERVER));
                if (z11) {
                    AbstractC32099l.m130578a(c32062he.f123457a, Constants.EXTRA_KEY_ALIASES_MD5, C31865w.m128565c(MiPushClient.getAllAlias(context)));
                    AbstractC32099l.m130578a(c32062he.f123457a, Constants.EXTRA_KEY_TOPICS_MD5, C31865w.m128565c(MiPushClient.getAllTopic(context)));
                    AbstractC32099l.m130578a(c32062he.f123457a, Constants.EXTRA_KEY_ACCOUNTS_MD5, C31865w.m128565c(MiPushClient.getAllUserAccount(context)));
                } else {
                    AbstractC32099l.m130578a(c32062he.f123457a, Constants.EXTRA_KEY_ALIASES, C31865w.m128566d(MiPushClient.getAllAlias(context)));
                    AbstractC32099l.m130578a(c32062he.f123457a, Constants.EXTRA_KEY_TOPICS, C31865w.m128566d(MiPushClient.getAllTopic(context)));
                    AbstractC32099l.m130578a(c32062he.f123457a, Constants.EXTRA_KEY_ACCOUNTS, C31865w.m128566d(MiPushClient.getAllUserAccount(context)));
                }
                C31863u.m128507a(context).m128541a((C31863u) c32062he, EnumC32036gf.Notification, false, (C32049gs) null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    public static void m128562a(Context context, C32062he c32062he) {
        AbstractC31818b.m128227a("need to update local info with: " + c32062he.m130188a());
        String str = c32062he.m130188a().get(Constants.EXTRA_KEY_ACCEPT_TIME);
        if (str != null) {
            MiPushClient.removeAcceptTime(context);
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            if (strArrSplit.length == 2) {
                MiPushClient.addAcceptTime(context, strArrSplit[0], strArrSplit[1]);
                if ("00:00".equals(strArrSplit[0]) && "00:00".equals(strArrSplit[1])) {
                    C31844b.m128356a(context).m128366a(true);
                } else {
                    C31844b.m128356a(context).m128366a(false);
                }
            }
        }
        String str2 = c32062he.m130188a().get(Constants.EXTRA_KEY_ALIASES);
        if (str2 != null) {
            MiPushClient.removeAllAliases(context);
            if (!"".equals(str2)) {
                for (String str3 : str2.split(",")) {
                    MiPushClient.addAlias(context, str3);
                }
            }
        }
        String str4 = c32062he.m130188a().get(Constants.EXTRA_KEY_TOPICS);
        if (str4 != null) {
            MiPushClient.removeAllTopics(context);
            if (!"".equals(str4)) {
                for (String str5 : str4.split(",")) {
                    MiPushClient.addTopic(context, str5);
                }
            }
        }
        String str6 = c32062he.m130188a().get(Constants.EXTRA_KEY_ACCOUNTS);
        if (str6 != null) {
            MiPushClient.removeAllAccounts(context);
            if ("".equals(str6)) {
                return;
            }
            for (String str7 : str6.split(",")) {
                MiPushClient.addAccount(context, str7);
            }
        }
    }
}
