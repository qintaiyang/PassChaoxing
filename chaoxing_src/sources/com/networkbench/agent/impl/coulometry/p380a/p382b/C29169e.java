package com.networkbench.agent.impl.coulometry.p380a.p382b;

import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.session.SpanFormat;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.a.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29169e extends HarvestableObject implements SpanFormat {

    /* renamed from: a */
    private String f110046a;

    /* renamed from: b */
    private int f110047b;

    /* renamed from: c */
    private C29171g f110048c = new C29171g();

    /* renamed from: d */
    private C29167c f110049d = new C29167c();

    /* renamed from: e */
    private String f110050e;

    /* renamed from: a */
    public String m117125a() {
        return this.f110046a;
    }

    /* renamed from: a */
    public void m117129a(String str) {
        this.f110046a = str;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("type", new JsonPrimitive(this.f110046a));
        jsonObject.add("interval", new JsonPrimitive((Number) Long.valueOf(C29705p.m119822v().m119970s())));
        jsonObject.add("resource", this.f110048c.asJson());
        jsonObject.add("metrics", this.f110049d.asJson());
        return jsonObject;
    }

    /* renamed from: b */
    public int m117130b() {
        return this.f110047b;
    }

    /* renamed from: c */
    public C29171g m117131c() {
        return this.f110048c;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public boolean checkData() {
        return this.f110049d.m117113b() == 0;
    }

    /* renamed from: d */
    public C29167c m117132d() {
        return this.f110049d;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public void reset() {
        this.f110049d.m117111a();
        this.f110048c.m117138b();
    }

    public C29169e(String str, int i11) {
        this.f110050e = "";
        this.f110046a = str;
        this.f110047b = i11;
        this.f110050e = "otelMetric";
    }

    /* renamed from: a */
    public void m117126a(int i11) {
        this.f110047b = i11;
    }

    @Override // com.networkbench.agent.impl.session.SpanFormat
    public String formatInfo() {
        if (checkData()) {
            return "";
        }
        return this.f110050e + asJsonObject().toString() + "\n";
    }

    /* renamed from: a */
    public void m117128a(C29171g c29171g) {
        this.f110048c = c29171g;
    }

    /* renamed from: a */
    public void m117127a(C29167c c29167c) {
        this.f110049d = c29167c;
    }
}
