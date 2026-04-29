package com.networkbench.agent.impl.coulometry.p380a.p382b;

import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.com.google.gson.JsonArray;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.a.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29167c extends HarvestableArray {

    /* renamed from: a */
    protected final List<C29168d> f110041a = new CopyOnWriteArrayList();

    /* renamed from: a */
    public void m117112a(C29168d c29168d) {
        if (c29168d == null) {
            return;
        }
        this.f110041a.add(c29168d);
    }

    /* renamed from: a */
    public void m117111a() {
        this.f110041a.clear();
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        Iterator<C29168d> it = this.f110041a.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next().asJsonObject());
        }
        return jsonArray;
    }

    /* renamed from: b */
    public int m117113b() {
        return this.f110041a.size();
    }
}
