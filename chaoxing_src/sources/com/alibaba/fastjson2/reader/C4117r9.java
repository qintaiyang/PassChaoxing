package com.alibaba.fastjson2.reader;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.r9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4117r9 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C4117r9 f8536c = new C4117r9();

    /* renamed from: d */
    public static final long f8537d = C4279x.m11246a(ExifInterface.LATITUDE_SOUTH);

    public C4117r9() {
        super(Short.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public /* bridge */ /* synthetic */ Object mo9750I(long j11) {
        return super.mo9750I(j11);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        Integer numMo10164w2 = jSONReader.mo10164w2();
        if (numMo10164w2 == null) {
            return null;
        }
        return Short.valueOf(numMo10164w2.shortValue());
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        Integer numMo10164w2 = jSONReader.mo10164w2();
        if (numMo10164w2 == null) {
            return null;
        }
        return Short.valueOf(numMo10164w2.shortValue());
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public /* bridge */ /* synthetic */ Class mo9759f() {
        return super.mo9759f();
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public /* bridge */ /* synthetic */ AbstractC4030k mo9762k(long j11) {
        return super.mo9762k(j11);
    }
}
