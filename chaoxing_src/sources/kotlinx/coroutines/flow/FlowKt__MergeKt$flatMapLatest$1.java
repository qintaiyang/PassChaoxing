package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [R, T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1\n*L\n1#1,218:1\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapLatest$1", m135786f = "Merge.kt", m135787i = {}, m135788l = {193, 193}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__MergeKt$flatMapLatest$1<R, T> extends SuspendLambda implements InterfaceC39215q<InterfaceC36952f<? super R>, T, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC39214p<T, InterfaceC35446e<? super InterfaceC36951e<? extends R>>, Object> $transform;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q50.InterfaceC39215q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return invoke((InterfaceC36952f) obj, (InterfaceC36952f<? super R>) obj2, interfaceC35446e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__MergeKt$flatMapLatest$1(InterfaceC39214p<? super T, ? super InterfaceC35446e<? super InterfaceC36951e<? extends R>>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super FlowKt__MergeKt$flatMapLatest$1> interfaceC35446e) {
        super(3, interfaceC35446e);
        this.$transform = interfaceC39214p;
    }

    @Nullable
    public final Object invoke(@NotNull InterfaceC36952f<? super R> interfaceC36952f, T t11, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        FlowKt__MergeKt$flatMapLatest$1 flowKt__MergeKt$flatMapLatest$1 = new FlowKt__MergeKt$flatMapLatest$1(this.$transform, interfaceC35446e);
        flowKt__MergeKt$flatMapLatest$1.L$0 = interfaceC36952f;
        flowKt__MergeKt$flatMapLatest$1.L$1 = t11;
        return flowKt__MergeKt$flatMapLatest$1.invokeSuspend(C35487h2.f133515a);
    }

    @Nullable
    public final Object invokeSuspend$$forInline(@NotNull Object obj) {
        InterfaceC36952f interfaceC36952f = (InterfaceC36952f) this.L$0;
        InterfaceC36951e interfaceC36951e = (InterfaceC36951e) this.$transform.invoke(this.L$1, this);
        C35639c0.m144234e(0);
        C36953g.m152194m0(interfaceC36952f, interfaceC36951e, this);
        C35639c0.m144234e(1);
        return C35487h2.f133515a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        if (kotlinx.coroutines.flow.C36953g.m152194m0(r1, (kotlinx.coroutines.flow.InterfaceC36951e) r6, r5) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        InterfaceC36952f interfaceC36952f;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    C35328a1.m140697n(obj);
                    return C35487h2.f133515a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC36952f = (InterfaceC36952f) this.L$0;
            C35328a1.m140697n(obj);
        } else {
            C35328a1.m140697n(obj);
            interfaceC36952f = (InterfaceC36952f) this.L$0;
            Object obj2 = this.L$1;
            InterfaceC39214p<T, InterfaceC35446e<? super InterfaceC36951e<? extends R>>, Object> interfaceC39214p = this.$transform;
            this.L$0 = interfaceC36952f;
            this.label = 1;
            obj = interfaceC39214p.invoke(obj2, this);
            if (obj != objM143544l) {
            }
            return objM143544l;
        }
        this.L$0 = null;
        this.label = 2;
    }
}
