package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", m135786f = "Errors.kt", m135787i = {0}, m135788l = {InterfaceC32369r.f125151J0}, m135789m = "catchImpl", m135790n = {"fromDownstream"}, m135791s = {"L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__ErrorsKt$catchImpl$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C36953g.m152220v(null, null, this);
    }

    public FlowKt__ErrorsKt$catchImpl$1(InterfaceC35446e<? super FlowKt__ErrorsKt$catchImpl$1> interfaceC35446e) {
        super(interfaceC35446e);
    }
}
