package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import hk.C33666o;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.C36972h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,113:1\n53#2,3:114\n66#2,4:117\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__LimitKt$take$$inlined$unsafeFlow$1<T> implements InterfaceC36951e<T> {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC36951e f136947a;

    /* renamed from: b */
    public final /* synthetic */ int f136948b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1$collect$1\n*L\n1#1,113:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", m135786f = "Limit.kt", m135787i = {0}, m135788l = {116}, m135789m = C33666o.f128687U, m135790n = {"$this$take_u24lambda_u244"}, m135791s = {"L$0"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1 */
    public static final class C368881 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C368881(InterfaceC35446e interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__LimitKt$take$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__LimitKt$take$$inlined$unsafeFlow$1(InterfaceC36951e interfaceC36951e, int i11) {
        this.f136947a = interfaceC36951e;
        this.f136948b = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C368881 c368881;
        if (interfaceC35446e instanceof C368881) {
            c368881 = (C368881) interfaceC35446e;
            int i11 = c368881.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c368881.label = i11 - Integer.MIN_VALUE;
            } else {
                c368881 = new C368881(interfaceC35446e);
            }
        }
        Object obj = c368881.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c368881.label;
        try {
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                Ref.IntRef intRef = new Ref.IntRef();
                InterfaceC36951e interfaceC36951e = this.f136947a;
                FlowKt__LimitKt$take$2$1 flowKt__LimitKt$take$2$1 = new FlowKt__LimitKt$take$2$1(intRef, this.f136948b, interfaceC36952f);
                c368881.L$0 = interfaceC36952f;
                c368881.label = 1;
                Object objCollect = interfaceC36951e.collect(flowKt__LimitKt$take$2$1, c368881);
                interfaceC36952f = objCollect;
                if (objCollect == objM143544l) {
                    return objM143544l;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC36952f<? super T> interfaceC36952f2 = (InterfaceC36952f) c368881.L$0;
                C35328a1.m140697n(obj);
                interfaceC36952f = interfaceC36952f2;
            }
        } catch (AbortFlowException e11) {
            C36972h.m152280b(e11, interfaceC36952f);
        }
        return C35487h2.f133515a;
    }
}
