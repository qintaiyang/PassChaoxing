package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.e6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3442e6 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3442e6 f6350c = new C3442e6();

    public C3442e6() {
        super(Character.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6857p1()) {
            return null;
        }
        return Character.valueOf(jSONReader.mo6838k2());
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        String strMo6819e3 = jSONReader.mo6819e3();
        if (strMo6819e3 == null) {
            return null;
        }
        return Character.valueOf(strMo6819e3.charAt(0));
    }
}
