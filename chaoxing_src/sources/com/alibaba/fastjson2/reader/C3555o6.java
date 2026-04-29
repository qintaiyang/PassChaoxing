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
/* renamed from: com.alibaba.fastjson2.reader.o6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3555o6 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3555o6 f6687c = new C3555o6();

    /* renamed from: d */
    public static final long f6688d = C3753x.m7964a("[D");

    public C3555o6() {
        super(double[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6834j1(InterfaceC3351j.a.f6096c) && jSONReader.mo6826g3() != f6688d) {
            throw new JSONException("not support autoType : " + jSONReader.mo6751D0());
        }
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 == -1) {
            return null;
        }
        double[] dArr = new double[iMo6859p3];
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            dArr[i9] = jSONReader.mo6846m2();
        }
        return dArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6875u2()) {
            return null;
        }
        if (jSONReader.mo6837k1('[')) {
            double[] dArrCopyOf = new double[16];
            int i9 = 0;
            while (!jSONReader.mo6837k1(']')) {
                int i10 = i9 + 1;
                if (i10 - dArrCopyOf.length > 0) {
                    int length = dArrCopyOf.length;
                    int i11 = length + (length >> 1);
                    if (i11 - i10 < 0) {
                        i11 = i10;
                    }
                    dArrCopyOf = Arrays.copyOf(dArrCopyOf, i11);
                }
                dArrCopyOf[i9] = jSONReader.mo6846m2();
                i9 = i10;
            }
            jSONReader.mo6837k1(',');
            return Arrays.copyOf(dArrCopyOf, i9);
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
        double dDoubleValue;
        double[] dArr = new double[collection.size()];
        int i9 = 0;
        for (Object obj : collection) {
            if (obj == null) {
                dDoubleValue = 0.0d;
            } else if (obj instanceof Number) {
                dDoubleValue = ((Number) obj).doubleValue();
            } else {
                Function functionM7396s = C3359l.m7331q().m7396s(obj.getClass(), Double.TYPE);
                if (functionM7396s != null) {
                    dDoubleValue = ((Double) functionM7396s.apply(obj)).doubleValue();
                } else {
                    throw new JSONException("can not cast to double " + obj.getClass());
                }
            }
            dArr[i9] = dDoubleValue;
            i9++;
        }
        return dArr;
    }
}
