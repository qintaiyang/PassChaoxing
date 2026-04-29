package kotlin;

import j50.InterfaceC35063f;
import kotlin.Result;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Result.kt\nkotlin/ResultKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,340:1\n1#2:341\n*E\n"})
/* renamed from: kotlin.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35328a1 {
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    @NotNull
    /* renamed from: a */
    public static final Object m140684a(@NotNull Throwable exception) {
        C35645f0.m144276p(exception, "exception");
        return new Result.Failure(exception);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: b */
    public static final <R, T> R m140685b(Object obj, InterfaceC39210l<? super T, ? extends R> onSuccess, InterfaceC39210l<? super Throwable, ? extends R> onFailure) {
        C35645f0.m144276p(onSuccess, "onSuccess");
        C35645f0.m144276p(onFailure, "onFailure");
        Throwable thM170509exceptionOrNullimpl = Result.m170509exceptionOrNullimpl(obj);
        return thM170509exceptionOrNullimpl == null ? onSuccess.invoke(obj) : onFailure.invoke(thM170509exceptionOrNullimpl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: d */
    public static final <R, T extends R> R m140687d(Object obj, InterfaceC39210l<? super Throwable, ? extends R> onFailure) {
        C35645f0.m144276p(onFailure, "onFailure");
        Throwable thM170509exceptionOrNullimpl = Result.m170509exceptionOrNullimpl(obj);
        return thM170509exceptionOrNullimpl == null ? obj : onFailure.invoke(thM170509exceptionOrNullimpl);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: f */
    public static final <R, T> Object m140689f(Object obj, InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(transform, "transform");
        if (!Result.m170513isSuccessimpl(obj)) {
            return Result.m170506constructorimpl(obj);
        }
        Result.C35324a c35324a = Result.Companion;
        return Result.m170506constructorimpl(transform.invoke(obj));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: g */
    public static final <R, T> Object m140690g(Object obj, InterfaceC39210l<? super T, ? extends R> transform) {
        C35645f0.m144276p(transform, "transform");
        if (!Result.m170513isSuccessimpl(obj)) {
            return Result.m170506constructorimpl(obj);
        }
        try {
            Result.C35324a c35324a = Result.Companion;
            return Result.m170506constructorimpl(transform.invoke(obj));
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            return Result.m170506constructorimpl(m140684a(th2));
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: h */
    public static final <T> Object m140691h(Object obj, InterfaceC39210l<? super Throwable, C35487h2> action) {
        C35645f0.m144276p(action, "action");
        Throwable thM170509exceptionOrNullimpl = Result.m170509exceptionOrNullimpl(obj);
        if (thM170509exceptionOrNullimpl != null) {
            action.invoke(thM170509exceptionOrNullimpl);
        }
        return obj;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: i */
    public static final <T> Object m140692i(Object obj, InterfaceC39210l<? super T, C35487h2> action) {
        C35645f0.m144276p(action, "action");
        if (Result.m170513isSuccessimpl(obj)) {
            action.invoke(obj);
        }
        return obj;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: j */
    public static final <R, T extends R> Object m140693j(Object obj, InterfaceC39210l<? super Throwable, ? extends R> transform) {
        C35645f0.m144276p(transform, "transform");
        Throwable thM170509exceptionOrNullimpl = Result.m170509exceptionOrNullimpl(obj);
        if (thM170509exceptionOrNullimpl == null) {
            return obj;
        }
        Result.C35324a c35324a = Result.Companion;
        return Result.m170506constructorimpl(transform.invoke(thM170509exceptionOrNullimpl));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: k */
    public static final <R, T extends R> Object m140694k(Object obj, InterfaceC39210l<? super Throwable, ? extends R> transform) {
        C35645f0.m144276p(transform, "transform");
        Throwable thM170509exceptionOrNullimpl = Result.m170509exceptionOrNullimpl(obj);
        if (thM170509exceptionOrNullimpl == null) {
            return obj;
        }
        try {
            Result.C35324a c35324a = Result.Companion;
            return Result.m170506constructorimpl(transform.invoke(thM170509exceptionOrNullimpl));
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            return Result.m170506constructorimpl(m140684a(th2));
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: l */
    public static final <T, R> Object m140695l(T t11, InterfaceC39210l<? super T, ? extends R> block) {
        C35645f0.m144276p(block, "block");
        try {
            Result.C35324a c35324a = Result.Companion;
            return Result.m170506constructorimpl(block.invoke(t11));
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            return Result.m170506constructorimpl(m140684a(th2));
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: m */
    public static final <R> Object m140696m(InterfaceC39199a<? extends R> block) {
        C35645f0.m144276p(block, "block");
        try {
            Result.C35324a c35324a = Result.Companion;
            return Result.m170506constructorimpl(block.invoke());
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            return Result.m170506constructorimpl(m140684a(th2));
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC36762y0
    /* renamed from: n */
    public static final void m140697n(@NotNull Object obj) throws Throwable {
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: c */
    public static final <R, T extends R> R m140686c(Object obj, R r11) {
        if (Result.m170512isFailureimpl(obj)) {
            return r11;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: e */
    public static final <T> T m140688e(Object obj) throws Throwable {
        m140697n(obj);
        return obj;
    }
}
