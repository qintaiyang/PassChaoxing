package com.baidu.xclient.gdid.p171g;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p122b.p124b.C4509a;
import com.baidu.mshield.p122b.p126d.C4511a;
import com.baidu.mshield.p122b.p128f.C4521d;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.xclient.gdid.C4851e;
import com.baidu.xclient.gdid.p173j.C4860d;
import java.net.URLEncoder;
import org.json.JSONObject;
import p234i2.AbstractC6021e;

/* renamed from: com.baidu.xclient.gdid.g.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4853a extends C4511a {

    /* renamed from: c */
    public C4854b f13754c;

    /* renamed from: a */
    public String m13809a(String str, String str2, boolean z9) {
        String strM13815a;
        String strOptString = "";
        try {
            byte[] bArrM13851a = C4860d.m13851a();
            try {
                strM13815a = this.f13754c.m13815a(str, URLEncoder.encode(Base64.encodeToString(C4521d.m12056d(bArrM13851a, C4522e.m12059a(C4509a.m12004a(this.f12548b)).getBytes()), 0)));
            } catch (Throwable th) {
                C4860d.m13849a(th);
                strM13815a = "";
            }
            if (TextUtils.isEmpty(strM13815a)) {
                return null;
            }
            try {
                String strM12013a = m12013a(strM13815a, this.f13754c.m13817a(bArrM13851a, str2));
                if (TextUtils.isEmpty(strM12013a)) {
                    return null;
                }
                if (!z9) {
                    return strM12013a;
                }
                try {
                    JSONObject jSONObject = new JSONObject(strM12013a);
                    jSONObject.optString("request_id");
                    String strOptString2 = jSONObject.optString("skey");
                    strOptString = jSONObject.optString(AbstractC6021e.f18737m);
                    return new String(C4521d.m12053a(Base64.decode(strOptString.getBytes(), 0), C4521d.m12055c(Base64.decode(strOptString2.getBytes(), 0), C4522e.m12059a(C4509a.m12004a(this.f12548b)).getBytes())));
                } catch (Throwable th2) {
                    C4860d.m13849a(th2);
                    return strOptString;
                }
            } catch (Throwable th3) {
                C4860d.m13849a(th3);
                return null;
            }
        } catch (Throwable th4) {
            C4860d.m13849a(th4);
            return null;
        }
    }

    /* renamed from: a */
    public JSONObject m13810a(JSONObject jSONObject) {
        try {
            String strM13809a = m13809a("gd/2/pin/", jSONObject.toString(), true);
            if (TextUtils.isEmpty(strM13809a)) {
                return null;
            }
            return new JSONObject(strM13809a);
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return null;
        }
    }

    /* renamed from: b */
    public String m13812b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("2", C4851e.m13737e().m13788j());
            jSONObject.put("1", 2);
            return m13809a("s/3/gd/", jSONObject.toString(), true);
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return null;
        }
    }

    public C4853a(Context context, Handler handler) {
        super(context, handler);
        this.f12548b = context;
        this.f13754c = C4854b.m13813a(context);
    }

    /* renamed from: a */
    public boolean m13811a(String str) {
        try {
            String strM13809a = m13809a("f/2/ejc/", str, false);
            if (TextUtils.isEmpty(strM13809a)) {
                return false;
            }
            try {
                return !new JSONObject(strM13809a).has("err_code");
            } catch (Throwable th) {
                C4860d.m13849a(th);
                return false;
            }
        } catch (Throwable th2) {
            C4860d.m13849a(th2);
            return false;
        }
    }
}
