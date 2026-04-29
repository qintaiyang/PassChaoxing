package cn.fly.verify.datatype;

import cn.fly.verify.C3634v;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.fly.verify.datatype.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3577e extends C3578f {

    /* renamed from: a */
    private int f6543a;

    /* renamed from: b */
    private String f6544b;

    /* renamed from: c */
    private a f6545c;

    /* renamed from: cn.fly.verify.datatype.e$a */
    public class a extends C3575c {

        /* renamed from: b */
        private String f6547b;

        /* renamed from: c */
        private long f6548c;

        /* renamed from: d */
        private String f6549d;

        /* renamed from: e */
        private String f6550e;

        private a() {
        }
    }

    private C3577e() {
        this.f6543a = -1;
    }

    public C3577e(String str) {
        super(str);
        this.f6543a = -1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f6543a = jSONObject.optInt("result");
            this.f6544b = jSONObject.optString("msg");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                a aVar = new a();
                this.f6545c = aVar;
                aVar.f6547b = jSONObjectOptJSONObject.optString("accessCode");
                this.f6545c.f6548c = jSONObjectOptJSONObject.optLong("expiredTime");
                this.f6545c.f6549d = jSONObjectOptJSONObject.optString("expiredTime");
                this.f6545c.f6550e = jSONObjectOptJSONObject.optString("authCode");
            }
        } catch (JSONException e11) {
            C3634v.m9149a(e11, "LoginCtccToken Parse JSONObject failed.");
            this.f6545c = new a();
        }
        super.m8806a(this.f6543a);
        super.m8809a(this.f6543a == 0);
        if (this.f6545c != null) {
            super.m8812b(this.f6545c.f6547b + Constants.COLON_SEPARATOR + this.f6545c.f6550e);
            super.m8807a(this.f6545c.f6548c);
        }
    }
}
