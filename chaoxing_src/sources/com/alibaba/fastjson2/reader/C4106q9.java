package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.OptionalLong;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.q9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4106q9 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C4106q9 f8500c = new C4106q9();

    public C4106q9() {
        super(C4110r2.m10967a());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        Long lMo10170y2 = jSONReader.mo10170y2();
        return lMo10170y2 == null ? OptionalLong.empty() : OptionalLong.of(lMo10170y2.longValue());
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        Long lMo10170y2 = jSONReader.mo10170y2();
        return lMo10170y2 == null ? OptionalLong.empty() : OptionalLong.of(lMo10170y2.longValue());
    }
}
