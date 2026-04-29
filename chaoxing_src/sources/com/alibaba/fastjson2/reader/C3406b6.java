package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.b6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3406b6 extends AbstractC3398aa<Byte> {

    /* renamed from: c */
    public static final C3406b6 f6268c = new C3406b6();

    /* renamed from: d */
    public static final long f6269d = C3753x.m7964a("B");

    public C3406b6() {
        super(Byte.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public /* bridge */ /* synthetic */ Object mo6462I(long j9) {
        return super.mo6462I(j9);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Byte mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        Integer numMo6882w2 = jSONReader.mo6882w2();
        if (numMo6882w2 == null) {
            return null;
        }
        return Byte.valueOf(numMo6882w2.byteValue());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: f */
    public /* bridge */ /* synthetic */ Class mo6471f() {
        return super.mo6471f();
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Byte mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        Integer numMo6882w2 = jSONReader.mo6882w2();
        if (numMo6882w2 == null) {
            return null;
        }
        return Byte.valueOf(numMo6882w2.byteValue());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public /* bridge */ /* synthetic */ AbstractC3504k mo6474k(long j9) {
        return super.mo6474k(j9);
    }
}
