package cn.fly.verify.datatype;

import cn.fly.verify.C3118v;
import org.json.JSONException;
import org.json.JSONObject;
import p234i2.AbstractC6021e;
import p284n2.C6276i;

/* renamed from: cn.fly.verify.datatype.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3061e extends C3062f {

    /* renamed from: a */
    private int f4836a;

    /* renamed from: b */
    private String f4837b;

    /* renamed from: c */
    private a f4838c;

    /* renamed from: cn.fly.verify.datatype.e$a */
    public class a extends C3059c {

        /* renamed from: b */
        private String f4840b;

        /* renamed from: c */
        private long f4841c;

        /* renamed from: d */
        private String f4842d;

        /* renamed from: e */
        private String f4843e;

        private a() {
        }
    }

    private C3061e() {
        this.f4836a = -1;
    }

    public C3061e(String str) {
        super(str);
        this.f4836a = -1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f4836a = jSONObject.optInt(C6276i.f19320c);
            this.f4837b = jSONObject.optString("msg");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AbstractC6021e.f18737m);
            if (jSONObjectOptJSONObject != null) {
                a aVar = new a();
                this.f4838c = aVar;
                aVar.f4840b = jSONObjectOptJSONObject.optString("accessCode");
                this.f4838c.f4841c = jSONObjectOptJSONObject.optLong("expiredTime");
                this.f4838c.f4842d = jSONObjectOptJSONObject.optString("expiredTime");
                this.f4838c.f4843e = jSONObjectOptJSONObject.optString("authCode");
            }
        } catch (JSONException e10) {
            C3118v.m5858a(e10, "LoginCtccToken Parse JSONObject failed.");
            this.f4838c = new a();
        }
        super.m5515a(this.f4836a);
        super.m5518a(this.f4836a == 0);
        if (this.f4838c != null) {
            super.m5521b(this.f4838c.f4840b + ":" + this.f4838c.f4843e);
            super.m5516a(this.f4838c.f4841c);
        }
    }
}
