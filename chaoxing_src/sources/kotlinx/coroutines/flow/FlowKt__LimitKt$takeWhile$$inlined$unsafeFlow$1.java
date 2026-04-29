package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import hk.C33666o;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.C36972h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,113:1\n85#2:114\n126#2,15:115\n*S KotlinDebug\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n85#1:115,15\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1<T> implements InterfaceC36951e<T> {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC36951e f136949a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC39214p f136950b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1$collect$1\n*L\n1#1,113:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", m135786f = "Limit.kt", m135787i = {0}, m135788l = {125}, m135789m = C33666o.f128687U, m135790n = {"collector$iv"}, m135791s = {"L$0"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$1 */
    public static final class C368891 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C368891(InterfaceC35446e interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1(InterfaceC36951e interfaceC36951e, InterfaceC39214p interfaceC39214p) {
        this.f136949a = interfaceC36951e;
        this.f136950b = interfaceC39214p;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C368891 c368891;
        FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1 flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1;
        if (interfaceC35446e instanceof C368891) {
            c368891 = (C368891) interfaceC35446e;
            int i11 = c368891.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c368891.label = i11 - Integer.MIN_VALUE;
            } else {
                c368891 = new C368891(interfaceC35446e);
            }
        }
        Object obj = c368891.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c368891.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            InterfaceC36951e interfaceC36951e = this.f136949a;
            FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1 flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$12 = new FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1(this.f136950b, interfaceC36952f);
            try {
                c368891.L$0 = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$12;
                c368891.label = 1;
                if (interfaceC36951e.collect(flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$12, c368891) == objM143544l) {
                    return objM143544l;
                }
            } catch (AbortFlowException e11) {
                e = e11;
                flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1 = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$12;
                C36972h.m152280b(e, flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1);
                return C35487h2.f133515a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1 = (FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1) c368891.L$0;
            try {
                C35328a1.m140697n(obj);
            } catch (AbortFlowException e12) {
                e = e12;
                C36972h.m152280b(e, flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1);
                return C35487h2.f133515a;
            }
        }
        return C35487h2.f133515a;
    }
}
