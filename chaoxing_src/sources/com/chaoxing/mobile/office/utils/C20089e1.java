package com.chaoxing.mobile.office.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.study.account.AccountManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p1063wv.C41243d;
import pk.C39002a2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.e1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20089e1 {

    /* renamed from: a */
    public static final String f73745a = "office_config";

    /* renamed from: b */
    public static final String f73746b = "last_punch_time_";

    /* renamed from: c */
    public static final String f73747c = "auto_work_card_";

    /* renamed from: d */
    public static final String f73748d = "auto_off_work_card_";

    /* renamed from: e */
    public static final String f73749e = "work_card_time_start_";

    /* renamed from: f */
    public static final String f73750f = "work_card_time_end_";

    /* renamed from: g */
    public static final String f73751g = "off_work_card_time_start_";

    /* renamed from: h */
    public static final String f73752h = "off_work_card_time_end_";

    /* renamed from: i */
    public static final String f73753i = "popup_window_setting_red_dot_";

    /* renamed from: j */
    public static final String f73754j = "auto_punch_red_dot_";

    /* renamed from: k */
    public static final String f73755k = "auto_set_reminder_time_";

    /* renamed from: l */
    public static final String f73756l = "every_day_reset_remind_operation_value_";

    /* renamed from: m */
    public static final String f73757m = "no_ag_work_card_time_start_";

    /* renamed from: n */
    public static final String f73758n = "no_ag_work_card_time_end_";

    /* renamed from: o */
    public static final String f73759o = "no_ag_off_work_card_time_start_";

    /* renamed from: p */
    public static final String f73760p = "no_ag_off_work_card_time_end_";

    /* renamed from: q */
    public static final String f73761q = "completed_data_transfer_";

    /* renamed from: B */
    public static void m79261B(Context context, boolean read) {
        SharedPreferences.Editor editorEdit;
        if (context == null || (editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit()) == null) {
            return;
        }
        editorEdit.putBoolean("auto_punch_red_dot_" + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), read).apply();
    }

    @Deprecated
    /* renamed from: E */
    public static void m79264E(Context context, long time) {
        SharedPreferences.Editor editorEdit;
        if (context == null || (editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit()) == null) {
            return;
        }
        editorEdit.putLong("last_punch_time_" + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), time).apply();
    }

    /* renamed from: a */
    public static List<String> m79274a(Context context) {
        ArrayList arrayList = new ArrayList();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        Map<String, ?> mapM79281h = m79281h(context);
        if (mapM79281h != null) {
            for (String str : mapM79281h.keySet()) {
                if (str.contains(puid) && (str.startsWith(f73747c) || str.startsWith(f73748d))) {
                    if (m79299z(context, str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static void m79277d(Context context, boolean read) {
        SharedPreferences.Editor editorEdit;
        if (context == null || (editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit()) == null) {
            return;
        }
        editorEdit.putBoolean(f73753i + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), read).apply();
    }

    /* renamed from: h */
    public static Map<String, ?> m79281h(Context context) {
        if (context == null) {
            return null;
        }
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getAll();
    }

    /* renamed from: A */
    public static void m79260A(Context context, boolean checked) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putBoolean(f73748d + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), checked).apply();
        }
    }

    /* renamed from: C */
    public static void m79262C(Context context) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putLong("auto_set_reminder_time_" + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), System.currentTimeMillis()).apply();
        }
    }

    /* renamed from: D */
    public static void m79263D(Context context, boolean checked) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putBoolean(f73747c + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), checked).apply();
        }
    }

    /* renamed from: F */
    public static void m79265F(Context context, String time) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putString(f73760p + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), time).apply();
        }
    }

    /* renamed from: G */
    public static void m79266G(Context context, String time) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putString(f73759o + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), time).apply();
        }
    }

    /* renamed from: H */
    public static void m79267H(Context context, String time) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putString(f73758n + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), time).apply();
        }
    }

    /* renamed from: I */
    public static void m79268I(Context context, String time) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putString(f73757m + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), time).apply();
        }
    }

    /* renamed from: J */
    public static void m79269J(Context context, String time) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putString(f73752h + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), time).apply();
        }
    }

    /* renamed from: K */
    public static void m79270K(Context context, String time) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putString(f73751g + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), time).apply();
        }
    }

    /* renamed from: L */
    public static void m79271L(Context context) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putLong(f73756l + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), System.currentTimeMillis()).apply();
        }
    }

    /* renamed from: M */
    public static void m79272M(Context context, String time) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putString(f73750f + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), time).apply();
        }
    }

    /* renamed from: N */
    public static void m79273N(Context context, String time) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putString(f73749e + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), time).apply();
        }
    }

    /* renamed from: b */
    public static List<String> m79275b(Context context) throws NumberFormatException {
        try {
            String strValueOf = String.valueOf(C39002a2.m159036a());
            String puid = AccountManager.m97946E().m97969F().getPuid();
            HashMap map = new HashMap();
            List<String> listM79274a = m79274a(context);
            for (String str : listM79274a) {
                String strSubstring = str.substring(str.lastIndexOf(puid) + puid.length());
                try {
                    Integer.parseInt(strSubstring);
                    map.put(strSubstring, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
            if (!map.isEmpty()) {
                if (map.size() == 1) {
                    C6335d.m22919d().m23008u().mo22952m("quickPunchOpenMap size == 1" + C41243d.m166798a().m107913D(map) + "quickPunchKeyList=" + C41243d.m166798a().m107913D(listM79274a));
                    return listM79274a;
                }
                ArrayList arrayList = new ArrayList();
                HashMap map2 = new HashMap();
                if (map.containsKey(strValueOf)) {
                    for (String str2 : listM79274a) {
                        if (str2.contains(puid) && (str2.startsWith(f73747c) || str2.startsWith(f73748d))) {
                            try {
                                int i11 = Integer.parseInt(str2.substring(str2.lastIndexOf(puid) + puid.length()));
                                if (i11 == C39002a2.m159036a()) {
                                    arrayList.add(str2);
                                    map2.put(Integer.valueOf(i11), str2);
                                }
                            } catch (Exception unused2) {
                            }
                        }
                    }
                    if (!map2.isEmpty()) {
                        for (String str3 : listM79274a) {
                            if (str3.contains(puid) && (str3.startsWith(f73747c) || str3.startsWith(f73748d))) {
                                try {
                                    if (!map2.containsKey(Integer.valueOf(Integer.parseInt(str3.substring(str3.lastIndexOf(puid) + puid.length()))))) {
                                        m79279f(context, str3);
                                    }
                                } catch (Exception unused3) {
                                }
                            }
                        }
                    }
                    C6335d.m22919d().m23008u().mo22952m("quickPunchOpenMap size > 1" + C41243d.m166798a().m107913D(map) + "quickPunchKeyList=" + C41243d.m166798a().m107913D(listM79274a) + " canPunchList=" + C41243d.m166798a().m107913D(arrayList));
                    return arrayList;
                }
                C6335d.m22919d().m23008u().mo22952m("quickPunchOpenMap size <= 0" + C41243d.m166798a().m107913D(map) + "quickPunchKeyList=" + C41243d.m166798a().m107913D(listM79274a));
                for (String str4 : map.keySet()) {
                    if (str4.contains(puid) && (str4.startsWith(f73747c) || str4.startsWith(f73748d))) {
                        m79279f(context, str4);
                    }
                }
                return null;
            }
            return null;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22952m("OfficeSharedPreferences canQuickPunch error:" + e11.getMessage());
            return null;
        }
    }

    /* renamed from: c */
    public static void m79276c(Context context) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit();
        if (editorEdit != null) {
            editorEdit.clear().apply();
        }
    }

    /* renamed from: e */
    public static void m79278e(Context context) {
        try {
            int iM159036a = C39002a2.m159036a();
            String puid = AccountManager.m97946E().m97969F().getPuid();
            Map<String, ?> mapM79281h = m79281h(context);
            if (mapM79281h != null) {
                for (String str : mapM79281h.keySet()) {
                    if (str.startsWith(f73747c) || str.startsWith(f73748d)) {
                        try {
                            if (iM159036a != Integer.parseInt(str.substring(str.lastIndexOf(puid) + puid.length()))) {
                                m79279f(context, str);
                            }
                        } catch (Exception unused) {
                            m79279f(context, str);
                        }
                    }
                }
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22952m("OfficeSharedPreferences closeOtherQuickPunch error:" + e11.getMessage());
        }
    }

    /* renamed from: f */
    public static void m79279f(Context context, String key) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putBoolean(key, false).apply();
        }
    }

    /* renamed from: g */
    public static void m79280g(Context context) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73745a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putBoolean(f73761q + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), true).apply();
        }
    }

    /* renamed from: i */
    public static boolean m79282i(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getBoolean(f73748d + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), false);
    }

    /* renamed from: j */
    public static boolean m79283j(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getBoolean("auto_punch_red_dot_" + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), false);
    }

    /* renamed from: k */
    public static long m79284k(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getLong("auto_set_reminder_time_" + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), 0L);
    }

    /* renamed from: l */
    public static boolean m79285l(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getBoolean(f73747c + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), false);
    }

    @Deprecated
    /* renamed from: m */
    public static long m79286m(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getLong("last_punch_time_" + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), 0L);
    }

    /* renamed from: n */
    public static String m79287n(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getString(f73760p + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), "");
    }

    /* renamed from: o */
    public static String m79288o(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getString(f73759o + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), "");
    }

    /* renamed from: p */
    public static String m79289p(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getString(f73758n + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), "");
    }

    /* renamed from: q */
    public static String m79290q(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getString(f73757m + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), "");
    }

    /* renamed from: r */
    public static String m79291r(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getString(f73752h + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), "");
    }

    /* renamed from: s */
    public static String m79292s(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getString(f73751g + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), "");
    }

    /* renamed from: t */
    public static boolean m79293t(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getBoolean(f73753i + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), false);
    }

    /* renamed from: u */
    public static long m79294u(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getLong(f73756l + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), 0L);
    }

    /* renamed from: v */
    public static String m79295v(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getString(f73750f + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), "");
    }

    /* renamed from: w */
    public static String m79296w(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getString(f73749e + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), "");
    }

    /* renamed from: x */
    public static boolean m79297x(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getBoolean(f73761q + AccountManager.m97946E().m97969F().getPuid() + C39002a2.m159036a(), false);
    }

    /* renamed from: y */
    public static boolean m79298y(Context context) throws NumberFormatException {
        try {
            int iM159036a = C39002a2.m159036a();
            String puid = AccountManager.m97946E().m97969F().getPuid();
            Map<String, ?> mapM79281h = m79281h(context);
            if (mapM79281h != null) {
                for (String str : mapM79281h.keySet()) {
                    if (str.startsWith(f73747c) || str.startsWith(f73748d)) {
                        try {
                            int i11 = Integer.parseInt(str.substring(str.lastIndexOf(puid) + puid.length()));
                            boolean zM79299z = m79299z(context, str);
                            if (iM159036a != i11 && zM79299z) {
                                return true;
                            }
                        } catch (Exception unused) {
                            continue;
                        }
                    }
                }
                return false;
            }
            return false;
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22952m("OfficeSharedPreferences isOpenQuickPunch error:" + e11.getMessage());
            return false;
        }
    }

    /* renamed from: z */
    public static boolean m79299z(Context context, String key) {
        return context.getApplicationContext().getSharedPreferences(f73745a, 0).getBoolean(key, false);
    }
}
