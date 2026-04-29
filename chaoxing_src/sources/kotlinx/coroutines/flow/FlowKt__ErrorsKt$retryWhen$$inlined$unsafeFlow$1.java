package kotlinx.coroutines.flow;

import h50.C33543a;
import h50.InterfaceC33546d;
import hk.C33666o;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39216r;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n*L\n1#1,113:1\n133#2,15:114\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1<T> implements InterfaceC36951e<T> {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC36951e f136943a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC39216r f136944b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1$collect$1\n*L\n1#1,113:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1", m135786f = "Errors.kt", m135787i = {0, 0, 0, 0, 1, 1, 1, 1}, m135788l = {118, 120}, m135789m = C33666o.f128687U, m135790n = {"this", "$this$retryWhen_u24lambda_u242", "attempt", "shallRetry", "this", "$this$retryWhen_u24lambda_u242", "cause", "attempt"}, m135791s = {"L$0", "L$1", "J$0", "I$0", "L$0", "L$1", "L$2", "J$0"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$1 */
    public static final class C368871 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C368871(InterfaceC35446e interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1(InterfaceC36951e interfaceC36951e, InterfaceC39216r interfaceC39216r) {
        this.f136943a = interfaceC36951e;
        this.f136944b = interfaceC39216r;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0076 -> B:30:0x00a6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0097 -> B:27:0x009a). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C368871 c368871;
        long j11;
        FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1<T> flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1;
        int i11;
        FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1<T> flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$12;
        InterfaceC36952f<? super T> interfaceC36952f2;
        Throwable th2;
        Object objM152220v;
        if (interfaceC35446e instanceof C368871) {
            c368871 = (C368871) interfaceC35446e;
            int i12 = c368871.label;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c368871.label = i12 - Integer.MIN_VALUE;
            } else {
                c368871 = new C368871(interfaceC35446e);
            }
        }
        Object obj = c368871.result;
        Object objM143544l = C35460b.m143544l();
        int i13 = c368871.label;
        if (i13 == 0) {
            C35328a1.m140697n(obj);
            j11 = 0;
            flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1 = this;
            InterfaceC36951e interfaceC36951e = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1.f136943a;
            c368871.L$0 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1;
            c368871.L$1 = interfaceC36952f;
            c368871.L$2 = null;
            c368871.J$0 = j11;
            c368871.I$0 = 0;
            c368871.label = 1;
            objM152220v = C36953g.m152220v(interfaceC36951e, interfaceC36952f, c368871);
            if (objM152220v != objM143544l) {
            }
            return objM143544l;
        }
        if (i13 == 1) {
            i11 = c368871.I$0;
            j11 = c368871.J$0;
            interfaceC36952f2 = (InterfaceC36952f) c368871.L$1;
            flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$12 = (FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1) c368871.L$0;
            C35328a1.m140697n(obj);
            th2 = (Throwable) obj;
            if (th2 != null) {
            }
            flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$12;
            if (i11 == 0) {
            }
        } else {
            if (i13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = c368871.J$0;
            Throwable th3 = (Throwable) c368871.L$2;
            interfaceC36952f2 = (InterfaceC36952f) c368871.L$1;
            flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$12 = (FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1) c368871.L$0;
            C35328a1.m140697n(obj);
            if (!((Boolean) obj).booleanValue()) {
                j11++;
                i11 = 1;
                flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$12;
                if (i11 == 0) {
                    return C35487h2.f133515a;
                }
                interfaceC36952f = interfaceC36952f2;
                InterfaceC36951e interfaceC36951e2 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1.f136943a;
                c368871.L$0 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1;
                c368871.L$1 = interfaceC36952f;
                c368871.L$2 = null;
                c368871.J$0 = j11;
                c368871.I$0 = 0;
                c368871.label = 1;
                objM152220v = C36953g.m152220v(interfaceC36951e2, interfaceC36952f, c368871);
                if (objM152220v != objM143544l) {
                    flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$12 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1;
                    obj = objM152220v;
                    interfaceC36952f2 = interfaceC36952f;
                    i11 = 0;
                    th2 = (Throwable) obj;
                    if (th2 != null) {
                        InterfaceC39216r interfaceC39216r = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$12.f136944b;
                        Long lM135783g = C33543a.m135783g(j11);
                        c368871.L$0 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$12;
                        c368871.L$1 = interfaceC36952f2;
                        c368871.L$2 = th2;
                        c368871.J$0 = j11;
                        c368871.label = 2;
                        C35639c0.m144234e(6);
                        Object objInvoke = interfaceC39216r.invoke(interfaceC36952f2, th2, lM135783g, c368871);
                        C35639c0.m144234e(7);
                        if (objInvoke != objM143544l) {
                            obj = objInvoke;
                            th3 = th2;
                            if (!((Boolean) obj).booleanValue()) {
                                throw th3;
                            }
                        }
                    }
                    flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1 = flowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$12;
                    if (i11 == 0) {
                    }
                }
                return objM143544l;
            }
        }
    }
}
