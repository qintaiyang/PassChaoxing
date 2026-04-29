package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.OptionalDouble;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.m9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3536m9 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3536m9 f6653c = new C3536m9();

    public C3536m9() {
        super(C3606t2.m7689a());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        Double dM6842l2 = jSONReader.m6842l2();
        return dM6842l2 == null ? OptionalDouble.empty() : OptionalDouble.of(dM6842l2.doubleValue());
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        Double dM6842l2 = jSONReader.m6842l2();
        return dM6842l2 == null ? OptionalDouble.empty() : OptionalDouble.of(dM6842l2.doubleValue());
    }
}
