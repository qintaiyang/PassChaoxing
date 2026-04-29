package com.google.gson.internal.bind;

import ax.C2815a;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class TypeAdapterRuntimeTypeWrapper<T> extends TypeAdapter<T> {

    /* renamed from: a */
    public final Gson f101367a;

    /* renamed from: b */
    public final TypeAdapter<T> f101368b;

    /* renamed from: c */
    public final Type f101369c;

    /* renamed from: j */
    public static Type m108135j(Type type, Object obj) {
        return obj != null ? ((type instanceof Class) || (type instanceof TypeVariable)) ? obj.getClass() : type : type;
    }

    /* renamed from: k */
    public static boolean m108136k(TypeAdapter<?> typeAdapter) {
        TypeAdapter<?> typeAdapterMo107954j;
        while ((typeAdapter instanceof SerializationDelegatingTypeAdapter) && (typeAdapterMo107954j = ((SerializationDelegatingTypeAdapter) typeAdapter).mo107954j()) != typeAdapter) {
            typeAdapter = typeAdapterMo107954j;
        }
        return typeAdapter instanceof ReflectiveTypeAdapterFactory.Adapter;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: e */
    public T mo18837e(C3031a c3031a) throws IOException {
        return this.f101368b.mo18837e(c3031a);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: i */
    public void mo18838i(C3033c c3033c, T t11) throws IOException {
        TypeAdapter<T> typeAdapterM107937t = this.f101368b;
        Type typeM108135j = m108135j(this.f101369c, t11);
        if (typeM108135j != this.f101369c) {
            typeAdapterM107937t = this.f101367a.m107937t(C2815a.m2961c(typeM108135j));
            if ((typeAdapterM107937t instanceof ReflectiveTypeAdapterFactory.Adapter) && !m108136k(this.f101368b)) {
                typeAdapterM107937t = this.f101368b;
            }
        }
        typeAdapterM107937t.mo18838i(c3033c, t11);
    }

    public TypeAdapterRuntimeTypeWrapper(Gson gson, TypeAdapter<T> typeAdapter, Type type) {
        this.f101367a = gson;
        this.f101368b = typeAdapter;
        this.f101369c = type;
    }
}
