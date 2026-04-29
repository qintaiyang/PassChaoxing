package com.networkbench.agent.impl.p415m;

import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.harvest.p408b.C29429a;
import com.networkbench.agent.impl.harvest.p408b.C29430b;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p414l.C29518d;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29703n;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonParser;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.m.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29534b extends HarvestableArray {

    /* renamed from: a */
    private static final String f111474a = "event_data_store";

    /* renamed from: b */
    private static C29534b f111475b;

    /* renamed from: c */
    private Map<Long, C29533a> f111476c;

    /* renamed from: d */
    private Map<String, String> f111477d;

    /* renamed from: e */
    private InterfaceC29242e f111478e;

    /* renamed from: f */
    private C29518d f111479f;

    /* renamed from: a */
    public Map<String, String> m118774a() {
        return this.f111477d;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.m.b$a */
    public static class a {

        /* renamed from: a */
        public static C29534b f111480a = new C29534b();

        private a() {
        }
    }

    private C29534b() {
        this.f111476c = new ConcurrentHashMap();
        this.f111477d = new ConcurrentHashMap();
        this.f111478e = C29243f.m117462a();
        m118773g();
    }

    /* renamed from: b */
    public static C29534b m118772b() {
        return a.f111480a;
    }

    /* renamed from: g */
    private void m118773g() {
        if (this.f111479f != null || C29705p.m119822v().m119833K() == null) {
            return;
        }
        this.f111479f = new C29518d(C29705p.m119822v().m119833K(), f111474a);
    }

    /* renamed from: a */
    public void m118775a(String str, String str2, Map<String, Object> map) {
        try {
            if (C29430b.m118455a().m118469i()) {
                C29245h.m117490q(" onEvent  : " + str);
                if (!C29682ag.m119673l(str)) {
                    this.f111478e.mo117461e("The eventId is invalid!" + str);
                    if (C29705p.m119822v().m119948k()) {
                        C29245h.m117473b("The eventId is invalid!" + str, new Object[0]);
                        return;
                    }
                    return;
                }
                if (map != null) {
                    for (String str3 : map.keySet()) {
                        if (!C29682ag.m119673l(str3)) {
                            this.f111478e.mo117461e("The eventMap key " + str3 + " is invalid!");
                            if (C29705p.m119822v().m119948k()) {
                                C29245h.m117473b("The eventMap key " + str3 + " is invalid!", new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    Iterator<Object> it = map.values().iterator();
                    while (it.hasNext()) {
                        if (!C29682ag.m119625b(it.next())) {
                            if (C29705p.m119822v().m119948k()) {
                                C29245h.m117473b("The eventMap value is invalid!", new Object[0]);
                            }
                            this.f111478e.mo117461e("The eventMap value is invalid!");
                            return;
                        }
                    }
                }
                C29533a c29533a = new C29533a(str, str2, map);
                if (this.f111479f != null) {
                    this.f111479f.m118679a(c29533a.asJson().toString(), new SecureRandom().nextLong() + System.currentTimeMillis());
                    m118776c();
                } else {
                    m118773g();
                    this.f111476c.put(Long.valueOf(new SecureRandom().nextLong() + System.currentTimeMillis()), c29533a);
                }
                try {
                    if (C29705p.m119822v().m119870aG()) {
                        NBSAppAgent.debugLog(c29533a.toJsonString(), "TingyunSDK_userBehavior");
                    }
                } catch (Throwable th2) {
                    C29245h.m117490q("addCustomEvent debuglog has error :" + th2.getMessage());
                }
            }
        } catch (Throwable unused) {
            C29429a.m118448a().m118451a(C29429a.f111162c, 0, true);
        }
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        Map<String, String> map = this.f111477d;
        if (map != null && map.size() > 0) {
            Iterator<Map.Entry<String, String>> it = this.f111477d.entrySet().iterator();
            while (it.hasNext()) {
                jsonArray.add(new JsonParser().parse(it.next().getValue()).getAsJsonArray());
            }
        }
        return jsonArray;
    }

    /* renamed from: c */
    public void m118776c() {
        for (Map.Entry<Long, C29533a> entry : this.f111476c.entrySet()) {
            C29533a value = entry.getValue();
            this.f111479f.m118679a(value.asJson().toString(), entry.getKey().longValue());
        }
    }

    /* renamed from: d */
    public void m118777d() {
        C29518d c29518d = this.f111479f;
        if (c29518d == null) {
            this.f111478e.mo117460d("error pluginSaveProcess == null, please check");
            return;
        }
        Map<String, ?> mapM118677a = c29518d.m118677a();
        this.f111478e.mo117454a("NBSCustomEventCount  harvestToUpload :" + mapM118677a.size());
        if (mapM118677a.size() > 0) {
            for (Map.Entry<String, ?> entry : mapM118677a.entrySet()) {
                String str = (String) entry.getValue();
                String key = entry.getKey();
                if (!TextUtils.isEmpty(str)) {
                    if (this.f111477d.size() >= 100) {
                        break;
                    } else {
                        this.f111477d.put(C29703n.m119810c(key), C29703n.m119810c(str));
                    }
                }
            }
            if (mapM118677a.size() <= 100) {
                this.f111479f.m118680b();
            }
        }
    }

    /* renamed from: e */
    public void m118778e() {
        Map<String, String> map;
        if (this.f111479f == null || (map = this.f111477d) == null || map.size() <= 0) {
            return;
        }
        Iterator<Map.Entry<String, String>> it = this.f111477d.entrySet().iterator();
        while (it.hasNext()) {
            this.f111479f.m118678a(it.next().getKey());
        }
        this.f111477d.clear();
    }

    /* renamed from: f */
    public boolean m118779f() {
        Map<String, ?> mapM118677a;
        C29518d c29518d = this.f111479f;
        return c29518d == null || (mapM118677a = c29518d.m118677a()) == null || mapM118677a.size() <= 0;
    }
}
