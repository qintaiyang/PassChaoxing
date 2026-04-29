package com.networkbench.com.google.gson.internal.p433a;

import com.networkbench.com.google.gson.Gson;
import com.networkbench.com.google.gson.TypeAdapter;
import com.networkbench.com.google.gson.internal.p433a.C29796i;
import com.networkbench.com.google.gson.reflect.TypeToken;
import com.networkbench.com.google.gson.stream.JsonReader;
import com.networkbench.com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.com.google.gson.internal.a.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C29799l<T> extends TypeAdapter<T> {

    /* renamed from: a */
    private final Gson f112737a;

    /* renamed from: b */
    private final TypeAdapter<T> f112738b;

    /* renamed from: c */
    private final Type f112739c;

    /* renamed from: a */
    private Type m120427a(Type type, Object obj) {
        return obj != null ? (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type : type;
    }

    @Override // com.networkbench.com.google.gson.TypeAdapter
    public T read(JsonReader jsonReader) throws IOException {
        return this.f112738b.read(jsonReader);
    }

    @Override // com.networkbench.com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, T t11) throws IOException {
        TypeAdapter<T> adapter = this.f112738b;
        Type typeM120427a = m120427a(this.f112739c, t11);
        if (typeM120427a != this.f112739c) {
            adapter = this.f112737a.getAdapter(TypeToken.get(typeM120427a));
            if (adapter instanceof C29796i.a) {
                TypeAdapter<T> typeAdapter = this.f112738b;
                if (!(typeAdapter instanceof C29796i.a)) {
                    adapter = typeAdapter;
                }
            }
        }
        adapter.write(jsonWriter, t11);
    }

    public C29799l(Gson gson, TypeAdapter<T> typeAdapter, Type type) {
        this.f112737a = gson;
        this.f112738b = typeAdapter;
        this.f112739c = type;
    }
}
