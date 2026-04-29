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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n*L\n1#1,113:1\n59#2,3:114\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1<T> implements InterfaceC36951e<T> {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC36951e f136941a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC39215q f136942b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1$collect$1\n*L\n1#1,113:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", m135786f = "Errors.kt", m135787i = {0, 0}, m135788l = {114, 115}, m135789m = C33666o.f128687U, m135790n = {"this", "$this$catch_u24lambda_u240"}, m135791s = {"L$0", "L$1"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$1 */
    public static final class C368861 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C368861(InterfaceC35446e interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1(InterfaceC36951e interfaceC36951e, InterfaceC39215q interfaceC39215q) {
        this.f136941a = interfaceC36951e;
        this.f136942b = interfaceC39215q;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
    
        if (r6 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C368861 c368861;
        FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1<T> flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;
        if (interfaceC35446e instanceof C368861) {
            c368861 = (C368861) interfaceC35446e;
            int i11 = c368861.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c368861.label = i11 - Integer.MIN_VALUE;
            } else {
                c368861 = new C368861(interfaceC35446e);
            }
        }
        Object objM152220v = c368861.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c368861.label;
        if (i12 == 0) {
            C35328a1.m140697n(objM152220v);
            InterfaceC36951e interfaceC36951e = this.f136941a;
            c368861.L$0 = this;
            c368861.L$1 = interfaceC36952f;
            c368861.label = 1;
            objM152220v = C36953g.m152220v(interfaceC36951e, interfaceC36952f, c368861);
            if (objM152220v != objM143544l) {
                flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 = this;
            }
            return objM143544l;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(objM152220v);
            return C35487h2.f133515a;
        }
        interfaceC36952f = (InterfaceC36952f) c368861.L$1;
        flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 = (FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1) c368861.L$0;
        C35328a1.m140697n(objM152220v);
        Throwable th2 = (Throwable) objM152220v;
        if (th2 != null) {
            InterfaceC39215q interfaceC39215q = flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1.f136942b;
            c368861.L$0 = null;
            c368861.L$1 = null;
            c368861.label = 2;
            C35639c0.m144234e(6);
            Object objInvoke = interfaceC39215q.invoke(interfaceC36952f, th2, c368861);
            C35639c0.m144234e(7);
        }
        return C35487h2.f133515a;
    }
}
