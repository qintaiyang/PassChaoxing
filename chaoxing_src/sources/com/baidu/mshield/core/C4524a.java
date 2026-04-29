package com.baidu.mshield.core;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.C4499a;
import com.baidu.mshield.p121ac.C4500F;
import com.baidu.mshield.p122b.p123a.C4508g;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p136x0.EngineImpl;
import com.baidu.mshield.sharedpreferences.C4535a;
import com.baidu.mshield.utility.C4538a;
import com.baidu.mshield.utility.C4540c;
import com.baidu.sec.privacy.p163b.C4797b;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.core.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4524a {

    /* renamed from: a */
    public static final HashMap<String, String> f12568a = new HashMap<>();

    /* renamed from: b */
    public static volatile boolean f12569b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.core.a$a */
    public static class a extends TimerTask {

        /* renamed from: a */
        public final /* synthetic */ C4499a f12570a;

        public a(C4499a c4499a) {
            this.f12570a = c4499a;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.f12570a.m11966a("4.2.4", this.f12570a.m11965a("4.2.4") - 1);
        }
    }

    /* renamed from: a */
    public static void m12069a(Context context, String str, String str2, HashMap<String, String> map, int... iArr) {
        try {
            m12074b(context);
            C4540c.m12255b(context);
            C4508g.m11999a(map);
            EngineImpl.getInstance(context).setSecurityVerifyInfo(str, str2, map);
            EngineImpl.getInstance(context).gpol();
            m12076c(context);
            if (map != null) {
                HashMap<String, String> map2 = f12568a;
                synchronized (map2) {
                    map2.putAll(map);
                }
            }
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    /* renamed from: b */
    public static String m12074b(Context context) {
        try {
            C4535a c4535aM12132a = C4535a.m12132a(context);
            String strM12168e = c4535aM12132a.m12168e();
            if (!TextUtils.isEmpty(strM12168e)) {
                return strM12168e;
            }
            String strM12207v = c4535aM12132a.m12207v();
            if (!TextUtils.isEmpty(strM12207v)) {
                return strM12207v;
            }
            String strM12255b = C4540c.m12255b(context);
            if (TextUtils.isEmpty(strM12255b)) {
                return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
            }
            String[] strArrSplit = strM12255b.split("\\|");
            if (strArrSplit != null && strArrSplit.length == 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1])) {
                byte[] bArrMo11976re = C4500F.getInstance().mo11976re(strArrSplit[1].getBytes(), strArrSplit[0].getBytes());
                if (bArrMo11976re == null) {
                    return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
                }
                String str = strArrSplit[0] + C4538a.m12219a(bArrMo11976re);
                c4535aM12132a.m12194m(str);
                return str;
            }
            return strM12255b;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return "74FFB5E615AA72E0B057EE43E3D5A23A8BA34AAC1672FC9B56A7106C57BA03";
        }
    }

    /* renamed from: c */
    public static void m12076c(Context context) {
        try {
            C4510a.m12010b("canRunPlugin=" + m12073a(context));
            if (m12073a(context)) {
                m12077d(context);
            }
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    /* renamed from: d */
    public static void m12077d(Context context) {
        C4499a c4499a = new C4499a(context);
        c4499a.m11966a("4.2.4", c4499a.m11965a("4.2.4") + 1);
        EngineImpl.getInstance(context).init(0, true);
        new Timer().schedule(new a(c4499a), 30000L);
    }

    /* renamed from: a */
    public static void m12071a(boolean z9) {
        f12569b = z9;
    }

    /* renamed from: a */
    public static boolean m12072a() {
        return f12569b;
    }

    /* renamed from: a */
    public static boolean m12073a(Context context) {
        try {
            C4499a c4499a = new C4499a(context);
            if (c4499a.m11967a()) {
                if (c4499a.m11965a("4.2.4") < c4499a.m11968b()) {
                    return true;
                }
                EngineImpl.getInstance(context).sendWMCrashLog(5);
            }
            return false;
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return true;
        }
    }

    /* renamed from: b */
    public static void m12075b(boolean z9) {
        try {
            C4797b.m13505a(z9);
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    /* renamed from: a */
    public static String m12067a(Context context, String str, int i9, String str2) {
        if (i9 != 0) {
            try {
                if (m12073a(context)) {
                    if (TextUtils.isEmpty(str2)) {
                        EngineImpl.getInstance(context).ice(str, i9);
                    } else {
                        EngineImpl.getInstance(context).ice(str, i9, str2);
                    }
                }
            } catch (Throwable th) {
                C4538a.m12229a(th);
            }
        }
        return m12074b(context);
    }

    /* renamed from: a */
    public static void m12070a(Context context, HashMap<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                synchronized (f12568a) {
                    try {
                        for (String str : map.keySet()) {
                            f12568a.put(str, map.get(str));
                        }
                        C4508g.m12002b(map);
                        EngineImpl.getInstance(context).m12280ud(map);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                C4538a.m12229a(th2);
            }
        }
    }

    /* renamed from: a */
    public static String m12068a(String str) {
        try {
            HashMap<String, String> map = f12568a;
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
        } catch (Throwable th) {
            C4538a.m12229a(th);
            return "";
        }
    }
}
