package com.networkbench.agent.impl.crash.p390b;

import com.networkbench.agent.impl.harvest.type.HarvestableArray;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonPrimitive;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29221a extends HarvestableArray {

    /* renamed from: a */
    private long f110205a = m117310f() - C29705p.m119822v().m119841S();

    /* renamed from: b */
    private String f110206b;

    /* renamed from: c */
    private String f110207c;

    /* renamed from: d */
    private String f110208d;

    /* renamed from: e */
    private String f110209e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.crash.b.a$a */
    public enum a {
        OnClick,
        OnTouch
    }

    /* renamed from: a */
    public long m117311a() {
        return this.f110205a;
    }

    /* renamed from: b */
    public String m117314b() {
        return this.f110206b;
    }

    /* renamed from: f */
    private long m117310f() {
        return TimeUnit.SECONDS.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    /* renamed from: a */
    public void m117312a(long j11) {
        this.f110205a = j11;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableArray, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        if (this.f110206b != null) {
            jsonArray.add(new JsonPrimitive(this.f110206b));
        } else {
            jsonArray.add(null);
        }
        jsonArray.add(new JsonPrimitive((Number) Long.valueOf(this.f110205a)));
        if (this.f110207c != null) {
            jsonArray.add(new JsonPrimitive(this.f110207c));
        } else {
            jsonArray.add(null);
        }
        if (this.f110208d != null) {
            jsonArray.add(new JsonPrimitive(this.f110208d));
        } else {
            jsonArray.add(null);
        }
        if (this.f110209e != null) {
            jsonArray.add(new JsonPrimitive(this.f110209e));
            return jsonArray;
        }
        jsonArray.add(null);
        return jsonArray;
    }

    /* renamed from: b */
    public void m117315b(String str) {
        this.f110209e = str;
    }

    /* renamed from: c */
    public String m117316c() {
        return this.f110207c;
    }

    /* renamed from: d */
    public String m117317d() {
        return this.f110208d;
    }

    /* renamed from: e */
    public String m117318e() {
        return this.f110209e;
    }

    public C29221a(String str, String str2, String str3, String str4) {
        this.f110206b = str;
        this.f110207c = str2;
        this.f110208d = str3;
        if (str4 == null) {
            this.f110209e = null;
            return;
        }
        try {
            if (str4.length() > 100) {
                str4 = str4.substring(0, 101);
            }
        } catch (Throwable unused) {
        }
        this.f110209e = str4;
    }

    /* renamed from: a */
    public void m117313a(String str) {
        this.f110208d = str;
    }
}
