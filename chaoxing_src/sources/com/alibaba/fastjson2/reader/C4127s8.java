package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.s8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4127s8 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C4127s8 f8579c = new C4127s8();

    public C4127s8() {
        super(Locale.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        String strMo10101e3 = jSONReader.mo10101e3();
        if (strMo10101e3 != null && !strMo10101e3.isEmpty()) {
            String[] strArrSplit = strMo10101e3.split("_");
            if (strArrSplit.length == 1) {
                return new Locale(strArrSplit[0]);
            }
            if (strArrSplit.length == 2) {
                return new Locale(strArrSplit[0], strArrSplit[1]);
            }
            return new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        String strMo10101e3 = jSONReader.mo10101e3();
        if (strMo10101e3 != null && !strMo10101e3.isEmpty()) {
            String[] strArrSplit = strMo10101e3.split("_");
            if (strArrSplit.length == 1) {
                return new Locale(strArrSplit[0]);
            }
            if (strArrSplit.length == 2) {
                return new Locale(strArrSplit[0], strArrSplit[1]);
            }
            return new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
        }
        return null;
    }
}
