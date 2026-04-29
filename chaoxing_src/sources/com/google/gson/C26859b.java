package com.google.gson;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26859b {

    /* renamed from: a */
    public final Field f101222a;

    /* renamed from: a */
    public <T extends Annotation> T m107965a(Class<T> cls) {
        return (T) this.f101222a.getAnnotation(cls);
    }

    /* renamed from: b */
    public Collection<Annotation> m107966b() {
        return Arrays.asList(this.f101222a.getAnnotations());
    }

    /* renamed from: c */
    public Class<?> m107967c() {
        return this.f101222a.getType();
    }

    /* renamed from: d */
    public Type m107968d() {
        return this.f101222a.getGenericType();
    }

    /* renamed from: e */
    public Class<?> m107969e() {
        return this.f101222a.getDeclaringClass();
    }

    /* renamed from: f */
    public String m107970f() {
        return this.f101222a.getName();
    }

    /* renamed from: g */
    public boolean m107971g(int i11) {
        return (i11 & this.f101222a.getModifiers()) != 0;
    }

    public String toString() {
        return this.f101222a.toString();
    }

    public C26859b(Field field) {
        Objects.requireNonNull(field);
        this.f101222a = field;
    }
}
