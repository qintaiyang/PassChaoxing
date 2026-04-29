package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.OptionalInt;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.o9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4084o9 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C4084o9 f8418c = new C4084o9();

    public C4084o9() {
        super(C4088p2.m10956a());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        Integer numMo10164w2 = jSONReader.mo10164w2();
        return numMo10164w2 == null ? OptionalInt.empty() : OptionalInt.of(numMo10164w2.intValue());
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        Integer numMo10164w2 = jSONReader.mo10164w2();
        return numMo10164w2 == null ? OptionalInt.empty() : OptionalInt.of(numMo10164w2.intValue());
    }
}
