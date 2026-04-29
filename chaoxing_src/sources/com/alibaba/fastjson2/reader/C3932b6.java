package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4279x;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.b6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3932b6 extends AbstractC3924aa<Byte> {

    /* renamed from: c */
    public static final C3932b6 f7995c = new C3932b6();

    /* renamed from: d */
    public static final long f7996d = C4279x.m11246a(NBSSpanMetricUnit.Byte);

    public C3932b6() {
        super(Byte.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public /* bridge */ /* synthetic */ Object mo9750I(long j11) {
        return super.mo9750I(j11);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Byte mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        Integer numMo10164w2 = jSONReader.mo10164w2();
        if (numMo10164w2 == null) {
            return null;
        }
        return Byte.valueOf(numMo10164w2.byteValue());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public /* bridge */ /* synthetic */ Class mo9759f() {
        return super.mo9759f();
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Byte mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        Integer numMo10164w2 = jSONReader.mo10164w2();
        if (numMo10164w2 == null) {
            return null;
        }
        return Byte.valueOf(numMo10164w2.byteValue());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public /* bridge */ /* synthetic */ AbstractC4030k mo9762k(long j11) {
        return super.mo9762k(j11);
    }
}
