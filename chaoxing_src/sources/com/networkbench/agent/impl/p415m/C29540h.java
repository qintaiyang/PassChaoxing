package com.networkbench.agent.impl.p415m;

import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.m.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29540h extends HarvestableArray {

    /* renamed from: e */
    private static final InterfaceC29242e f111502e = C29243f.m117462a();

    /* renamed from: a */
    public final Collection<C29539g> f111503a;

    /* renamed from: b */
    private int f111504b;

    /* renamed from: c */
    private int f111505c;

    /* renamed from: d */
    private int f111506d;

    public C29540h() {
        this.f111503a = new CopyOnWriteArrayList();
        this.f111506d = 0;
        this.f111504b = 0;
        this.f111505c = 0;
    }

    /* renamed from: a */
    public void m118811a(int i11) {
        this.f111504b = i11;
    }

    /* renamed from: b */
    public void m118814b(int i11) {
        int i12 = i11 - this.f111504b;
        if (i12 > 1000000 || i12 < 0) {
            i12 = 0;
        }
        if (i12 >= 30) {
            this.f111505c = i12 - 30;
        } else {
            this.f111505c = i12;
        }
    }

    /* renamed from: c */
    public void m118816c(int i11) {
        this.f111506d += i11;
    }

    /* renamed from: d */
    public void m118817d() {
        this.f111504b = 0;
        this.f111505c = 0;
        this.f111506d = 0;
        this.f111503a.clear();
    }

    /* renamed from: a */
    public int m118810a() {
        return this.f111504b;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f111504b)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f111505c)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f111506d)));
        JsonArray jsonArray2 = new JsonArray();
        for (C29539g c29539g : this.f111503a) {
            if (c29539g != null) {
                jsonArray2.add(c29539g.asJsonArray());
            }
        }
        jsonArray.add(jsonArray2);
        return jsonArray;
    }

    /* renamed from: c */
    public int m118815c() {
        return this.f111506d;
    }

    /* renamed from: a */
    public void m118812a(C29539g c29539g) {
        if (c29539g != null) {
            try {
                this.f111503a.add(c29539g);
            } catch (Exception e11) {
                f111502e.mo117460d("addPageSpans occur an error " + e11);
            }
        }
    }

    /* renamed from: b */
    public int m118813b() {
        return this.f111505c;
    }

    public C29540h(C29540h c29540h) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f111503a = copyOnWriteArrayList;
        if (c29540h == null) {
            return;
        }
        this.f111506d = c29540h.m118815c();
        this.f111504b = c29540h.m118810a();
        this.f111505c = c29540h.m118813b();
        Collection<C29539g> collection = c29540h.f111503a;
        if (collection != null) {
            copyOnWriteArrayList.addAll(collection);
        }
    }
}
