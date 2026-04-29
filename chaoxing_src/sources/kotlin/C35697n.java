package kotlin;

import h50.C33548f;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35697n<T, R> extends AbstractC35694m<T, R> implements InterfaceC35446e<R> {

    /* renamed from: a */
    @NotNull
    public InterfaceC39215q<? super AbstractC35694m<?, ?>, Object, ? super InterfaceC35446e<Object>, ? extends Object> f133753a;

    /* renamed from: b */
    @Nullable
    public Object f133754b;

    /* renamed from: c */
    @Nullable
    public InterfaceC35446e<Object> f133755c;

    /* renamed from: d */
    @NotNull
    public Object f133756d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Continuation.kt\nkotlin/coroutines/ContinuationKt$Continuation$1\n+ 2 DeepRecursive.kt\nkotlin/DeepRecursiveScopeImpl\n*L\n1#1,161:1\n182#2,6:162\n*E\n"})
    /* renamed from: kotlin.n$a */
    public static final class a implements InterfaceC35446e<Object> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC35450i f133757a;

        /* renamed from: b */
        public final /* synthetic */ C35697n f133758b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39215q f133759c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC35446e f133760d;

        public a(InterfaceC35450i interfaceC35450i, C35697n c35697n, InterfaceC39215q interfaceC39215q, InterfaceC35446e interfaceC35446e) {
            this.f133757a = interfaceC35450i;
            this.f133758b = c35697n;
            this.f133759c = interfaceC39215q;
            this.f133760d = interfaceC35446e;
        }

        @Override // kotlin.coroutines.InterfaceC35446e
        public InterfaceC35450i getContext() {
            return this.f133757a;
        }

        @Override // kotlin.coroutines.InterfaceC35446e
        public void resumeWith(Object obj) {
            this.f133758b.f133753a = this.f133759c;
            this.f133758b.f133755c = this.f133760d;
            this.f133758b.f133756d = obj;
        }
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    public void resumeWith(@NotNull Object obj) {
        this.f133755c = null;
        this.f133756d = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C35697n(@NotNull InterfaceC39215q<? super AbstractC35694m<T, R>, ? super T, ? super InterfaceC35446e<? super R>, ? extends Object> block, T t11) {
        super(null);
        C35645f0.m144276p(block, "block");
        this.f133753a = block;
        this.f133754b = t11;
        C35645f0.m144274n(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.f133755c = this;
        this.f133756d = C35690l.f133750a;
    }

    @Override // kotlin.AbstractC35694m
    @Nullable
    /* renamed from: a */
    public Object mo144563a(T t11, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        C35645f0.m144274n(interfaceC35446e, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.f133755c = interfaceC35446e;
        this.f133754b = t11;
        Object objM143544l = C35460b.m143544l();
        if (objM143544l == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return objM143544l;
    }

    /* renamed from: g */
    public final InterfaceC35446e<Object> m144589g(InterfaceC39215q<? super AbstractC35694m<?, ?>, Object, ? super InterfaceC35446e<Object>, ? extends Object> interfaceC39215q, InterfaceC35446e<Object> interfaceC35446e) {
        return new a(EmptyCoroutineContext.INSTANCE, this, interfaceC39215q, interfaceC35446e);
    }

    @Override // kotlin.coroutines.InterfaceC35446e
    @NotNull
    public InterfaceC35450i getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    /* renamed from: h */
    public final R m144590h() throws Throwable {
        while (true) {
            R r11 = (R) this.f133756d;
            InterfaceC35446e<Object> interfaceC35446e = this.f133755c;
            if (interfaceC35446e == null) {
                C35328a1.m140697n(r11);
                return r11;
            }
            if (Result.m170508equalsimpl0(C35690l.f133750a, r11)) {
                try {
                    InterfaceC39215q<? super AbstractC35694m<?, ?>, Object, ? super InterfaceC35446e<Object>, ? extends Object> interfaceC39215q = this.f133753a;
                    Object obj = this.f133754b;
                    Object objM143543k = !(interfaceC39215q instanceof BaseContinuationImpl) ? IntrinsicsKt__IntrinsicsJvmKt.m143543k(interfaceC39215q, this, obj, interfaceC35446e) : ((InterfaceC39215q) C35679w0.m144486q(interfaceC39215q, 3)).invoke(this, obj, interfaceC35446e);
                    if (objM143543k != C35460b.m143544l()) {
                        Result.C35324a c35324a = Result.Companion;
                        interfaceC35446e.resumeWith(Result.m170506constructorimpl(objM143543k));
                    }
                } catch (Throwable th2) {
                    Result.C35324a c35324a2 = Result.Companion;
                    interfaceC35446e.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(th2)));
                }
            } else {
                this.f133756d = C35690l.f133750a;
                interfaceC35446e.resumeWith(r11);
            }
        }
    }

    @Override // kotlin.AbstractC35694m
    @Nullable
    /* renamed from: b */
    public <U, S> Object mo144564b(@NotNull C35686k<U, S> c35686k, U u11, @NotNull InterfaceC35446e<? super S> interfaceC35446e) {
        InterfaceC39215q<AbstractC35694m<U, S>, U, InterfaceC35446e<? super S>, Object> interfaceC39215qM144527a = c35686k.m144527a();
        C35645f0.m144274n(interfaceC39215qM144527a, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.coroutines.SuspendFunction2<kotlin.DeepRecursiveScope<*, *>, kotlin.Any?, kotlin.Any?>");
        InterfaceC39215q<? super AbstractC35694m<?, ?>, Object, ? super InterfaceC35446e<Object>, ? extends Object> interfaceC39215q = this.f133753a;
        if (interfaceC39215qM144527a != interfaceC39215q) {
            this.f133753a = interfaceC39215qM144527a;
            C35645f0.m144274n(interfaceC35446e, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            this.f133755c = m144589g(interfaceC39215q, interfaceC35446e);
        } else {
            C35645f0.m144274n(interfaceC35446e, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            this.f133755c = interfaceC35446e;
        }
        this.f133754b = u11;
        Object objM143544l = C35460b.m143544l();
        if (objM143544l == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return objM143544l;
    }
}
