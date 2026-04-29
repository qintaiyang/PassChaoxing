package com.cmic.gen.sdk.p273c.p275b;

import com.taobao.accs.common.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.c.b.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25228i extends AbstractC25220a {

    /* renamed from: B */
    protected String f95853B = "";

    /* renamed from: C */
    protected String f95854C = "";

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: a_ */
    public String mo103065a_(String str) {
        return this.f95797b + this.f95798c + this.f95799d + this.f95800e + this.f95801f + this.f95802g + this.f95803h + this.f95804i + this.f95805j + this.f95808m + this.f95809n + str + this.f95810o + this.f95812q + this.f95813r + this.f95814s + this.f95815t + this.f95816u + this.f95817v + this.f95853B + this.f95854C + this.f95818w + this.f95819x + "0";
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: b */
    public JSONObject mo103066b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ver", this.f95796a);
            jSONObject.put("sdkver", this.f95797b);
            jSONObject.put("targetVersion", "0");
            jSONObject.put("appid", this.f95798c);
            jSONObject.put(Constants.KEY_IMSI, this.f95799d);
            jSONObject.put("operatortype", this.f95800e);
            jSONObject.put("networktype", this.f95801f);
            jSONObject.put("mobilebrand", this.f95802g);
            jSONObject.put("mobilemodel", this.f95803h);
            jSONObject.put("mobilesystem", this.f95804i);
            jSONObject.put("clienttype", this.f95805j);
            jSONObject.put("interfacever", this.f95806k);
            jSONObject.put("expandparams", this.f95807l);
            jSONObject.put("msgid", this.f95808m);
            jSONObject.put("timestamp", this.f95809n);
            jSONObject.put("subimsi", this.f95810o);
            jSONObject.put("sign", this.f95811p);
            jSONObject.put("apppackage", this.f95812q);
            jSONObject.put("appsign", this.f95813r);
            jSONObject.put("ipv4_list", this.f95814s);
            jSONObject.put("ipv6_list", this.f95815t);
            jSONObject.put("sdkType", this.f95816u);
            jSONObject.put("tempPDR", this.f95817v);
            jSONObject.put("scrip", this.f95853B);
            jSONObject.put("userCapaid", this.f95854C);
            jSONObject.put("funcType", this.f95818w);
            jSONObject.put("socketip", this.f95819x);
            jSONObject.put("riskControlInfo", this.f95795A);
            jSONObject.put("simOperator", this.f95821z);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25220a
    /* renamed from: a */
    public void mo103041a(String str) {
        this.f95817v = m103061t(str);
    }

    public String toString() {
        return mo103066b().toString();
    }

    /* renamed from: y */
    public void m103103y(String str) {
        this.f95853B = m103061t(str);
    }

    /* renamed from: z */
    public void m103104z(String str) {
        this.f95854C = m103061t(str);
    }
}
