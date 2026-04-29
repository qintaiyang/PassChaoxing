package com.networkbench.agent.impl.data;

import android.text.TextUtils;
import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29288i extends HarvestableArray {

    /* renamed from: d */
    private static final int f110595d = 1024;

    /* renamed from: a */
    private String f110596a = "";

    /* renamed from: b */
    private String f110597b = "";

    /* renamed from: c */
    private int f110598c = 0;

    /* renamed from: a */
    public void m117835a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.length() > 1024) {
            this.f110596a = str.substring(0, 1024);
        } else {
            this.f110596a = str;
        }
    }

    /* renamed from: b */
    public void m117837b(String str) {
        this.f110597b = str;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive(this.f110596a));
        jsonArray.add(new JsonPrimitive(this.f110597b));
        jsonArray.add(new JsonPrimitive((Number) Integer.valueOf(this.f110598c)));
        return jsonArray;
    }

    /* renamed from: b */
    public String m117836b() {
        return this.f110597b;
    }

    /* renamed from: c */
    public int m117838c() {
        return this.f110598c;
    }

    /* renamed from: a */
    public String m117833a() {
        return this.f110596a;
    }

    /* renamed from: a */
    public void m117834a(int i11) {
        this.f110598c = i11;
    }
}
