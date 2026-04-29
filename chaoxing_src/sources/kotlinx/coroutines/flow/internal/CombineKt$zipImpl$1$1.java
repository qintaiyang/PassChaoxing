package kotlinx.coroutines.flow.internal;

import com.google.gson.internal.bind.TypeAdapters;
import h50.InterfaceC33546d;
import java.util.concurrent.CancellationException;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37020h2;
import kotlinx.coroutines.InterfaceC36778a0;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.C36816j;
import kotlinx.coroutines.channels.InterfaceC36825s;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1", m135786f = "Combine.kt", m135787i = {0}, m135788l = {126}, m135789m = "invokeSuspend", m135790n = {TypeAdapters.C2690526.f101425f}, m135791s = {"L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class CombineKt$zipImpl$1$1 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC36951e<T1> $flow;
    final /* synthetic */ InterfaceC36951e<T2> $flow2;
    final /* synthetic */ InterfaceC36952f<R> $this_unsafeFlow;
    final /* synthetic */ InterfaceC39215q<T1, T2, InterfaceC35446e<? super R>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2", m135786f = "Combine.kt", m135787i = {}, m135788l = {127}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2 */
    public static final class C369622 extends SuspendLambda implements InterfaceC39214p<C35487h2, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ Object $cnt;
        final /* synthetic */ InterfaceC36951e<T1> $flow;
        final /* synthetic */ InterfaceC35450i $scopeContext;
        final /* synthetic */ ReceiveChannel<Object> $second;
        final /* synthetic */ InterfaceC36952f<R> $this_unsafeFlow;
        final /* synthetic */ InterfaceC39215q<T1, T2, InterfaceC35446e<? super R>, Object> $transform;
        int label;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1<T> implements InterfaceC36952f {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC35450i f137106a;

            /* renamed from: b */
            public final /* synthetic */ Object f137107b;

            /* renamed from: c */
            public final /* synthetic */ ReceiveChannel<Object> f137108c;

            /* renamed from: d */
            public final /* synthetic */ InterfaceC36952f<R> f137109d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC39215q<T1, T2, InterfaceC35446e<? super R>, Object> f137110e;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @InterfaceC35673t0({"SMAP\nCombine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1$2$1$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n+ 3 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n*L\n1#1,143:1\n501#2,5:144\n18#3:149\n*S KotlinDebug\n*F\n+ 1 Combine.kt\nkotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1$2$1$1\n*L\n129#1:144,5\n132#1:149\n*E\n"})
            @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1", m135786f = "Combine.kt", m135787i = {}, m135788l = {InterfaceC32369r.f125233q0, InterfaceC32369r.f125242t0, InterfaceC32369r.f125242t0}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
            /* renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C422701 extends SuspendLambda implements InterfaceC39214p<C35487h2, InterfaceC35446e<? super C35487h2>, Object> {
                final /* synthetic */ ReceiveChannel<Object> $second;
                final /* synthetic */ InterfaceC36952f<R> $this_unsafeFlow;
                final /* synthetic */ InterfaceC39215q<T1, T2, InterfaceC35446e<? super R>, Object> $transform;
                final /* synthetic */ T1 $value;
                Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C422701(ReceiveChannel<? extends Object> receiveChannel, InterfaceC36952f<? super R> interfaceC36952f, InterfaceC39215q<? super T1, ? super T2, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q, T1 t12, InterfaceC35446e<? super C422701> interfaceC35446e) {
                    super(2, interfaceC35446e);
                    this.$second = receiveChannel;
                    this.$this_unsafeFlow = interfaceC36952f;
                    this.$transform = interfaceC39215q;
                    this.$value = t12;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
                    return new C422701(this.$second, this.$this_unsafeFlow, this.$transform, this.$value, interfaceC35446e);
                }

                @Override // q50.InterfaceC39214p
                @Nullable
                public final Object invoke(@NotNull C35487h2 c35487h2, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
                    return ((C422701) create(c35487h2, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
                
                    if (r1.emit(r9, r8) != r0) goto L30;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                    Object objMo151304o;
                    InterfaceC36952f interfaceC36952f;
                    Object objM143544l = C35460b.m143544l();
                    int i11 = this.label;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 == 3) {
                                    C35328a1.m140697n(obj);
                                    return C35487h2.f133515a;
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            InterfaceC36952f interfaceC36952f2 = (InterfaceC36952f) this.L$0;
                            C35328a1.m140697n(obj);
                            interfaceC36952f = interfaceC36952f2;
                            this.L$0 = null;
                            this.label = 3;
                        } else {
                            C35328a1.m140697n(obj);
                            objMo151304o = ((C36816j) obj).m151516o();
                        }
                    } else {
                        C35328a1.m140697n(obj);
                        ReceiveChannel<Object> receiveChannel = this.$second;
                        this.label = 1;
                        objMo151304o = receiveChannel.mo151304o(this);
                        if (objMo151304o != objM143544l) {
                        }
                        return objM143544l;
                    }
                    InterfaceC36952f interfaceC36952f3 = this.$this_unsafeFlow;
                    if (objMo151304o instanceof C36816j.c) {
                        Throwable thM151507f = C36816j.m151507f(objMo151304o);
                        if (thM151507f == null) {
                            throw new AbortFlowException(interfaceC36952f3);
                        }
                        throw thM151507f;
                    }
                    InterfaceC39215q<T1, T2, InterfaceC35446e<? super R>, Object> interfaceC39215q = this.$transform;
                    T1 t12 = this.$value;
                    if (objMo151304o == C36976l.f137128a) {
                        objMo151304o = null;
                    }
                    this.L$0 = interfaceC36952f3;
                    this.label = 2;
                    obj = interfaceC39215q.invoke(t12, objMo151304o, this);
                    interfaceC36952f = interfaceC36952f3;
                    if (obj != objM143544l) {
                        this.L$0 = null;
                        this.label = 3;
                    }
                    return objM143544l;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(InterfaceC35450i interfaceC35450i, Object obj, ReceiveChannel<? extends Object> receiveChannel, InterfaceC36952f<? super R> interfaceC36952f, InterfaceC39215q<? super T1, ? super T2, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q) {
                this.f137106a = interfaceC35450i;
                this.f137107b = obj;
                this.f137108c = receiveChannel;
                this.f137109d = interfaceC36952f;
                this.f137110e = interfaceC39215q;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.InterfaceC36952f
            @Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T1 t12, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
                CombineKt$zipImpl$1$1$2$1$emit$1 combineKt$zipImpl$1$1$2$1$emit$1;
                if (interfaceC35446e instanceof CombineKt$zipImpl$1$1$2$1$emit$1) {
                    combineKt$zipImpl$1$1$2$1$emit$1 = (CombineKt$zipImpl$1$1$2$1$emit$1) interfaceC35446e;
                    int i11 = combineKt$zipImpl$1$1$2$1$emit$1.label;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        combineKt$zipImpl$1$1$2$1$emit$1.label = i11 - Integer.MIN_VALUE;
                    } else {
                        combineKt$zipImpl$1$1$2$1$emit$1 = new CombineKt$zipImpl$1$1$2$1$emit$1(this, interfaceC35446e);
                    }
                }
                Object obj = combineKt$zipImpl$1$1$2$1$emit$1.result;
                Object objM143544l = C35460b.m143544l();
                int i12 = combineKt$zipImpl$1$1$2$1$emit$1.label;
                if (i12 == 0) {
                    C35328a1.m140697n(obj);
                    InterfaceC35450i interfaceC35450i = this.f137106a;
                    C35487h2 c35487h2 = C35487h2.f133515a;
                    Object obj2 = this.f137107b;
                    C422701 c422701 = new C422701(this.f137108c, this.f137109d, this.f137110e, t12, null);
                    combineKt$zipImpl$1$1$2$1$emit$1.label = 1;
                    if (C36968d.m152276c(interfaceC35450i, c35487h2, obj2, c422701, combineKt$zipImpl$1$1$2$1$emit$1) == objM143544l) {
                        return objM143544l;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C369622(InterfaceC36951e<? extends T1> interfaceC36951e, InterfaceC35450i interfaceC35450i, Object obj, ReceiveChannel<? extends Object> receiveChannel, InterfaceC36952f<? super R> interfaceC36952f, InterfaceC39215q<? super T1, ? super T2, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q, InterfaceC35446e<? super C369622> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$flow = interfaceC36951e;
            this.$scopeContext = interfaceC35450i;
            this.$cnt = obj;
            this.$second = receiveChannel;
            this.$this_unsafeFlow = interfaceC36952f;
            this.$transform = interfaceC39215q;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            return new C369622(this.$flow, this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform, interfaceC35446e);
        }

        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@NotNull C35487h2 c35487h2, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C369622) create(c35487h2, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                C35328a1.m140697n(obj);
                InterfaceC36951e<T1> interfaceC36951e = this.$flow;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform);
                this.label = 1;
                if (interfaceC36951e.collect(anonymousClass1, this) == objM143544l) {
                    return objM143544l;
                }
            }
            return C35487h2.f133515a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CombineKt$zipImpl$1$1(InterfaceC36952f<? super R> interfaceC36952f, InterfaceC36951e<? extends T2> interfaceC36951e, InterfaceC36951e<? extends T1> interfaceC36951e2, InterfaceC39215q<? super T1, ? super T2, ? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39215q, InterfaceC35446e<? super CombineKt$zipImpl$1$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_unsafeFlow = interfaceC36952f;
        this.$flow2 = interfaceC36951e;
        this.$flow = interfaceC36951e2;
        this.$transform = interfaceC39215q;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        CombineKt$zipImpl$1$1 combineKt$zipImpl$1$1 = new CombineKt$zipImpl$1$1(this.$this_unsafeFlow, this.$flow2, this.$flow, this.$transform, interfaceC35446e);
        combineKt$zipImpl$1$1.L$0 = obj;
        return combineKt$zipImpl$1$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((CombineKt$zipImpl$1$1) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        ReceiveChannel receiveChannelM151455h;
        InterfaceC35450i interfaceC35450iPlus;
        ReceiveChannel receiveChannel;
        C35487h2 c35487h2;
        C369622 c369622;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                receiveChannelM151455h = (ReceiveChannel) this.L$0;
                try {
                    C35328a1.m140697n(obj);
                } catch (AbortFlowException e11) {
                    e = e11;
                }
                ReceiveChannel.DefaultImpls.m151457b(receiveChannelM151455h, null, 1, null);
                return C35487h2.f133515a;
            }
            C35328a1.m140697n(obj);
            InterfaceC37110o0 interfaceC37110o0 = (InterfaceC37110o0) this.L$0;
            receiveChannelM151455h = ProduceKt.m151455h(interfaceC37110o0, null, 0, new CombineKt$zipImpl$1$1$second$1(this.$flow2, null), 3, null);
            final InterfaceC36778a0 interfaceC36778a0M152359c = C37020h2.m152359c(null, 1, null);
            C35645f0.m144274n(receiveChannelM151455h, "null cannot be cast to non-null type kotlinx.coroutines.channels.SendChannel<*>");
            final InterfaceC36952f<R> interfaceC36952f = this.$this_unsafeFlow;
            ((InterfaceC36825s) receiveChannelM151455h).mo151299m(new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.1
                @Override // q50.InterfaceC39210l
                public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                    invoke2(th2);
                    return C35487h2.f133515a;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable Throwable th2) {
                    if (interfaceC36778a0M152359c.isActive()) {
                        interfaceC36778a0M152359c.cancel((CancellationException) new AbortFlowException(interfaceC36952f));
                    }
                }
            });
            try {
                InterfaceC35450i coroutineContext = interfaceC37110o0.getCoroutineContext();
                Object objM152432b = ThreadContextKt.m152432b(coroutineContext);
                interfaceC35450iPlus = interfaceC37110o0.getCoroutineContext().plus(interfaceC36778a0M152359c);
                try {
                    c35487h2 = C35487h2.f133515a;
                    c369622 = new C369622(this.$flow, coroutineContext, objM152432b, receiveChannelM151455h, this.$this_unsafeFlow, this.$transform, null);
                    receiveChannel = receiveChannelM151455h;
                } catch (AbortFlowException e12) {
                    e = e12;
                    receiveChannel = receiveChannelM151455h;
                } catch (Throwable th2) {
                    th = th2;
                    receiveChannel = receiveChannelM151455h;
                }
            } catch (AbortFlowException e13) {
                e = e13;
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                this.L$0 = receiveChannel;
                this.label = 1;
            } catch (AbortFlowException e14) {
                e = e14;
                receiveChannelM151455h = receiveChannel;
                C36972h.m152280b(e, this.$this_unsafeFlow);
                ReceiveChannel.DefaultImpls.m151457b(receiveChannelM151455h, null, 1, null);
                return C35487h2.f133515a;
            } catch (Throwable th4) {
                th = th4;
                receiveChannelM151455h = receiveChannel;
                ReceiveChannel.DefaultImpls.m151457b(receiveChannelM151455h, null, 1, null);
                throw th;
            }
            if (C36968d.m152277d(interfaceC35450iPlus, c35487h2, null, c369622, this, 4, null) == objM143544l) {
                return objM143544l;
            }
            receiveChannelM151455h = receiveChannel;
            ReceiveChannel.DefaultImpls.m151457b(receiveChannelM151455h, null, 1, null);
            return C35487h2.f133515a;
            C36972h.m152280b(e, this.$this_unsafeFlow);
            ReceiveChannel.DefaultImpls.m151457b(receiveChannelM151455h, null, 1, null);
            return C35487h2.f133515a;
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
