package com.networkbench.agent.impl.coulometry.p380a.p382b;

import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.a.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29166b extends HarvestableObject {

    /* renamed from: a */
    private long f110038a;

    /* renamed from: b */
    private float f110039b;

    /* renamed from: c */
    private List<C29165a> f110040c = new ArrayList();

    /* renamed from: a */
    public void m117107a(C29165a c29165a) {
        if (c29165a == null) {
            return;
        }
        this.f110040c.add(c29165a);
    }

    /* renamed from: d */
    private JsonArray m117103d() {
        JsonArray jsonArray = new JsonArray();
        Iterator<C29165a> it = this.f110040c.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next().asJson());
        }
        return jsonArray;
    }

    /* renamed from: a */
    public long m117104a() {
        return this.f110038a;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("timestamp", Long.valueOf(this.f110038a));
        jsonObject.addProperty("value", Float.valueOf(this.f110039b));
        jsonObject.add("attributes", m117103d());
        return jsonObject;
    }

    /* renamed from: b */
    public double m117109b() {
        return this.f110039b;
    }

    /* renamed from: c */
    public List<C29165a> m117110c() {
        return this.f110040c;
    }

    public C29166b(long j11, float f11) {
        this.f110038a = j11;
        this.f110039b = f11;
    }

    /* renamed from: a */
    public void m117106a(long j11) {
        this.f110038a = j11;
    }

    /* renamed from: a */
    public void m117105a(float f11) {
        this.f110039b = f11;
    }

    /* renamed from: a */
    public void m117108a(List<C29165a> list) {
        this.f110040c = list;
    }
}
