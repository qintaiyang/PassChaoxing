package com.networkbench.agent.impl.data.p395d;

import com.networkbench.agent.impl.asyncaction.C29127q;
import com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a;
import com.networkbench.agent.impl.data.C29250a;
import com.networkbench.agent.impl.data.p392a.C29252b;
import com.networkbench.agent.impl.data.p392a.C29258h;
import com.networkbench.agent.impl.data.type.C29306o;
import com.networkbench.agent.impl.data.type.SlowStartState;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.d.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29279f extends HarvestableArray implements InterfaceC29110a {

    /* renamed from: a */
    public static C29275b f110547a = null;

    /* renamed from: b */
    private static final String f110548b = "NBSAgent.NBSPageData";

    /* renamed from: c */
    private static final InterfaceC29242e f110549c = C29243f.m117462a();

    /* renamed from: d */
    private static final long f110550d = 10000;

    /* renamed from: e */
    private int f110551e;

    /* renamed from: f */
    private String f110552f;

    /* renamed from: g */
    private boolean f110553g;

    /* renamed from: h */
    private int f110554h;

    /* renamed from: i */
    private C29275b f110555i;

    /* renamed from: j */
    private C29306o f110556j;

    public C29279f(int i11, String str, C29306o c29306o) {
        this.f110553g = false;
        this.f110551e = i11;
        this.f110552f = str;
        this.f110556j = c29306o;
        this.f110555i = C29258h.f110430b;
    }

    @Override // com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a
    /* renamed from: a */
    public boolean mo116821a() {
        return System.currentTimeMillis() - this.f110556j.m116931m() > 7000;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110551e)));
        jsonArray.add(new JsonPrimitive(this.f110552f));
        if (this.f110556j != null) {
            jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f110556j.m116928j())));
            jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f110556j.m116929k())));
        } else {
            jsonArray.add(new JsonPrimitive((Number) 0));
            jsonArray.add(new JsonPrimitive((Number) 0));
        }
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(m117749o())));
        jsonArray.add(new JsonPrimitive(m117757h()));
        jsonArray.add(new JsonPrimitive(m117751q()));
        if (!m117752r()) {
            jsonArray.add(new JsonPrimitive(""));
        } else if (this.f110551e == 3) {
            jsonArray.add(new JsonPrimitive(this.f110556j.m117965q().toString()));
        } else {
            jsonArray.add(new JsonPrimitive(this.f110556j.asJson().toString()));
        }
        if (C29705p.m119822v().m119844V()) {
            jsonArray.add(new JsonPrimitive(""));
            jsonArray.add(new JsonPrimitive(new C29250a(C29705p.m119822v(), this.f110556j.m116932n(), m117760k()).asJsonObject().toString()));
        }
        return jsonArray;
    }

    /* renamed from: p */
    private boolean m117750p() {
        return this.f110554h > 0;
    }

    /* renamed from: r */
    private boolean m117752r() {
        if (this.f110556j == null) {
            return false;
        }
        if (C29705p.m119822v().m119957n()) {
            return true;
        }
        return m117750p();
    }

    @Override // com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a
    /* renamed from: a */
    public void mo116820a(long j11, String str) {
        if (!str.equals(this.f110552f) || this.f110553g) {
            return;
        }
        this.f110556j.m117958a(j11, "setPageLoadingEndTime", SlowStartState.CallType.ASYNC);
        this.f110553g = true;
    }

    @Override // com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a
    /* renamed from: c */
    public boolean mo116823c() {
        return this.f110556j.m116928j() <= 0 || this.f110556j.m116929k() > 18000 || this.f110556j.m116928j() > 10000;
    }

    /* renamed from: d */
    public C29306o m117753d() {
        return this.f110556j;
    }

    /* renamed from: e */
    public int m117754e() {
        return this.f110554h;
    }

    /* renamed from: f */
    public C29275b m117755f() {
        return this.f110555i;
    }

    /* renamed from: g */
    public String m117756g() {
        return this.f110552f;
    }

    /* renamed from: h */
    public String m117757h() {
        C29275b c29275b = this.f110555i;
        return c29275b == null ? "" : c29275b.toJsonString();
    }

    /* renamed from: i */
    public void m117758i() {
        String str = this.f110556j.f110701g;
        if (str == null) {
            this.f110555i.m117735b(C29252b.f110375a.m117550a(this.f110552f));
        } else {
            this.f110555i.m117735b(C29252b.f110375a.m117550a(str));
            this.f110555i.f110530a = "setCustomPageName";
        }
    }

    /* renamed from: j */
    public String m117759j() {
        String str = this.f110556j.f110701g;
        return str != null ? str : this.f110552f;
    }

    /* renamed from: k */
    public long m117760k() {
        return this.f110556j.m116924f();
    }

    /* renamed from: l */
    public long m117761l() {
        return this.f110556j.m116931m();
    }

    /* renamed from: m */
    public long m117762m() {
        return this.f110556j.m117964p();
    }

    /* renamed from: n */
    public boolean m117763n() {
        return this.f110556j.m116928j() > 10000;
    }

    /* renamed from: o */
    private int m117749o() {
        int iCalcState = Harvest.getInstance().getConfiguration().calcState(this.f110556j.m116928j(), this.f110556j.m116929k());
        this.f110554h = iCalcState;
        return iCalcState;
    }

    /* renamed from: q */
    private String m117751q() {
        if (m117752r()) {
            return C29682ag.m119587a(C29705p.m119822v().m119833K(), false);
        }
        return "";
    }

    @Override // com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a
    /* renamed from: b */
    public void mo116822b() {
        Harvest.getInstance().getHarvestData().getPageDatas().mo117699a(this);
        C29127q c29127qM116889a = C29127q.m116889a();
        if (c29127qM116889a != null) {
            c29127qM116889a.m116902b(this.f110556j);
        }
    }

    public C29279f(int i11, long j11, long j12, C29275b c29275b, C29306o c29306o) {
        this.f110553g = false;
        this.f110551e = i11;
        this.f110552f = "OverLapPage";
        this.f110555i = c29275b;
        this.f110556j = c29306o;
    }

    public C29279f(C29279f c29279f) {
        this.f110553g = false;
        this.f110551e = 3;
        this.f110552f = "OverLapPage";
        this.f110555i = new C29275b(C29258h.f110430b);
        this.f110556j = c29279f.f110556j;
    }
}
