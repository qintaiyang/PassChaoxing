package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import java.util.Currency;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.g6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3992g6 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C3992g6 f8127c = new C3992g6();

    /* renamed from: d */
    public static final long f8128d = C4279x.m11246a("Currency");

    /* renamed from: e */
    public static final long f8129e = C4279x.m11246a("java.util.Currency");

    public C3992g6() {
        super(Currency.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10037F0() == -110) {
            jSONReader.mo10106g1();
            long jMo10108g3 = jSONReader.mo10108g3();
            if (jMo10108g3 != f8128d && jMo10108g3 != f8129e) {
                throw new JSONException(jSONReader.mo10047K0("currency not support input autoTypeClass " + jSONReader.mo10033D0()));
            }
        }
        String strMo10101e3 = jSONReader.mo10101e3();
        if (strMo10101e3 != null && !strMo10101e3.isEmpty()) {
            return Currency.getInstance(strMo10101e3);
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        String strMo10101e3;
        if (jSONReader.mo10076X0()) {
            JSONObject jSONObject = new JSONObject();
            jSONReader.m10092b3(jSONObject, new JSONReader.Feature[0]);
            strMo10101e3 = jSONObject.getString("currency");
            if (strMo10101e3 == null) {
                strMo10101e3 = jSONObject.getString("currencyCode");
            }
        } else {
            strMo10101e3 = jSONReader.mo10101e3();
        }
        if (strMo10101e3 != null && !strMo10101e3.isEmpty()) {
            return Currency.getInstance(strMo10101e3);
        }
        return null;
    }
}
