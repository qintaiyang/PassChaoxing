package com.taobao.accs.utl;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.utl.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30261p {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.taobao.accs.utl.p$a */
    public static class a {

        /* renamed from: a */
        JSONObject f115183a = new JSONObject();

        /* renamed from: a */
        public a m122549a(String str, String str2) {
            if (str2 != null && str != null) {
                try {
                    this.f115183a.put(str, str2);
                } catch (JSONException unused) {
                }
            }
            return this;
        }

        /* renamed from: a */
        public a m122547a(String str, Integer num) {
            if (num != null) {
                try {
                    this.f115183a.put(str, num);
                } catch (JSONException unused) {
                }
            }
            return this;
        }

        /* renamed from: a */
        public a m122548a(String str, Long l11) {
            if (l11 != null) {
                try {
                    this.f115183a.put(str, l11);
                } catch (JSONException unused) {
                }
            }
            return this;
        }

        /* renamed from: a */
        public JSONObject m122550a() {
            return this.f115183a;
        }
    }

    /* renamed from: a */
    public static String m122546a(JSONObject jSONObject, String str, String str2) throws JSONException {
        return (jSONObject != null && jSONObject.has(str)) ? jSONObject.getString(str) : str2;
    }
}
