package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3961e implements Supplier {

    /* renamed from: a */
    public final Constructor f8069a;

    /* renamed from: b */
    public final Class f8070b;

    /* renamed from: c */
    public final boolean f8071c;

    @Override // java.util.function.Supplier
    public Object get() {
        try {
            return this.f8071c ? this.f8070b.newInstance() : this.f8069a.newInstance(null);
        } catch (Throwable th2) {
            throw new JSONException("create instance error", th2);
        }
    }

    public C3961e(Constructor constructor) {
        boolean z11;
        this.f8069a = constructor;
        Class declaringClass = constructor.getDeclaringClass();
        this.f8070b = declaringClass;
        if (constructor.getParameterCount() == 0 && Modifier.isPublic(constructor.getModifiers()) && Modifier.isPublic(declaringClass.getModifiers())) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f8071c = z11;
    }
}
