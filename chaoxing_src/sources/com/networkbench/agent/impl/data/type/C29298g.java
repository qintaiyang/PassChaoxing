package com.networkbench.agent.impl.data.type;

import androidx.annotation.RequiresApi;
import com.networkbench.agent.impl.asyncaction.C29127q;
import com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a;
import com.networkbench.agent.impl.data.C29250a;
import com.networkbench.agent.impl.data.type.SlowStartState;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestData;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.instrumentation.NBSUnit;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonElement;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.type.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29298g extends HarvestableArray implements InterfaceC29110a {

    /* renamed from: a */
    private static final String f110675a = "NBSAgent.AppStartData";

    /* renamed from: b */
    private int f110676b;

    /* renamed from: c */
    private long f110677c;

    /* renamed from: d */
    private long f110678d;

    /* renamed from: e */
    private long f110679e;

    /* renamed from: f */
    private long f110680f;

    /* renamed from: g */
    private boolean f110681g;

    /* renamed from: h */
    private String f110682h;

    /* renamed from: i */
    private long f110683i;

    /* renamed from: j */
    private C29306o f110684j;

    /* renamed from: b */
    private NBSUnit m117924b(Map<EnumC29308q, NBSUnit> map) {
        NBSUnit nBSUnit = map.get(EnumC29308q.ACTIVITY_ONRESTART);
        if (nBSUnit != null) {
            return nBSUnit;
        }
        Logger.debug(f110675a, "not find restart unit, continue to find onCreate");
        return map.get(EnumC29308q.ACTIVITY_ONCREATE);
    }

    /* renamed from: c */
    private void m117925c(Map<EnumC29308q, NBSUnit> map) {
        NBSUnit nBSUnit = map.get(EnumC29308q.APPLICATION_ATTACH_BASE_CONTEXT);
        NBSUnit nBSUnit2 = map.get(EnumC29308q.APPLICATION_ONCREATE);
        NBSUnit nBSUnit3 = map.get(EnumC29308q.ACTIVITY_ONCREATE);
        NBSUnit nBSUnit4 = map.get(EnumC29308q.ACTIVITY_ONRESUME);
        if (nBSUnit == null || nBSUnit2 == null || nBSUnit3 == null || nBSUnit4 == null) {
            Logger.error(f110675a, "attachBaseContext or appCreate or activityCreate or activityResume unit is null, please check");
        }
        if (nBSUnit != null) {
            this.f110677c = nBSUnit.getDuration();
        }
        this.f110678d = m117921a(nBSUnit, nBSUnit2);
        this.f110679e = m117921a(nBSUnit2, nBSUnit3);
        if (nBSUnit4 == null) {
            Logger.error(f110675a, "app start data not find resume unit");
        }
        this.f110680f = m117921a(nBSUnit3, nBSUnit4);
    }

    @Override // com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a
    /* renamed from: a */
    public void mo116820a(long j11, String str) {
    }

    /* renamed from: a */
    private void m117922a(Map<EnumC29308q, NBSUnit> map) {
        NBSUnit nBSUnitM117924b = m117924b(map);
        NBSUnit nBSUnit = map.get(EnumC29308q.ACTIVITY_ONRESUME);
        if (nBSUnitM117924b == null || nBSUnit == null) {
            Logger.error(f110675a, "beginUnit unit or resume unit is null, please check");
        }
        if (nBSUnitM117924b != null) {
            this.f110679e = nBSUnitM117924b.getDuration();
        } else {
            Logger.error(f110675a, "not find beginUnit unit");
        }
        if (nBSUnit == null) {
            Logger.error(f110675a, "not find resume unit");
        }
        this.f110680f = m117921a(nBSUnitM117924b, nBSUnit);
    }

    /* renamed from: e */
    private void m117926e() {
        Map<EnumC29308q, NBSUnit> mapM117966r = this.f110684j.m117966r();
        if (this.f110676b == 3) {
            m117922a(mapM117966r);
        } else {
            m117925c(mapM117966r);
        }
    }

    /* renamed from: g */
    private long m117928g() {
        C29306o c29306o = this.f110684j;
        if (c29306o != null) {
            return c29306o.m116928j();
        }
        return -1L;
    }

    /* renamed from: i */
    private long m117930i() {
        return this.f110677c + this.f110678d + this.f110679e + this.f110680f;
    }

    /* renamed from: j */
    private String m117931j() {
        C29306o c29306o = this.f110684j;
        if (c29306o == null) {
            return null;
        }
        if (this.f110676b != 3) {
            return c29306o.toJsonString();
        }
        try {
            return c29306o.m116921d().toString();
        } catch (Throwable th2) {
            Logger.error(f110675a, "error process hot launch", th2);
            return this.f110684j.toJsonString();
        }
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    @RequiresApi(api = 16)
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        this.f110681g = m117929h();
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110676b)));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(m117923b(m117928g()))));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f110677c)));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f110678d)));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f110679e)));
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f110680f)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110681g ? 1 : 0)));
        try {
            if (m117927f()) {
                this.f110682h = C29682ag.m119587a(C29705p.m119822v().m119833K(), false);
            }
        } catch (Exception unused) {
            this.f110682h = "";
        }
        JsonElement jsonPrimitive = null;
        jsonArray.add(!m117927f() ? null : new JsonPrimitive(this.f110682h));
        if (m117927f() && this.f110684j != null) {
            jsonPrimitive = new JsonPrimitive(m117931j());
        }
        jsonArray.add(jsonPrimitive);
        if (C29705p.m119822v().m119844V()) {
            if (this.f110684j != null) {
                jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110684j.m116925g())));
                jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110684j.m116926h())));
                jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110684j.m116927i())));
            } else {
                jsonArray.add(new JsonPrimitive((Number) 0));
                jsonArray.add(new JsonPrimitive((Number) 0));
                jsonArray.add(new JsonPrimitive((Number) 0));
            }
            jsonArray.add(new JsonPrimitive(""));
            jsonArray.add(new JsonPrimitive(new C29250a(C29705p.m119822v(), NBSBitmapBeansControl.getInstance().getSessionId(), this.f110683i).asJsonObject().toString()));
        }
        return jsonArray;
    }

    /* renamed from: d */
    public int m117935d() {
        return this.f110676b;
    }

    public C29298g(int i11, C29306o c29306o) {
        this.f110676b = i11;
        this.f110684j = c29306o;
        Logger.debug(f110675a, "appStartType is:" + i11);
        m117926e();
        this.f110683i = System.currentTimeMillis();
    }

    /* renamed from: f */
    private boolean m117927f() {
        if (C29705p.m119822v().m119957n()) {
            return true;
        }
        return this.f110681g;
    }

    /* renamed from: h */
    private boolean m117929h() {
        if (m117928g() >= Harvest.getInstance().getConfiguration().getSlowStartThreshold()) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    private long m117923b(long j11) {
        long j12;
        long j13;
        long j14;
        if (this.f110676b == 3) {
            j12 = this.f110679e;
            j13 = this.f110680f;
        } else {
            j12 = this.f110677c + this.f110678d + this.f110679e;
            j13 = this.f110680f;
        }
        long j15 = j12 + j13;
        Logger.debug(f110675a, "checkTimes duraTime: " + j11 + ", mainActivityCreateTime:" + this.f110679e + ", mainActivityResumeTime:" + this.f110680f);
        if (j15 - j11 > 0) {
            long j16 = this.f110680f;
            if (j16 > j11) {
                if (this.f110676b == 3) {
                    j14 = this.f110679e;
                } else {
                    j14 = this.f110677c + this.f110678d + this.f110679e;
                }
                j11 = j14 + j16;
            }
        }
        if (j11 >= Harvest.getInstance().getConfiguration().getSlowStartThreshold()) {
            this.f110681g = true;
        }
        return j11;
    }

    /* renamed from: a */
    private long m117921a(NBSUnit nBSUnit, NBSUnit nBSUnit2) {
        if (nBSUnit != null && nBSUnit2 != null) {
            return nBSUnit2.calcDurationWithEndStamp(nBSUnit);
        }
        if (nBSUnit2 != null) {
            return nBSUnit2.getDuration();
        }
        return 0L;
    }

    /* renamed from: a */
    public void m117934a(C29306o c29306o) {
        this.f110684j = c29306o;
    }

    @Override // com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a
    /* renamed from: c */
    public boolean mo116823c() {
        return m117928g() > 18000 || m117930i() > 18000 || m117928g() <= 0;
    }

    @Override // com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a
    /* renamed from: a */
    public boolean mo116821a() {
        return System.currentTimeMillis() - this.f110684j.m116931m() > 7000;
    }

    /* renamed from: a */
    public void m117933a(long j11) {
        this.f110680f += this.f110684j.m117963f(j11);
        this.f110684j.m117958a(j11, "setAppLaunchEndTime", SlowStartState.CallType.SYNC);
    }

    @Override // com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a
    /* renamed from: b */
    public void mo116822b() {
        HarvestData.getAppStartDatas().mo117699a(this);
        C29127q c29127qM116889a = C29127q.m116889a();
        if (c29127qM116889a != null) {
            c29127qM116889a.m116902b(this.f110684j);
        }
    }

    /* renamed from: a */
    public void m117932a(int i11) {
        this.f110676b = i11;
    }
}
