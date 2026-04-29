package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.C36972h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nLimit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$transformWhile$1\n+ 2 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt\n*L\n1#1,141:1\n126#2,15:142\n*S KotlinDebug\n*F\n+ 1 Limit.kt\nkotlinx/coroutines/flow/FlowKt__LimitKt$transformWhile$1\n*L\n119#1:142,15\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1", m135786f = "Limit.kt", m135787i = {0}, m135788l = {152}, m135789m = "invokeSuspend", m135790n = {"collector$iv"}, m135791s = {"L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__LimitKt$transformWhile$1<R> extends SuspendLambda implements InterfaceC39214p<InterfaceC36952f<? super R>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC36951e<T> $this_transformWhile;
    final /* synthetic */ InterfaceC39215q<InterfaceC36952f<? super R>, T, InterfaceC35446e<? super Boolean>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__LimitKt$transformWhile$1(InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC39215q<? super InterfaceC36952f<? super R>, ? super T, ? super InterfaceC35446e<? super Boolean>, ? extends Object> interfaceC39215q, InterfaceC35446e<? super FlowKt__LimitKt$transformWhile$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_transformWhile = interfaceC36951e;
        this.$transform = interfaceC39215q;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        FlowKt__LimitKt$transformWhile$1 flowKt__LimitKt$transformWhile$1 = new FlowKt__LimitKt$transformWhile$1(this.$this_transformWhile, this.$transform, interfaceC35446e);
        flowKt__LimitKt$transformWhile$1.L$0 = obj;
        return flowKt__LimitKt$transformWhile$1;
    }

    @Override // q50.InterfaceC39214p
    @Nullable
    public final Object invoke(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((FlowKt__LimitKt$transformWhile$1) create(interfaceC36952f, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        C36891xdf1aa1b6 c36891xdf1aa1b6;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 == 1) {
                c36891xdf1aa1b6 = (C36891xdf1aa1b6) this.L$0;
                try {
                    C35328a1.m140697n(obj);
                } catch (AbortFlowException e11) {
                    e = e11;
                    C36972h.m152280b(e, c36891xdf1aa1b6);
                    return C35487h2.f133515a;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            C35328a1.m140697n(obj);
            InterfaceC36952f interfaceC36952f = (InterfaceC36952f) this.L$0;
            InterfaceC36951e<T> interfaceC36951e = this.$this_transformWhile;
            C36891xdf1aa1b6 c36891xdf1aa1b62 = new C36891xdf1aa1b6(this.$transform, interfaceC36952f);
            try {
                this.L$0 = c36891xdf1aa1b62;
                this.label = 1;
                if (interfaceC36951e.collect(c36891xdf1aa1b62, this) == objM143544l) {
                    return objM143544l;
                }
            } catch (AbortFlowException e12) {
                e = e12;
                c36891xdf1aa1b6 = c36891xdf1aa1b62;
                C36972h.m152280b(e, c36891xdf1aa1b6);
                return C35487h2.f133515a;
            }
        }
        return C35487h2.f133515a;
    }
}
