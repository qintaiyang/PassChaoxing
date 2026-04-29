package com.google.gson.internal.bind;

import ax.C2815a;
import com.google.gson.Gson;
import com.google.gson.InterfaceC26948r;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class ArrayTypeAdapter<E> extends TypeAdapter<Object> {

    /* renamed from: c */
    public static final InterfaceC26948r f101299c = new InterfaceC26948r() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // com.google.gson.InterfaceC26948r
        /* renamed from: a */
        public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) {
            Type typeM2969g = c2815a.m2969g();
            if (!(typeM2969g instanceof GenericArrayType) && (!(typeM2969g instanceof Class) || !((Class) typeM2969g).isArray())) {
                return null;
            }
            Type typeM108043g = C$Gson$Types.m108043g(typeM2969g);
            return new ArrayTypeAdapter(gson, gson.m107937t(C2815a.m2961c(typeM108043g)), C$Gson$Types.m108047k(typeM108043g));
        }
    };

    /* renamed from: a */
    public final Class<E> f101300a;

    /* renamed from: b */
    public final TypeAdapter<E> f101301b;

    @Override // com.google.gson.TypeAdapter
    /* renamed from: i */
    public void mo18838i(C3033c c3033c, Object obj) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (obj == null) {
            c3033c.mo4761o0();
            return;
        }
        c3033c.mo4756i();
        int length = Array.getLength(obj);
        for (int i11 = 0; i11 < length; i11++) {
            this.f101301b.mo18838i(c3033c, Array.get(obj, i11));
        }
        c3033c.mo4764q();
    }

    public ArrayTypeAdapter(Gson gson, TypeAdapter<E> typeAdapter, Class<E> cls) {
        this.f101301b = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, cls);
        this.f101300a = cls;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: e */
    public Object mo18837e(C3031a c3031a) throws IOException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (c3031a.mo4741y0() == JsonToken.NULL) {
            c3031a.mo4736u0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c3031a.mo4720g();
        while (c3031a.mo4723i0()) {
            arrayList.add(this.f101301b.mo18837e(c3031a));
        }
        c3031a.mo4731q();
        int size = arrayList.size();
        if (this.f101300a.isPrimitive()) {
            Object objNewInstance = Array.newInstance((Class<?>) this.f101300a, size);
            for (int i11 = 0; i11 < size; i11++) {
                Array.set(objNewInstance, i11, arrayList.get(i11));
            }
            return objNewInstance;
        }
        return arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.f101300a, size));
    }
}
