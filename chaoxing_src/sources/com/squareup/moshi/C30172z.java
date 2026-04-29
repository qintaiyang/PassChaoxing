package com.squareup.moshi;

import androidx.exifinterface.media.ExifInterface;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Set;
import kotlin.InterfaceC36742u;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.InterfaceC35725d;
import kotlin.reflect.InterfaceC36578r;
import kotlin.reflect.TypesJVMKt;
import n20.C37858c;
import org.jetbrains.annotations.NotNull;
import p50.C38917b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.squareup.moshi.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30172z {
    @InterfaceC36742u
    /* renamed from: f */
    public static final /* synthetic */ <T> WildcardType m122189f() {
        C35645f0.m144285y(6, ExifInterface.GPS_DIRECTION_TRUE);
        Type typeM144788f = TypesJVMKt.m144788f(null);
        if (typeM144788f instanceof Class) {
            typeM144788f = C37858c.m155787a((Class) typeM144788f);
            C35645f0.m144275o(typeM144788f, "boxIfPrimitive(type)");
        }
        WildcardType wildcardTypeM122179p = C30170x.m122179p(typeM144788f);
        C35645f0.m144275o(wildcardTypeM122179p, "subtypeOf(type)");
        return wildcardTypeM122179p;
    }

    @InterfaceC36742u
    /* renamed from: g */
    public static final /* synthetic */ <T> WildcardType m122190g() {
        C35645f0.m144285y(6, ExifInterface.GPS_DIRECTION_TRUE);
        Type typeM144788f = TypesJVMKt.m144788f(null);
        if (typeM144788f instanceof Class) {
            typeM144788f = C37858c.m155787a((Class) typeM144788f);
            C35645f0.m144275o(typeM144788f, "boxIfPrimitive(type)");
        }
        WildcardType wildcardTypeM122180q = C30170x.m122180q(typeM144788f);
        C35645f0.m144275o(wildcardTypeM122180q, "supertypeOf(type)");
        return wildcardTypeM122180q;
    }

    @NotNull
    /* renamed from: a */
    public static final GenericArrayType m122184a(@NotNull Type type) {
        C35645f0.m144276p(type, "<this>");
        GenericArrayType genericArrayTypeM122165b = C30170x.m122165b(type);
        C35645f0.m144275o(genericArrayTypeM122165b, "arrayOf(this)");
        return genericArrayTypeM122165b;
    }

    @NotNull
    /* renamed from: b */
    public static final GenericArrayType m122185b(@NotNull InterfaceC35725d<?> interfaceC35725d) {
        C35645f0.m144276p(interfaceC35725d, "<this>");
        return m122184a(C38917b.m158879e(interfaceC35725d));
    }

    @InterfaceC36742u
    @NotNull
    /* renamed from: c */
    public static final GenericArrayType m122186c(@NotNull InterfaceC36578r interfaceC36578r) {
        C35645f0.m144276p(interfaceC36578r, "<this>");
        return m122184a(TypesJVMKt.m144788f(interfaceC36578r));
    }

    @NotNull
    /* renamed from: d */
    public static final Class<?> m122187d(@NotNull Type type) {
        C35645f0.m144276p(type, "<this>");
        Class<?> clsM122173j = C30170x.m122173j(type);
        C35645f0.m144275o(clsM122173j, "getRawType(this)");
        return clsM122173j;
    }

    /* renamed from: e */
    public static final /* synthetic */ <T extends Annotation> Set<Annotation> m122188e(Set<? extends Annotation> set) {
        C35645f0.m144276p(set, "<this>");
        C35645f0.m144285y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return C30170x.m122178o(set, Annotation.class);
    }
}
