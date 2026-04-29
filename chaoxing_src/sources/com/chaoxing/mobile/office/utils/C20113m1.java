package com.chaoxing.mobile.office.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.study.account.AccountManager;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.chaoxing.mobile.office.utils.m1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20113m1 {

    /* renamed from: a */
    public static final String f73847a = "wifi_punch";

    /* renamed from: b */
    public static final String f73848b = "last_punch_time_";

    /* renamed from: c */
    public static final String f73849c = "sp_wifi_quick_punch_";

    /* renamed from: d */
    public static final String f73850d = "sp_wifi_quick_punch_after_work_";

    /* renamed from: e */
    public static final String f73851e = "quick_punch_time_start_";

    /* renamed from: f */
    public static final String f73852f = "quick_punch_time_end_";

    /* renamed from: g */
    public static final String f73853g = "quick_punch_after_work_time_start_";

    /* renamed from: h */
    public static final String f73854h = "quick_punch_after_work_time_end_";

    /* renamed from: i */
    public static final String f73855i = "red_dot_";

    /* renamed from: j */
    public static final String f73856j = "auto_punch_red_dot_";

    /* renamed from: k */
    public static final String f73857k = "auto_set_reminder_time_";

    /* renamed from: l */
    public static final String f73858l = "auto_set_operation_time_";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.utils.m1$a */
    public class a implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ Context f73859a;

        public a(final Context val$context) {
            this.f73859a = val$context;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            File file = new File("/data/data" + this.f73859a.getPackageName() + "/shared_prefs", "wifi_punch.xml");
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* renamed from: c */
    public static void m79368c(Context context, boolean read) {
        SharedPreferences.Editor editorEdit;
        if (context == null || (editorEdit = context.getApplicationContext().getSharedPreferences(f73847a, 0).edit()) == null) {
            return;
        }
        editorEdit.putBoolean(f73855i + AccountManager.m97946E().m97969F().getPuid(), read).apply();
    }

    /* renamed from: d */
    public static void m79369d(Context context) {
        C33968n.m137221b(new a(context));
    }

    /* renamed from: p */
    public static void m79381p(Context context) {
        SharedPreferences.Editor editorEdit;
        if (context == null || (editorEdit = context.getApplicationContext().getSharedPreferences(f73847a, 0).edit()) == null) {
            return;
        }
        editorEdit.putBoolean("auto_punch_red_dot_" + AccountManager.m97946E().m97969F().getPuid(), true).apply();
    }

    /* renamed from: r */
    public static void m79383r(Context context, long time) {
        SharedPreferences.Editor editorEdit;
        if (context == null || (editorEdit = context.getApplicationContext().getSharedPreferences(f73847a, 0).edit()) == null) {
            return;
        }
        editorEdit.putLong("last_punch_time_" + AccountManager.m97946E().m97969F().getPuid(), time).apply();
    }

    /* renamed from: a */
    public static void m79366a(Context context) {
        if (C20089e1.m79297x(context)) {
            C6335d.m22919d().mo22909i("PunchSharedPreferences", "completedDataTransfer" + C20089e1.m79297x(context));
            return;
        }
        C20089e1.m79263D(context, m79377l(context));
        C20089e1.m79260A(context, m79374i(context));
        C20089e1.m79268I(context, m79379n(context));
        C20089e1.m79267H(context, m79378m(context));
        C20089e1.m79266G(context, m79376k(context));
        C20089e1.m79265F(context, m79375j(context));
        C20089e1.m79273N(context, C20140v1.m79476l(context, true, true));
        C20089e1.m79272M(context, C20140v1.m79476l(context, true, false));
        C20089e1.m79270K(context, C20140v1.m79476l(context, false, true));
        C20089e1.m79269J(context, C20140v1.m79476l(context, false, false));
        C20089e1.m79277d(context, m79380o(context));
        C20089e1.m79261B(context, m79370e(context));
        C20089e1.m79280g(context);
        m79367b(context);
        m79369d(context);
    }

    /* renamed from: b */
    public static void m79367b(Context context) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73847a, 0).edit();
        if (editorEdit != null) {
            editorEdit.clear().apply();
        }
    }

    /* renamed from: e */
    public static boolean m79370e(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73847a, 0).getBoolean("auto_punch_red_dot_" + AccountManager.m97946E().m97969F().getPuid(), false);
    }

    /* renamed from: f */
    public static long m79371f(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73847a, 0).getLong("auto_set_reminder_time_" + AccountManager.m97946E().m97969F().getPuid(), 0L);
    }

    /* renamed from: g */
    public static long m79372g(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73847a, 0).getLong(f73858l + AccountManager.m97946E().m97969F().getPuid(), 0L);
    }

    /* renamed from: h */
    public static long m79373h(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73847a, 0).getLong("last_punch_time_" + AccountManager.m97946E().m97969F().getPuid(), 0L);
    }

    /* renamed from: i */
    public static boolean m79374i(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73847a, 0).getBoolean(f73850d + AccountManager.m97946E().m97969F().getPuid(), false);
    }

    /* renamed from: j */
    public static String m79375j(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73847a, 0).getString(f73854h + AccountManager.m97946E().m97969F().getPuid(), "");
    }

    /* renamed from: k */
    public static String m79376k(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73847a, 0).getString(f73853g + AccountManager.m97946E().m97969F().getPuid(), "");
    }

    /* renamed from: l */
    public static boolean m79377l(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73847a, 0).getBoolean(f73849c + AccountManager.m97946E().m97969F().getPuid(), false);
    }

    /* renamed from: m */
    public static String m79378m(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73847a, 0).getString(f73852f + AccountManager.m97946E().m97969F().getPuid(), "");
    }

    /* renamed from: n */
    public static String m79379n(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73847a, 0).getString(f73851e + AccountManager.m97946E().m97969F().getPuid(), "");
    }

    /* renamed from: o */
    public static boolean m79380o(Context context) {
        return context.getApplicationContext().getSharedPreferences(f73847a, 0).getBoolean(f73855i + AccountManager.m97946E().m97969F().getPuid(), false);
    }

    /* renamed from: q */
    public static void m79382q(Context context) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73847a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putLong("auto_set_reminder_time_" + AccountManager.m97946E().m97969F().getPuid(), System.currentTimeMillis()).apply();
        }
    }

    /* renamed from: s */
    public static void m79384s(Context context) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73847a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putLong(f73858l + AccountManager.m97946E().m97969F().getPuid(), System.currentTimeMillis()).apply();
        }
    }

    /* renamed from: t */
    public static void m79385t(Context context, boolean checked) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73847a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putBoolean(f73850d + AccountManager.m97946E().m97969F().getPuid(), checked).apply();
        }
    }

    /* renamed from: u */
    public static void m79386u(Context context, String time) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73847a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putString(f73854h + AccountManager.m97946E().m97969F().getPuid(), time).apply();
        }
    }

    /* renamed from: v */
    public static void m79387v(Context context, String time) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73847a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putString(f73853g + AccountManager.m97946E().m97969F().getPuid(), time).apply();
        }
    }

    /* renamed from: w */
    public static void m79388w(Context context, boolean checked) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73847a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putBoolean(f73849c + AccountManager.m97946E().m97969F().getPuid(), checked).apply();
        }
    }

    /* renamed from: x */
    public static void m79389x(Context context, String time) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73847a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putString(f73852f + AccountManager.m97946E().m97969F().getPuid(), time).apply();
        }
    }

    /* renamed from: y */
    public static void m79390y(Context context, String time) {
        SharedPreferences.Editor editorEdit = context.getApplicationContext().getSharedPreferences(f73847a, 0).edit();
        if (editorEdit != null) {
            editorEdit.putString(f73851e + AccountManager.m97946E().m97969F().getPuid(), time).apply();
        }
    }
}
