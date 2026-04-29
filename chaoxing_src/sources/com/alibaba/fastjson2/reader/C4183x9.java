package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.x9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4183x9 extends AbstractC3924aa {

    /* renamed from: c */
    public final Type f8670c;

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        InterfaceC4144u3 interfaceC4144u3;
        if (jSONReader.mo10119k1('{')) {
            long jMo10136o2 = jSONReader.mo10136o2();
            JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
            if (jMo10136o2 != InterfaceC4144u3.f8626a || !c3837bM10153t0.m10194t(JSONReader.Feature.SupportAutoType)) {
                return C3935b9.f8005p.mo9758e(jSONReader, type, obj, 0L);
            }
            InterfaceC4144u3 interfaceC4144u3M10187m = c3837bM10153t0.m10187m(jSONReader.mo10108g3());
            if (interfaceC4144u3M10187m == null) {
                String strMo10033D0 = jSONReader.mo10033D0();
                InterfaceC4144u3 interfaceC4144u3M10188n = c3837bM10153t0.m10188n(strMo10033D0, this.f7988b);
                if (interfaceC4144u3M10188n == null) {
                    throw new JSONException(jSONReader.mo10047K0("auoType not support : " + strMo10033D0));
                }
                interfaceC4144u3 = interfaceC4144u3M10188n;
            } else {
                interfaceC4144u3 = interfaceC4144u3M10187m;
            }
            return interfaceC4144u3.mo9758e(jSONReader, type, obj, 0L);
        }
        char cM10126m0 = jSONReader.m10126m0();
        if (cM10126m0 == '\"' || cM10126m0 == '\'') {
            return jSONReader.mo10101e3();
        }
        if (cM10126m0 != '+') {
            if (cM10126m0 == '[') {
                return jSONReader.mo10087a2();
            }
            if (cM10126m0 != 'f') {
                if (cM10126m0 == 'n') {
                    jSONReader.mo10069U2();
                    return null;
                }
                if (cM10126m0 != 't') {
                    if (cM10126m0 != '-' && cM10126m0 != '.') {
                        switch (cM10126m0) {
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
                                throw new JSONException(jSONReader.m10045J0());
                        }
                    }
                }
            }
            return Boolean.valueOf(jSONReader.mo10117j2());
        }
        return jSONReader.mo10075W2();
    }

    public C4183x9(Type type) {
        super(C4271s0.m11190f(type));
        this.f8670c = type;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        return jSONReader.mo10083Z1();
    }
}
