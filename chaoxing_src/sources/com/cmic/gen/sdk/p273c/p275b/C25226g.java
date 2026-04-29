package com.cmic.gen.sdk.p273c.p275b;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.c.b.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25226g extends AbstractC25227h {

    /* renamed from: a */
    private b f95845a;

    /* renamed from: b */
    private a f95846b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.cmic.gen.sdk.c.b.g$a */
    public static class a {

        /* renamed from: a */
        private JSONObject f95847a;

        /* renamed from: a */
        public JSONObject m103090a() {
            return this.f95847a;
        }

        /* renamed from: a */
        public void m103091a(JSONObject jSONObject) {
            this.f95847a = jSONObject;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.cmic.gen.sdk.c.b.g$b */
    public static class b extends AbstractC25227h {

        /* renamed from: a */
        private String f95848a;

        /* renamed from: b */
        private String f95849b;

        /* renamed from: c */
        private String f95850c;

        /* renamed from: d */
        private String f95851d;

        /* renamed from: e */
        private String f95852e;

        @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
        /* renamed from: b */
        public JSONObject mo103066b() {
            return null;
        }

        /* renamed from: c */
        public String m103094c() {
            return this.f95852e;
        }

        /* renamed from: d */
        public String m103096d() {
            return this.f95848a;
        }

        /* renamed from: e */
        public String m103098e() {
            return this.f95849b;
        }

        /* renamed from: f */
        public String m103100f() {
            return this.f95850c;
        }

        @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
        /* renamed from: a */
        public String mo103040a() {
            return this.f95851d;
        }

        @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
        /* renamed from: a_ */
        public String mo103065a_(String str) {
            return this.f95852e + this.f95851d + this.f95850c + this.f95849b + "@Fdiwmxy7CBDDQNUI";
        }

        /* renamed from: b */
        public void m103093b(String str) {
            this.f95852e = str;
        }

        /* renamed from: c */
        public void m103095c(String str) {
            this.f95851d = str;
        }

        /* renamed from: d */
        public void m103097d(String str) {
            this.f95848a = str;
        }

        /* renamed from: e */
        public void m103099e(String str) {
            this.f95849b = str;
        }

        /* renamed from: f */
        public void m103101f(String str) {
            this.f95850c = str;
        }
    }

    /* renamed from: a */
    public void m103089a(b bVar) {
        this.f95845a = bVar;
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: a_ */
    public String mo103065a_(String str) {
        return null;
    }

    /* renamed from: a */
    public void m103088a(a aVar) {
        this.f95846b = aVar;
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: b */
    public JSONObject mo103066b() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject2.put("sign", this.f95845a.m103096d());
            jSONObject2.put("msgid", this.f95845a.m103098e());
            jSONObject2.put("systemtime", this.f95845a.m103100f());
            jSONObject2.put("appid", this.f95845a.mo103040a());
            jSONObject2.put("version", this.f95845a.m103094c());
            jSONObject.put("header", jSONObject2);
            jSONObject3.put("log", this.f95846b.m103090a());
            jSONObject.put("body", jSONObject3);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: a */
    public String mo103040a() {
        return this.f95845a.f95851d;
    }
}
