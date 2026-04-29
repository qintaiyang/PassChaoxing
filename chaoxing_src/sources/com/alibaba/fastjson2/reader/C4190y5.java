package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import java.util.BitSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.y5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4190y5 extends AbstractC3924aa<BitSet> {

    /* renamed from: c */
    public static final C4190y5 f8676c = new C4190y5();

    /* renamed from: d */
    public static final long f8677d = C4279x.m11246a("BitSet");

    public C4190y5() {
        super(BitSet.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public /* bridge */ /* synthetic */ Object mo9750I(long j11) {
        return super.mo9750I(j11);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public BitSet mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10139p1()) {
            return null;
        }
        if (jSONReader.mo10116j1(InterfaceC3877j.a.f7823c) && jSONReader.mo10108g3() != f8677d) {
            throw new JSONException(jSONReader.mo10047K0(jSONReader.mo10033D0()));
        }
        return BitSet.valueOf(jSONReader.mo10111h2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public /* bridge */ /* synthetic */ Class mo9759f() {
        return super.mo9759f();
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public BitSet mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10139p1()) {
            return null;
        }
        return BitSet.valueOf(jSONReader.mo10111h2());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public /* bridge */ /* synthetic */ AbstractC4030k mo9762k(long j11) {
        return super.mo9762k(j11);
    }
}
