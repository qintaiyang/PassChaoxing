package com.networkbench.agent.impl.crash;

import android.text.TextUtils;
import com.networkbench.agent.impl.data.p392a.C29258h;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29225e {

    /* renamed from: a */
    private static Map<String, String> f110244a = new a();

    /* renamed from: b */
    private static InterfaceC29242e f110245b = C29243f.m117462a();

    /* renamed from: c */
    private static List<String> f110246c = new Vector();

    /* renamed from: a */
    public static void m117357a(String str, String str2) {
        if (str == null) {
            f110245b.mo117454a("Set User Crash Setting failed, key is null!");
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117473b("Set User Crash Setting failed, key is null!", new Object[0]);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            f110244a.put(str, str2);
        } else {
            int length = str2.length();
            if (length > 100) {
                length = 100;
            }
            f110244a.put(str, str2.substring(0, length));
            C29258h.m117602a(str, str2);
        }
        f110245b.mo117454a("setUserCrashSetting : " + f110244a.size());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.crash.e$a */
    public static class a extends LinkedHashMap<String, String> {

        /* renamed from: a */
        private static final int f110247a = 20;

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, String> entry) {
            if (size() > 20) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: b */
    public static void m117359b(String str) {
        f110246c.add(str);
    }

    /* renamed from: a */
    public static JsonObject m117356a() {
        try {
            f110245b.mo117454a("getCustInfo : " + f110244a.size());
            JsonObject jsonObject = new JsonObject();
            for (String str : f110244a.keySet()) {
                jsonObject.addProperty(str, f110244a.get(str));
            }
            return jsonObject;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m117358a(String str) {
        return f110246c.contains(str);
    }
}
