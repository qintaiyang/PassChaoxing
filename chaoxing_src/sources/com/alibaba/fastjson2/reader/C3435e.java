package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3435e implements Supplier {

    /* renamed from: a */
    public final Constructor f6342a;

    /* renamed from: b */
    public final Class f6343b;

    /* renamed from: c */
    public final boolean f6344c;

    @Override // java.util.function.Supplier
    public Object get() {
        try {
            return this.f6344c ? this.f6343b.newInstance() : this.f6342a.newInstance(null);
        } catch (Throwable th) {
            throw new JSONException("create instance error", th);
        }
    }

    public C3435e(Constructor constructor) {
        boolean z9;
        this.f6342a = constructor;
        Class declaringClass = constructor.getDeclaringClass();
        this.f6343b = declaringClass;
        if (constructor.getParameterCount() == 0 && Modifier.isPublic(constructor.getModifiers()) && Modifier.isPublic(declaringClass.getModifiers())) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f6344c = z9;
    }
}
