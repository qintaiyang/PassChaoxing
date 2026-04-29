package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import java.util.Currency;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.g6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3466g6 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3466g6 f6400c = new C3466g6();

    /* renamed from: d */
    public static final long f6401d = C3753x.m7964a("Currency");

    /* renamed from: e */
    public static final long f6402e = C3753x.m7964a("java.util.Currency");

    public C3466g6() {
        super(Currency.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6755F0() == -110) {
            jSONReader.mo6824g1();
            long jMo6826g3 = jSONReader.mo6826g3();
            if (jMo6826g3 != f6401d && jMo6826g3 != f6402e) {
                throw new JSONException(jSONReader.mo6765K0("currency not support input autoTypeClass " + jSONReader.mo6751D0()));
            }
        }
        String strMo6819e3 = jSONReader.mo6819e3();
        if (strMo6819e3 != null && !strMo6819e3.isEmpty()) {
            return Currency.getInstance(strMo6819e3);
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        String strMo6819e3;
        if (jSONReader.mo6794X0()) {
            JSONObject jSONObject = new JSONObject();
            jSONReader.m6810b3(jSONObject, new JSONReader.Feature[0]);
            strMo6819e3 = jSONObject.getString("currency");
            if (strMo6819e3 == null) {
                strMo6819e3 = jSONObject.getString("currencyCode");
            }
        } else {
            strMo6819e3 = jSONReader.mo6819e3();
        }
        if (strMo6819e3 != null && !strMo6819e3.isEmpty()) {
            return Currency.getInstance(strMo6819e3);
        }
        return null;
    }
}
