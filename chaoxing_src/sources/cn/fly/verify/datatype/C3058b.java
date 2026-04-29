package cn.fly.verify.datatype;

import android.text.TextUtils;
import cn.fly.verify.C3040a;
import cn.fly.verify.C3118v;
import org.json.JSONException;
import org.json.JSONObject;
import p234i2.AbstractC6021e;
import p284n2.C6276i;

/* renamed from: cn.fly.verify.datatype.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3058b extends C3040a {

    /* renamed from: a */
    private int f4819a;

    /* renamed from: b */
    private String f4820b;

    /* renamed from: c */
    private a f4821c;

    /* renamed from: cn.fly.verify.datatype.b$a */
    public class a extends C3059c {

        /* renamed from: b */
        private String f4823b;

        /* renamed from: c */
        private String f4824c;

        /* renamed from: d */
        private long f4825d;

        /* renamed from: e */
        private String f4826e;

        private a() {
        }
    }

    private C3058b() {
        this.f4819a = -1;
    }

    public C3058b(String str) {
        super(str);
        this.f4819a = -1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f4819a = jSONObject.optInt(C6276i.f19320c);
            this.f4820b = jSONObject.optString("msg");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AbstractC6021e.f18737m);
            if (jSONObjectOptJSONObject != null) {
                a aVar = new a();
                this.f4821c = aVar;
                aVar.f4823b = jSONObjectOptJSONObject.optString("accessCode");
                this.f4821c.f4824c = jSONObjectOptJSONObject.optString("operatorType");
                this.f4821c.f4825d = jSONObjectOptJSONObject.optLong("expiredTime");
                if (jSONObjectOptJSONObject.has("number")) {
                    this.f4821c.f4826e = jSONObjectOptJSONObject.optString("number");
                    m5080d(this.f4821c.f4826e);
                }
            }
        } catch (JSONException e10) {
            C3118v.m5858a(e10, "AccessCodeCtcc Parse JSONObject failed.");
            this.f4821c = new a();
        }
        m5074a(this.f4819a == 0);
        a aVar2 = this.f4821c;
        if (aVar2 != null) {
            m5077c(aVar2.f4823b);
            m5072a(this.f4821c.f4825d);
            if (TextUtils.isEmpty(this.f4821c.f4826e)) {
                return;
            }
            m5080d(this.f4821c.f4826e);
        }
    }

    /* renamed from: i */
    public int m5491i() {
        return this.f4819a;
    }
}
