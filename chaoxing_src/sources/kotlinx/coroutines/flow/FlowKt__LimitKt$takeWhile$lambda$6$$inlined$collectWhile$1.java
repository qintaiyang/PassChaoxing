package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,141:1\n86#2,5:142\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1<T> implements InterfaceC36952f<T> {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC39214p f136951a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC36952f f136952b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1$emit$1\n*L\n1#1,141:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1", m135786f = "Limit.kt", m135787i = {0, 0, 1}, m135788l = {InterfaceC32369r.f125250w0, InterfaceC32369r.f125252x0}, m135789m = "emit", m135790n = {"this", "value", "this"}, m135791s = {"L$0", "L$1", "L$0"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$1 */
    public static final class C368901 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C368901(InterfaceC35446e interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1.this.emit(null, this);
        }
    }

    public FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1(InterfaceC39214p interfaceC39214p, InterfaceC36952f interfaceC36952f) {
        this.f136951a = interfaceC39214p;
        this.f136952b = interfaceC36952f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0079, code lost:
    
        if (r2.emit(r9, r0) == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C368901 c368901;
        Object obj;
        T t12;
        FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1<T> flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1;
        if (interfaceC35446e instanceof C368901) {
            c368901 = (C368901) interfaceC35446e;
            int i11 = c368901.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c368901.label = i11 - Integer.MIN_VALUE;
            } else {
                c368901 = new C368901(interfaceC35446e);
            }
        }
        Object obj2 = c368901.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c368901.label;
        boolean z11 = true;
        if (i12 == 0) {
            C35328a1.m140697n(obj2);
            InterfaceC39214p interfaceC39214p = this.f136951a;
            c368901.L$0 = this;
            c368901.L$1 = t11;
            c368901.label = 1;
            C35639c0.m144234e(6);
            Object objInvoke = interfaceC39214p.invoke(t11, c368901);
            C35639c0.m144234e(7);
            if (objInvoke != objM143544l) {
                obj = objInvoke;
                t12 = t11;
                flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1 = this;
            }
            return objM143544l;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1 = (FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1) c368901.L$0;
            C35328a1.m140697n(obj2);
            if (z11) {
                throw new AbortFlowException(flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1);
            }
            return C35487h2.f133515a;
        }
        Object obj3 = c368901.L$1;
        FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1<T> flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$12 = (FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1) c368901.L$0;
        C35328a1.m140697n(obj2);
        t12 = obj3;
        flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1 = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$12;
        obj = obj2;
        if (((Boolean) obj).booleanValue()) {
            InterfaceC36952f interfaceC36952f = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1.f136952b;
            c368901.L$0 = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1;
            c368901.L$1 = null;
            c368901.label = 2;
        } else {
            z11 = false;
        }
        if (z11) {
        }
    }
}
