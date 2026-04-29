package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.chaoxing.mobile.chat.C8560b;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30777bt;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import et.C32902c;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.cq */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31939cq {

    /* renamed from: a */
    private static int f122200a;

    /* renamed from: a */
    private static int m129038a(boolean z11) {
        return z11 ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static synchronized void m129053c(Context context, String str, boolean z11, long j11, int i11, long j12, int i12, String str2, int i13) {
        SharedPreferences sharedPreferencesM129039a = m129039a(context);
        long j13 = sharedPreferencesM129039a.getLong("start_time_for_day", 0L);
        if (j13 == 0) {
            C31936cn.m129006a("recordDisconnection not initialized");
            return;
        }
        if (j11 - sharedPreferencesM129039a.getLong("last_discnt_time", 0L) < 60000) {
            C31936cn.m129006a("recordDisconnection anti-shake");
            return;
        }
        if (j11 - j13 < 86400000) {
            int i14 = sharedPreferencesM129039a.getInt("discnt_count_in_day", 0);
            if (i14 > 100) {
                C31936cn.m129006a("recordDisconnection count > 100 in 24H cycle,abandon.");
                return;
            } else {
                sharedPreferencesM129039a.edit().putInt("discnt_count_in_day", i14 + 1).apply();
            }
        } else {
            C31936cn.m129006a("recordDisconnection with the current time exceeds 24H cycle, go on.");
        }
        int i15 = sharedPreferencesM129039a.getInt("discnt_count", 0);
        if (i15 == sharedPreferencesM129039a.getInt("cnt_count", 0)) {
            m129046a(context, str, m129038a(z11), j11, i11, j12, i12, str2, i13);
            sharedPreferencesM129039a.edit().putLong("last_discnt_time", j11).putInt("discnt_count", i15 + 1).apply();
        }
        C31936cn.m129006a("recordDisconnection complete");
    }

    /* renamed from: a */
    private static SharedPreferences m129039a(Context context) {
        return context.getSharedPreferences("sp_disconnect_stats", 0);
    }

    /* renamed from: a */
    public static void m129047a(final Context context, final String str, final boolean z11, final long j11, final int i11, final long j12, final int i12, final String str2, final int i13) {
        C31873ae.m128579a(context).m128584a(new Runnable() { // from class: com.xiaomi.push.cq.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C31939cq.m129053c(context, str, z11, j11, i11, j12, i12, str2, i13);
                } catch (Exception e11) {
                    AbstractC31818b.m128227a("DisconnectStatsSP onDisconnection exception: " + e11.getMessage());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: b */
    private static void m129049b(Context context) {
        C31936cn.m129006a("resetAfterUpload");
        m129039a(context).edit().putString("host", null).putString("network_state", null).putString(C8560b.f28065B, null).putString("ping_interval", null).putString(C30777bt.f117943T, null).putString("wifi_digest", null).putString("connected_network_type", null).putString("disconnect_time", null).putString("connected_time", null).putLong("last_discnt_time", 0L).putInt("discnt_count", 0).putInt("cnt_count", 0).putString("xmsf_vc", null).putString("android_vc", null).apply();
    }

    /* renamed from: a */
    public static void m129045a(final Context context, final long j11) {
        C31873ae.m128579a(context).m128584a(new Runnable() { // from class: com.xiaomi.push.cq.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C31939cq.m129052c(context, j11);
                } catch (Exception e11) {
                    AbstractC31818b.m128227a("DisconnectStatsSP onReconnection exception: " + e11.getMessage());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    private static void m129046a(Context context, String str, int i11, long j11, int i12, long j12, int i13, String str2, int i14) {
        C31936cn.m129006a(String.format(Locale.US, "recordDisconnectInfo host=%s, netState=%d, currentTimeMillis=%d, reason=%d, pingInterval=%d, netType=%d, wifiDigest=%s, connectedNetType=%d", str, Integer.valueOf(i11), Long.valueOf(j11), Integer.valueOf(i12), Long.valueOf(j12), Integer.valueOf(i13), str2, Integer.valueOf(i14)));
        SharedPreferences sharedPreferencesM129039a = m129039a(context);
        String string = sharedPreferencesM129039a.getString("host", null);
        String string2 = sharedPreferencesM129039a.getString("network_state", null);
        String string3 = sharedPreferencesM129039a.getString(C8560b.f28065B, null);
        String string4 = sharedPreferencesM129039a.getString("ping_interval", null);
        String string5 = sharedPreferencesM129039a.getString(C30777bt.f117943T, null);
        String string6 = sharedPreferencesM129039a.getString("wifi_digest", null);
        String string7 = sharedPreferencesM129039a.getString("connected_network_type", null);
        String string8 = sharedPreferencesM129039a.getString("disconnect_time", null);
        String string9 = sharedPreferencesM129039a.getString("xmsf_vc", null);
        String string10 = sharedPreferencesM129039a.getString("android_vc", null);
        String strM129042a = m129042a(string, str);
        String strM129040a = m129040a(string2, i11);
        String strM129040a2 = m129040a(string3, i12);
        String strM129041a = m129041a(string4, j12);
        String strM129040a3 = m129040a(string5, i13);
        String strM129042a2 = m129042a(string6, str2);
        String strM129040a4 = m129040a(string7, i14);
        String strM129041a2 = m129041a(string8, j11);
        sharedPreferencesM129039a.edit().putString("host", strM129042a).putString("network_state", strM129040a).putString(C8560b.f28065B, strM129040a2).putString("ping_interval", strM129041a).putString(C30777bt.f117943T, strM129040a3).putString("wifi_digest", strM129042a2).putString("connected_network_type", strM129040a4).putString("disconnect_time", strM129041a2).putString("xmsf_vc", m129040a(string9, m129037a(context))).putString("android_vc", m129040a(string10, Build.VERSION.SDK_INT)).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static synchronized void m129052c(Context context, long j11) {
        SharedPreferences sharedPreferencesM129039a = m129039a(context);
        long j12 = sharedPreferencesM129039a.getLong("start_time_for_day", 0L);
        if (j12 == 0) {
            sharedPreferencesM129039a.edit().putLong("start_time_for_day", j11).putLong("last_discnt_time", 0L).putInt("discnt_count_in_day", 0).putInt("discnt_count", 0).putInt("cnt_count", 0).apply();
            return;
        }
        int i11 = sharedPreferencesM129039a.getInt("discnt_count", 0);
        int i12 = sharedPreferencesM129039a.getInt("cnt_count", 0);
        if (i11 > i12) {
            sharedPreferencesM129039a.edit().putInt("cnt_count", i12 + 1).putString("connected_time", m129041a(sharedPreferencesM129039a.getString("connected_time", null), j11)).apply();
        }
        if (j11 - j12 >= 86400000) {
            sharedPreferencesM129039a.edit().putLong("start_time_for_day", j11).putInt("discnt_count_in_day", 0).apply();
            m129044a(context);
        } else if (i11 >= 10) {
            m129044a(context);
        }
    }

    /* renamed from: a */
    private static String m129042a(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            str2 = "null";
        }
        if (str == null || str.length() <= 0) {
            return str2;
        }
        return str + ";" + str2;
    }

    /* renamed from: a */
    private static String m129040a(String str, int i11) {
        return m129042a(str, String.valueOf(i11));
    }

    /* renamed from: a */
    private static String m129041a(String str, long j11) {
        return m129042a(str, String.valueOf(j11));
    }

    /* renamed from: a */
    private static void m129044a(Context context) {
        C31936cn.m129006a(C32902c.c.f126783a);
        new C31938cp().m129036a(context, m129043a(context));
        m129049b(context);
    }

    /* renamed from: a */
    private static List<C31937co> m129043a(Context context) {
        SharedPreferences sharedPreferencesM129039a = m129039a(context);
        String[] strArrM129048a = m129048a(sharedPreferencesM129039a.getString("host", null));
        if (strArrM129048a != null && strArrM129048a.length > 0) {
            String[] strArrM129048a2 = m129048a(sharedPreferencesM129039a.getString("network_state", null));
            String[] strArrM129048a3 = m129048a(sharedPreferencesM129039a.getString(C8560b.f28065B, null));
            String[] strArrM129048a4 = m129048a(sharedPreferencesM129039a.getString("ping_interval", null));
            String[] strArrM129048a5 = m129048a(sharedPreferencesM129039a.getString(C30777bt.f117943T, null));
            String[] strArrM129048a6 = m129048a(sharedPreferencesM129039a.getString("wifi_digest", null));
            String[] strArrM129048a7 = m129048a(sharedPreferencesM129039a.getString("connected_network_type", null));
            String[] strArrM129048a8 = m129048a(sharedPreferencesM129039a.getString("disconnect_time", null));
            String[] strArrM129048a9 = m129048a(sharedPreferencesM129039a.getString("connected_time", null));
            String[] strArrM129048a10 = m129048a(sharedPreferencesM129039a.getString("xmsf_vc", null));
            String[] strArrM129048a11 = m129048a(sharedPreferencesM129039a.getString("android_vc", null));
            if (strArrM129048a2 != null && strArrM129048a3 != null && strArrM129048a4 != null && strArrM129048a5 != null && strArrM129048a6 != null && strArrM129048a7 != null && strArrM129048a8 != null && strArrM129048a9 != null && strArrM129048a10 != null && strArrM129048a11 != null && strArrM129048a.length == strArrM129048a2.length && strArrM129048a.length == strArrM129048a3.length && strArrM129048a.length == strArrM129048a4.length && strArrM129048a.length == strArrM129048a5.length && strArrM129048a.length == strArrM129048a6.length && strArrM129048a.length == strArrM129048a7.length && strArrM129048a.length == strArrM129048a8.length && strArrM129048a.length == strArrM129048a9.length && strArrM129048a.length == strArrM129048a10.length && strArrM129048a.length == strArrM129048a11.length) {
                ArrayList arrayList = new ArrayList(strArrM129048a.length);
                int i11 = 0;
                while (i11 < strArrM129048a.length) {
                    C31937co c31937co = new C31937co();
                    c31937co.m129013a(1);
                    c31937co.m129015a(strArrM129048a[i11]);
                    c31937co.m129019b(C32107s.m130606a(strArrM129048a2[i11], -1));
                    c31937co.m129024c(C32107s.m130606a(strArrM129048a3[i11], -1));
                    String[] strArr = strArrM129048a11;
                    String[] strArr2 = strArrM129048a2;
                    c31937co.m129014a(C32107s.m130607a(strArrM129048a4[i11], -1L));
                    c31937co.m129028d(C32107s.m130606a(strArrM129048a5[i11], -1));
                    c31937co.m129021b(strArrM129048a6[i11]);
                    c31937co.m129031e(C32107s.m130606a(strArrM129048a7[i11], -1));
                    long jM130607a = C32107s.m130607a(strArrM129048a8[i11], -1L);
                    long jM130607a2 = C32107s.m130607a(strArrM129048a9[i11], -1L);
                    c31937co.m129020b(jM130607a2 - jM130607a);
                    c31937co.m129025c(jM130607a);
                    c31937co.m129029d(jM130607a2);
                    c31937co.m129033f(C32107s.m130606a(strArrM129048a10[i11], -1));
                    c31937co.m129035g(C32107s.m130606a(strArr[i11], -1));
                    arrayList.add(c31937co);
                    i11++;
                    strArrM129048a = strArrM129048a;
                    strArrM129048a4 = strArrM129048a4;
                    strArrM129048a11 = strArr;
                    strArrM129048a2 = strArr2;
                    strArrM129048a3 = strArrM129048a3;
                    strArrM129048a5 = strArrM129048a5;
                }
                return arrayList;
            }
            AbstractC31818b.m128227a("DisconnectStatsSP Cached data incorrect,drop.");
            return null;
        }
        AbstractC31818b.m128227a("DisconnectStatsSP Cached hosts data is empty,drop.");
        return null;
    }

    /* renamed from: a */
    private static String[] m129048a(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str.split(";");
    }

    /* renamed from: a */
    private static int m129037a(Context context) {
        if (f122200a <= 0) {
            f122200a = C32097j.m130564b(context);
        }
        return f122200a;
    }
}
