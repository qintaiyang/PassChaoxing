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
/* renamed from: com.alibaba.fastjson2.reader.j7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3501j7 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3501j7 f6518c = new C3501j7();

    /* renamed from: d */
    public static final long f6519d = C3753x.m7964a("[J");

    public C3501j7() {
        super(long[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6834j1(InterfaceC3351j.a.f6096c) && jSONReader.mo6826g3() != f6519d) {
            throw new JSONException(jSONReader.mo6765K0("not support " + jSONReader.mo6751D0()));
        }
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 == -1) {
            return null;
        }
        long[] jArr = new long[iMo6859p3];
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            jArr[i9] = jSONReader.mo6890z2();
        }
        return jArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6780S0()) {
            return mo6463K(jSONReader, type, obj, j9);
        }
        if (jSONReader.mo6875u2()) {
            return null;
        }
        if (jSONReader.mo6837k1('[')) {
            long[] jArrCopyOf = new long[16];
            int i9 = 0;
            while (!jSONReader.mo6837k1(']')) {
                int i10 = i9 + 1;
                if (i10 - jArrCopyOf.length > 0) {
                    int length = jArrCopyOf.length;
                    int i11 = length + (length >> 1);
                    if (i11 - i10 < 0) {
                        i11 = i10;
                    }
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                }
                jArrCopyOf[i9] = jSONReader.mo6890z2();
                i9 = i10;
            }
            jSONReader.mo6837k1(',');
            return Arrays.copyOf(jArrCopyOf, i9);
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
        long jLongValue;
        long[] jArr = new long[collection.size()];
        int i9 = 0;
        for (Object obj : collection) {
            if (obj == null) {
                jLongValue = 0;
            } else if (obj instanceof Number) {
                jLongValue = ((Number) obj).longValue();
            } else {
                Function functionM7396s = C3359l.m7331q().m7396s(obj.getClass(), Long.TYPE);
                if (functionM7396s != null) {
                    jLongValue = ((Long) functionM7396s.apply(obj)).longValue();
                } else {
                    throw new JSONException("can not cast to long " + obj.getClass());
                }
            }
            jArr[i9] = jLongValue;
            i9++;
        }
        return jArr;
    }
}
