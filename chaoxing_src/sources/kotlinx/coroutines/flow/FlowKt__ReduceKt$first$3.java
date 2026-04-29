package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m135786f = "Reduce.kt", m135787i = {0, 0, 0}, m135788l = {InterfaceC32369r.f125213j1}, m135789m = "first", m135790n = {"predicate", "result", "collector$iv"}, m135791s = {"L$0", "L$1", "L$2"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__ReduceKt$first$3<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C36953g.m152221v0(null, null, this);
    }

    public FlowKt__ReduceKt$first$3(InterfaceC35446e<? super FlowKt__ReduceKt$first$3> interfaceC35446e) {
        super(interfaceC35446e);
    }
}
