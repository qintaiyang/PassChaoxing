package com.networkbench.agent.impl.data.p394c;

import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.data.c.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29272d {

    /* renamed from: a */
    public String f110513a;

    /* renamed from: b */
    public String f110514b;

    /* renamed from: c */
    public String f110515c;

    /* renamed from: d */
    public JSONObject f110516d;

    /* renamed from: e */
    public String f110517e;

    /* renamed from: g */
    private AtomicBoolean f110519g = new AtomicBoolean(false);

    /* renamed from: f */
    private boolean f110518f = true;

    /* renamed from: a */
    public boolean m117729a() {
        return this.f110518f;
    }

    /* renamed from: a */
    public void m117728a(boolean z11) {
        this.f110519g.set(z11);
    }

    /* renamed from: b */
    public boolean m117731b() {
        return this.f110519g.get();
    }

    public String toString() {
        return "NBSSceneAction{taskId='" + this.f110513a + "', scene='" + this.f110514b + "', action='" + this.f110515c + "', arguments=" + this.f110516d + ", key='" + this.f110517e + "'}";
    }

    /* renamed from: a */
    public boolean m117730a(JSONObject jSONObject) {
        try {
            this.f110513a = jSONObject.optString("taskId");
            this.f110514b = jSONObject.optString("scene");
            this.f110515c = jSONObject.optString("action");
            this.f110516d = jSONObject.optJSONObject("argument");
            try {
                this.f110517e = jSONObject.optString("key", null);
            } catch (Throwable unused) {
            }
            if (this.f110517e == null) {
                this.f110518f = false;
                this.f110517e = "";
                return true;
            }
            this.f110513a += "key";
            return true;
        } catch (Throwable unused2) {
            return false;
        }
    }
}
