package com.networkbench.agent.impl.webview.p432b;

import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.com.google.gson.JsonArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29722b extends HarvestableArray {

    /* renamed from: a */
    private Collection<HarvestableArray> f112392a = Collections.synchronizedCollection(new ArrayList());

    /* renamed from: a */
    public Collection<HarvestableArray> m120144a() {
        return this.f112392a;
    }

    /* renamed from: b */
    public void m120147b(HarvestableArray harvestableArray) {
        if (harvestableArray != null) {
            this.f112392a.remove(harvestableArray);
        }
    }

    /* renamed from: a */
    public void m120145a(HarvestableArray harvestableArray) {
        if (harvestableArray != null) {
            this.f112392a.add(harvestableArray);
        }
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        HarvestableArray next;
        JsonArray jsonArray = new JsonArray();
        Iterator<HarvestableArray> it = this.f112392a.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            jsonArray.add(next.asJsonArray());
        }
        return jsonArray;
    }

    /* renamed from: b */
    public int m120146b() {
        return this.f112392a.size();
    }

    /* renamed from: c */
    public void m120148c() {
        this.f112392a.clear();
    }

    public String toString() {
        return this.f112392a.toString();
    }
}
