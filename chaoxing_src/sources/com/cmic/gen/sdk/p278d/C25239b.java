package com.cmic.gen.sdk.p278d;

import android.text.TextUtils;
import com.cmic.gen.sdk.auth.C25209c;
import com.cmic.gen.sdk.p273c.p275b.AbstractC25227h;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p994uo.C40550a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25239b extends AbstractC25227h {

    /* renamed from: A */
    private String f95889A;

    /* renamed from: o */
    private JSONArray f95904o;

    /* renamed from: x */
    private String f95913x;

    /* renamed from: y */
    private String f95914y;

    /* renamed from: z */
    private String f95915z;

    /* renamed from: b */
    private String f95891b = null;

    /* renamed from: c */
    private String f95892c = null;

    /* renamed from: d */
    private String f95893d = null;

    /* renamed from: e */
    private String f95894e = null;

    /* renamed from: f */
    private String f95895f = null;

    /* renamed from: g */
    private String f95896g = null;

    /* renamed from: h */
    private String f95897h = null;

    /* renamed from: i */
    private String f95898i = null;

    /* renamed from: j */
    private String f95899j = null;

    /* renamed from: k */
    private String f95900k = "";

    /* renamed from: l */
    private String f95901l = null;

    /* renamed from: m */
    private String f95902m = null;

    /* renamed from: n */
    private String f95903n = null;

    /* renamed from: p */
    private String f95905p = null;

    /* renamed from: q */
    private String f95906q = null;

    /* renamed from: r */
    private String f95907r = null;

    /* renamed from: s */
    private String f95908s = null;

    /* renamed from: t */
    private String f95909t = null;

    /* renamed from: u */
    private String f95910u = null;

    /* renamed from: v */
    private String f95911v = null;

    /* renamed from: w */
    private String f95912w = null;

    /* renamed from: a */
    public CopyOnWriteArrayList<Throwable> f95890a = new CopyOnWriteArrayList<>();

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: a */
    public String mo103040a() {
        return null;
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: a_ */
    public String mo103065a_(String str) {
        return null;
    }

    /* renamed from: b */
    public void m103144b(String str) {
        this.f95891b = str;
    }

    /* renamed from: A */
    public void m103142A(String str) {
        this.f95889A = str;
    }

    /* renamed from: a */
    public void mo103143a(JSONArray jSONArray) {
        this.f95904o = jSONArray;
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: b */
    public JSONObject mo103066b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", this.f95891b);
            jSONObject.put("traceId", this.f95892c);
            jSONObject.put("appName", this.f95893d);
            jSONObject.put("appVersion", this.f95894e);
            jSONObject.put("sdkVersion", C25209c.SDK_VERSION);
            jSONObject.put("clientType", "android");
            jSONObject.put("timeOut", this.f95895f);
            jSONObject.put("requestTime", this.f95896g);
            jSONObject.put("responseTime", this.f95897h);
            jSONObject.put("elapsedTime", this.f95898i);
            jSONObject.put("requestType", this.f95899j);
            jSONObject.put("interfaceType", this.f95900k);
            jSONObject.put("interfaceCode", this.f95901l);
            jSONObject.put("interfaceElasped", this.f95902m);
            jSONObject.put(C40550a.f147934l, this.f95903n);
            jSONObject.put("exceptionStackTrace", this.f95904o);
            jSONObject.put("operatorType", this.f95905p);
            jSONObject.put("networkType", this.f95906q);
            jSONObject.put("brand", this.f95907r);
            jSONObject.put("reqDevice", this.f95908s);
            jSONObject.put("reqSystem", this.f95909t);
            jSONObject.put("simCardNum", this.f95910u);
            jSONObject.put("imsiState", this.f95911v);
            jSONObject.put(AbstractC30272b.JSON_ERRORCODE, this.f95912w);
            jSONObject.put("AID", this.f95913x);
            jSONObject.put("sysOperType", this.f95914y);
            jSONObject.put("scripType", this.f95915z);
            if (TextUtils.isEmpty(this.f95889A)) {
                return jSONObject;
            }
            jSONObject.put("networkTypeByAPI", this.f95889A);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: c */
    public void m103145c(String str) {
        this.f95911v = str;
    }

    /* renamed from: d */
    public void m103146d(String str) {
        this.f95912w = str;
    }

    /* renamed from: e */
    public void m103147e(String str) {
        this.f95907r = str;
    }

    /* renamed from: f */
    public void m103148f(String str) {
        this.f95902m = str;
    }

    /* renamed from: g */
    public void m103149g(String str) {
        this.f95901l = str;
    }

    /* renamed from: h */
    public void m103150h(String str) {
        this.f95900k = str;
    }

    /* renamed from: i */
    public void m103151i(String str) {
        this.f95893d = str;
    }

    /* renamed from: j */
    public void m103152j(String str) {
        this.f95894e = str;
    }

    /* renamed from: k */
    public void m103153k(String str) {
        this.f95895f = str;
    }

    /* renamed from: l */
    public void m103154l(String str) {
        this.f95898i = str;
    }

    /* renamed from: m */
    public void m103155m(String str) {
        this.f95910u = str;
    }

    /* renamed from: n */
    public void m103156n(String str) {
        this.f95905p = str;
    }

    /* renamed from: o */
    public void m103157o(String str) {
        this.f95908s = str;
    }

    /* renamed from: p */
    public void m103158p(String str) {
        this.f95909t = str;
    }

    /* renamed from: q */
    public void m103159q(String str) {
        this.f95903n = str;
    }

    /* renamed from: r */
    public void m103160r(String str) {
        this.f95892c = str;
    }

    /* renamed from: s */
    public void m103161s(String str) {
        this.f95896g = str;
    }

    /* renamed from: t */
    public void m103162t(String str) {
        this.f95897h = str;
    }

    /* renamed from: u */
    public void m103163u(String str) {
        this.f95899j = str;
    }

    /* renamed from: v */
    public void m103164v(String str) {
        this.f95906q = str;
    }

    /* renamed from: w */
    public void m103165w(String str) {
        this.f95913x = str;
    }

    /* renamed from: y */
    public void m103166y(String str) {
        this.f95914y = str;
    }

    /* renamed from: z */
    public void m103167z(String str) {
        this.f95915z = str;
    }
}
