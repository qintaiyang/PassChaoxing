package com.meizu.p341f;

import com.meizu.cloud.pushinternal.DebugLogger;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28924b {

    /* renamed from: a */
    private final C28923a f108828a;

    /* renamed from: b */
    private final Class<?>[] f108829b;

    /* renamed from: a */
    public <T> C28926d<T> m115623a(Object... objArr) throws NoSuchMethodException, SecurityException {
        C28926d<T> c28926d = new C28926d<>();
        try {
            Constructor<?> declaredConstructor = this.f108828a.m115622a().getDeclaredConstructor(this.f108829b);
            declaredConstructor.setAccessible(true);
            c28926d.f108835b = (T) declaredConstructor.newInstance(objArr);
            c28926d.f108834a = true;
            return c28926d;
        } catch (Exception e11) {
            DebugLogger.m115484e("ReflectConstructor", "newInstance", e11);
            return c28926d;
        }
    }

    public C28924b(C28923a c28923a, Class<?>... clsArr) {
        this.f108828a = c28923a;
        this.f108829b = clsArr;
    }
}
