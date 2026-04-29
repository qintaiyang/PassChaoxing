package com.umeng.commonsdk.config;

import android.content.Context;
import android.util.Pair;
import com.umeng.commonsdk.config.C30889d;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FieldManager {

    /* renamed from: a */
    private static final String f118861a = "cfgfd";

    /* renamed from: b */
    private static C30887b f118862b = C30887b.m125938b();

    /* renamed from: c */
    private static boolean f118863c = false;

    /* renamed from: d */
    private static Object f118864d = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.config.FieldManager$a */
    public static class C30885a {

        /* renamed from: a */
        private static final FieldManager f118865a = new FieldManager();

        private C30885a() {
        }
    }

    /* renamed from: a */
    public static FieldManager m125926a() {
        return C30885a.f118865a;
    }

    private FieldManager() {
    }

    public static boolean allow(String str) {
        synchronized (f118864d) {
            try {
                if (!f118863c) {
                    return false;
                }
                return C30887b.m125937a(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public static boolean m125927b() {
        boolean z11;
        synchronized (f118864d) {
            z11 = f118863c;
        }
        return z11;
    }

    /* renamed from: a */
    public void m125928a(Context context) {
        String str;
        String str2 = "1001@3749699455,2130669566,262139,1983";
        String[] strArr = {C30889d.a.class.getName(), C30889d.b.class.getName(), C30889d.c.class.getName(), C30889d.d.class.getName()};
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, "cfgfd", "1001@3749699455,2130669566,262139,1983");
        synchronized (f118864d) {
            try {
                Pair<Long, String> pairM125925a = m125925a(strImprintProperty);
                if (((Long) pairM125925a.first).longValue() > 1000 && (str = (String) pairM125925a.second) != null && str.length() > 0) {
                    str2 = str;
                }
                String[] strArrSplit = str2.split(",");
                int length = strArrSplit.length;
                if (length > 0) {
                    ArrayList arrayList = new ArrayList();
                    C30892g c30892g = new C30892g();
                    for (int i11 = 0; i11 < length; i11++) {
                        arrayList.add(c30892g);
                        ((InterfaceC30890e) arrayList.get(i11)).mo125942a(strArrSplit[i11], f118862b, C30889d.m125944b(strArr[i11]));
                    }
                }
                f118863c = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m125929a(Context context, String str) {
        String str2;
        String str3 = "1001@3749699455,2130669566,262139,1983";
        String[] strArr = {C30889d.a.class.getName(), C30889d.b.class.getName(), C30889d.c.class.getName(), C30889d.d.class.getName()};
        synchronized (f118864d) {
            try {
                f118862b.m125939a();
                if (str != null) {
                    Pair<Long, String> pairM125925a = m125925a(str);
                    if (((Long) pairM125925a.first).longValue() > 1000 && (str2 = (String) pairM125925a.second) != null && str2.length() > 0) {
                        str3 = str2;
                    }
                }
                String[] strArrSplit = str3.split(",");
                int length = strArrSplit.length;
                if (length > 0) {
                    ArrayList arrayList = new ArrayList();
                    C30892g c30892g = new C30892g();
                    for (int i11 = 0; i11 < length; i11++) {
                        arrayList.add(c30892g);
                        ((InterfaceC30890e) arrayList.get(i11)).mo125942a(strArrSplit[i11], f118862b, C30889d.m125944b(strArr[i11]));
                    }
                }
                f118863c = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    private static Pair<Long, String> m125925a(String str) {
        Pair<Long, String> pair = new Pair<>(-1L, null);
        if (str != null && str.length() >= 2) {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length >= 2) {
                try {
                    long j11 = Long.parseLong(strArrSplit[0]);
                    return new Pair<>(Long.valueOf(j11), strArrSplit[1]);
                } catch (Throwable unused) {
                }
            }
        }
        return pair;
    }
}
