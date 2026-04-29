package com.baidu.mshield.core;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.C5025a;
import com.baidu.mshield.p154ac.C5026F;
import com.baidu.mshield.p155b.p156a.C5034g;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p169x0.EngineImpl;
import com.baidu.mshield.sharedpreferences.C5061a;
import com.baidu.mshield.utility.C5064a;
import com.baidu.mshield.utility.C5066c;
import com.baidu.sec.privacy.p196b.C5323b;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.core.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5050a {

    /* renamed from: a */
    public static final HashMap<String, String> f14295a = new HashMap<>();

    /* renamed from: b */
    public static volatile boolean f14296b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.core.a$a */
    public static class a extends TimerTask {

        /* renamed from: a */
        public final /* synthetic */ C5025a f14297a;

        public a(C5025a c5025a) {
            this.f14297a = c5025a;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f14297a.m15247a("4.2.4", this.f14297a.m15246a("4.2.4") - 1);
        }
    }

    /* renamed from: a */
    public static void m15350a(Context context, String str, String str2, HashMap<String, String> map, int... iArr) {
        try {
            m15355b(context);
            C5066c.m15536b(context);
            C5034g.m15280a(map);
            EngineImpl.getInstance(context).setSecurityVerifyInfo(str, str2, map);
            EngineImpl.getInstance(context).gpol();
            m15357c(context);
            if (map != null) {
                HashMap<String, String> map2 = f14295a;
                synchronized (map2) {
                    map2.putAll(map);
                }
            }
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    /* renamed from: b */
    public static String m15355b(Context context) {
        try {
            C5061a c5061aM15413a = C5061a.m15413a(context);
            String strM15449e = c5061aM15413a.m15449e();
            if (!TextUtils.isEmpty(strM15449e)) {
                return strM15449e;
            }
            String strM15488v = c5061aM15413a.m15488v();
            if (!TextUtils.isEmpty(strM15488v)) {
                return strM15488v;
            }
            String strM15536b = C5066c.m15536b(context);
            if (TextUtils.isEmpty(strM15536b)) {
                return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
            }
            String[] strArrSplit = strM15536b.split("\\|");
            if (strArrSplit != null && strArrSplit.length == 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1])) {
                byte[] bArrMo15257re = C5026F.getInstance().mo15257re(strArrSplit[1].getBytes(), strArrSplit[0].getBytes());
                if (bArrMo15257re == null) {
                    return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
                }
                String str = strArrSplit[0] + C5064a.m15500a(bArrMo15257re);
                c5061aM15413a.m15475m(str);
                return str;
            }
            return strM15536b;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
        }
    }

    /* renamed from: c */
    public static void m15357c(Context context) {
        try {
            C5036a.m15291b("canRunPlugin=" + m15354a(context));
            if (m15354a(context)) {
                m15358d(context);
            }
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    /* renamed from: d */
    public static void m15358d(Context context) {
        C5025a c5025a = new C5025a(context);
        c5025a.m15247a("4.2.4", c5025a.m15246a("4.2.4") + 1);
        EngineImpl.getInstance(context).init(0, true);
        new Timer().schedule(new a(c5025a), 30000L);
    }

    /* renamed from: a */
    public static void m15352a(boolean z11) {
        f14296b = z11;
    }

    /* renamed from: a */
    public static boolean m15353a() {
        return f14296b;
    }

    /* renamed from: a */
    public static boolean m15354a(Context context) {
        try {
            C5025a c5025a = new C5025a(context);
            if (c5025a.m15248a()) {
                if (c5025a.m15246a("4.2.4") < c5025a.m15249b()) {
                    return true;
                }
                EngineImpl.getInstance(context).sendWMCrashLog(5);
            }
            return false;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return true;
        }
    }

    /* renamed from: b */
    public static void m15356b(boolean z11) {
        try {
            C5323b.m16786a(z11);
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    /* renamed from: a */
    public static String m15348a(Context context, String str, int i11, String str2) {
        if (i11 != 0) {
            try {
                if (m15354a(context)) {
                    if (TextUtils.isEmpty(str2)) {
                        EngineImpl.getInstance(context).ice(str, i11);
                    } else {
                        EngineImpl.getInstance(context).ice(str, i11, str2);
                    }
                }
            } catch (Throwable th2) {
                C5064a.m15510a(th2);
            }
        }
        return m15355b(context);
    }

    /* renamed from: a */
    public static void m15351a(Context context, HashMap<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                synchronized (f14295a) {
                    try {
                        for (String str : map.keySet()) {
                            f14295a.put(str, map.get(str));
                        }
                        C5034g.m15283b(map);
                        EngineImpl.getInstance(context).m15561ud(map);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C5064a.m15510a(th3);
            }
        }
    }

    /* renamed from: a */
    public static String m15349a(String str) {
        try {
            HashMap<String, String> map = f14295a;
            if (map.size() <= 0) {
                return "";
            }
            synchronized (map) {
                try {
                    if (!map.containsKey(str)) {
                        return "";
                    }
                    return map.get(str);
                } finally {
                }
            }
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
            return "";
        }
    }
}
