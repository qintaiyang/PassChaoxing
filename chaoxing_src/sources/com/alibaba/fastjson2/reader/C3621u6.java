package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.u6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3621u6 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3621u6 f6904c = new C3621u6();

    /* renamed from: d */
    public static final long f6905d = C3753x.m7964a("[F");

    public C3621u6() {
        super(float[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6834j1(InterfaceC3351j.a.f6096c) && jSONReader.mo6826g3() != f6905d) {
            throw new JSONException("not support autoType : " + jSONReader.mo6751D0());
        }
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 == -1) {
            return null;
        }
        float[] fArr = new float[iMo6859p3];
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            fArr[i9] = jSONReader.mo6869s2();
        }
        return fArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6875u2()) {
            return null;
        }
        if (jSONReader.mo6837k1('[')) {
            float[] fArrCopyOf = new float[16];
            int i9 = 0;
            while (!jSONReader.mo6837k1(']')) {
                int i10 = i9 + 1;
                if (i10 - fArrCopyOf.length > 0) {
                    int length = fArrCopyOf.length;
                    int i11 = length + (length >> 1);
                    if (i11 - i10 < 0) {
                        i11 = i10;
                    }
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, i11);
                }
                fArrCopyOf[i9] = jSONReader.mo6869s2();
                i9 = i10;
            }
            jSONReader.mo6837k1(',');
            return Arrays.copyOf(fArrCopyOf, i9);
        }
        if (jSONReader.mo6800Z0()) {
            String strMo6819e3 = jSONReader.mo6819e3();
            if (strMo6819e3.isEmpty()) {
                return null;
            }
            throw new JSONException(jSONReader.mo6765K0("not support input " + strMo6819e3));
        }
        throw new JSONException(jSONReader.mo6765K0("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: p */
    public Object mo6476p(Collection collection) {
        float fFloatValue;
        float[] fArr = new float[collection.size()];
        int i9 = 0;
        for (Object obj : collection) {
            if (obj == null) {
                fFloatValue = 0.0f;
            } else if (obj instanceof Number) {
                fFloatValue = ((Number) obj).floatValue();
            } else {
                Function functionM7396s = C3359l.m7331q().m7396s(obj.getClass(), Float.TYPE);
                if (functionM7396s != null) {
                    fFloatValue = ((Float) functionM7396s.apply(obj)).floatValue();
                } else {
                    throw new JSONException("can not cast to float " + obj.getClass());
                }
            }
            fArr[i9] = fFloatValue;
            i9++;
        }
        return fArr;
    }
}
