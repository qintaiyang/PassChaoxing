package kotlinx.coroutines.flow;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC35330b;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.C36972h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,141:1\n1#2:142\n107#3:143\n107#3:144\n107#3:145\n107#3:146\n*S KotlinDebug\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n22#1:143\n33#1:144\n52#1:145\n83#1:146\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class FlowKt__LimitKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,113:1\n23#2,5:114\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$a */
    public static final class C36892a<T> implements InterfaceC36951e<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36951e f136955a;

        /* renamed from: b */
        public final /* synthetic */ int f136956b;

        public C36892a(InterfaceC36951e interfaceC36951e, int i11) {
            this.f136955a = interfaceC36951e;
            this.f136956b = i11;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36951e
        @Nullable
        public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            Object objCollect = this.f136955a.collect(new FlowKt__LimitKt$drop$2$1(new Ref.IntRef(), this.f136956b, interfaceC36952f), interfaceC35446e);
            return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,113:1\n34#2,10:114\n*E\n"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$b */
    public static final class C36893b<T> implements InterfaceC36951e<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC36951e f136957a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39214p f136958b;

        public C36893b(InterfaceC36951e interfaceC36951e, InterfaceC39214p interfaceC39214p) {
            this.f136957a = interfaceC36951e;
            this.f136958b = interfaceC39214p;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC36951e
        @Nullable
        public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            Object objCollect = this.f136957a.collect(new FlowKt__LimitKt$dropWhile$1$1(new Ref.BooleanRef(), interfaceC36952f, this.f136958b), interfaceC35446e);
            return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151865b(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FlowKt__LimitKt$collectWhile$1 flowKt__LimitKt$collectWhile$1;
        InterfaceC36952f<? super Object> interfaceC36952f;
        if (interfaceC35446e instanceof FlowKt__LimitKt$collectWhile$1) {
            flowKt__LimitKt$collectWhile$1 = (FlowKt__LimitKt$collectWhile$1) interfaceC35446e;
            int i11 = flowKt__LimitKt$collectWhile$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$collectWhile$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$collectWhile$1 = new FlowKt__LimitKt$collectWhile$1(interfaceC35446e);
            }
        }
        Object obj = flowKt__LimitKt$collectWhile$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__LimitKt$collectWhile$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            InterfaceC36952f<? super Object> flowKt__LimitKt$collectWhile$collector$1 = new FlowKt__LimitKt$collectWhile$collector$1<>(interfaceC39214p);
            try {
                flowKt__LimitKt$collectWhile$1.L$0 = flowKt__LimitKt$collectWhile$collector$1;
                flowKt__LimitKt$collectWhile$1.label = 1;
                if (interfaceC36951e.collect(flowKt__LimitKt$collectWhile$collector$1, flowKt__LimitKt$collectWhile$1) == objM143544l) {
                    return objM143544l;
                }
            } catch (AbortFlowException e11) {
                e = e11;
                interfaceC36952f = flowKt__LimitKt$collectWhile$collector$1;
                C36972h.m152280b(e, interfaceC36952f);
                return C35487h2.f133515a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC36952f = (FlowKt__LimitKt$collectWhile$collector$1) flowKt__LimitKt$collectWhile$1.L$0;
            try {
                C35328a1.m140697n(obj);
            } catch (AbortFlowException e12) {
                e = e12;
                C36972h.m152280b(e, interfaceC36952f);
                return C35487h2.f133515a;
            }
        }
        return C35487h2.f133515a;
    }

    /* renamed from: c */
    public static final <T> Object m151866c(InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC39214p<? super T, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        FlowKt__LimitKt$collectWhile$collector$1 flowKt__LimitKt$collectWhile$collector$1 = new FlowKt__LimitKt$collectWhile$collector$1(interfaceC39214p);
        try {
            C35639c0.m144234e(0);
            interfaceC36951e.collect(flowKt__LimitKt$collectWhile$collector$1, interfaceC35446e);
            C35639c0.m144234e(1);
        } catch (AbortFlowException e11) {
            C36972h.m152280b(e11, flowKt__LimitKt$collectWhile$collector$1);
        }
        return C35487h2.f133515a;
    }

    @NotNull
    /* renamed from: d */
    public static final <T> InterfaceC36951e<T> m151867d(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, int i11) {
        if (i11 >= 0) {
            return new C36892a(interfaceC36951e, i11);
        }
        throw new IllegalArgumentException(("Drop count should be non-negative, but had " + i11).toString());
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC36951e<T> m151868e(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p) {
        return new C36893b(interfaceC36951e, interfaceC39214p);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151869f(InterfaceC36952f<? super T> interfaceC36952f, T t11, InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FlowKt__LimitKt$emitAbort$1 flowKt__LimitKt$emitAbort$1;
        if (interfaceC35446e instanceof FlowKt__LimitKt$emitAbort$1) {
            flowKt__LimitKt$emitAbort$1 = (FlowKt__LimitKt$emitAbort$1) interfaceC35446e;
            int i11 = flowKt__LimitKt$emitAbort$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$emitAbort$1.label = i11 - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$emitAbort$1 = new FlowKt__LimitKt$emitAbort$1(interfaceC35446e);
            }
        }
        Object obj = flowKt__LimitKt$emitAbort$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = flowKt__LimitKt$emitAbort$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            flowKt__LimitKt$emitAbort$1.L$0 = interfaceC36952f;
            flowKt__LimitKt$emitAbort$1.label = 1;
            if (interfaceC36952f.emit(t11, flowKt__LimitKt$emitAbort$1) == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC36952f = (InterfaceC36952f) flowKt__LimitKt$emitAbort$1.L$0;
            C35328a1.m140697n(obj);
        }
        throw new AbortFlowException(interfaceC36952f);
    }

    @NotNull
    /* renamed from: g */
    public static final <T> InterfaceC36951e<T> m151870g(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, int i11) {
        if (i11 > 0) {
            return new FlowKt__LimitKt$take$$inlined$unsafeFlow$1(interfaceC36951e, i11);
        }
        throw new IllegalArgumentException(("Requested element count " + i11 + " should be positive").toString());
    }

    @NotNull
    /* renamed from: h */
    public static final <T> InterfaceC36951e<T> m151871h(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39214p<? super T, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39214p) {
        return new FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1(interfaceC36951e, interfaceC39214p);
    }

    @NotNull
    /* renamed from: i */
    public static final <T, R> InterfaceC36951e<R> m151872i(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @InterfaceC35330b @NotNull InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39215q) {
        return C36953g.m152099J0(new FlowKt__LimitKt$transformWhile$1(interfaceC36951e, interfaceC39215q, null));
    }
}
