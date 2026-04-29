package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import p1106y0.InterfaceC41504c;
import p1106y0.InterfaceC41506e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC41506e(deserializeFeatures = {JSONReader.Feature.SupportAutoType}, typeName = "java.lang.reflect.ParameterizedType")
/* renamed from: com.alibaba.fastjson2.util.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4251i0 implements ParameterizedType {

    /* renamed from: a */
    public final Type[] f8922a;

    /* renamed from: b */
    public final Type f8923b;

    /* renamed from: c */
    public final Type f8924c;

    @InterfaceC41504c
    public C4251i0(Type[] typeArr, Type type, Type type2) {
        this.f8922a = typeArr;
        this.f8923b = type;
        this.f8924c = type2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C4251i0 c4251i0 = (C4251i0) obj;
            if (!Arrays.equals(this.f8922a, c4251i0.f8922a)) {
                return false;
            }
            Type type = this.f8923b;
            if (type == null ? c4251i0.f8923b != null : !type.equals(c4251i0.f8923b)) {
                return false;
            }
            Type type2 = this.f8924c;
            Type type3 = c4251i0.f8924c;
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
        return this.f8922a;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.f8923b;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.f8924c;
    }

    public int hashCode() {
        Type[] typeArr = this.f8922a;
        int iHashCode = (typeArr != null ? Arrays.hashCode(typeArr) : 0) * 31;
        Type type = this.f8923b;
        int iHashCode2 = (iHashCode + (type != null ? type.hashCode() : 0)) * 31;
        Type type2 = this.f8924c;
        return iHashCode2 + (type2 != null ? type2.hashCode() : 0);
    }

    public C4251i0(Type type, Type... typeArr) {
        this.f8924c = type;
        this.f8922a = typeArr;
        this.f8923b = null;
    }
}
