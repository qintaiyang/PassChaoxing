package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3745s0;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.u5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3620u5 extends AbstractC3398aa {

    /* renamed from: c */
    public static final C3620u5 f6903c = new C3620u5();

    public C3620u5() {
        super(AtomicLongArray.class);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: p */
    public Object mo6476p(Collection collection) {
        AtomicLongArray atomicLongArray = new AtomicLongArray(collection.size());
        Iterator it = collection.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            atomicLongArray.set(i9, C3745s0.m7900D(it.next()));
            i9++;
        }
        return atomicLongArray;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3398aa, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 == -1) {
            return null;
        }
        AtomicLongArray atomicLongArray = new AtomicLongArray(iMo6859p3);
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            Long lMo6888y2 = jSONReader.mo6888y2();
            if (lMo6888y2 != null) {
                atomicLongArray.set(i9, lMo6888y2.longValue());
            }
        }
        return atomicLongArray;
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
                arrayList.add(jSONReader.mo6888y2());
            }
            jSONReader.mo6837k1(',');
            AtomicLongArray atomicLongArray = new AtomicLongArray(arrayList.size());
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                Long l9 = (Long) arrayList.get(i9);
                if (l9 != null) {
                    atomicLongArray.set(i9, l9.longValue());
                }
            }
            return atomicLongArray;
        }
        throw new JSONException(jSONReader.mo6765K0("TODO"));
    }
}
