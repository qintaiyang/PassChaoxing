package com.networkbench.agent.impl.plugin;

import com.networkbench.agent.impl.data.C29285f;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.plugin.p421f.AbstractC29599i;
import com.networkbench.agent.impl.plugin.p421f.C29593c;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29590f implements InterfaceC29565a {

    /* renamed from: a */
    private JSONObject f111741a;

    /* renamed from: b */
    private String f111742b;

    /* renamed from: c */
    private JSONArray f111743c;

    @Override // com.networkbench.agent.impl.plugin.InterfaceC29565a
    /* renamed from: a */
    public boolean mo118873a() {
        try {
            JSONObject jSONObject = this.f111741a;
            if (jSONObject == null || jSONObject.optJSONObject(ConfigurationName.CLIENT_CONDITION) == null) {
                return true;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ConfigurationName.CLIENT_CONDITION);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("host");
            try {
                this.f111743c = jSONObjectOptJSONObject.optJSONArray(ConfigurationName.Error_Code);
            } catch (Throwable th2) {
                C29245h.m117478e("  sceneSubject isClientConditionAvalid  arrayCodes: " + th2.getMessage());
            }
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                String strOptString = jSONObject.optString("host");
                String str = this.f111742b;
                if (str != null) {
                    strOptString = str;
                }
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    if (strOptString.contains(jSONArrayOptJSONArray.optString(i11))) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public C29590f(JSONObject jSONObject, String str) {
        this.f111741a = jSONObject;
        this.f111742b = str;
    }

    @Override // com.networkbench.agent.impl.plugin.InterfaceC29565a
    /* renamed from: a */
    public boolean mo118874a(AbstractC29599i abstractC29599i) {
        try {
            C29245h.m117478e("  sceneSubject type: " + abstractC29599i.f111766e.name());
            if (this.f111743c != null) {
                C29245h.m117478e("  checkErrCode : " + this.f111743c.length());
                C29245h.m117478e("  checkErrCode : " + this.f111743c.toString());
                if (abstractC29599i instanceof C29593c) {
                    C29285f c29285fM119051b = ((C29593c) abstractC29599i).m119051b();
                    C29245h.m117478e("  errorData  url  : " + c29285fM119051b.m117814j());
                    C29245h.m117478e("  errorData  code  : " + c29285fM119051b.m117815k());
                    boolean z11 = false;
                    for (int i11 = 0; i11 < this.f111743c.length(); i11++) {
                        int iIntValue = Integer.valueOf(this.f111743c.getString(i11)).intValue();
                        C29245h.m117478e("  arrayCodes  code  : " + iIntValue);
                        if (c29285fM119051b.m117815k() == iIntValue) {
                            z11 = true;
                        }
                    }
                    return z11;
                }
            }
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return true;
        }
    }
}
