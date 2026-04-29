package com.networkbench.agent.impl.p415m;

import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.m.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29539g extends HarvestableArray {

    /* renamed from: a */
    private long f111499a;

    /* renamed from: b */
    private long f111500b;

    /* renamed from: c */
    private String f111501c;

    public C29539g() {
        this.f111500b = 0L;
        this.f111499a = 0L;
        this.f111501c = "";
    }

    /* renamed from: a */
    public void m118804a(long j11) {
        this.f111499a = j11;
    }

    /* renamed from: b */
    public void m118807b(long j11) {
        this.f111500b = j11;
    }

    /* renamed from: e */
    private long m118802e() {
        long j11 = this.f111500b - this.f111499a;
        if (j11 < 0 || j11 > 1000000) {
            return 0L;
        }
        return j11;
    }

    /* renamed from: a */
    public void m118805a(String str) {
        this.f111501c = str;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive(this.f111501c));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf((int) TimeUnit.SECONDS.convert(m118802e(), TimeUnit.MILLISECONDS))));
        return jsonArray;
    }

    /* renamed from: b */
    public long m118806b() {
        return this.f111499a;
    }

    /* renamed from: c */
    public long m118808c() {
        return this.f111500b;
    }

    /* renamed from: d */
    public void m118809d() {
        this.f111500b = 0L;
        this.f111499a = 0L;
        this.f111501c = "";
    }

    public String toString() {
        return "curPageName:" + this.f111501c + ",timeStampStart:" + this.f111499a + ", timeStampStop:" + this.f111500b;
    }

    /* renamed from: a */
    public String m118803a() {
        return this.f111501c;
    }

    public C29539g(C29539g c29539g) {
        if (c29539g == null) {
            return;
        }
        this.f111499a = c29539g.m118806b();
        this.f111500b = c29539g.m118808c();
        this.f111501c = c29539g.m118803a();
    }
}
