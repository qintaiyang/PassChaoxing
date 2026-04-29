package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.s5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4124s5 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C4124s5 f8577c = new C4124s5();

    public C4124s5() {
        super(AtomicIntegerArray.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: p */
    public Object mo9764p(Collection collection) {
        AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(collection.size());
        Iterator it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            atomicIntegerArray.set(i11, C4271s0.m11179A(it.next()));
            i11++;
        }
        return atomicIntegerArray;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 == -1) {
            return null;
        }
        AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(iMo10141p3);
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            Integer numMo10164w2 = jSONReader.mo10164w2();
            if (numMo10164w2 != null) {
                atomicIntegerArray.set(i11, numMo10164w2.intValue());
            }
        }
        return atomicIntegerArray;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10157u2()) {
            return null;
        }
        if (jSONReader.mo10119k1('[')) {
            ArrayList arrayList = new ArrayList();
            while (!jSONReader.mo10119k1(']')) {
                arrayList.add(jSONReader.mo10164w2());
            }
            jSONReader.mo10119k1(',');
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(arrayList.size());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                Integer num = (Integer) arrayList.get(i11);
                if (num != null) {
                    atomicIntegerArray.set(i11, num.intValue());
                }
            }
            return atomicIntegerArray;
        }
        throw new JSONException(jSONReader.mo10047K0("TODO"));
    }
}
