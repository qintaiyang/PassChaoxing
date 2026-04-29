package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC35330b;
import kotlin.collections.C35411r0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.flow.internal.CombineKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;
import q50.InterfaceC39216r;
import q50.InterfaceC39217s;
import q50.InterfaceC39218t;
import q50.InterfaceC39219u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,332:1\n272#1,3:334\n272#1,3:337\n261#1:340\n263#1:342\n272#1,3:343\n261#1:346\n263#1:348\n272#1,3:349\n261#1:352\n263#1:354\n272#1,3:355\n107#2:333\n107#2:341\n107#2:347\n107#2:353\n107#2:358\n107#2:359\n107#2:362\n37#3,2:360\n37#3,2:363\n*S KotlinDebug\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n75#1:334,3\n103#1:337,3\n119#1:340\n119#1:342\n138#1:343,3\n156#1:346\n156#1:348\n177#1:349,3\n197#1:352\n197#1:354\n220#1:355,3\n32#1:333\n119#1:341\n156#1:347\n197#1:353\n237#1:358\n261#1:359\n288#1:362\n287#1:360,2\n306#1:363,2\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__ZipKt {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,113:1\n33#2,2:114\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$a */
    public static final class C36935a<R> implements InterfaceC36951e<R> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36951e f137052a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC36951e f137053b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39215q f137054c;

        public C36935a(InterfaceC36951e interfaceC36951e, InterfaceC36951e interfaceC36951e2, InterfaceC39215q interfaceC39215q) {
            this.f137052a = interfaceC36951e;
            this.f137053b = interfaceC36951e2;
            this.f137054c = interfaceC39215q;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36951e
        @Nullable
        public Object collect(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            Object objM152254a = CombineKt.m152254a(interfaceC36952f, new InterfaceC36951e[]{this.f137052a, this.f137053b}, FlowKt__ZipKt.m151987r(), new FlowKt__ZipKt$combine$1$1(this.f137054c, null), interfaceC35446e);
            return objM152254a == C35460b.m143544l() ? objM152254a : C35487h2.f133515a;
        }
    }

    @NotNull
    /* renamed from: c */
    public static final <T1, T2, T3, T4, T5, R> InterfaceC36951e<R> m151972c(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @NotNull InterfaceC36951e<? extends T3> interfaceC36951e3, @NotNull InterfaceC36951e<? extends T4> interfaceC36951e4, @NotNull InterfaceC36951e<? extends T5> interfaceC36951e5, @NotNull final InterfaceC39218t<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39218t) {
        final InterfaceC36951e[] interfaceC36951eArr = {interfaceC36951e, interfaceC36951e2, interfaceC36951e3, interfaceC36951e4, interfaceC36951e5};
        return new InterfaceC36951e<R>() { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @InterfaceC35673t0({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineUnsafe$1$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,332:1\n198#2,6:333\n*E\n"})
            @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2", m135786f = "Zip.kt", m135787i = {}, m135788l = {333, 262}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
            /* renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2 */
            public static final class C369262 extends SuspendLambda implements InterfaceC39215q<InterfaceC36952f<? super R>, Object[], InterfaceC35446e<? super C35487h2>, Object> {
                final /* synthetic */ InterfaceC39218t $transform$inlined;
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C369262(InterfaceC35446e interfaceC35446e, InterfaceC39218t interfaceC39218t) {
                    super(3, interfaceC35446e);
                    this.$transform$inlined = interfaceC39218t;
                }

                @Override // q50.InterfaceC39215q
                @Nullable
                public final Object invoke(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @NotNull Object[] objArr, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
                    C369262 c369262 = new C369262(interfaceC35446e, this.$transform$inlined);
                    c369262.L$0 = interfaceC36952f;
                    c369262.L$1 = objArr;
                    return c369262.invokeSuspend(C35487h2.f133515a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x005d, code lost:
                
                    if (r1.emit(r12, r11) == r0) goto L15;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                    InterfaceC36952f interfaceC36952f;
                    C369262 c369262;
                    Object objM143544l = C35460b.m143544l();
                    int i11 = this.label;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            if (i11 == 2) {
                                C35328a1.m140697n(obj);
                                return C35487h2.f133515a;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC36952f = (InterfaceC36952f) this.L$0;
                        C35328a1.m140697n(obj);
                        c369262 = this;
                    } else {
                        C35328a1.m140697n(obj);
                        interfaceC36952f = (InterfaceC36952f) this.L$0;
                        Object[] objArr = (Object[]) this.L$1;
                        InterfaceC39218t interfaceC39218t = this.$transform$inlined;
                        Object obj2 = objArr[0];
                        Object obj3 = objArr[1];
                        Object obj4 = objArr[2];
                        Object obj5 = objArr[3];
                        Object obj6 = objArr[4];
                        this.L$0 = interfaceC36952f;
                        this.label = 1;
                        C35639c0.m144234e(6);
                        c369262 = this;
                        obj = interfaceC39218t.invoke(obj2, obj3, obj4, obj5, obj6, c369262);
                        C35639c0.m144234e(7);
                        if (obj != objM143544l) {
                        }
                        return objM143544l;
                    }
                    c369262.L$0 = null;
                    c369262.label = 2;
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC36951e
            @Nullable
            public Object collect(@NotNull InterfaceC36952f interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
                Object objM152254a = CombineKt.m152254a(interfaceC36952f, interfaceC36951eArr, FlowKt__ZipKt.m151987r(), new C369262(null, interfaceC39218t), interfaceC35446e);
                return objM152254a == C35460b.m143544l() ? objM152254a : C35487h2.f133515a;
            }
        };
    }

    @NotNull
    /* renamed from: d */
    public static final <T1, T2, T3, T4, R> InterfaceC36951e<R> m151973d(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @NotNull InterfaceC36951e<? extends T3> interfaceC36951e3, @NotNull InterfaceC36951e<? extends T4> interfaceC36951e4, @NotNull final InterfaceC39217s<? super T1, ? super T2, ? super T3, ? super T4, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39217s) {
        final InterfaceC36951e[] interfaceC36951eArr = {interfaceC36951e, interfaceC36951e2, interfaceC36951e3, interfaceC36951e4};
        return new InterfaceC36951e<R>() { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @InterfaceC35673t0({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineUnsafe$1$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,332:1\n157#2,5:333\n*E\n"})
            @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2$2", m135786f = "Zip.kt", m135787i = {}, m135788l = {333, 262}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
            /* renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2$2 */
            public static final class C369252 extends SuspendLambda implements InterfaceC39215q<InterfaceC36952f<? super R>, Object[], InterfaceC35446e<? super C35487h2>, Object> {
                final /* synthetic */ InterfaceC39217s $transform$inlined;
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C369252(InterfaceC35446e interfaceC35446e, InterfaceC39217s interfaceC39217s) {
                    super(3, interfaceC35446e);
                    this.$transform$inlined = interfaceC39217s;
                }

                @Override // q50.InterfaceC39215q
                @Nullable
                public final Object invoke(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @NotNull Object[] objArr, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
                    C369252 c369252 = new C369252(interfaceC35446e, this.$transform$inlined);
                    c369252.L$0 = interfaceC36952f;
                    c369252.L$1 = objArr;
                    return c369252.invokeSuspend(C35487h2.f133515a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x005a, code lost:
                
                    if (r1.emit(r11, r10) == r0) goto L15;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                    InterfaceC36952f interfaceC36952f;
                    C369252 c369252;
                    Object objM143544l = C35460b.m143544l();
                    int i11 = this.label;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            if (i11 == 2) {
                                C35328a1.m140697n(obj);
                                return C35487h2.f133515a;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC36952f = (InterfaceC36952f) this.L$0;
                        C35328a1.m140697n(obj);
                        c369252 = this;
                    } else {
                        C35328a1.m140697n(obj);
                        interfaceC36952f = (InterfaceC36952f) this.L$0;
                        Object[] objArr = (Object[]) this.L$1;
                        InterfaceC39217s interfaceC39217s = this.$transform$inlined;
                        Object obj2 = objArr[0];
                        Object obj3 = objArr[1];
                        Object obj4 = objArr[2];
                        Object obj5 = objArr[3];
                        this.L$0 = interfaceC36952f;
                        this.label = 1;
                        C35639c0.m144234e(6);
                        c369252 = this;
                        obj = interfaceC39217s.invoke(obj2, obj3, obj4, obj5, c369252);
                        C35639c0.m144234e(7);
                        if (obj != objM143544l) {
                        }
                        return objM143544l;
                    }
                    c369252.L$0 = null;
                    c369252.label = 2;
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC36951e
            @Nullable
            public Object collect(@NotNull InterfaceC36952f interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
                Object objM152254a = CombineKt.m152254a(interfaceC36952f, interfaceC36951eArr, FlowKt__ZipKt.m151987r(), new C369252(null, interfaceC39217s), interfaceC35446e);
                return objM152254a == C35460b.m143544l() ? objM152254a : C35487h2.f133515a;
            }
        };
    }

    @NotNull
    /* renamed from: e */
    public static final <T1, T2, T3, R> InterfaceC36951e<R> m151974e(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @NotNull InterfaceC36951e<? extends T3> interfaceC36951e3, @InterfaceC35330b @NotNull final InterfaceC39216r<? super T1, ? super T2, ? super T3, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39216r) {
        final InterfaceC36951e[] interfaceC36951eArr = {interfaceC36951e, interfaceC36951e2, interfaceC36951e3};
        return new InterfaceC36951e<R>() { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @InterfaceC35673t0({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combineUnsafe$1$1\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,332:1\n120#2,4:333\n*E\n"})
            @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2", m135786f = "Zip.kt", m135787i = {}, m135788l = {333, 262}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
            /* renamed from: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1$2 */
            public static final class C369242 extends SuspendLambda implements InterfaceC39215q<InterfaceC36952f<? super R>, Object[], InterfaceC35446e<? super C35487h2>, Object> {
                final /* synthetic */ InterfaceC39216r $transform$inlined;
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C369242(InterfaceC35446e interfaceC35446e, InterfaceC39216r interfaceC39216r) {
                    super(3, interfaceC35446e);
                    this.$transform$inlined = interfaceC39216r;
                }

                @Override // q50.InterfaceC39215q
                @Nullable
                public final Object invoke(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @NotNull Object[] objArr, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
                    C369242 c369242 = new C369242(interfaceC35446e, this.$transform$inlined);
                    c369242.L$0 = interfaceC36952f;
                    c369242.L$1 = objArr;
                    return c369242.invokeSuspend(C35487h2.f133515a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
                
                    if (r1.emit(r8, r7) == r0) goto L15;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                    InterfaceC36952f interfaceC36952f;
                    Object objM143544l = C35460b.m143544l();
                    int i11 = this.label;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            if (i11 == 2) {
                                C35328a1.m140697n(obj);
                                return C35487h2.f133515a;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC36952f = (InterfaceC36952f) this.L$0;
                        C35328a1.m140697n(obj);
                    } else {
                        C35328a1.m140697n(obj);
                        interfaceC36952f = (InterfaceC36952f) this.L$0;
                        Object[] objArr = (Object[]) this.L$1;
                        InterfaceC39216r interfaceC39216r = this.$transform$inlined;
                        Object obj2 = objArr[0];
                        Object obj3 = objArr[1];
                        Object obj4 = objArr[2];
                        this.L$0 = interfaceC36952f;
                        this.label = 1;
                        C35639c0.m144234e(6);
                        obj = interfaceC39216r.invoke(obj2, obj3, obj4, this);
                        C35639c0.m144234e(7);
                        if (obj != objM143544l) {
                        }
                        return objM143544l;
                    }
                    this.L$0 = null;
                    this.label = 2;
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC36951e
            @Nullable
            public Object collect(@NotNull InterfaceC36952f interfaceC36952f, @NotNull InterfaceC35446e interfaceC35446e) {
                Object objM152254a = CombineKt.m152254a(interfaceC36952f, interfaceC36951eArr, FlowKt__ZipKt.m151987r(), new C369242(null, interfaceC39216r), interfaceC35446e);
                return objM152254a == C35460b.m143544l() ? objM152254a : C35487h2.f133515a;
            }
        };
    }

    @NotNull
    /* renamed from: i */
    public static final <T1, T2, T3, T4, T5, R> InterfaceC36951e<R> m151978i(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @NotNull InterfaceC36951e<? extends T3> interfaceC36951e3, @NotNull InterfaceC36951e<? extends T4> interfaceC36951e4, @NotNull InterfaceC36951e<? extends T5> interfaceC36951e5, @InterfaceC35330b @NotNull InterfaceC39219u<? super InterfaceC36952f<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39219u) {
        return C36953g.m152099J0(new C36933xd7c321ea(new InterfaceC36951e[]{interfaceC36951e, interfaceC36951e2, interfaceC36951e3, interfaceC36951e4, interfaceC36951e5}, null, interfaceC39219u));
    }

    @NotNull
    /* renamed from: j */
    public static final <T1, T2, T3, T4, R> InterfaceC36951e<R> m151979j(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @NotNull InterfaceC36951e<? extends T3> interfaceC36951e3, @NotNull InterfaceC36951e<? extends T4> interfaceC36951e4, @InterfaceC35330b @NotNull InterfaceC39218t<? super InterfaceC36952f<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39218t) {
        return C36953g.m152099J0(new C36932xd7c321e9(new InterfaceC36951e[]{interfaceC36951e, interfaceC36951e2, interfaceC36951e3, interfaceC36951e4}, null, interfaceC39218t));
    }

    @NotNull
    /* renamed from: k */
    public static final <T1, T2, T3, R> InterfaceC36951e<R> m151980k(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @NotNull InterfaceC36951e<? extends T3> interfaceC36951e3, @InterfaceC35330b @NotNull InterfaceC39217s<? super InterfaceC36952f<? super R>, ? super T1, ? super T2, ? super T3, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39217s) {
        return C36953g.m152099J0(new C36931xd7c321e8(new InterfaceC36951e[]{interfaceC36951e, interfaceC36951e2, interfaceC36951e3}, null, interfaceC39217s));
    }

    @NotNull
    /* renamed from: l */
    public static final <T1, T2, R> InterfaceC36951e<R> m151981l(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @InterfaceC35330b @NotNull InterfaceC39216r<? super InterfaceC36952f<? super R>, ? super T1, ? super T2, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39216r) {
        return C36953g.m152099J0(new C36930xd7c321e7(new InterfaceC36951e[]{interfaceC36951e, interfaceC36951e2}, null, interfaceC39216r));
    }

    @InterfaceC38925j(name = "flowCombineTransform")
    @NotNull
    /* renamed from: q */
    public static final <T1, T2, R> InterfaceC36951e<R> m151986q(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @InterfaceC35330b @NotNull InterfaceC39216r<? super InterfaceC36952f<? super R>, ? super T1, ? super T2, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39216r) {
        return C36953g.m152099J0(new C36929xd7c321e6(new InterfaceC36951e[]{interfaceC36951e, interfaceC36951e2}, null, interfaceC39216r));
    }

    @InterfaceC38925j(name = "flowCombine")
    @NotNull
    /* renamed from: p */
    public static final <T1, T2, R> InterfaceC36951e<R> m151985p(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @NotNull InterfaceC39215q<? super T1, ? super T2, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q) {
        return new C36935a(interfaceC36951e, interfaceC36951e2, interfaceC39215q);
    }

    /* renamed from: r */
    public static final <T> InterfaceC39199a<T[]> m151987r() {
        return new InterfaceC39199a() { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$nullArrayFactory$1
            @Override // q50.InterfaceC39199a
            @Nullable
            public final Void invoke() {
                return null;
            }
        };
    }

    /* renamed from: b */
    public static final /* synthetic */ <T, R> InterfaceC36951e<R> m151971b(Iterable<? extends InterfaceC36951e<? extends T>> iterable, InterfaceC39214p<? super T[], ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p) {
        InterfaceC36951e[] interfaceC36951eArr = (InterfaceC36951e[]) C35411r0.m143288a6(iterable).toArray(new InterfaceC36951e[0]);
        C35645f0.m144283w();
        return new FlowKt__ZipKt$combine$$inlined$unsafeFlow$3(interfaceC36951eArr, interfaceC39214p);
    }

    @NotNull
    /* renamed from: f */
    public static final <T1, T2, R> InterfaceC36951e<R> m151975f(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @NotNull InterfaceC39215q<? super T1, ? super T2, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q) {
        return C36953g.m152102K0(interfaceC36951e, interfaceC36951e2, interfaceC39215q);
    }

    /* renamed from: g */
    public static final /* synthetic */ <T, R> InterfaceC36951e<R> m151976g(InterfaceC36951e<? extends T>[] interfaceC36951eArr, InterfaceC39214p<? super T[], ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p) {
        C35645f0.m144283w();
        return new FlowKt__ZipKt$combine$$inlined$unsafeFlow$2(interfaceC36951eArr, interfaceC39214p);
    }

    /* renamed from: h */
    public static final /* synthetic */ <T, R> InterfaceC36951e<R> m151977h(Iterable<? extends InterfaceC36951e<? extends T>> iterable, @InterfaceC35330b InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T[], ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q) {
        InterfaceC36951e[] interfaceC36951eArr = (InterfaceC36951e[]) C35411r0.m143288a6(iterable).toArray(new InterfaceC36951e[0]);
        C35645f0.m144283w();
        return C36953g.m152099J0(new FlowKt__ZipKt$combineTransform$7(interfaceC36951eArr, interfaceC39215q, null));
    }

    /* renamed from: m */
    public static final /* synthetic */ <T, R> InterfaceC36951e<R> m151982m(InterfaceC36951e<? extends T>[] interfaceC36951eArr, @InterfaceC35330b InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T[], ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q) {
        C35645f0.m144283w();
        return C36953g.m152099J0(new FlowKt__ZipKt$combineTransform$6(interfaceC36951eArr, interfaceC39215q, null));
    }

    /* renamed from: n */
    public static final /* synthetic */ <T, R> InterfaceC36951e<R> m151983n(InterfaceC36951e<? extends T>[] interfaceC36951eArr, @InterfaceC35330b InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T[], ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39215q) {
        C35645f0.m144283w();
        return C36953g.m152099J0(new FlowKt__ZipKt$combineTransformUnsafe$1(interfaceC36951eArr, interfaceC39215q, null));
    }

    /* renamed from: o */
    public static final /* synthetic */ <T, R> InterfaceC36951e<R> m151984o(InterfaceC36951e<? extends T>[] interfaceC36951eArr, InterfaceC39214p<? super T[], ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39214p) {
        C35645f0.m144283w();
        return new FlowKt__ZipKt$combineUnsafe$$inlined$unsafeFlow$1(interfaceC36951eArr, interfaceC39214p);
    }

    @NotNull
    /* renamed from: s */
    public static final <T1, T2, R> InterfaceC36951e<R> m151988s(@NotNull InterfaceC36951e<? extends T1> interfaceC36951e, @NotNull InterfaceC36951e<? extends T2> interfaceC36951e2, @NotNull InterfaceC39215q<? super T1, ? super T2, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q) {
        return CombineKt.m152255b(interfaceC36951e, interfaceC36951e2, interfaceC39215q);
    }
}
