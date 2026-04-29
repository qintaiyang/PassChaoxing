package kotlin.reflect.jvm.internal;

import kotlin.C35328a1;
import kotlin.Result;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCacheByClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheByClass.kt\nkotlin/reflect/jvm/internal/CacheByClassKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,96:1\n1#2:97\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35771b {

    /* renamed from: a */
    public static final boolean f133904a = false;

    static {
        Object objM170506constructorimpl;
        try {
            Result.C35324a c35324a = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        if (Result.m170513isSuccessimpl(objM170506constructorimpl)) {
            Result.C35324a c35324a3 = Result.Companion;
            objM170506constructorimpl = Boolean.TRUE;
        }
        Object objM170506constructorimpl2 = Result.m170506constructorimpl(objM170506constructorimpl);
        Boolean bool = Boolean.FALSE;
        if (Result.m170512isFailureimpl(objM170506constructorimpl2)) {
            objM170506constructorimpl2 = bool;
        }
        ((Boolean) objM170506constructorimpl2).getClass();
    }

    @NotNull
    /* renamed from: a */
    public static final <V> AbstractC35770a<V> m145072a(@NotNull InterfaceC39210l<? super Class<?>, ? extends V> compute) {
        C35645f0.m144276p(compute, "compute");
        return new C35788g(compute);
    }
}
