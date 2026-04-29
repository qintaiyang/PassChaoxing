package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.OptionalLong;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.q9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3580q9 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3580q9 f6773c = new C3580q9();

    public C3580q9() {
        super(C3584r2.m7685a());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        Long lMo6888y2 = jSONReader.mo6888y2();
        return lMo6888y2 == null ? OptionalLong.empty() : OptionalLong.of(lMo6888y2.longValue());
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        Long lMo6888y2 = jSONReader.mo6888y2();
        return lMo6888y2 == null ? OptionalLong.empty() : OptionalLong.of(lMo6888y2.longValue());
    }
}
