package com.networkbench.agent.impl.data.p394c;

import android.text.TextUtils;
import com.networkbench.agent.impl.util.C29705p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29269a {

    /* renamed from: a */
    public int f110506a;

    /* renamed from: b */
    protected Map<String, C29272d> f110507b;

    /* renamed from: a */
    public static C29269a m117711a() {
        return a.f110509a;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.data.c.a$a */
    public static class a {

        /* renamed from: a */
        static final C29269a f110509a = new C29269a();

        private a() {
        }
    }

    private C29269a() {
        this.f110506a = 60;
        this.f110507b = new ConcurrentHashMap();
    }

    /* renamed from: f */
    private void m117713f() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, C29272d> entry : this.f110507b.entrySet()) {
            C29272d value = entry.getValue();
            if (value == null) {
                arrayList.add(entry.getKey());
            } else if (!value.m117729a() && value.m117731b()) {
                arrayList.add(entry.getKey());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f110507b.remove((String) it.next());
        }
    }

    /* renamed from: a */
    public C29269a m117714a(JSONObject jSONObject) {
        try {
            m117713f();
            try {
                this.f110506a = jSONObject.getInt("uploadInterval");
                C29705p.f112214B.mo117454a("parseExtensionConfigFromResult uploadInterval:" + this.f110506a);
                if (this.f110506a <= 0) {
                    this.f110506a = 60;
                }
            } catch (Throwable unused) {
                this.f110506a = 60;
            }
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("tasks");
                if (jSONArray != null) {
                    this.f110507b.clear();
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObject2 = (JSONObject) jSONArray.get(i11);
                        C29272d c29272d = new C29272d();
                        if (c29272d.m117730a(jSONObject2)) {
                            m117712a(c29272d);
                        }
                    }
                }
            } catch (Throwable th2) {
                C29705p.f112214B.mo117455a("parseExtensionConfigFromResult error:", th2);
            }
            return this;
        } catch (Throwable th3) {
            C29705p.f112214B.mo117455a("error in parse:", th3);
            return this;
        }
    }

    /* renamed from: b */
    public boolean m117715b() {
        return this.f110507b.isEmpty();
    }

    /* renamed from: c */
    public List<C29272d> m117716c() {
        ArrayList arrayList = new ArrayList(this.f110507b.values());
        Collections.sort(arrayList, new Comparator<C29272d>() { // from class: com.networkbench.agent.impl.data.c.a.1
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(C29272d c29272d, C29272d c29272d2) {
                try {
                    if (!c29272d.f110513a.contains("key") && !c29272d2.f110513a.contains("key")) {
                        return Integer.valueOf(c29272d.f110513a).intValue() > Integer.valueOf(c29272d2.f110513a).intValue() ? 1 : -1;
                    }
                    return -1;
                } catch (Throwable th2) {
                    C29705p.f112214B.mo117455a("taskId compare is error: taskId1:" + c29272d.f110513a + ", taskId2:" + c29272d2.f110513a, th2);
                    return 0;
                }
            }
        });
        return arrayList;
    }

    /* renamed from: d */
    public void m117717d() {
        Iterator<Map.Entry<String, C29272d>> it = this.f110507b.entrySet().iterator();
        while (it.hasNext()) {
            C29272d value = it.next().getValue();
            if (value != null && value.m117731b() && value.m117729a()) {
                value.m117728a(false);
            }
        }
    }

    /* renamed from: e */
    public void m117718e() {
        this.f110507b.clear();
    }

    /* renamed from: a */
    private void m117712a(C29272d c29272d) {
        if (TextUtils.isEmpty(c29272d.f110513a) || this.f110507b.containsKey(c29272d.f110513a)) {
            return;
        }
        this.f110507b.put(c29272d.f110513a, c29272d);
    }
}
