package com.tencent.open.web.security;

import android.view.View;
import android.webkit.WebView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.tencent.open.C30388b;
import com.tencent.open.log.SLog;
import com.tencent.open.p452c.C30401d;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.tencent.open.web.security.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30432c extends C30388b.a {

    /* renamed from: d */
    private String f115840d;

    @Override // com.tencent.open.C30388b.a
    /* renamed from: a */
    public void mo123055a(Object obj) {
        SLog.m123122v("openSDK_LOG.SecureJsListener", "-->onComplete, result: " + obj);
    }

    /* renamed from: b */
    private void m123333b(String str) {
        WebView webView = this.f115668a.get();
        if (webView != null) {
            StringBuffer stringBuffer = new StringBuffer("javascript:");
            stringBuffer.append("if(!!");
            stringBuffer.append(this.f115840d);
            stringBuffer.append("){");
            stringBuffer.append(this.f115840d);
            stringBuffer.append("(");
            stringBuffer.append(str);
            stringBuffer.append(")}");
            String string = stringBuffer.toString();
            SLog.m123122v("openSDK_LOG.SecureJsListener", "-->callback, callback: " + string);
            NBSWebLoadInstrument.loadUrl((View) webView, string);
        }
    }

    @Override // com.tencent.open.C30388b.a
    /* renamed from: a */
    public void mo123054a() {
        SLog.m123114d("openSDK_LOG.SecureJsListener", "-->onNoMatchMethod...");
    }

    public C30432c(WebView webView, long j11, String str, String str2) {
        super(webView, j11, str);
        this.f115840d = str2;
    }

    @Override // com.tencent.open.C30388b.a
    /* renamed from: a */
    public void mo123056a(String str) {
        SLog.m123122v("openSDK_LOG.SecureJsListener", "-->onCustomCallback, js: " + str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", !C30401d.f115712a ? -4 : 0);
            jSONObject.put("sn", this.f115669b);
            jSONObject.put("data", str);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        m123333b(jSONObject.toString());
    }
}
