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
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$transformWhile$1\n*L\n1#1,141:1\n120#2:142\n*E\n"})
/* renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36891xdf1aa1b6<T> implements InterfaceC36952f<T> {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC39215q f136953a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC36952f f136954b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1$emit$1\n*L\n1#1,141:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1", m135786f = "Limit.kt", m135787i = {0}, m135788l = {InterfaceC32369r.f125250w0}, m135789m = "emit", m135790n = {"this"}, m135791s = {"L$0"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1, reason: invalid class name */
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
            return C36891xdf1aa1b6.this.emit(null, this);
        }
    }

    public C36891xdf1aa1b6(InterfaceC39215q interfaceC39215q, InterfaceC36952f interfaceC36952f) {
        this.f136953a = interfaceC39215q;
        this.f136954b = interfaceC36952f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36952f
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        AnonymousClass1 anonymousClass1;
        C36891xdf1aa1b6<T> c36891xdf1aa1b6;
        if (interfaceC35446e instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) interfaceC35446e;
            int i11 = anonymousClass1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i11 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(interfaceC35446e);
            }
        }
        Object objInvoke = anonymousClass1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = anonymousClass1.label;
        if (i12 == 0) {
            C35328a1.m140697n(objInvoke);
            InterfaceC39215q interfaceC39215q = this.f136953a;
            InterfaceC36952f interfaceC36952f = this.f136954b;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            C35639c0.m144234e(6);
            objInvoke = interfaceC39215q.invoke(interfaceC36952f, t11, anonymousClass1);
            C35639c0.m144234e(7);
            if (objInvoke == objM143544l) {
                return objM143544l;
            }
            c36891xdf1aa1b6 = this;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c36891xdf1aa1b6 = (C36891xdf1aa1b6) anonymousClass1.L$0;
            C35328a1.m140697n(objInvoke);
        }
        if (((Boolean) objInvoke).booleanValue()) {
            return C35487h2.f133515a;
        }
        throw new AbortFlowException(c36891xdf1aa1b6);
    }
}
