package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.s8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3601s8 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3601s8 f6852c = new C3601s8();

    public C3601s8() {
        super(Locale.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        String strMo6819e3 = jSONReader.mo6819e3();
        if (strMo6819e3 != null && !strMo6819e3.isEmpty()) {
            String[] strArrSplit = strMo6819e3.split("_");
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

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        String strMo6819e3 = jSONReader.mo6819e3();
        if (strMo6819e3 != null && !strMo6819e3.isEmpty()) {
            String[] strArrSplit = strMo6819e3.split("_");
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
