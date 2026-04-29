package com.google.gson.internal.bind;

import ax.C2815a;
import com.google.gson.Gson;
import com.google.gson.InterfaceC26865h;
import com.google.gson.InterfaceC26945o;
import com.google.gson.InterfaceC26948r;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.C26874b;
import p1101xw.InterfaceC41490b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements InterfaceC26948r {

    /* renamed from: a */
    public final C26874b f101312a;

    public JsonAdapterAnnotationTypeAdapterFactory(C26874b c26874b) {
        this.f101312a = c26874b;
    }

    @Override // com.google.gson.InterfaceC26948r
    /* renamed from: a */
    public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) {
        InterfaceC41490b interfaceC41490b = (InterfaceC41490b) c2815a.m2968f().getAnnotation(InterfaceC41490b.class);
        if (interfaceC41490b == null) {
            return null;
        }
        return (TypeAdapter<T>) m108102b(this.f101312a, gson, c2815a, interfaceC41490b);
    }

    /* renamed from: b */
    public TypeAdapter<?> m108102b(C26874b c26874b, Gson gson, C2815a<?> c2815a, InterfaceC41490b interfaceC41490b) {
        InterfaceC26945o interfaceC26945o;
        TypeAdapter<?> typeAdapterMo108057a;
        Object objConstruct = c26874b.m108086b(C2815a.m2960b(interfaceC41490b.value())).construct();
        boolean zNullSafe = interfaceC41490b.nullSafe();
        if (objConstruct instanceof TypeAdapter) {
            typeAdapterMo108057a = (TypeAdapter) objConstruct;
        } else if (objConstruct instanceof InterfaceC26948r) {
            typeAdapterMo108057a = ((InterfaceC26948r) objConstruct).mo108057a(gson, c2815a);
        } else {
            boolean z11 = objConstruct instanceof InterfaceC26945o;
            if (!z11 && !(objConstruct instanceof InterfaceC26865h)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objConstruct.getClass().getName() + " as a @JsonAdapter for " + c2815a.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            InterfaceC26865h interfaceC26865h = null;
            if (z11) {
                interfaceC26945o = (InterfaceC26945o) objConstruct;
            } else {
                interfaceC26945o = null;
            }
            if (objConstruct instanceof InterfaceC26865h) {
                interfaceC26865h = (InterfaceC26865h) objConstruct;
            }
            TreeTypeAdapter treeTypeAdapter = new TreeTypeAdapter(interfaceC26945o, interfaceC26865h, gson, c2815a, null, zNullSafe);
            zNullSafe = false;
            typeAdapterMo108057a = treeTypeAdapter;
        }
        if (typeAdapterMo108057a != null && zNullSafe) {
            return typeAdapterMo108057a.m107960d();
        }
        return typeAdapterMo108057a;
    }
}
