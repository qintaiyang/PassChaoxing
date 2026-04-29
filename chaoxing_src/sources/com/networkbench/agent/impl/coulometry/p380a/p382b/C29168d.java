package com.networkbench.agent.impl.coulometry.p380a.p382b;

import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.a.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29168d extends HarvestableObject {

    /* renamed from: a */
    private String f110042a;

    /* renamed from: b */
    private String f110043b;

    /* renamed from: c */
    private String f110044c;

    /* renamed from: d */
    private List<C29166b> f110045d = new ArrayList();

    /* renamed from: f */
    private synchronized JsonArray m117114f() {
        JsonArray jsonArray;
        jsonArray = new JsonArray();
        Iterator<C29166b> it = this.f110045d.iterator();
        while (it.hasNext()) {
            jsonArray.add(it.next().asJsonObject());
        }
        return jsonArray;
    }

    /* renamed from: a */
    public void m117116a(C29166b c29166b, String str) {
        if (c29166b == null) {
            return;
        }
        C29245h.m117499z("addDataPoint  : name " + str + " " + c29166b.asJsonObject().toString());
        this.f110045d.add(c29166b);
    }

    /* renamed from: b */
    public String m117119b() {
        return this.f110043b;
    }

    /* renamed from: c */
    public String m117121c() {
        return this.f110044c;
    }

    /* renamed from: e */
    public synchronized void m117124e() {
        this.f110045d.clear();
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", this.f110042a);
        jsonObject.addProperty("description", this.f110043b);
        jsonObject.addProperty("unit", this.f110044c);
        jsonObject.add("dataPoints", m117114f());
        return jsonObject;
    }

    /* renamed from: b */
    public void m117120b(String str) {
        this.f110043b = str;
    }

    /* renamed from: c */
    public void m117122c(String str) {
        this.f110044c = str;
    }

    /* renamed from: d */
    public List<C29166b> m117123d() {
        return this.f110045d;
    }

    public C29168d(String str, String str2, String str3) {
        this.f110042a = str;
        this.f110043b = str2;
        this.f110044c = str3;
    }

    /* renamed from: a */
    public String m117115a() {
        return this.f110042a;
    }

    /* renamed from: a */
    public void m117117a(String str) {
        this.f110042a = str;
    }

    /* renamed from: a */
    public void m117118a(List<C29166b> list) {
        this.f110045d = list;
    }
}
