package com.networkbench.com.google.gson.internal.p433a;

import com.networkbench.com.google.gson.Gson;
import com.networkbench.com.google.gson.Gson$$$Internal;
import com.networkbench.com.google.gson.TypeAdapter;
import com.networkbench.com.google.gson.TypeAdapterFactory;
import com.networkbench.com.google.gson.annotations.Adapt;
import com.networkbench.com.google.gson.internal.ConstructorConstructor;
import com.networkbench.com.google.gson.reflect.TypeToken;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.com.google.gson.internal.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29788a implements TypeAdapterFactory {

    /* renamed from: a */
    private final ConstructorConstructor f112691a;

    public C29788a(ConstructorConstructor constructorConstructor) {
        this.f112691a = constructorConstructor;
    }

    /* renamed from: a */
    public static TypeAdapter<?> m120396a(Gson gson, ConstructorConstructor constructorConstructor, Adapt adapt) {
        TypeAdapter<?> typeAdapter = (TypeAdapter) constructorConstructor.get(TypeToken.get((Class) adapt.value())).construct();
        Gson$$$Internal.addGeneratedTypeAdapter(gson, typeAdapter);
        return typeAdapter;
    }

    @Override // com.networkbench.com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Adapt adapt = (Adapt) typeToken.getRawType().getAnnotation(Adapt.class);
        if (adapt == null) {
            return null;
        }
        return (TypeAdapter<T>) m120396a(gson, this.f112691a, adapt);
    }
}
