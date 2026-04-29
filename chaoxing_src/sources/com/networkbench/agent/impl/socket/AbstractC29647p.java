package com.networkbench.agent.impl.socket;

import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29647p extends HarvestableArray {

    /* renamed from: a */
    protected int f112007a;

    /* renamed from: c */
    protected int f112009c;

    /* renamed from: d */
    protected int f112010d;

    /* renamed from: b */
    protected String f112008b = "";

    /* renamed from: e */
    protected String f112011e = "";

    /* renamed from: f */
    protected boolean f112012f = false;

    /* renamed from: g */
    protected boolean f112013g = false;

    /* renamed from: h */
    protected boolean f112014h = false;

    /* renamed from: d */
    public void m119202d(boolean z11) {
        this.f112014h = z11;
    }

    /* renamed from: e */
    public void m119203e(int i11) {
        this.f112007a = i11;
    }

    /* renamed from: h */
    public abstract void mo117695h();

    /* renamed from: b */
    public void mo117863b(boolean z11) {
        this.f112012f = z11;
    }

    /* renamed from: c */
    public void mo117866c(boolean z11) {
        this.f112013g = z11;
    }

    /* renamed from: d */
    public void mo117691d(String str) {
        this.f112011e = str;
    }

    /* renamed from: e */
    public void m119204e(String str) {
        this.f112008b = str;
    }

    /* renamed from: f */
    public void m119205f(int i11) {
        this.f112009c = i11;
    }

    /* renamed from: g */
    public void m119206g(int i11) {
        this.f112010d = i11;
    }

    /* renamed from: j */
    public boolean m119207j() {
        return this.f112013g;
    }

    /* renamed from: k */
    public boolean m119208k() {
        return this.f112012f;
    }

    /* renamed from: l */
    public boolean m119209l() {
        return this.f112014h;
    }

    /* renamed from: m */
    public int m119210m() {
        return this.f112009c;
    }

    public String toString() {
        return "SocketData: eventtype:" + this.f112007a + ",target = " + this.f112008b + ", duration = " + this.f112009c + ", network_error_code = " + this.f112010d + ", desc = " + this.f112011e;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        mo117695h();
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f112007a)));
        jsonArray.add(new JsonPrimitive(this.f112008b));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f112009c)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f112010d)));
        jsonArray.add(new JsonPrimitive(this.f112011e));
        return jsonArray;
    }
}
