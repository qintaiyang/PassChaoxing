package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.u6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4147u6 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C4147u6 f8631c = new C4147u6();

    /* renamed from: d */
    public static final long f8632d = C4279x.m11246a("[F");

    public C4147u6() {
        super(float[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10116j1(InterfaceC3877j.a.f7823c) && jSONReader.mo10108g3() != f8632d) {
            throw new JSONException("not support autoType : " + jSONReader.mo10033D0());
        }
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 == -1) {
            return null;
        }
        float[] fArr = new float[iMo10141p3];
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            fArr[i11] = jSONReader.mo10151s2();
        }
        return fArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10157u2()) {
            return null;
        }
        if (jSONReader.mo10119k1('[')) {
            float[] fArrCopyOf = new float[16];
            int i11 = 0;
            while (!jSONReader.mo10119k1(']')) {
                int i12 = i11 + 1;
                if (i12 - fArrCopyOf.length > 0) {
                    int length = fArrCopyOf.length;
                    int i13 = length + (length >> 1);
                    if (i13 - i12 < 0) {
                        i13 = i12;
                    }
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, i13);
                }
                fArrCopyOf[i11] = jSONReader.mo10151s2();
                i11 = i12;
            }
            jSONReader.mo10119k1(',');
            return Arrays.copyOf(fArrCopyOf, i11);
        }
        if (jSONReader.mo10082Z0()) {
            String strMo10101e3 = jSONReader.mo10101e3();
            if (strMo10101e3.isEmpty()) {
                return null;
            }
            throw new JSONException(jSONReader.mo10047K0("not support input " + strMo10101e3));
        }
        throw new JSONException(jSONReader.mo10047K0("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: p */
    public Object mo9764p(Collection collection) {
        float fFloatValue;
        float[] fArr = new float[collection.size()];
        int i11 = 0;
        for (Object obj : collection) {
            if (obj == null) {
                fFloatValue = 0.0f;
            } else if (obj instanceof Number) {
                fFloatValue = ((Number) obj).floatValue();
            } else {
                Function functionM10678s = C3885l.m10613q().m10678s(obj.getClass(), Float.TYPE);
                if (functionM10678s != null) {
                    fFloatValue = ((Float) functionM10678s.apply(obj)).floatValue();
                } else {
                    throw new JSONException("can not cast to float " + obj.getClass());
                }
            }
            fArr[i11] = fFloatValue;
            i11++;
        }
        return fArr;
    }
}
