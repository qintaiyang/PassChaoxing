package com.networkbench.agent.impl.data;

import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.com.google.gson.JsonArray;
import java.util.Collection;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29287h extends HarvestableArray {

    /* renamed from: a */
    private Collection<C29288i> f110594a = new ConcurrentLinkedQueue();

    /* renamed from: a */
    public void m117832a(C29288i c29288i) {
        if (c29288i != null) {
            this.f110594a.add(c29288i);
        }
    }

    /* renamed from: a */
    public void m117831a() {
        this.f110594a.clear();
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        for (C29288i c29288i : this.f110594a) {
            if (c29288i != null) {
                jsonArray.add(c29288i.asJson());
            }
        }
        return jsonArray;
    }
}
