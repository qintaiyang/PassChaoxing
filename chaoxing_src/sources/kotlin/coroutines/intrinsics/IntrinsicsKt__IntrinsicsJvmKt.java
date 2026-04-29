package kotlin.coroutines.intrinsics;

import h50.C33548f;
import j50.InterfaceC35063f;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC36762y0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.RestrictedContinuationImpl;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35679w0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n1#1,269:1\n204#1,4:270\n225#1:274\n204#1,4:275\n225#1:279\n*S KotlinDebug\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n130#1:270,4\n130#1:274\n165#1:275,4\n165#1:279\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class IntrinsicsKt__IntrinsicsJvmKt {
    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: b */
    public static <T> InterfaceC35446e<C35487h2> m143534b(@NotNull final InterfaceC39210l<? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39210l, @NotNull InterfaceC35446e<? super T> completion) {
        C35645f0.m144276p(interfaceC39210l, "<this>");
        C35645f0.m144276p(completion, "completion");
        final InterfaceC35446e<?> interfaceC35446eM135798a = C33548f.m135798a(completion);
        if (interfaceC39210l instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) interfaceC39210l).create(interfaceC35446eM135798a);
        }
        final InterfaceC35450i context = interfaceC35446eM135798a.getContext();
        return context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(interfaceC35446eM135798a, interfaceC39210l) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$1
            final /* synthetic */ InterfaceC39210l $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC35446eM135798a);
                this.$this_createCoroutineUnintercepted$inlined = interfaceC39210l;
                C35645f0.m144274n(interfaceC35446eM135798a, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object obj) throws Throwable {
                int i11 = this.label;
                if (i11 == 0) {
                    this.label = 1;
                    C35328a1.m140697n(obj);
                    C35645f0.m144274n(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                    return ((InterfaceC39210l) C35679w0.m144486q(this.$this_createCoroutineUnintercepted$inlined, 1)).invoke(this);
                }
                if (i11 != 1) {
                    throw new IllegalStateException("This coroutine had already completed");
                }
                this.label = 2;
                C35328a1.m140697n(obj);
                return obj;
            }
        } : new ContinuationImpl(interfaceC35446eM135798a, context, interfaceC39210l) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$2
            final /* synthetic */ InterfaceC39210l $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC35446eM135798a, context);
                this.$this_createCoroutineUnintercepted$inlined = interfaceC39210l;
                C35645f0.m144274n(interfaceC35446eM135798a, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object obj) throws Throwable {
                int i11 = this.label;
                if (i11 == 0) {
                    this.label = 1;
                    C35328a1.m140697n(obj);
                    C35645f0.m144274n(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function1<kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                    return ((InterfaceC39210l) C35679w0.m144486q(this.$this_createCoroutineUnintercepted$inlined, 1)).invoke(this);
                }
                if (i11 != 1) {
                    throw new IllegalStateException("This coroutine had already completed");
                }
                this.label = 2;
                C35328a1.m140697n(obj);
                return obj;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: c */
    public static <R, T> InterfaceC35446e<C35487h2> m143535c(@NotNull final InterfaceC39214p<? super R, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, final R r11, @NotNull InterfaceC35446e<? super T> completion) {
        C35645f0.m144276p(interfaceC39214p, "<this>");
        C35645f0.m144276p(completion, "completion");
        final InterfaceC35446e<?> interfaceC35446eM135798a = C33548f.m135798a(completion);
        if (interfaceC39214p instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) interfaceC39214p).create(r11, interfaceC35446eM135798a);
        }
        final InterfaceC35450i context = interfaceC35446eM135798a.getContext();
        return context == EmptyCoroutineContext.INSTANCE ? new RestrictedContinuationImpl(interfaceC35446eM135798a, interfaceC39214p, r11) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3
            final /* synthetic */ Object $receiver$inlined;
            final /* synthetic */ InterfaceC39214p $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC35446eM135798a);
                this.$this_createCoroutineUnintercepted$inlined = interfaceC39214p;
                this.$receiver$inlined = r11;
                C35645f0.m144274n(interfaceC35446eM135798a, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object obj) throws Throwable {
                int i11 = this.label;
                if (i11 == 0) {
                    this.label = 1;
                    C35328a1.m140697n(obj);
                    C35645f0.m144274n(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                    return ((InterfaceC39214p) C35679w0.m144486q(this.$this_createCoroutineUnintercepted$inlined, 2)).invoke(this.$receiver$inlined, this);
                }
                if (i11 != 1) {
                    throw new IllegalStateException("This coroutine had already completed");
                }
                this.label = 2;
                C35328a1.m140697n(obj);
                return obj;
            }
        } : new ContinuationImpl(interfaceC35446eM135798a, context, interfaceC39214p, r11) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4
            final /* synthetic */ Object $receiver$inlined;
            final /* synthetic */ InterfaceC39214p $this_createCoroutineUnintercepted$inlined;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC35446eM135798a, context);
                this.$this_createCoroutineUnintercepted$inlined = interfaceC39214p;
                this.$receiver$inlined = r11;
                C35645f0.m144274n(interfaceC35446eM135798a, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object obj) throws Throwable {
                int i11 = this.label;
                if (i11 == 0) {
                    this.label = 1;
                    C35328a1.m140697n(obj);
                    C35645f0.m144274n(this.$this_createCoroutineUnintercepted$inlined, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                    return ((InterfaceC39214p) C35679w0.m144486q(this.$this_createCoroutineUnintercepted$inlined, 2)).invoke(this.$receiver$inlined, this);
                }
                if (i11 != 1) {
                    throw new IllegalStateException("This coroutine had already completed");
                }
                this.label = 2;
                C35328a1.m140697n(obj);
                return obj;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: e */
    public static <T> InterfaceC35446e<T> m143537e(@NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        InterfaceC35446e<T> interfaceC35446e2;
        C35645f0.m144276p(interfaceC35446e, "<this>");
        ContinuationImpl continuationImpl = interfaceC35446e instanceof ContinuationImpl ? (ContinuationImpl) interfaceC35446e : null;
        return (continuationImpl == null || (interfaceC35446e2 = (InterfaceC35446e<T>) continuationImpl.intercepted()) == null) ? interfaceC35446e : interfaceC35446e2;
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: f */
    public static final <T> Object m143538f(InterfaceC39210l<? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39210l, InterfaceC35446e<? super T> completion) {
        C35645f0.m144276p(interfaceC39210l, "<this>");
        C35645f0.m144276p(completion, "completion");
        return !(interfaceC39210l instanceof BaseContinuationImpl) ? m143541i(interfaceC39210l, completion) : ((InterfaceC39210l) C35679w0.m144486q(interfaceC39210l, 1)).invoke(completion);
    }

    @InterfaceC35332b1(version = "1.3")
    @InterfaceC35063f
    /* renamed from: g */
    public static final <R, T> Object m143539g(InterfaceC39214p<? super R, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, R r11, InterfaceC35446e<? super T> completion) {
        C35645f0.m144276p(interfaceC39214p, "<this>");
        C35645f0.m144276p(completion, "completion");
        return !(interfaceC39214p instanceof BaseContinuationImpl) ? m143542j(interfaceC39214p, r11, completion) : ((InterfaceC39214p) C35679w0.m144486q(interfaceC39214p, 2)).invoke(r11, completion);
    }

    @InterfaceC35063f
    /* renamed from: h */
    public static final <R, P, T> Object m143540h(InterfaceC39215q<? super R, ? super P, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39215q, R r11, P p11, InterfaceC35446e<? super T> completion) {
        C35645f0.m144276p(interfaceC39215q, "<this>");
        C35645f0.m144276p(completion, "completion");
        return !(interfaceC39215q instanceof BaseContinuationImpl) ? m143543k(interfaceC39215q, r11, p11, completion) : ((InterfaceC39215q) C35679w0.m144486q(interfaceC39215q, 3)).invoke(r11, p11, completion);
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: i */
    public static final <T> Object m143541i(@NotNull InterfaceC39210l<? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39210l, @NotNull InterfaceC35446e<? super T> completion) {
        C35645f0.m144276p(interfaceC39210l, "<this>");
        C35645f0.m144276p(completion, "completion");
        return ((InterfaceC39210l) C35679w0.m144486q(interfaceC39210l, 1)).invoke(m143536d(C33548f.m135798a(completion)));
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: j */
    public static final <R, T> Object m143542j(@NotNull InterfaceC39214p<? super R, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, R r11, @NotNull InterfaceC35446e<? super T> completion) {
        C35645f0.m144276p(interfaceC39214p, "<this>");
        C35645f0.m144276p(completion, "completion");
        return ((InterfaceC39214p) C35679w0.m144486q(interfaceC39214p, 2)).invoke(r11, m143536d(C33548f.m135798a(completion)));
    }

    @InterfaceC36762y0
    @Nullable
    /* renamed from: k */
    public static <R, P, T> Object m143543k(@NotNull InterfaceC39215q<? super R, ? super P, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39215q, R r11, P p11, @NotNull InterfaceC35446e<? super T> completion) {
        C35645f0.m144276p(interfaceC39215q, "<this>");
        C35645f0.m144276p(completion, "completion");
        return ((InterfaceC39215q) C35679w0.m144486q(interfaceC39215q, 3)).invoke(r11, p11, m143536d(C33548f.m135798a(completion)));
    }

    @InterfaceC35332b1(version = "1.3")
    /* renamed from: a */
    public static final <T> InterfaceC35446e<C35487h2> m143533a(final InterfaceC35446e<? super T> interfaceC35446e, final InterfaceC39210l<? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39210l) {
        final InterfaceC35450i context = interfaceC35446e.getContext();
        if (context == EmptyCoroutineContext.INSTANCE) {
            return new RestrictedContinuationImpl(interfaceC35446e, interfaceC39210l) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$1
                final /* synthetic */ InterfaceC39210l<InterfaceC35446e<? super T>, Object> $block;
                private int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(interfaceC35446e);
                    this.$block = interfaceC39210l;
                    C35645f0.m144274n(interfaceC35446e, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public Object invokeSuspend(Object obj) throws Throwable {
                    int i11 = this.label;
                    if (i11 == 0) {
                        this.label = 1;
                        C35328a1.m140697n(obj);
                        return this.$block.invoke(this);
                    }
                    if (i11 != 1) {
                        throw new IllegalStateException("This coroutine had already completed");
                    }
                    this.label = 2;
                    C35328a1.m140697n(obj);
                    return obj;
                }
            };
        }
        return new ContinuationImpl(interfaceC35446e, context, interfaceC39210l) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2
            final /* synthetic */ InterfaceC39210l<InterfaceC35446e<? super T>, Object> $block;
            private int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(interfaceC35446e, context);
                this.$block = interfaceC39210l;
                C35645f0.m144274n(interfaceC35446e, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object obj) throws Throwable {
                int i11 = this.label;
                if (i11 == 0) {
                    this.label = 1;
                    C35328a1.m140697n(obj);
                    return this.$block.invoke(this);
                }
                if (i11 != 1) {
                    throw new IllegalStateException("This coroutine had already completed");
                }
                this.label = 2;
                C35328a1.m140697n(obj);
                return obj;
            }
        };
    }

    /* renamed from: d */
    public static final <T> InterfaceC35446e<T> m143536d(final InterfaceC35446e<? super T> interfaceC35446e) {
        final InterfaceC35450i context = interfaceC35446e.getContext();
        if (context == EmptyCoroutineContext.INSTANCE) {
            return new RestrictedContinuationImpl(interfaceC35446e) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(interfaceC35446e);
                    C35645f0.m144274n(interfaceC35446e, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public Object invokeSuspend(Object obj) throws Throwable {
                    C35328a1.m140697n(obj);
                    return obj;
                }
            };
        }
        return new ContinuationImpl(interfaceC35446e, context) { // from class: kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC35446e, context);
                C35645f0.m144274n(interfaceC35446e, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public Object invokeSuspend(Object obj) throws Throwable {
                C35328a1.m140697n(obj);
                return obj;
            }
        };
    }
}
