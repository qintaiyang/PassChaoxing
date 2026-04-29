package com.cmic.gen.sdk.p273c.p275b;

import android.util.Base64;
import com.cmic.gen.sdk.p279e.C25242a;
import com.taobao.accs.common.Constants;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.c.b.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25224e extends AbstractC25227h {

    /* renamed from: a */
    private AbstractC25220a f95836a;

    /* renamed from: b */
    private byte[] f95837b;

    /* renamed from: c */
    private String f95838c;

    /* renamed from: d */
    private byte[] f95839d;

    /* renamed from: e */
    private String f95840e;

    /* renamed from: f */
    private boolean f95841f = false;

    /* renamed from: a */
    public void m103078a(boolean z11) {
        this.f95841f = z11;
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: a_ */
    public String mo103065a_(String str) {
        return null;
    }

    /* renamed from: b */
    public void m103080b(String str) {
        this.f95840e = str;
    }

    /* renamed from: c */
    public void m103083c(String str) {
        this.f95838c = str;
    }

    /* renamed from: a */
    public void m103079a(byte[] bArr) {
        this.f95837b = bArr;
    }

    /* renamed from: b */
    public void m103081b(byte[] bArr) {
        this.f95839d = bArr;
    }

    /* renamed from: c */
    public AbstractC25220a m103082c() {
        return this.f95836a;
    }

    /* renamed from: a */
    public void m103077a(AbstractC25220a abstractC25220a) {
        this.f95836a = abstractC25220a;
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: b */
    public JSONObject mo103066b() {
        JSONObject jSONObject = new JSONObject();
        if (this.f95841f) {
            try {
                jSONObject.put(AgooConstants.MESSAGE_ENCRYPTED, this.f95838c);
                jSONObject.put("encryptedIV", Base64.encodeToString(this.f95839d, 0));
                jSONObject.put(Constants.KEY_SEND_REQDATA, C25242a.m103174a(this.f95837b, this.f95836a.toString(), this.f95839d));
                jSONObject.put("securityreinforce", this.f95840e);
                return jSONObject;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return jSONObject;
    }

    @Override // com.cmic.gen.sdk.p273c.p275b.AbstractC25227h
    /* renamed from: a */
    public String mo103040a() {
        return this.f95836a.mo103040a();
    }
}
