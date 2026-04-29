package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.f6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3454f6 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3454f6 f6376c = new C3454f6();

    /* renamed from: d */
    public static final long f6377d = C3753x.m7964a("java.lang.Class");

    public C3454f6() {
        super(Class.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (!jSONReader.mo6834j1(InterfaceC3351j.a.f6096c) || jSONReader.mo6826g3() == f6377d) {
            return mo6470e(jSONReader, type, obj, j9);
        }
        throw new JSONException(jSONReader.mo6765K0("not support autoType : " + jSONReader.mo6751D0()));
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        long j10;
        long jMo6833i3 = jSONReader.mo6833i3();
        JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
        JSONReader.a aVarM6898f = c3311bM6871t0.m6898f();
        if (aVarM6898f != null) {
            j10 = j9;
            Class clsE = aVarM6898f.e(jMo6833i3, Class.class, j10);
            if (clsE == null) {
                clsE = aVarM6898f.c(jSONReader.mo6751D0(), Class.class, j10);
            }
            if (clsE != null) {
                return clsE;
            }
        } else {
            j10 = j9;
        }
        String strMo6751D0 = jSONReader.mo6751D0();
        if (((c3311bM6871t0.m6902j() | j10) & JSONReader.Feature.SupportClassForName.mask) != 0) {
            Class clsM7912j = C3745s0.m7912j(strMo6751D0);
            if (clsM7912j != null) {
                return clsM7912j;
            }
            Class<?> clsM7382e = c3311bM6871t0.m6909q().m7382e(strMo6751D0, null, JSONReader.Feature.SupportAutoType.mask);
            if (clsM7382e != null) {
                return clsM7382e;
            }
            throw new JSONException(jSONReader.mo6765K0("class not found " + strMo6751D0));
        }
        throw new JSONException(jSONReader.mo6765K0("not support ClassForName : " + strMo6751D0 + ", you can config 'JSONReader.Feature.SupportClassForName'"));
    }
}
