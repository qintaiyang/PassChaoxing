package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.s5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3598s5 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3598s5 f6850c = new C3598s5();

    public C3598s5() {
        super(AtomicIntegerArray.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: p */
    public Object mo6476p(Collection collection) {
        AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(collection.size());
        Iterator it = collection.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            atomicIntegerArray.set(i9, C3745s0.m7897A(it.next()));
            i9++;
        }
        return atomicIntegerArray;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 == -1) {
            return null;
        }
        AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(iMo6859p3);
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            Integer numMo6882w2 = jSONReader.mo6882w2();
            if (numMo6882w2 != null) {
                atomicIntegerArray.set(i9, numMo6882w2.intValue());
            }
        }
        return atomicIntegerArray;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6875u2()) {
            return null;
        }
        if (jSONReader.mo6837k1('[')) {
            ArrayList arrayList = new ArrayList();
            while (!jSONReader.mo6837k1(']')) {
                arrayList.add(jSONReader.mo6882w2());
            }
            jSONReader.mo6837k1(',');
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(arrayList.size());
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                Integer num = (Integer) arrayList.get(i9);
                if (num != null) {
                    atomicIntegerArray.set(i9, num.intValue());
                }
            }
            return atomicIntegerArray;
        }
        throw new JSONException(jSONReader.mo6765K0("TODO"));
    }
}
