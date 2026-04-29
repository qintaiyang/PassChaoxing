package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4271s0;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.u5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4146u5 extends AbstractC3924aa {

    /* renamed from: c */
    public static final C4146u5 f8630c = new C4146u5();

    public C4146u5() {
        super(AtomicLongArray.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: p */
    public Object mo9764p(Collection collection) {
        AtomicLongArray atomicLongArray = new AtomicLongArray(collection.size());
        Iterator it = collection.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            atomicLongArray.set(i11, C4271s0.m11182D(it.next()));
            i11++;
        }
        return atomicLongArray;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3924aa, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 == -1) {
            return null;
        }
        AtomicLongArray atomicLongArray = new AtomicLongArray(iMo10141p3);
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            Long lMo10170y2 = jSONReader.mo10170y2();
            if (lMo10170y2 != null) {
                atomicLongArray.set(i11, lMo10170y2.longValue());
            }
        }
        return atomicLongArray;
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
                arrayList.add(jSONReader.mo10170y2());
            }
            jSONReader.mo10119k1(',');
            AtomicLongArray atomicLongArray = new AtomicLongArray(arrayList.size());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                Long l11 = (Long) arrayList.get(i11);
                if (l11 != null) {
                    atomicLongArray.set(i11, l11.longValue());
                }
            }
            return atomicLongArray;
        }
        throw new JSONException(jSONReader.mo10047K0("TODO"));
    }
}
