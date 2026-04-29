package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import hk.C33666o;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,113:1\n182#2,7:114\n189#2,7:122\n329#3:121\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n188#1:121\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1<T> implements InterfaceC36951e<T> {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC36951e f136929a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC39214p f136930b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1$collect$1\n*L\n1#1,113:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1", m135786f = "Emitters.kt", m135787i = {0, 0, 0, 1}, m135788l = {115, 123}, m135789m = C33666o.f128687U, m135790n = {"this", "$this$onEmpty_u24lambda_u243", "isEmpty", "collector"}, m135791s = {"L$0", "L$1", "L$2", "L$0"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1$1 */
    public static final class C368821 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C368821(InterfaceC35446e interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1(InterfaceC36951e interfaceC36951e, InterfaceC39214p interfaceC39214p) {
        this.f136929a = interfaceC36951e;
        this.f136930b = interfaceC39214p;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0092, code lost:
    
        if (r8 == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, kotlinx.coroutines.flow.f, kotlinx.coroutines.flow.f<? super T>] */
    /* JADX WARN: Type inference failed for: r7v1, types: [kotlinx.coroutines.flow.internal.SafeCollector] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v7, types: [kotlinx.coroutines.flow.internal.SafeCollector] */
    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C368821 c368821;
        FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1<T> flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1;
        InterfaceC36952f interfaceC36952f2;
        Ref.BooleanRef booleanRef;
        if (interfaceC35446e instanceof C368821) {
            c368821 = (C368821) interfaceC35446e;
            int i11 = c368821.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c368821.label = i11 - Integer.MIN_VALUE;
            } else {
                c368821 = new C368821(interfaceC35446e);
            }
        }
        Object obj = c368821.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c368821.label;
        try {
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                booleanRef2.element = true;
                InterfaceC36951e interfaceC36951e = this.f136929a;
                FlowKt__EmittersKt$onEmpty$1$1 flowKt__EmittersKt$onEmpty$1$1 = new FlowKt__EmittersKt$onEmpty$1$1(booleanRef2, interfaceC36952f);
                c368821.L$0 = this;
                c368821.L$1 = interfaceC36952f;
                c368821.L$2 = booleanRef2;
                c368821.label = 1;
                if (interfaceC36951e.collect(flowKt__EmittersKt$onEmpty$1$1, c368821) != objM143544l) {
                    flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1 = this;
                    interfaceC36952f2 = interfaceC36952f;
                    booleanRef = booleanRef2;
                }
                return objM143544l;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                SafeCollector safeCollector = (SafeCollector) c368821.L$0;
                C35328a1.m140697n(obj);
                interfaceC36952f = safeCollector;
                return C35487h2.f133515a;
            }
            booleanRef = (Ref.BooleanRef) c368821.L$2;
            interfaceC36952f2 = (InterfaceC36952f) c368821.L$1;
            flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1 = (FlowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1) c368821.L$0;
            C35328a1.m140697n(obj);
            if (booleanRef.element) {
                SafeCollector safeCollector2 = new SafeCollector(interfaceC36952f2, c368821.getContext());
                InterfaceC39214p interfaceC39214p = flowKt__EmittersKt$onEmpty$$inlined$unsafeFlow$1.f136930b;
                c368821.L$0 = safeCollector2;
                c368821.L$1 = null;
                c368821.L$2 = null;
                c368821.label = 2;
                C35639c0.m144234e(6);
                Object objInvoke = interfaceC39214p.invoke(safeCollector2, c368821);
                C35639c0.m144234e(7);
                interfaceC36952f = safeCollector2;
            }
            return C35487h2.f133515a;
        } finally {
            interfaceC36952f.releaseIntercepted();
        }
    }
}
