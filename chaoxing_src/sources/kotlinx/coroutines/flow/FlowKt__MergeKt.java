package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC35330b;
import kotlin.collections.C35340a0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37170s1;
import kotlinx.coroutines.InterfaceC37219t1;
import kotlinx.coroutines.flow.internal.ChannelFlowMerge;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;
import kotlinx.coroutines.internal.C37069s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n53#2:219\n55#2:223\n53#2:224\n55#2:228\n50#3:220\n55#3:222\n50#3:225\n55#3:227\n107#4:221\n107#4:226\n107#4:229\n1#5:230\n*S KotlinDebug\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n*L\n47#1:219\n47#1:223\n74#1:224\n74#1:228\n47#1:220\n47#1:222\n74#1:225\n74#1:227\n47#1:221\n74#1:226\n82#1:229\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__MergeKt {

    /* renamed from: a */
    public static final int f136969a = C37069s0.m152566b(C36953g.f137083a, 16, 1, Integer.MAX_VALUE);

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n*L\n1#1,113:1\n83#2,2:114\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__MergeKt$a */
    public static final class C36896a<T> implements InterfaceC36951e<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36951e f136978a;

        public C36896a(InterfaceC36951e interfaceC36951e) {
            this.f136978a = interfaceC36951e;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36951e
        @Nullable
        public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            Object objCollect = this.f136978a.collect(new FlowKt__MergeKt$flattenConcat$1$1(interfaceC36952f), interfaceC35446e);
            return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
        }
    }

    @InterfaceC37170s1
    @NotNull
    /* renamed from: a */
    public static final <T, R> InterfaceC36951e<R> m151874a(@NotNull final InterfaceC36951e<? extends T> interfaceC36951e, @NotNull final InterfaceC39214p<? super T, ? super InterfaceC35446e<? super InterfaceC36951e<? extends R>>, ? extends Object> interfaceC39214p) {
        return C36953g.m152090G0(new InterfaceC36951e<InterfaceC36951e<? extends R>>() { // from class: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,222:1\n54#2:223\n*E\n"})
            /* renamed from: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2 */
            public static final class C368942<T> implements InterfaceC36952f {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC36952f f136972a;

                /* renamed from: b */
                public final /* synthetic */ InterfaceC39214p f136973b;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2", m135786f = "Merge.kt", m135787i = {}, m135788l = {223, 223}, m135789m = "emit", m135790n = {}, m135791s = {})
                /* renamed from: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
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
                        return C368942.this.emit(null, this);
                    }
                }

                public C368942(InterfaceC36952f interfaceC36952f, InterfaceC39214p interfaceC39214p) {
                    this.f136972a = interfaceC36952f;
                    this.f136973b = interfaceC39214p;
                }

                /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
                
                    if (r7.emit(r8, r0) == r1) goto L22;
                 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.InterfaceC36952f
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, @NotNull InterfaceC35446e interfaceC35446e) throws Throwable {
                    AnonymousClass1 anonymousClass1;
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
                        InterfaceC36952f interfaceC36952f2 = this.f136972a;
                        InterfaceC39214p interfaceC39214p = this.f136973b;
                        anonymousClass1.L$0 = interfaceC36952f2;
                        anonymousClass1.label = 1;
                        Object objInvoke = interfaceC39214p.invoke(obj, anonymousClass1);
                        if (objInvoke != objM143544l) {
                            obj2 = objInvoke;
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
                    InterfaceC36952f interfaceC36952f3 = (InterfaceC36952f) anonymousClass1.L$0;
                    C35328a1.m140697n(obj2);
                    interfaceC36952f = interfaceC36952f3;
                    anonymousClass1.L$0 = null;
                    anonymousClass1.label = 2;
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC36951e
            @Nullable
            public Object collect(@NotNull InterfaceC36952f interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
                Object objCollect = interfaceC36951e.collect(new C368942(interfaceC36952f, interfaceC39214p), interfaceC35446e);
                return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
            }
        });
    }

    @InterfaceC37170s1
    @NotNull
    /* renamed from: b */
    public static final <T, R> InterfaceC36951e<R> m151875b(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @InterfaceC35330b @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super InterfaceC36951e<? extends R>>, ? extends Object> interfaceC39214p) {
        return C36953g.m152164d2(interfaceC36951e, new FlowKt__MergeKt$flatMapLatest$1(interfaceC39214p, null));
    }

    @InterfaceC37170s1
    @NotNull
    /* renamed from: c */
    public static final <T, R> InterfaceC36951e<R> m151876c(@NotNull final InterfaceC36951e<? extends T> interfaceC36951e, int i11, @NotNull final InterfaceC39214p<? super T, ? super InterfaceC35446e<? super InterfaceC36951e<? extends R>>, ? extends Object> interfaceC39214p) {
        return C36953g.m152093H0(new InterfaceC36951e<InterfaceC36951e<? extends R>>() { // from class: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,222:1\n54#2:223\n*E\n"})
            /* renamed from: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2 */
            public static final class C368952<T> implements InterfaceC36952f {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC36952f f136976a;

                /* renamed from: b */
                public final /* synthetic */ InterfaceC39214p f136977b;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @InterfaceC35673t0({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2", m135786f = "Merge.kt", m135787i = {}, m135788l = {223, 223}, m135789m = "emit", m135790n = {}, m135791s = {})
                /* renamed from: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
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
                        return C368952.this.emit(null, this);
                    }
                }

                public C368952(InterfaceC36952f interfaceC36952f, InterfaceC39214p interfaceC39214p) {
                    this.f136976a = interfaceC36952f;
                    this.f136977b = interfaceC39214p;
                }

                /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
                
                    if (r7.emit(r8, r0) == r1) goto L22;
                 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.InterfaceC36952f
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, @NotNull InterfaceC35446e interfaceC35446e) throws Throwable {
                    AnonymousClass1 anonymousClass1;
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
                        InterfaceC36952f interfaceC36952f2 = this.f136976a;
                        InterfaceC39214p interfaceC39214p = this.f136977b;
                        anonymousClass1.L$0 = interfaceC36952f2;
                        anonymousClass1.label = 1;
                        Object objInvoke = interfaceC39214p.invoke(obj, anonymousClass1);
                        if (objInvoke != objM143544l) {
                            obj2 = objInvoke;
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
                    InterfaceC36952f interfaceC36952f3 = (InterfaceC36952f) anonymousClass1.L$0;
                    C35328a1.m140697n(obj2);
                    interfaceC36952f = interfaceC36952f3;
                    anonymousClass1.L$0 = null;
                    anonymousClass1.label = 2;
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC36951e
            @Nullable
            public Object collect(@NotNull InterfaceC36952f interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
                Object objCollect = interfaceC36951e.collect(new C368952(interfaceC36952f, interfaceC39214p), interfaceC35446e);
                return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
            }
        }, i11);
    }

    /* renamed from: d */
    public static /* synthetic */ InterfaceC36951e m151877d(InterfaceC36951e interfaceC36951e, int i11, InterfaceC39214p interfaceC39214p, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = f136969a;
        }
        return C36953g.m152081D0(interfaceC36951e, i11, interfaceC39214p);
    }

    @InterfaceC37170s1
    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC36951e<T> m151878e(@NotNull InterfaceC36951e<? extends InterfaceC36951e<? extends T>> interfaceC36951e) {
        return new C36896a(interfaceC36951e);
    }

    @InterfaceC37170s1
    @NotNull
    /* renamed from: f */
    public static final <T> InterfaceC36951e<T> m151879f(@NotNull InterfaceC36951e<? extends InterfaceC36951e<? extends T>> interfaceC36951e, int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException(("Expected positive concurrency level, but had " + i11).toString());
        }
        if (i11 == 1) {
            return C36953g.m152090G0(interfaceC36951e);
        }
        return new ChannelFlowMerge(interfaceC36951e, i11, null, 0, null, 28, null);
    }

    /* renamed from: g */
    public static /* synthetic */ InterfaceC36951e m151880g(InterfaceC36951e interfaceC36951e, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = f136969a;
        }
        return C36953g.m152093H0(interfaceC36951e, i11);
    }

    /* renamed from: h */
    public static final int m151881h() {
        return f136969a;
    }

    @InterfaceC37170s1
    @NotNull
    /* renamed from: k */
    public static final <T, R> InterfaceC36951e<R> m151884k(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @InterfaceC35330b @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p) {
        return C36953g.m152164d2(interfaceC36951e, new FlowKt__MergeKt$mapLatest$1(interfaceC39214p, null));
    }

    @NotNull
    /* renamed from: l */
    public static final <T> InterfaceC36951e<T> m151885l(@NotNull Iterable<? extends InterfaceC36951e<? extends T>> iterable) {
        return new ChannelLimitedFlowMerge(iterable, null, 0, null, 14, null);
    }

    @InterfaceC37170s1
    @NotNull
    /* renamed from: n */
    public static final <T, R> InterfaceC36951e<R> m151887n(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @InterfaceC35330b @NotNull InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q) {
        return new ChannelFlowTransformLatest(interfaceC39215q, interfaceC36951e, null, 0, null, 28, null);
    }

    @NotNull
    /* renamed from: m */
    public static final <T> InterfaceC36951e<T> m151886m(@NotNull InterfaceC36951e<? extends T>... interfaceC36951eArr) {
        return C36953g.m152147Z0(C35340a0.m141063K5(interfaceC36951eArr));
    }

    @InterfaceC37219t1
    /* renamed from: i */
    public static /* synthetic */ void m151882i() {
    }

    @InterfaceC37219t1
    /* renamed from: j */
    public static /* synthetic */ void m151883j() {
    }
}
