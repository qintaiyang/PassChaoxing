package com.networkbench.agent.impl.webview.p432b;

import com.networkbench.agent.impl.webview.p432b.C29723c;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29721a extends C29723c {

    /* renamed from: j */
    private String f112388j;

    /* renamed from: k */
    private String f112389k;

    /* renamed from: l */
    private String f112390l;

    /* renamed from: m */
    private int f112391m;

    /* renamed from: a */
    public void m120141a(String str) {
        if (str == null) {
            str = "";
        }
        this.f112388j = str;
    }

    @Override // com.networkbench.agent.impl.webview.p432b.C29723c, com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive(this.f112388j));
        jsonArray.add(new JsonPrimitive(this.f112389k));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f112391m)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f112393a)));
        jsonArray.add(new JsonPrimitive(this.f112394b));
        jsonArray.add(new JsonPrimitive(this.f112395c));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f112396d)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f112397e)));
        jsonArray.add(new JsonPrimitive(this.f112398f));
        jsonArray.add(new JsonPrimitive(this.f112399g));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f112400h)));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f112401i)));
        jsonArray.add(new JsonPrimitive(this.f112390l));
        return jsonArray;
    }

    /* renamed from: b */
    public void m120142b(String str) {
        if (str == null) {
            str = "";
        }
        this.f112389k = str;
    }

    /* renamed from: c */
    public void m120143c(String str) {
        if (str == null) {
            str = "";
        }
        this.f112390l = str;
    }

    @Override // com.networkbench.agent.impl.webview.p432b.C29723c
    public String toString() {
        return "pvId:" + this.f112388j + ", pageStartTimeInSec:" + this.f112391m + ", pageUrl:" + this.f112389k + ", cdnvendor:" + this.f112390l + ", " + super.toString();
    }

    public C29721a(C29723c.a aVar) {
        super(aVar);
        this.f112388j = "";
        this.f112389k = "";
        this.f112390l = "";
    }

    /* renamed from: a */
    public void m120140a(int i11) {
        this.f112391m = i11;
    }
}
