package com.networkbench.agent.impl.data.p395d;

import com.networkbench.agent.impl.data.p392a.C29252b;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.com.google.gson.JsonObject;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29275b extends HarvestableObject {

    /* renamed from: a */
    protected String f110530a;

    /* renamed from: b */
    protected String f110531b;

    /* renamed from: c */
    protected String f110532c;

    /* renamed from: d */
    protected String f110533d;

    /* renamed from: e */
    protected String f110534e;

    /* renamed from: f */
    protected String f110535f;

    /* renamed from: g */
    private String f110536g;

    /* renamed from: h */
    private String f110537h;

    public C29275b(String str, String str2, String str3, int i11) {
        this.f110530a = str;
        this.f110532c = str2;
        this.f110533d = str3;
        this.f110534e = i11 == -1 ? "" : String.valueOf(i11);
        this.f110536g = UUID.randomUUID().toString();
        this.f110531b = "";
    }

    /* renamed from: a */
    public String m117732a() {
        String str = this.f110536g;
        return str == null ? "" : str;
    }

    /* renamed from: b */
    public String m117734b() {
        String str = this.f110537h;
        return str == null ? "" : str;
    }

    /* renamed from: c */
    public String m117736c() {
        return this.f110531b;
    }

    /* renamed from: a */
    public void m117733a(String str) {
        this.f110530a = str;
    }

    @Override // com.networkbench.agent.impl.harvest.type.HarvestableObject, com.networkbench.agent.impl.harvest.type.BaseHarvestable, com.networkbench.agent.impl.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("function", this.f110530a);
        jsonObject.addProperty("firstVc", C29252b.f110375a.m117550a(this.f110531b));
        jsonObject.addProperty("id", this.f110532c);
        jsonObject.addProperty("text", this.f110533d);
        if (!C29713x.m120074c(this.f110534e)) {
            jsonObject.addProperty("col", this.f110534e);
        }
        return jsonObject;
    }

    /* renamed from: b */
    public void m117735b(String str) {
        if (C29713x.m120074c(str)) {
            return;
        }
        this.f110531b = str;
        this.f110537h = UUID.randomUUID().toString();
    }

    /* renamed from: c */
    public void m117737c(String str) {
        this.f110533d = str;
    }

    /* renamed from: d */
    public String m117738d() {
        return this.f110533d;
    }

    public C29275b(C29275b c29275b) {
        if (c29275b != null) {
            this.f110530a = c29275b.f110530a;
            this.f110532c = c29275b.f110532c;
            this.f110533d = c29275b.f110533d;
            this.f110531b = C29252b.f110375a.m117550a(c29275b.f110531b);
            this.f110534e = c29275b.f110534e;
            this.f110535f = c29275b.f110535f;
            this.f110536g = c29275b.f110536g;
        }
    }
}
