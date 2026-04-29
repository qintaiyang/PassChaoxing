package com.networkbench.agent.impl.p415m;

import android.content.Context;
import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.HarvestConnection;
import com.networkbench.agent.impl.harvest.HarvestData;
import com.networkbench.agent.impl.harvest.p406a.EnumC29425r;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p414l.C29515a;
import com.networkbench.agent.impl.session.SpanFormat;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29703n;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.umeng.analytics.pro.C30836f;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.m.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29535c extends AbstractC29536d implements SpanFormat {

    /* renamed from: h */
    private static final Collection<C29540h> f111481h = new CopyOnWriteArrayList();

    /* renamed from: i */
    private boolean f111482i = false;

    /* renamed from: a */
    public static Collection<C29540h> m118780a() {
        return f111481h;
    }

    @Override // com.networkbench.agent.impl.p415m.AbstractC29536d
    /* renamed from: b */
    public void mo118784b() {
        AbstractC29536d.f111483a.mo117454a("timer to handle user actions");
        mo118786d();
    }

    /* renamed from: a */
    public static void m118781a(C29540h c29540h) {
        if (c29540h != null) {
            C29540h c29540h2 = new C29540h(c29540h);
            try {
                if (C29705p.m119822v().m119870aG()) {
                    NBSAppAgent.debugLog(c29540h2.asJsonArray().toString(), "TingyunSDK_userBehavior");
                }
            } catch (Throwable th2) {
                C29245h.m117490q("addSessionInfo debuglog has error :" + th2.getMessage());
            }
            f111481h.add(c29540h2);
        }
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("custEvents", C29534b.m118772b().asJsonArray());
        JsonArray jsonArray = new JsonArray();
        for (C29540h c29540h : f111481h) {
            if (c29540h != null) {
                jsonArray.add(c29540h.asJsonArray());
            }
        }
        jsonObject.add(C30836f.f118387n, jsonArray);
        return jsonObject;
    }

    @Override // com.networkbench.agent.impl.p415m.AbstractC29536d
    /* renamed from: c */
    public boolean mo118785c() {
        return f111481h.isEmpty() && C29534b.m118772b().m118779f();
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public boolean checkData() {
        return f111481h.size() == 0 && C29534b.m118772b().m118774a().size() == 0;
    }

    /* renamed from: e */
    public void m118787e() {
        C29515a c29515a = new C29515a(C29705p.m119822v().m119833K(), ConfigurationName.USERACTION_DATA_STORE_PATH);
        Map<String, ?> mapM118663a = c29515a.m118663a();
        if (mapM118663a.size() <= 0) {
            return;
        }
        Iterator<String> it = mapM118663a.keySet().iterator();
        while (it.hasNext()) {
            String strM119810c = C29703n.m119810c((String) mapM118663a.get(it.next()));
            if (!TextUtils.isEmpty(strM119810c) && strM119810c.length() >= 5) {
                HarvestData.customEvents.add(m118782b(strM119810c));
            }
        }
        c29515a.m118667b();
    }

    public C29535c(Context context) {
        this.f111484b = context;
        this.f111486d = "NBSEventAction";
        this.f111487e = 7;
        this.f111489g = EnumC29425r.USER_ACTION;
    }

    /* renamed from: b */
    private String m118782b(String str) {
        return "userBehavior" + str + "\n";
    }

    @Override // com.networkbench.agent.impl.p415m.AbstractC29536d
    /* renamed from: d */
    public void mo118786d() {
        C29534b.m118772b().m118777d();
        m118787e();
        String info = formatInfo();
        if (!C29682ag.m119682r(info)) {
            HarvestData.customEvents.add(info);
        }
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public String formatInfo() {
        if (checkData()) {
            return "";
        }
        JsonObject jsonObjectAsJsonObject = asJsonObject();
        C29534b.m118772b().m118778e();
        f111481h.clear();
        return "userBehavior" + jsonObjectAsJsonObject.toString() + "\n";
    }

    @Override // com.networkbench.agent.impl.p415m.AbstractC29536d, com.networkbench.agent.impl.session.SpanFormat
    public void reset() {
        C29534b.m118772b().m118778e();
        f111481h.clear();
    }

    @Override // com.networkbench.agent.impl.p415m.AbstractC29536d
    /* renamed from: a */
    public void mo118783a(HarvestConnection harvestConnection) {
        C29534b.m118772b().m118777d();
        m118787e();
        String info = formatInfo();
        if (C29682ag.m119682r(info)) {
            return;
        }
        AbstractC29536d.f111483a.mo117454a("stop  timer to add data!");
        HarvestData.customEvents.add(info);
    }
}
