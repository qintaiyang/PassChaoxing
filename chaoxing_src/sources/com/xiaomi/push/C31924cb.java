package com.xiaomi.push;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.cb */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31924cb {

    /* renamed from: a */
    private int f122119a;

    /* renamed from: a */
    private long f122120a;

    /* renamed from: a */
    private String f122121a;

    /* renamed from: b */
    private long f122122b;

    /* renamed from: c */
    private long f122123c;

    public C31924cb() {
        this(0, 0L, 0L, null);
    }

    /* renamed from: a */
    public int m128909a() {
        return this.f122119a;
    }

    public C31924cb(int i11, long j11, long j12, Exception exc) {
        this.f122119a = i11;
        this.f122120a = j11;
        this.f122123c = j12;
        this.f122122b = System.currentTimeMillis();
        if (exc != null) {
            this.f122121a = exc.getClass().getSimpleName();
        }
    }

    /* renamed from: a */
    public JSONObject m128911a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cost", this.f122120a);
        jSONObject.put("size", this.f122123c);
        jSONObject.put("ts", this.f122122b);
        jSONObject.put("wt", this.f122119a);
        jSONObject.put("expt", this.f122121a);
        return jSONObject;
    }

    /* renamed from: a */
    public C31924cb m128910a(JSONObject jSONObject) {
        this.f122120a = jSONObject.getLong("cost");
        this.f122123c = jSONObject.getLong("size");
        this.f122122b = jSONObject.getLong("ts");
        this.f122119a = jSONObject.getInt("wt");
        this.f122121a = jSONObject.optString("expt");
        return this;
    }
}
