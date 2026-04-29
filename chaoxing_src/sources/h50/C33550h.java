package h50;

import java.lang.reflect.Method;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nDebugMetadata.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugMetadata.kt\nkotlin/coroutines/jvm/internal/ModuleNameRetriever\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
/* renamed from: h50.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C33550h {

    /* renamed from: a */
    @NotNull
    public static final C33550h f128369a = new C33550h();

    /* renamed from: b */
    @NotNull
    public static final a f128370b = new a(null, null, null);

    /* renamed from: c */
    @Nullable
    public static a f128371c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h50.h$a */
    public static final class a {

        /* renamed from: a */
        @InterfaceC38922g
        @Nullable
        public final Method f128372a;

        /* renamed from: b */
        @InterfaceC38922g
        @Nullable
        public final Method f128373b;

        /* renamed from: c */
        @InterfaceC38922g
        @Nullable
        public final Method f128374c;

        public a(@Nullable Method method, @Nullable Method method2, @Nullable Method method3) {
            this.f128372a = method;
            this.f128373b = method2;
            this.f128374c = method3;
        }
    }

    /* renamed from: a */
    public final a m135807a(BaseContinuationImpl baseContinuationImpl) {
        try {
            a aVar = new a(Class.class.getDeclaredMethod("getModule", null), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
            f128371c = aVar;
            return aVar;
        } catch (Exception unused) {
            a aVar2 = f128370b;
            f128371c = aVar2;
            return aVar2;
        }
    }

    @Nullable
    /* renamed from: b */
    public final String m135808b(@NotNull BaseContinuationImpl continuation) {
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        C35645f0.m144276p(continuation, "continuation");
        a aVarM135807a = f128371c;
        if (aVarM135807a == null) {
            aVarM135807a = m135807a(continuation);
        }
        if (aVarM135807a != f128370b && (method = aVarM135807a.f128372a) != null && (objInvoke = method.invoke(continuation.getClass(), null)) != null && (method2 = aVarM135807a.f128373b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = aVarM135807a.f128374c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                return (String) objInvoke3;
            }
        }
        return null;
    }
}
