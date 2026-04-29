package com.baidu.xclient.gdid.p204g;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p155b.p157b.C5035a;
import com.baidu.mshield.p155b.p159d.C5037a;
import com.baidu.mshield.p155b.p161f.C5047d;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.xclient.gdid.C5377e;
import com.baidu.xclient.gdid.p206j.C5386d;
import com.rongkecloud.chat.p437db.table.ChatRequests;
import java.net.URLEncoder;
import org.json.JSONObject;

/* renamed from: com.baidu.xclient.gdid.g.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5379a extends C5037a {

    /* renamed from: c */
    public C5380b f15481c;

    /* renamed from: a */
    public String m17090a(String str, String str2, boolean z11) {
        String strM17096a;
        String strOptString = "";
        try {
            byte[] bArrM17132a = C5386d.m17132a();
            try {
                strM17096a = this.f15481c.m17096a(str, URLEncoder.encode(Base64.encodeToString(C5047d.m15337d(bArrM17132a, C5048e.m15340a(C5035a.m15285a(this.f14275b)).getBytes()), 0)));
            } catch (Throwable th2) {
                C5386d.m17130a(th2);
                strM17096a = "";
            }
            if (TextUtils.isEmpty(strM17096a)) {
                return null;
            }
            try {
                String strM15294a = m15294a(strM17096a, this.f15481c.m17098a(bArrM17132a, str2));
                if (TextUtils.isEmpty(strM15294a)) {
                    return null;
                }
                if (!z11) {
                    return strM15294a;
                }
                try {
                    JSONObject jSONObject = new JSONObject(strM15294a);
                    jSONObject.optString(ChatRequests.REQUEST_ID);
                    String strOptString2 = jSONObject.optString("skey");
                    strOptString = jSONObject.optString("data");
                    return new String(C5047d.m15334a(Base64.decode(strOptString.getBytes(), 0), C5047d.m15336c(Base64.decode(strOptString2.getBytes(), 0), C5048e.m15340a(C5035a.m15285a(this.f14275b)).getBytes())));
                } catch (Throwable th3) {
                    C5386d.m17130a(th3);
                    return strOptString;
                }
            } catch (Throwable th4) {
                C5386d.m17130a(th4);
                return null;
            }
        } catch (Throwable th5) {
            C5386d.m17130a(th5);
            return null;
        }
    }

    /* renamed from: a */
    public JSONObject m17091a(JSONObject jSONObject) {
        try {
            String strM17090a = m17090a("gd/2/pin/", jSONObject.toString(), true);
            if (TextUtils.isEmpty(strM17090a)) {
                return null;
            }
            return new JSONObject(strM17090a);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return null;
        }
    }

    /* renamed from: b */
    public String m17093b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("2", C5377e.m17018e().m17069j());
            jSONObject.put("1", 2);
            return m17090a("s/3/gd/", jSONObject.toString(), true);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return null;
        }
    }

    public C5379a(Context context, Handler handler) {
        super(context, handler);
        this.f14275b = context;
        this.f15481c = C5380b.m17094a(context);
    }

    /* renamed from: a */
    public boolean m17092a(String str) {
        try {
            String strM17090a = m17090a("f/2/ejc/", str, false);
            if (TextUtils.isEmpty(strM17090a)) {
                return false;
            }
            try {
                return !new JSONObject(strM17090a).has("err_code");
            } catch (Throwable th2) {
                C5386d.m17130a(th2);
                return false;
            }
        } catch (Throwable th3) {
            C5386d.m17130a(th3);
            return false;
        }
    }
}
