package com.baidu.mshield.p181x6.p184d;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p155b.p156a.AbstractC5030c;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p159d.C5037a;
import com.baidu.mshield.p155b.p159d.C5039c;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p186f.C5125f;
import com.baidu.mshield.p181x6.p186f.C5127h;
import com.baidu.mshield.utility.C5066c;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5110a extends C5037a {

    /* renamed from: c */
    public C5111b f14485c;

    /* renamed from: a */
    public String m15888a(String str) {
        C5106b c5106b;
        String strM15979a;
        String strM15895c;
        try {
            c5106b = new C5106b(this.f14275b);
            try {
                try {
                    strM15979a = C5127h.m15979a(16);
                    strM15895c = this.f14485c.m15895c(strM15979a);
                } catch (Throwable th2) {
                    C5125f.m15966b(th2);
                    return "";
                }
            } catch (C5039c unused) {
                C5036a.m15289a("getCheckZipResponse:NetworkErrorWrongResponseCodeException");
                if (c5106b.m15765F() == 0) {
                    c5106b.m15796d(-3);
                }
                return "";
            } catch (InterruptedException e11) {
                c5106b.m15828m(0);
                C5125f.m15966b(e11);
                return "";
            }
        } catch (Throwable th3) {
            C5125f.m15966b(th3);
        }
        if (TextUtils.isEmpty(strM15895c)) {
            return "";
        }
        String strM15294a = m15294a(strM15895c, C5127h.m15981b(AbstractC5030c.m15266a(str.getBytes()), strM15979a.getBytes()));
        C5036a.m15289a("getCheckZipResponse:" + strM15294a);
        if (TextUtils.isEmpty(strM15294a)) {
            return "";
        }
        c5106b.m15820j("");
        c5106b.m15778a(0);
        c5106b.m15849w("");
        c5106b.m15816i(0);
        c5106b.m15851x("");
        c5106b.m15828m(1);
        try {
            JSONObject jSONObject = new JSONObject(strM15294a);
            String string = jSONObject.getString("data");
            C5036a.m15289a("dataStr:" + string);
            String string2 = jSONObject.getString("skey");
            if (string != null && string2 != null) {
                String str2 = new String(C5127h.m15980a(Base64.decode(string, 0), C5127h.m15982c(Base64.decode(string2.getBytes(), 0), C5048e.m15340a(C5066c.m15536b(this.f14275b)).getBytes())));
                C5036a.m15289a("dataDecrypt:" + str2);
                return str2;
            }
            return "";
        } catch (Throwable th4) {
            C5125f.m15966b(th4);
            if (c5106b.m15765F() == 0) {
                c5106b.m15796d(-3);
            }
            return "";
        }
    }

    /* renamed from: b */
    public String m15889b(String str) {
        String strM15979a;
        String strM15893a;
        try {
            try {
                strM15979a = C5127h.m15979a(16);
                strM15893a = this.f14485c.m15893a(strM15979a);
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
                return "";
            }
        } catch (Throwable th3) {
            C5125f.m15966b(th3);
        }
        if (TextUtils.isEmpty(strM15893a)) {
            return "";
        }
        String strM15294a = m15294a(strM15893a, C5127h.m15981b(AbstractC5030c.m15266a(str.getBytes()), strM15979a.getBytes()));
        C5036a.m15289a("getBdid:" + strM15294a);
        if (TextUtils.isEmpty(strM15294a)) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(strM15294a);
            String string = jSONObject.getString("data");
            C5036a.m15289a("dataStr:" + string);
            String string2 = jSONObject.getString("skey");
            if (string != null && string2 != null) {
                String str2 = new String(C5127h.m15980a(Base64.decode(string, 0), C5127h.m15982c(Base64.decode(string2.getBytes(), 0), C5048e.m15340a(C5066c.m15536b(this.f14275b)).getBytes())));
                C5036a.m15289a("dataDecrypt:" + str2);
                return str2;
            }
            return "";
        } catch (Throwable th4) {
            C5125f.m15966b(th4);
            return "";
        }
    }

    /* renamed from: c */
    public String m15890c(String str) {
        String strM15294a;
        String strM15979a;
        String strM15894b;
        try {
            try {
                strM15979a = C5127h.m15979a(16);
                strM15894b = this.f14485c.m15894b(strM15979a);
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
                strM15294a = "";
            }
            if (TextUtils.isEmpty(strM15894b)) {
                return "";
            }
            byte[] bArrM15981b = C5127h.m15981b(AbstractC5030c.m15266a(str.getBytes()), strM15979a.getBytes());
            C5036a.m15289a("getCharacter:" + strM15894b);
            strM15294a = m15294a(strM15894b, bArrM15981b);
            C5036a.m15289a("getCharacter resp:" + strM15294a);
            if (TextUtils.isEmpty(strM15294a)) {
                return "";
            }
            try {
                JSONObject jSONObject = new JSONObject(strM15294a);
                String strOptString = jSONObject.optString("skey");
                String str2 = new String(C5127h.m15980a(Base64.decode(jSONObject.optString("data").getBytes(), 0), C5127h.m15982c(Base64.decode(strOptString.getBytes(), 0), C5048e.m15340a(C5066c.m15536b(this.f14275b)).getBytes())));
                if (TextUtils.isEmpty(str2)) {
                    return "";
                }
                C5036a.m15289a("getCharacter sdata:" + str2);
                return str2;
            } catch (Throwable th3) {
                C5125f.m15966b(th3);
                return "";
            }
        } catch (Throwable th4) {
            C5125f.m15966b(th4);
            return "";
        }
    }

    public C5110a(Context context, Handler handler) {
        super(context, handler);
        this.f14275b = context;
        this.f14485c = C5111b.m15891a(context);
    }
}
