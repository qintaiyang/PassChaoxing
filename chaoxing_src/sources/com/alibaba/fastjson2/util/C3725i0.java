package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import p398y0.InterfaceC7797c;
import p398y0.InterfaceC7799e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7799e(deserializeFeatures = {JSONReader.Feature.SupportAutoType}, typeName = "java.lang.reflect.ParameterizedType")
/* renamed from: com.alibaba.fastjson2.util.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3725i0 implements ParameterizedType {

    /* renamed from: a */
    public final Type[] f7195a;

    /* renamed from: b */
    public final Type f7196b;

    /* renamed from: c */
    public final Type f7197c;

    @InterfaceC7797c
    public C3725i0(Type[] typeArr, Type type, Type type2) {
        this.f7195a = typeArr;
        this.f7196b = type;
        this.f7197c = type2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C3725i0 c3725i0 = (C3725i0) obj;
            if (!Arrays.equals(this.f7195a, c3725i0.f7195a)) {
                return false;
            }
            Type type = this.f7196b;
            if (type == null ? c3725i0.f7196b != null : !type.equals(c3725i0.f7196b)) {
                return false;
            }
            Type type2 = this.f7197c;
            Type type3 = c3725i0.f7197c;
            if (type2 != null) {
                return type2.equals(type3);
            }
            if (type3 == null) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.f7195a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.f7196b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.f7197c;
    }

    public int hashCode() {
        Type[] typeArr = this.f7195a;
        int iHashCode = (typeArr != null ? Arrays.hashCode(typeArr) : 0) * 31;
        Type type = this.f7196b;
        int iHashCode2 = (iHashCode + (type != null ? type.hashCode() : 0)) * 31;
        Type type2 = this.f7197c;
        return iHashCode2 + (type2 != null ? type2.hashCode() : 0);
    }

    public C3725i0(Type type, Type... typeArr) {
        this.f7197c = type;
        this.f7195a = typeArr;
        this.f7196b = null;
    }
}
