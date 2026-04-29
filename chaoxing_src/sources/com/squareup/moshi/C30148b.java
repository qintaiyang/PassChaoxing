package com.squareup.moshi;

import com.squareup.moshi.AbstractC30154h;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Set;
import javax.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30148b extends AbstractC30154h<Object> {

    /* renamed from: c */
    public static final AbstractC30154h.e f114623c = new a();

    /* renamed from: a */
    public final Class<?> f114624a;

    /* renamed from: b */
    public final AbstractC30154h<Object> f114625b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.squareup.moshi.b$a */
    public class a implements AbstractC30154h.e {
        @Override // com.squareup.moshi.AbstractC30154h.e
        @Nullable
        /* renamed from: a */
        public AbstractC30154h<?> mo122017a(Type type, Set<? extends Annotation> set, C30166t c30166t) {
            Type typeM122164a = C30170x.m122164a(type);
            if (typeM122164a == null || !set.isEmpty()) {
                return null;
            }
            return new C30148b(C30170x.m122173j(typeM122164a), c30166t.m122121d(typeM122164a)).m122044j();
        }
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: b */
    public Object mo121129b(JsonReader jsonReader) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        ArrayList arrayList = new ArrayList();
        jsonReader.mo121978g();
        while (jsonReader.mo121988q()) {
            arrayList.add(this.f114625b.mo121129b(jsonReader));
        }
        jsonReader.mo121980i();
        Object objNewInstance = Array.newInstance(this.f114624a, arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            Array.set(objNewInstance, i11, arrayList.get(i11));
        }
        return objNewInstance;
    }

    public String toString() {
        return this.f114625b + ".array()";
    }

    public C30148b(Class<?> cls, AbstractC30154h<Object> abstractC30154h) {
        this.f114624a = cls;
        this.f114625b = abstractC30154h;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: m */
    public void mo121130m(AbstractC30163q abstractC30163q, Object obj) throws IOException {
        abstractC30163q.mo122077g();
        int length = Array.getLength(obj);
        for (int i11 = 0; i11 < length; i11++) {
            this.f114625b.mo121130m(abstractC30163q, Array.get(obj, i11));
        }
        abstractC30163q.mo122081p();
    }
}
