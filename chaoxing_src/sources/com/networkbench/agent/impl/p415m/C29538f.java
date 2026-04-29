package com.networkbench.agent.impl.p415m;

import android.content.Context;
import android.text.TextUtils;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestConnection;
import com.networkbench.agent.impl.harvest.p406a.EnumC29425r;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p414l.C29515a;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29703n;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.Map;
import me.C37737b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.m.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29538f extends AbstractC29536d {

    /* renamed from: h */
    private static C29537e f111497h;

    /* renamed from: i */
    private static C29538f f111498i;

    @Override // com.networkbench.agent.impl.p415m.AbstractC29536d
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo118783a(HarvestConnection harvestConnection) {
        super.mo118783a(harvestConnection);
    }

    @Override // com.networkbench.agent.impl.p415m.AbstractC29536d, com.networkbench.agent.impl.session.SpanFormat
    public synchronized void reset() {
        f111497h = null;
    }

    /* renamed from: a */
    public static C29538f m118798a() {
        if (f111498i == null) {
            f111498i = new C29538f();
        }
        return f111498i;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        if (f111497h == null) {
            return jsonObject;
        }
        jsonObject.add("id", new JsonPrimitive(f111497h.m118792a()));
        jsonObject.add("name", new JsonPrimitive(f111497h.m118793b()));
        jsonObject.add("signupTime", new JsonPrimitive((Number) f111497h.m118794c()));
        jsonObject.add("province", new JsonPrimitive(f111497h.m118795d()));
        jsonObject.add("city", new JsonPrimitive(f111497h.m118796e()));
        jsonObject.add(C37737b.f139187u, C29682ag.m119584a(f111497h.m118797f()));
        return jsonObject;
    }

    @Override // com.networkbench.agent.impl.p415m.AbstractC29536d
    /* renamed from: c */
    public boolean mo118785c() {
        return f111497h == null;
    }

    /* renamed from: e */
    public void m118800e() {
        C29515a c29515a = new C29515a(C29705p.m119822v().m119833K(), ConfigurationName.PROFILE_DATA_STORE_PATH);
        Map<String, ?> mapM118663a = c29515a.m118663a();
        if (mapM118663a.size() <= 0) {
            return;
        }
        C29245h.m117497x("checkDataSp : ///////////////////");
        for (String str : mapM118663a.keySet()) {
            String strM119810c = C29703n.m119810c((String) mapM118663a.get(str));
            if (!TextUtils.isEmpty(strM119810c) && strM119810c.length() >= 5) {
                AbstractC29433c response = Harvest.getInstance().getHarvestConnection().getResponse(strM119810c, this.f111489g);
                if (response.m118488h()) {
                    c29515a.m118664a(C29703n.m119810c(str));
                } else if (response.m118490j().f111207s != 464 && response.m118490j().f111207s != -1 && response.m118490j().f111207s != 460 && response.m118490j().f111207s != 462) {
                    return;
                } else {
                    c29515a.m118664a(C29703n.m119810c(str));
                }
            }
        }
    }

    /* renamed from: h */
    public void m118801h() {
        if (f111497h != null) {
            new C29515a(C29705p.m119822v().m119833K(), ConfigurationName.PROFILE_DATA_STORE_PATH).m118665a(asJsonObject().toString(), System.currentTimeMillis());
            reset();
        }
    }

    private C29538f() {
        Context contextM119833K = C29705p.m119822v().m119833K();
        this.f111484b = contextM119833K;
        if (contextM119833K == null) {
            return;
        }
        this.f111486d = "NBSUserProfile";
        this.f111489g = EnumC29425r.USER_PROFILE;
    }

    @Override // com.networkbench.agent.impl.p415m.AbstractC29536d
    /* renamed from: b */
    public void mo118784b() {
        m118800e();
        mo118786d();
    }

    /* renamed from: a */
    public synchronized void m118799a(String str, String str2, Long l11, String str3, String str4, Map<String, Object> map) {
        if (this.f111484b == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            AbstractC29536d.f111483a.mo117461e("add user profile error!the userId is illegal!");
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117473b("add user profile error!the userId is illegal!", new Object[0]);
            }
            return;
        }
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                if (!C29682ag.m119655f(it.next())) {
                    AbstractC29536d.f111483a.mo117461e("add user profile error!the user properties is illegal!");
                    if (C29705p.m119822v().m119948k()) {
                        C29245h.m117473b("add user profile error!the user properties is illegal!", new Object[0]);
                    }
                    return;
                }
            }
            Iterator<Object> it2 = map.values().iterator();
            while (it2.hasNext()) {
                if (!C29682ag.m119625b(it2.next())) {
                    AbstractC29536d.f111483a.mo117461e("add user profile error!the user properties is illegal!");
                    if (C29705p.m119822v().m119948k()) {
                        C29245h.m117473b("add user profile error!the user properties is illegal!", new Object[0]);
                    }
                    return;
                }
            }
        }
        f111497h = new C29537e(str, str2, l11, str3, str4, map);
    }
}
