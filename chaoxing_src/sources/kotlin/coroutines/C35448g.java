package kotlin.coroutines;

import h50.C33548f;
import j50.InterfaceC35063f;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.NotImplementedError;
import kotlin.Result;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.coroutines.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35448g {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Continuation.kt\nkotlin/coroutines/ContinuationKt$Continuation$1\n*L\n1#1,161:1\n*E\n"})
    /* renamed from: kotlin.coroutines.g$a */
    public static final class a<T> implements InterfaceC35446e<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC35450i f133498a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39210l<Result<? extends T>, C35487h2> f133499b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC35450i interfaceC35450i, InterfaceC39210l<? super Result<? extends T>, C35487h2> interfaceC39210l) {
            this.f133498a = interfaceC35450i;
            this.f133499b = interfaceC39210l;
        }

        @Override // kotlin.coroutines.InterfaceC35446e
        public InterfaceC35450i getContext() {
            return this.f133498a;
        }

        @Override // kotlin.coroutines.InterfaceC35446e
        public void resumeWith(Object obj) {
            this.f133499b.invoke(Result.m170505boximpl(obj));
        }
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: j */
    public static final <T> Object m143525j(InterfaceC39210l<? super InterfaceC35446e<? super T>, C35487h2> interfaceC39210l, InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        C35639c0.m144234e(0);
        C35463l c35463l = new C35463l(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e));
        interfaceC39210l.invoke(c35463l);
        Object objM143549a = c35463l.m143549a();
        if (objM143549a == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        C35639c0.m144234e(1);
        return objM143549a;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: a */
    public static final <T> InterfaceC35446e<T> m143516a(InterfaceC35450i context, InterfaceC39210l<? super Result<? extends T>, C35487h2> resumeWith) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(resumeWith, "resumeWith");
        return new a(context, resumeWith);
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC35446e<C35487h2> m143517b(@NotNull InterfaceC39210l<? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39210l, @NotNull InterfaceC35446e<? super T> completion) {
        C35645f0.m144276p(interfaceC39210l, "<this>");
        C35645f0.m144276p(completion, "completion");
        return new C35463l(IntrinsicsKt__IntrinsicsJvmKt.m143537e(IntrinsicsKt__IntrinsicsJvmKt.m143534b(interfaceC39210l, completion)), C35460b.m143544l());
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: c */
    public static final <R, T> InterfaceC35446e<C35487h2> m143518c(@NotNull InterfaceC39214p<? super R, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, R r11, @NotNull InterfaceC35446e<? super T> completion) {
        C35645f0.m144276p(interfaceC39214p, "<this>");
        C35645f0.m144276p(completion, "completion");
        return new C35463l(IntrinsicsKt__IntrinsicsJvmKt.m143537e(IntrinsicsKt__IntrinsicsJvmKt.m143535c(interfaceC39214p, r11, completion)), C35460b.m143544l());
    }

    /* renamed from: d */
    public static final InterfaceC35450i m143519d() {
        throw new NotImplementedError("Implemented as intrinsic");
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: f */
    public static final <T> void m143521f(InterfaceC35446e<? super T> interfaceC35446e, T t11) {
        C35645f0.m144276p(interfaceC35446e, "<this>");
        Result.C35324a c35324a = Result.Companion;
        interfaceC35446e.resumeWith(Result.m170506constructorimpl(t11));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: g */
    public static final <T> void m143522g(InterfaceC35446e<? super T> interfaceC35446e, Throwable exception) {
        C35645f0.m144276p(interfaceC35446e, "<this>");
        C35645f0.m144276p(exception, "exception");
        Result.C35324a c35324a = Result.Companion;
        interfaceC35446e.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(exception)));
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: h */
    public static final <T> void m143523h(@NotNull InterfaceC39210l<? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39210l, @NotNull InterfaceC35446e<? super T> completion) {
        C35645f0.m144276p(interfaceC39210l, "<this>");
        C35645f0.m144276p(completion, "completion");
        InterfaceC35446e interfaceC35446eM143537e = IntrinsicsKt__IntrinsicsJvmKt.m143537e(IntrinsicsKt__IntrinsicsJvmKt.m143534b(interfaceC39210l, completion));
        C35487h2 c35487h2 = C35487h2.f133515a;
        Result.C35324a c35324a = Result.Companion;
        interfaceC35446eM143537e.resumeWith(Result.m170506constructorimpl(c35487h2));
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: i */
    public static final <R, T> void m143524i(@NotNull InterfaceC39214p<? super R, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, R r11, @NotNull InterfaceC35446e<? super T> completion) {
        C35645f0.m144276p(interfaceC39214p, "<this>");
        C35645f0.m144276p(completion, "completion");
        InterfaceC35446e interfaceC35446eM143537e = IntrinsicsKt__IntrinsicsJvmKt.m143537e(IntrinsicsKt__IntrinsicsJvmKt.m143535c(interfaceC39214p, r11, completion));
        C35487h2 c35487h2 = C35487h2.f133515a;
        Result.C35324a c35324a = Result.Companion;
        interfaceC35446eM143537e.resumeWith(Result.m170506constructorimpl(c35487h2));
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: e */
    public static /* synthetic */ void m143520e() {
    }
}
