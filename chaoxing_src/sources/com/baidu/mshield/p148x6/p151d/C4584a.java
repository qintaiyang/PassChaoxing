package com.baidu.mshield.p148x6.p151d;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p122b.p123a.AbstractC4504c;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p126d.C4511a;
import com.baidu.mshield.p122b.p126d.C4513c;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p153f.C4599f;
import com.baidu.mshield.p148x6.p153f.C4601h;
import com.baidu.mshield.utility.C4540c;
import org.json.JSONObject;
import p234i2.AbstractC6021e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4584a extends C4511a {

    /* renamed from: c */
    public C4585b f12758c;

    /* renamed from: a */
    public String m12607a(String str) {
        C4580b c4580b;
        String strM12698a;
        String strM12614c;
        try {
            c4580b = new C4580b(this.f12548b);
            try {
                try {
                    strM12698a = C4601h.m12698a(16);
                    strM12614c = this.f12758c.m12614c(strM12698a);
                } catch (Throwable th) {
                    C4599f.m12685b(th);
                    return "";
                }
            } catch (C4513c unused) {
                C4510a.m12008a("getCheckZipResponse:NetworkErrorWrongResponseCodeException");
                if (c4580b.m12484F() == 0) {
                    c4580b.m12515d(-3);
                }
                return "";
            } catch (InterruptedException e10) {
                c4580b.m12547m(0);
                C4599f.m12685b(e10);
                return "";
            }
        } catch (Throwable th2) {
            C4599f.m12685b(th2);
        }
        if (TextUtils.isEmpty(strM12614c)) {
            return "";
        }
        String strM12013a = m12013a(strM12614c, C4601h.m12700b(AbstractC4504c.m11985a(str.getBytes()), strM12698a.getBytes()));
        C4510a.m12008a("getCheckZipResponse:" + strM12013a);
        if (TextUtils.isEmpty(strM12013a)) {
            return "";
        }
        c4580b.m12539j("");
        c4580b.m12497a(0);
        c4580b.m12568w("");
        c4580b.m12535i(0);
        c4580b.m12570x("");
        c4580b.m12547m(1);
        try {
            JSONObject jSONObject = new JSONObject(strM12013a);
            String string = jSONObject.getString(AbstractC6021e.f18737m);
            C4510a.m12008a("dataStr:" + string);
            String string2 = jSONObject.getString("skey");
            if (string != null && string2 != null) {
                String str2 = new String(C4601h.m12699a(Base64.decode(string, 0), C4601h.m12701c(Base64.decode(string2.getBytes(), 0), C4522e.m12059a(C4540c.m12255b(this.f12548b)).getBytes())));
                C4510a.m12008a("dataDecrypt:" + str2);
                return str2;
            }
            return "";
        } catch (Throwable th3) {
            C4599f.m12685b(th3);
            if (c4580b.m12484F() == 0) {
                c4580b.m12515d(-3);
            }
            return "";
        }
    }

    /* renamed from: b */
    public String m12608b(String str) {
        String strM12698a;
        String strM12612a;
        try {
            try {
                strM12698a = C4601h.m12698a(16);
                strM12612a = this.f12758c.m12612a(strM12698a);
            } catch (Throwable th) {
                C4599f.m12685b(th);
                return "";
            }
        } catch (Throwable th2) {
            C4599f.m12685b(th2);
        }
        if (TextUtils.isEmpty(strM12612a)) {
            return "";
        }
        String strM12013a = m12013a(strM12612a, C4601h.m12700b(AbstractC4504c.m11985a(str.getBytes()), strM12698a.getBytes()));
        C4510a.m12008a("getBdid:" + strM12013a);
        if (TextUtils.isEmpty(strM12013a)) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(strM12013a);
            String string = jSONObject.getString(AbstractC6021e.f18737m);
            C4510a.m12008a("dataStr:" + string);
            String string2 = jSONObject.getString("skey");
            if (string != null && string2 != null) {
                String str2 = new String(C4601h.m12699a(Base64.decode(string, 0), C4601h.m12701c(Base64.decode(string2.getBytes(), 0), C4522e.m12059a(C4540c.m12255b(this.f12548b)).getBytes())));
                C4510a.m12008a("dataDecrypt:" + str2);
                return str2;
            }
            return "";
        } catch (Throwable th3) {
            C4599f.m12685b(th3);
            return "";
        }
    }

    /* renamed from: c */
    public String m12609c(String str) {
        String strM12013a;
        String strM12698a;
        String strM12613b;
        try {
            try {
                strM12698a = C4601h.m12698a(16);
                strM12613b = this.f12758c.m12613b(strM12698a);
            } catch (Throwable th) {
                C4599f.m12685b(th);
                strM12013a = "";
            }
            if (TextUtils.isEmpty(strM12613b)) {
                return "";
            }
            byte[] bArrM12700b = C4601h.m12700b(AbstractC4504c.m11985a(str.getBytes()), strM12698a.getBytes());
            C4510a.m12008a("getCharacter:" + strM12613b);
            strM12013a = m12013a(strM12613b, bArrM12700b);
            C4510a.m12008a("getCharacter resp:" + strM12013a);
            if (TextUtils.isEmpty(strM12013a)) {
                return "";
            }
            try {
                JSONObject jSONObject = new JSONObject(strM12013a);
                String strOptString = jSONObject.optString("skey");
                String str2 = new String(C4601h.m12699a(Base64.decode(jSONObject.optString(AbstractC6021e.f18737m).getBytes(), 0), C4601h.m12701c(Base64.decode(strOptString.getBytes(), 0), C4522e.m12059a(C4540c.m12255b(this.f12548b)).getBytes())));
                if (TextUtils.isEmpty(str2)) {
                    return "";
                }
                C4510a.m12008a("getCharacter sdata:" + str2);
                return str2;
            } catch (Throwable th2) {
                C4599f.m12685b(th2);
                return "";
            }
        } catch (Throwable th3) {
            C4599f.m12685b(th3);
            return "";
        }
    }

    public C4584a(Context context, Handler handler) {
        super(context, handler);
        this.f12548b = context;
        this.f12758c = C4585b.m12610a(context);
    }
}
