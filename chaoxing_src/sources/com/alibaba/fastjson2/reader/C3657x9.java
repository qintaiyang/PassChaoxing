package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.x9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3657x9 extends AbstractC3398aa {

    /* renamed from: c */
    public final Type f6943c;

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        InterfaceC3618u3 interfaceC3618u3;
        if (jSONReader.mo6837k1('{')) {
            long jMo6854o2 = jSONReader.mo6854o2();
            JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
            if (jMo6854o2 != InterfaceC3618u3.f6899a || !c3311bM6871t0.m6912t(JSONReader.Feature.SupportAutoType)) {
                return C3409b9.f6278p.mo6470e(jSONReader, type, obj, 0L);
            }
            InterfaceC3618u3 interfaceC3618u3M6905m = c3311bM6871t0.m6905m(jSONReader.mo6826g3());
            if (interfaceC3618u3M6905m == null) {
                String strMo6751D0 = jSONReader.mo6751D0();
                InterfaceC3618u3 interfaceC3618u3M6906n = c3311bM6871t0.m6906n(strMo6751D0, this.f6261b);
                if (interfaceC3618u3M6906n == null) {
                    throw new JSONException(jSONReader.mo6765K0("auoType not support : " + strMo6751D0));
                }
                interfaceC3618u3 = interfaceC3618u3M6906n;
            } else {
                interfaceC3618u3 = interfaceC3618u3M6905m;
            }
            return interfaceC3618u3.mo6470e(jSONReader, type, obj, 0L);
        }
        char cM6844m0 = jSONReader.m6844m0();
        if (cM6844m0 == '\"' || cM6844m0 == '\'') {
            return jSONReader.mo6819e3();
        }
        if (cM6844m0 != '+') {
            if (cM6844m0 == '[') {
                return jSONReader.mo6805a2();
            }
            if (cM6844m0 != 'f') {
                if (cM6844m0 == 'n') {
                    jSONReader.mo6787U2();
                    return null;
                }
                if (cM6844m0 != 't') {
                    if (cM6844m0 != '-' && cM6844m0 != '.') {
                        switch (cM6844m0) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                break;
                            default:
                                throw new JSONException(jSONReader.m6763J0());
                        }
                    }
                }
            }
            return Boolean.valueOf(jSONReader.mo6835j2());
        }
        return jSONReader.mo6793W2();
    }

    public C3657x9(Type type) {
        super(C3745s0.m7908f(type));
        this.f6943c = type;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        return jSONReader.mo6801Z1();
    }
}
