package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.v5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4157v5 extends AbstractC3924aa {

    /* renamed from: d */
    public static final C4157v5 f8654d = new C4157v5(Object.class);

    /* renamed from: c */
    public final Type f8655c;

    public C4157v5(Type type) {
        super(AtomicReference.class);
        this.f8655c = type;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10139p1()) {
            return null;
        }
        return new AtomicReference(jSONReader.mo10068U1(this.f8655c));
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10139p1()) {
            return null;
        }
        return new AtomicReference(jSONReader.mo10068U1(this.f8655c));
    }
}
