package com.chaoxing.mobile.webapp.jsprotocal.security;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.securitylib.napi.SecurityLib;
import com.fanzhou.p295ui.WebClient;
import es.C32885c;
import es.InterfaceC32884b;
import es.InterfaceC32897o;
import ie.C33960f;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;
import p517di.C32595c;
import p517di.C32599g;
import p678j9.C35095f;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_FORM_SIGN")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.security.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23205b extends AbstractC22898a {

    /* renamed from: k */
    public static InterfaceC32884b f85611k;

    /* renamed from: l */
    public static InterfaceC32897o f85612l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.security.b$a */
    public class a implements Callback {
        public a() {
        }

        @Override // okhttp3.Callback
        public void onFailure(@NonNull Call call, @NonNull IOException e11) {
        }

        @Override // okhttp3.Callback
        public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
        }
    }

    /* renamed from: H */
    public final void m93024H(String value, String url) {
        C35095f.m139230l("https://mooc1-api.chaoxing.com/mooc_3e25960a79dbc.txt").m139277n().enqueue(new a());
    }

    /* renamed from: I */
    public void m93025I(String value, int result) {
        SslResult sslResult = new SslResult();
        sslResult.setRealStatus(result);
        m93026J(value, sslResult);
    }

    /* renamed from: J */
    public void m93026J(String value, SslResult result) {
        String strOptString;
        try {
            strOptString = new JSONObject(value).optString("typeFlag");
        } catch (Exception e11) {
            e11.printStackTrace();
            strOptString = null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("typeFlag", strOptString);
            jSONObject.put("signToken", "");
            jSONObject.put("checkCount", result.getCheckCount());
            jSONObject.put("result", result.getRealStatus());
            if (!TextUtils.isEmpty(result.getExtra())) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", result.getExtra());
                jSONObject.put("extraInfo", jSONObject2);
            }
            String string = jSONObject.toString();
            Log.d("WebSignHelper", "sign error json :" + string);
            m91916q(string);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: K */
    public final void m93027K(String value, SslResult result) {
        try {
            JSONObject jSONObject = new JSONObject(value);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            String strOptString = jSONObject.optString("typeFlag");
            if (jSONObjectOptJSONObject != null) {
                String strWebRequestSign = SecurityLib.webRequestSign(jSONObjectOptJSONObject.toString());
                if (TextUtils.isEmpty(strWebRequestSign)) {
                    return;
                }
                C6335d.m22919d().mo22952m("signToken:" + strWebRequestSign);
                JSONObject jSONObject2 = new JSONObject();
                try {
                    HashMap map = new HashMap();
                    map.put("paramToken", strWebRequestSign);
                    Iterator itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String str = (String) itKeys.next();
                        map.put(str, jSONObjectOptJSONObject.optString(str));
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strM133700b = C32885c.m133699a().m133700b(f85611k, f85612l, Long.toString(jCurrentTimeMillis), map);
                    C6335d.m22919d().mo22952m("resultToken:" + strM133700b);
                    jSONObject2.put("cxcid", f85611k.get());
                    jSONObject2.put("paramToken", strWebRequestSign);
                    jSONObject2.put("cxtime", Long.toString(jCurrentTimeMillis));
                    jSONObject2.put("signToken", strM133700b);
                    jSONObject2.put("typeFlag", strOptString);
                    jSONObject2.put("checkCount", result.getCheckCount());
                    jSONObject2.put("result", result.getRealStatus());
                    if (!TextUtils.isEmpty(result.getExtra())) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("code", result.getExtra());
                        jSONObject2.put("extraInfo", jSONObject3);
                    }
                } catch (JSONException e11) {
                    Log.d("WebSignHelper", "signToken json error:" + e11.getMessage());
                }
                Log.d("WebSignHelper", "sign json :" + jSONObject2.toString());
                m91916q(jSONObject2.toString());
            }
        } catch (JSONException e12) {
            Log.d("WebSignHelper", "json error:" + e12.getMessage());
            m93025I(value, 2);
        }
    }

    public C23205b(Activity activity, WebClient webClient) {
        super(activity, webClient);
        f85611k = C32595c.m132529a();
        f85612l = C32599g.m132533a();
    }

    /* renamed from: G */
    public static /* synthetic */ void m93023G(C23205b c23205b, String str, SslResult sslResult) {
        c23205b.getClass();
        Log.d("WebSignHelper", " checkHttpsCert result = " + C40262a.m163454g(sslResult));
        if (sslResult.getRealStatus() == 1) {
            c23205b.m93027K(str, sslResult);
        } else {
            c23205b.m93026J(str, sslResult);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        C23209f.m93051v().m93060z();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(final String value) {
        if (C33960f.m137127c(value)) {
            m93025I(value, 2);
            return;
        }
        String url = this.f84533d.m106541k().getUrl();
        m93024H(value, url);
        if (C23209f.m93052x(url) && !TextUtils.isEmpty(url) && url.startsWith("https://")) {
            C23209f.m93051v().m93056t(m91910k(), url).observe(m91910k(), new Observer() { // from class: com.chaoxing.mobile.webapp.jsprotocal.security.a
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C23205b.m93023G(this.f85609a, value, (SslResult) obj);
                }
            });
        } else {
            m93025I(value, 3);
        }
    }
}
