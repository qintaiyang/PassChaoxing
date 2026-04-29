package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import et.C32902c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.cw */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31945cw {

    /* renamed from: a */
    private static int f122246a = 0;

    /* renamed from: a */
    private static boolean f122247a = true;

    /* renamed from: a */
    private static int m129104a(boolean z11) {
        return z11 ? 1 : 0;
    }

    /* renamed from: b */
    public static void m129113b(final Context context, final long j11, final boolean z11) {
        C31873ae.m128579a(context).m128584a(new Runnable() { // from class: com.xiaomi.push.cw.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C31945cw.m129121j(context, j11, z11);
                } catch (Exception e11) {
                    AbstractC31818b.m128227a("PowerStatsSP onReceiveMsg exception: " + e11.getMessage());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    private static SharedPreferences m129105a(Context context) {
        return context.getSharedPreferences("sp_power_stats", 0);
    }

    /* renamed from: b */
    private static void m129112b(Context context, long j11, int i11) {
        C31942ct.m129067a("reset");
        m129105a(context).edit().clear().putLong("start_time", j11).putInt("current_screen_state", i11).putLong("current_screen_state_start_time", j11).putInt("xmsf_vc", m129103a(context)).putInt("android_vc", Build.VERSION.SDK_INT).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static synchronized void m129120i(Context context, long j11, boolean z11) {
        int i11;
        try {
            C31942ct.m129067a("recordSendMsg start");
            int iM129104a = m129104a(z11);
            SharedPreferences sharedPreferencesM129105a = m129105a(context);
            long j12 = sharedPreferencesM129105a.getLong("start_time", 0L);
            if (j12 <= 0) {
                m129110a(context, sharedPreferencesM129105a, j11, iM129104a);
            }
            if (iM129104a == 1) {
                i11 = sharedPreferencesM129105a.getInt("on_up_count", 0) + 1;
                sharedPreferencesM129105a.edit().putInt("on_up_count", i11).apply();
            } else {
                i11 = sharedPreferencesM129105a.getInt("off_up_count", 0) + 1;
                sharedPreferencesM129105a.edit().putInt("off_up_count", i11).apply();
            }
            m129108a(context, j12, j11, i11, iM129104a);
            C31942ct.m129067a("recordSendMsg complete");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static synchronized void m129121j(Context context, long j11, boolean z11) {
        int i11;
        try {
            C31942ct.m129067a("recordReceiveMsg start");
            int iM129104a = m129104a(z11);
            SharedPreferences sharedPreferencesM129105a = m129105a(context);
            long j12 = sharedPreferencesM129105a.getLong("start_time", 0L);
            if (j12 <= 0) {
                m129110a(context, sharedPreferencesM129105a, j11, iM129104a);
            }
            if (iM129104a == 1) {
                i11 = sharedPreferencesM129105a.getInt("on_down_count", 0) + 1;
                sharedPreferencesM129105a.edit().putInt("on_down_count", i11).apply();
            } else {
                i11 = sharedPreferencesM129105a.getInt("off_down_count", 0) + 1;
                sharedPreferencesM129105a.edit().putInt("off_down_count", i11).apply();
            }
            m129108a(context, j12, j11, i11, iM129104a);
            C31942ct.m129067a("recordReceiveMsg complete");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public static synchronized void m129122k(Context context, long j11, boolean z11) {
        int i11;
        try {
            C31942ct.m129067a("recordPing start");
            int iM129104a = m129104a(z11);
            SharedPreferences sharedPreferencesM129105a = m129105a(context);
            long j12 = sharedPreferencesM129105a.getLong("start_time", 0L);
            if (j12 <= 0) {
                m129110a(context, sharedPreferencesM129105a, j11, iM129104a);
            }
            if (iM129104a == 1) {
                i11 = sharedPreferencesM129105a.getInt("on_ping_count", 0) + 1;
                sharedPreferencesM129105a.edit().putInt("on_ping_count", i11).apply();
            } else {
                i11 = sharedPreferencesM129105a.getInt("off_ping_count", 0) + 1;
                sharedPreferencesM129105a.edit().putInt("off_ping_count", i11).apply();
            }
            m129108a(context, j12, j11, i11, iM129104a);
            C31942ct.m129067a("recordPing complete");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static synchronized void m129123l(Context context, long j11, boolean z11) {
        int i11;
        try {
            C31942ct.m129067a("recordPong start");
            int iM129104a = m129104a(z11);
            SharedPreferences sharedPreferencesM129105a = m129105a(context);
            long j12 = sharedPreferencesM129105a.getLong("start_time", 0L);
            if (j12 <= 0) {
                m129110a(context, sharedPreferencesM129105a, j11, iM129104a);
            }
            if (iM129104a == 1) {
                i11 = sharedPreferencesM129105a.getInt("on_pong_count", 0) + 1;
                sharedPreferencesM129105a.edit().putInt("on_pong_count", i11).apply();
            } else {
                i11 = sharedPreferencesM129105a.getInt("off_pong_count", 0) + 1;
                sharedPreferencesM129105a.edit().putInt("off_pong_count", i11).apply();
            }
            m129108a(context, j12, j11, i11, iM129104a);
            C31942ct.m129067a("recordPong complete");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public static void m129109a(final Context context, final long j11, final boolean z11) {
        C31873ae.m128579a(context).m128584a(new Runnable() { // from class: com.xiaomi.push.cw.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C31945cw.m129120i(context, j11, z11);
                } catch (Exception e11) {
                    AbstractC31818b.m128227a("PowerStatsSP onSendMsg exception: " + e11.getMessage());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: c */
    public static void m129114c(final Context context, final long j11, final boolean z11) {
        C31873ae.m128579a(context).m128584a(new Runnable() { // from class: com.xiaomi.push.cw.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C31945cw.m129122k(context, j11, z11);
                } catch (Exception e11) {
                    AbstractC31818b.m128227a("PowerStatsSP onPing exception: " + e11.getMessage());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: d */
    public static void m129115d(final Context context, final long j11, final boolean z11) {
        C31873ae.m128579a(context).m128584a(new Runnable() { // from class: com.xiaomi.push.cw.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C31945cw.m129123l(context, j11, z11);
                } catch (Exception e11) {
                    AbstractC31818b.m128227a("PowerStatsSP onPong exception: " + e11.getMessage());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    private static void m129110a(Context context, SharedPreferences sharedPreferences, long j11, int i11) {
        C31942ct.m129067a("recordInit");
        sharedPreferences.edit().putLong("start_time", j11).putInt("current_screen_state", i11).putLong("current_screen_state_start_time", j11).putInt("xmsf_vc", m129103a(context)).putInt("android_vc", Build.VERSION.SDK_INT).apply();
    }

    /* renamed from: a */
    private static void m129108a(Context context, long j11, long j12, int i11, int i12) {
        if (j11 > 0) {
            if (m129111a(context) || i11 >= 1073741823 || j12 - j11 >= 86400000) {
                m129105a(context).edit().putLong("end_time", j12).apply();
                m129107a(context, j12, i12);
            }
        }
    }

    /* renamed from: a */
    private static void m129107a(Context context, long j11, int i11) {
        C31942ct.m129067a(C32902c.c.f126783a);
        new C31944cv().m129102a(context, m129106a(context));
        m129112b(context, j11, i11);
    }

    /* renamed from: a */
    private static C31943cu m129106a(Context context) {
        SharedPreferences sharedPreferencesM129105a = m129105a(context);
        C31943cu c31943cu = new C31943cu();
        c31943cu.m129076a(sharedPreferencesM129105a.getInt("off_up_count", 0));
        c31943cu.m129080b(sharedPreferencesM129105a.getInt("off_down_count", 0));
        c31943cu.m129084c(sharedPreferencesM129105a.getInt("off_ping_count", 0));
        c31943cu.m129088d(sharedPreferencesM129105a.getInt("off_pong_count", 0));
        c31943cu.m129077a(sharedPreferencesM129105a.getLong("off_duration", 0L));
        c31943cu.m129091e(sharedPreferencesM129105a.getInt("on_up_count", 0));
        c31943cu.m129093f(sharedPreferencesM129105a.getInt("on_down_count", 0));
        c31943cu.m129095g(sharedPreferencesM129105a.getInt("on_ping_count", 0));
        c31943cu.m129097h(sharedPreferencesM129105a.getInt("on_pong_count", 0));
        c31943cu.m129081b(sharedPreferencesM129105a.getLong("on_duration", 0L));
        c31943cu.m129085c(sharedPreferencesM129105a.getLong("start_time", 0L));
        c31943cu.m129089d(sharedPreferencesM129105a.getLong("end_time", 0L));
        c31943cu.m129099i(sharedPreferencesM129105a.getInt("xmsf_vc", 0));
        c31943cu.m129101j(sharedPreferencesM129105a.getInt("android_vc", 0));
        return c31943cu;
    }

    /* renamed from: a */
    private static boolean m129111a(Context context) {
        boolean z11 = false;
        if (f122247a) {
            f122247a = false;
            SharedPreferences sharedPreferencesM129105a = m129105a(context);
            int i11 = sharedPreferencesM129105a.getInt("xmsf_vc", 0);
            int i12 = sharedPreferencesM129105a.getInt("android_vc", 0);
            if (i11 != 0 && i12 != 0 && (i11 != m129103a(context) || i12 != Build.VERSION.SDK_INT)) {
                z11 = true;
            }
        }
        C31942ct.m129067a("isVcChanged = " + z11);
        return z11;
    }

    /* renamed from: a */
    private static int m129103a(Context context) {
        if (f122246a <= 0) {
            f122246a = C32097j.m130564b(context);
        }
        return f122246a;
    }
}
