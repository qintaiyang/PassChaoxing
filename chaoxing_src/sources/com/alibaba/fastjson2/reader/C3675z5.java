package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.z5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3675z5 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3675z5 f6958c = new C3675z5();

    /* renamed from: d */
    public static final long f6959d = C3753x.m7964a("[Z");

    public C3675z5() {
        super(boolean[].class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6834j1(InterfaceC3351j.a.f6096c) && jSONReader.mo6826g3() != f6959d) {
            throw new JSONException("not support autoType : " + jSONReader.mo6751D0());
        }
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 == -1) {
            return null;
        }
        boolean[] zArr = new boolean[iMo6859p3];
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            zArr[i9] = jSONReader.mo6835j2();
        }
        return zArr;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6875u2()) {
            return null;
        }
        if (jSONReader.mo6837k1('[')) {
            boolean[] zArrCopyOf = new boolean[16];
            int i9 = 0;
            while (!jSONReader.mo6837k1(']')) {
                int i10 = i9 + 1;
                if (i10 - zArrCopyOf.length > 0) {
                    int length = zArrCopyOf.length;
                    int i11 = length + (length >> 1);
                    if (i11 - i10 < 0) {
                        i11 = i10;
                    }
                    zArrCopyOf = Arrays.copyOf(zArrCopyOf, i11);
                }
                zArrCopyOf[i9] = jSONReader.mo6835j2();
                i9 = i10;
            }
            jSONReader.mo6837k1(',');
            return Arrays.copyOf(zArrCopyOf, i9);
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
}
