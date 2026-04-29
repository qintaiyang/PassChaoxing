package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.utils.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36554d {
    /* renamed from: a */
    public static final boolean m149130a(@NotNull Throwable th2) {
        C35645f0.m144276p(th2, "<this>");
        Class<?> superclass = th2.getClass();
        while (!C35645f0.m144267g(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: b */
    public static final RuntimeException m149131b(@NotNull Throwable e11) throws Throwable {
        C35645f0.m144276p(e11, "e");
        throw e11;
    }
}
