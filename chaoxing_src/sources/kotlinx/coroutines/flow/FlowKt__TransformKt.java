package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC35330b;
import kotlin.collections.C35435z0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.InterfaceC35725d;
import kotlinx.coroutines.flow.internal.C36976l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,136:1\n21#1:143\n23#1:147\n21#1:148\n23#1:152\n50#2:137\n55#2:139\n50#2:140\n55#2:142\n50#2:144\n55#2:146\n50#2:149\n55#2:151\n50#2:153\n55#2:155\n50#2:156\n55#2:158\n50#2:159\n55#2:161\n50#2:163\n55#2:165\n107#3:138\n107#3:141\n107#3:145\n107#3:150\n107#3:154\n107#3:157\n107#3:160\n107#3:162\n107#3:164\n107#3:166\n107#3:167\n*S KotlinDebug\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n36#1:143\n36#1:147\n41#1:148\n41#1:152\n21#1:137\n21#1:139\n28#1:140\n28#1:142\n36#1:144\n36#1:146\n41#1:149\n41#1:151\n46#1:153\n46#1:155\n53#1:156\n53#1:158\n60#1:159\n60#1:161\n78#1:163\n78#1:165\n21#1:138\n28#1:141\n36#1:145\n41#1:150\n46#1:154\n53#1:157\n60#1:160\n68#1:162\n78#1:164\n105#1:166\n125#1:167\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__TransformKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,113:1\n126#2,10:114\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$a */
    public static final class C36922a<T> implements InterfaceC36951e<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36951e f137029a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39215q f137030b;

        public C36922a(InterfaceC36951e interfaceC36951e, InterfaceC39215q interfaceC39215q) {
            this.f137029a = interfaceC36951e;
            this.f137030b = interfaceC39215q;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36951e
        @Nullable
        public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = (T) C36976l.f137128a;
            Object objCollect = this.f137029a.collect(new FlowKt__TransformKt$runningReduce$1$1(objectRef, this.f137030b, interfaceC36952f), interfaceC35446e);
            return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,113:1\n69#2,5:114\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$b */
    public static final class C36923b<T> implements InterfaceC36951e<C35435z0<? extends T>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36951e f137031a;

        public C36923b(InterfaceC36951e interfaceC36951e) {
            this.f137031a = interfaceC36951e;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36951e
        @Nullable
        public Object collect(@NotNull InterfaceC36952f<? super C35435z0<? extends T>> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            Object objCollect = this.f137031a.collect(new FlowKt__TransformKt$withIndex$1$1(interfaceC36952f, new Ref.IntRef()), interfaceC35446e);
            return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC36951e<T> m151948a(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p) {
        return new FlowKt__TransformKt$filter$$inlined$unsafeTransform$1(interfaceC36951e, interfaceC39214p);
    }

    @NotNull
    /* renamed from: c */
    public static final <R> InterfaceC36951e<R> m151950c(@NotNull final InterfaceC36951e<?> interfaceC36951e, @NotNull final InterfaceC35725d<R> interfaceC35725d) {
        return (InterfaceC36951e<R>) new InterfaceC36951e<Object>() { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$2

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,222:1\n22#2:223\n41#2:224\n23#2:225\n*E\n"})
            /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$2$2 */
            public static final class C369122<T> implements InterfaceC36952f {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC36952f f137006a;

                /* renamed from: b */
                public final /* synthetic */ InterfaceC35725d f137007b;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$2$2", m135786f = "Transform.kt", m135787i = {}, m135788l = {223}, m135789m = "emit", m135790n = {}, m135791s = {})
                /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$$inlined$filter$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC35446e interfaceC35446e) {
                        super(interfaceC35446e);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C369122.this.emit(null, this);
                    }
                }

                public C369122(InterfaceC36952f interfaceC36952f, InterfaceC35725d interfaceC35725d) {
                    this.f137006a = interfaceC36952f;
                    this.f137007b = interfaceC35725d;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.InterfaceC36952f
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, @NotNull InterfaceC35446e interfaceC35446e) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    if (interfaceC35446e instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) interfaceC35446e;
                        int i11 = anonymousClass1.label;
                        if ((i11 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i11 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(interfaceC35446e);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objM143544l = C35460b.m143544l();
                    int i12 = anonymousClass1.label;
                    if (i12 == 0) {
                        C35328a1.m140697n(obj2);
                        InterfaceC36952f interfaceC36952f = this.f137006a;
                        if (this.f137007b.mo144417D(obj)) {
                            anonymousClass1.label = 1;
                            if (interfaceC36952f.emit(obj, anonymousClass1) == objM143544l) {
                                return objM143544l;
                            }
                        }
                    } else {
                        if (i12 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C35328a1.m140697n(obj2);
                    }
                    return C35487h2.f133515a;
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC36951e
            @Nullable
            public Object collect(@NotNull InterfaceC36952f<? super Object> interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
                Object objCollect = interfaceC36951e.collect(new C369122(interfaceC36952f, interfaceC35725d), interfaceC35446e);
                return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
            }
        };
    }

    @NotNull
    /* renamed from: d */
    public static final <T> InterfaceC36951e<T> m151951d(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p) {
        return new FlowKt__TransformKt$filterNot$$inlined$unsafeTransform$1(interfaceC36951e, interfaceC39214p);
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC36951e<T> m151952e(@NotNull final InterfaceC36951e<? extends T> interfaceC36951e) {
        return new InterfaceC36951e<T>() { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,222:1\n47#2,2:223\n*E\n"})
            /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2 */
            public static final class C369152<T> implements InterfaceC36952f {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC36952f f137013a;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", m135786f = "Transform.kt", m135787i = {}, m135788l = {223}, m135789m = "emit", m135790n = {}, m135791s = {})
                /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC35446e interfaceC35446e) {
                        super(interfaceC35446e);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C369152.this.emit(null, this);
                    }
                }

                public C369152(InterfaceC36952f interfaceC36952f) {
                    this.f137013a = interfaceC36952f;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.InterfaceC36952f
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    if (interfaceC35446e instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) interfaceC35446e;
                        int i11 = anonymousClass1.label;
                        if ((i11 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i11 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(interfaceC35446e);
                        }
                    }
                    Object obj = anonymousClass1.result;
                    Object objM143544l = C35460b.m143544l();
                    int i12 = anonymousClass1.label;
                    if (i12 == 0) {
                        C35328a1.m140697n(obj);
                        InterfaceC36952f interfaceC36952f = this.f137013a;
                        if (t11 != null) {
                            anonymousClass1.label = 1;
                            if (interfaceC36952f.emit(t11, anonymousClass1) == objM143544l) {
                                return objM143544l;
                            }
                        }
                    } else {
                        if (i12 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C35328a1.m140697n(obj);
                    }
                    return C35487h2.f133515a;
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC36951e
            @Nullable
            public Object collect(@NotNull InterfaceC36952f interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
                Object objCollect = interfaceC36951e.collect(new C369152(interfaceC36952f), interfaceC35446e);
                return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
            }
        };
    }

    @NotNull
    /* renamed from: f */
    public static final <T, R> InterfaceC36951e<R> m151953f(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p) {
        return new FlowKt__TransformKt$map$$inlined$unsafeTransform$1(interfaceC36951e, interfaceC39214p);
    }

    @NotNull
    /* renamed from: g */
    public static final <T, R> InterfaceC36951e<R> m151954g(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p) {
        return new FlowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1(interfaceC36951e, interfaceC39214p);
    }

    @NotNull
    /* renamed from: h */
    public static final <T> InterfaceC36951e<T> m151955h(@NotNull final InterfaceC36951e<? extends T> interfaceC36951e, @NotNull final InterfaceC39214p<? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        return new InterfaceC36951e<T>() { // from class: kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,222:1\n79#2,2:223\n*E\n"})
            /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2 */
            public static final class C369202<T> implements InterfaceC36952f {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC36952f f137024a;

                /* renamed from: b */
                public final /* synthetic */ InterfaceC39214p f137025b;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", m135786f = "Transform.kt", m135787i = {0, 0}, m135788l = {223, 224}, m135789m = "emit", m135790n = {"value", "$this$onEach_u24lambda_u248"}, m135791s = {"L$0", "L$1"})
                /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC35446e interfaceC35446e) {
                        super(interfaceC35446e);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C369202.this.emit(null, this);
                    }
                }

                public C369202(InterfaceC36952f interfaceC36952f, InterfaceC39214p interfaceC39214p) {
                    this.f137024a = interfaceC36952f;
                    this.f137025b = interfaceC39214p;
                }

                /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
                
                    if (r6.emit(r2, r0) == r1) goto L22;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.InterfaceC36952f
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    Object obj;
                    InterfaceC36952f interfaceC36952f;
                    if (interfaceC35446e instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) interfaceC35446e;
                        int i11 = anonymousClass1.label;
                        if ((i11 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i11 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(interfaceC35446e);
                        }
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objM143544l = C35460b.m143544l();
                    int i12 = anonymousClass1.label;
                    if (i12 == 0) {
                        C35328a1.m140697n(obj2);
                        InterfaceC36952f interfaceC36952f2 = this.f137024a;
                        InterfaceC39214p interfaceC39214p = this.f137025b;
                        anonymousClass1.L$0 = t11;
                        anonymousClass1.L$1 = interfaceC36952f2;
                        anonymousClass1.label = 1;
                        C35639c0.m144234e(6);
                        Object objInvoke = interfaceC39214p.invoke(t11, anonymousClass1);
                        C35639c0.m144234e(7);
                        if (objInvoke != objM143544l) {
                            obj = t11;
                            interfaceC36952f = interfaceC36952f2;
                        }
                        return objM143544l;
                    }
                    if (i12 != 1) {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C35328a1.m140697n(obj2);
                        return C35487h2.f133515a;
                    }
                    InterfaceC36952f interfaceC36952f3 = (InterfaceC36952f) anonymousClass1.L$1;
                    obj = anonymousClass1.L$0;
                    C35328a1.m140697n(obj2);
                    interfaceC36952f = interfaceC36952f3;
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 2;
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC36951e
            @Nullable
            public Object collect(@NotNull InterfaceC36952f interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
                Object objCollect = interfaceC36951e.collect(new C369202(interfaceC36952f, interfaceC39214p), interfaceC35446e);
                return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
            }
        };
    }

    @NotNull
    /* renamed from: i */
    public static final <T, R> InterfaceC36951e<R> m151956i(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, R r11, @InterfaceC35330b @NotNull InterfaceC39215q<? super R, ? super T, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q) {
        return new FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1(r11, interfaceC36951e, interfaceC39215q);
    }

    @NotNull
    /* renamed from: j */
    public static final <T> InterfaceC36951e<T> m151957j(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39215q<? super T, ? super T, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39215q) {
        return new C36922a(interfaceC36951e, interfaceC39215q);
    }

    @NotNull
    /* renamed from: l */
    public static final <T> InterfaceC36951e<C35435z0<T>> m151959l(@NotNull InterfaceC36951e<? extends T> interfaceC36951e) {
        return new C36923b(interfaceC36951e);
    }

    /* renamed from: b */
    public static final /* synthetic */ <R> InterfaceC36951e<R> m151949b(InterfaceC36951e<?> interfaceC36951e) {
        C35645f0.m144283w();
        return new FlowKt__TransformKt$filterIsInstance$$inlined$filter$1(interfaceC36951e);
    }

    @NotNull
    /* renamed from: k */
    public static final <T, R> InterfaceC36951e<R> m151958k(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, R r11, @InterfaceC35330b @NotNull InterfaceC39215q<? super R, ? super T, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q) {
        return C36953g.m152234z1(interfaceC36951e, r11, interfaceC39215q);
    }
}
