package cn.fly.verify.datatype;

import cn.fly.verify.C3634v;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: cn.fly.verify.datatype.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3576d extends C3578f {

    /* renamed from: a */
    private int f6534a;

    /* renamed from: b */
    private a f6535b;

    /* renamed from: cn.fly.verify.datatype.d$a */
    public class a extends C3575c {

        /* renamed from: b */
        private String f6537b;

        /* renamed from: c */
        private String f6538c;

        /* renamed from: d */
        private String f6539d;

        /* renamed from: e */
        private String f6540e;

        /* renamed from: f */
        private String f6541f;

        /* renamed from: g */
        private int f6542g;

        private a() {
        }
    }

    private C3576d() {
        this.f6534a = -1;
    }

    public C3576d(int i11, JSONObject jSONObject) {
        this.f6534a = i11;
        a aVar = new a();
        this.f6535b = aVar;
        if (jSONObject != null) {
            aVar.f6537b = jSONObject.optString(AbstractC30272b.JSON_ERRORCODE);
            this.f6535b.f6538c = jSONObject.optString("authType");
            this.f6535b.f6539d = jSONObject.optString("authTypeDes");
            this.f6535b.f6541f = jSONObject.optString("token");
            this.f6535b.f6540e = jSONObject.optString("openId");
            this.f6535b.f6542g = jSONObject.optInt("SDKRequestCode");
        }
        try {
            super.m8806a(Integer.parseInt(this.f6535b.f6537b));
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "LoginCmccToken Parse resultCode error");
        }
        super.m8809a("103000".equals(this.f6535b.f6537b));
        super.m8812b(this.f6535b.f6541f);
        super.m8814c(this.f6535b.f6540e);
        HashMap map = new HashMap();
        map.put("result", Integer.valueOf(i11));
        map.put("jsonObject", jSONObject);
        super.m8808a(new JSONObject((Map) map).toString());
    }
}
