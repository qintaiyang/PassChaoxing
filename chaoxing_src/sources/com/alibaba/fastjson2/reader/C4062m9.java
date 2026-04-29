package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.OptionalDouble;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.m9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4062m9 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C4062m9 f8380c = new C4062m9();

    public C4062m9() {
        super(C4132t2.m10971a());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        Double dM10124l2 = jSONReader.m10124l2();
        return dM10124l2 == null ? OptionalDouble.empty() : OptionalDouble.of(dM10124l2.doubleValue());
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        Double dM10124l2 = jSONReader.m10124l2();
        return dM10124l2 == null ? OptionalDouble.empty() : OptionalDouble.of(dM10124l2.doubleValue());
    }
}
