package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.e6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3968e6 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C3968e6 f8077c = new C3968e6();

    public C3968e6() {
        super(Character.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10139p1()) {
            return null;
        }
        return Character.valueOf(jSONReader.mo10120k2());
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        String strMo10101e3 = jSONReader.mo10101e3();
        if (strMo10101e3 == null) {
            return null;
        }
        return Character.valueOf(strMo10101e3.charAt(0));
    }
}
