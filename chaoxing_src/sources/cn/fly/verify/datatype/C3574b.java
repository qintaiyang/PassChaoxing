package cn.fly.verify.datatype;

import android.text.TextUtils;
import cn.fly.verify.C3556a;
import cn.fly.verify.C3634v;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.fly.verify.datatype.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3574b extends C3556a {

    /* renamed from: a */
    private int f6526a;

    /* renamed from: b */
    private String f6527b;

    /* renamed from: c */
    private a f6528c;

    /* renamed from: cn.fly.verify.datatype.b$a */
    public class a extends C3575c {

        /* renamed from: b */
        private String f6530b;

        /* renamed from: c */
        private String f6531c;

        /* renamed from: d */
        private long f6532d;

        /* renamed from: e */
        private String f6533e;

        private a() {
        }
    }

    private C3574b() {
        this.f6526a = -1;
    }

    public C3574b(String str) {
        super(str);
        this.f6526a = -1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f6526a = jSONObject.optInt("result");
            this.f6527b = jSONObject.optString("msg");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                a aVar = new a();
                this.f6528c = aVar;
                aVar.f6530b = jSONObjectOptJSONObject.optString("accessCode");
                this.f6528c.f6531c = jSONObjectOptJSONObject.optString("operatorType");
                this.f6528c.f6532d = jSONObjectOptJSONObject.optLong("expiredTime");
                if (jSONObjectOptJSONObject.has(OPPOHomeBader.f139275e)) {
                    this.f6528c.f6533e = jSONObjectOptJSONObject.optString(OPPOHomeBader.f139275e);
                    m8371d(this.f6528c.f6533e);
                }
            }
        } catch (JSONException e11) {
            C3634v.m9149a(e11, "AccessCodeCtcc Parse JSONObject failed.");
            this.f6528c = new a();
        }
        m8365a(this.f6526a == 0);
        a aVar2 = this.f6528c;
        if (aVar2 != null) {
            m8368c(aVar2.f6530b);
            m8363a(this.f6528c.f6532d);
            if (TextUtils.isEmpty(this.f6528c.f6533e)) {
                return;
            }
            m8371d(this.f6528c.f6533e);
        }
    }

    /* renamed from: i */
    public int m8782i() {
        return this.f6526a;
    }
}
