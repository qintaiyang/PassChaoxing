package cn.fly.verify.datatype;

import cn.fly.verify.C3118v;
import java.util.HashMap;
import org.json.JSONObject;
import p284n2.C6276i;

/* renamed from: cn.fly.verify.datatype.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3060d extends C3062f {

    /* renamed from: a */
    private int f4827a;

    /* renamed from: b */
    private a f4828b;

    /* renamed from: cn.fly.verify.datatype.d$a */
    public class a extends C3059c {

        /* renamed from: b */
        private String f4830b;

        /* renamed from: c */
        private String f4831c;

        /* renamed from: d */
        private String f4832d;

        /* renamed from: e */
        private String f4833e;

        /* renamed from: f */
        private String f4834f;

        /* renamed from: g */
        private int f4835g;

        private a() {
        }
    }

    private C3060d() {
        this.f4827a = -1;
    }

    public C3060d(int i9, JSONObject jSONObject) {
        this.f4827a = i9;
        a aVar = new a();
        this.f4828b = aVar;
        if (jSONObject != null) {
            aVar.f4830b = jSONObject.optString("resultCode");
            this.f4828b.f4831c = jSONObject.optString("authType");
            this.f4828b.f4832d = jSONObject.optString("authTypeDes");
            this.f4828b.f4834f = jSONObject.optString("token");
            this.f4828b.f4833e = jSONObject.optString("openId");
            this.f4828b.f4835g = jSONObject.optInt("SDKRequestCode");
        }
        try {
            super.m5515a(Integer.parseInt(this.f4828b.f4830b));
        } catch (Throwable th) {
            C3118v.m5858a(th, "LoginCmccToken Parse resultCode error");
        }
        super.m5518a("103000".equals(this.f4828b.f4830b));
        super.m5521b(this.f4828b.f4834f);
        super.m5523c(this.f4828b.f4833e);
        HashMap map = new HashMap();
        map.put(C6276i.f19320c, Integer.valueOf(i9));
        map.put("jsonObject", jSONObject);
        super.m5517a(new JSONObject(map).toString());
    }
}
