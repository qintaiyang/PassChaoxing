package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.OptionalInt;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.o9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3558o9 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3558o9 f6691c = new C3558o9();

    public C3558o9() {
        super(C3562p2.m7674a());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        Integer numMo6882w2 = jSONReader.mo6882w2();
        return numMo6882w2 == null ? OptionalInt.empty() : OptionalInt.of(numMo6882w2.intValue());
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        Integer numMo6882w2 = jSONReader.mo6882w2();
        return numMo6882w2 == null ? OptionalInt.empty() : OptionalInt.of(numMo6882w2.intValue());
    }
}
