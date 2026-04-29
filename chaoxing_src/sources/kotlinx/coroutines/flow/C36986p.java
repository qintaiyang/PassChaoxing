package kotlinx.coroutines.flow;

import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.flow.internal.AbstractC36967c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,731:1\n1#2:732\n*E\n"})
/* renamed from: kotlinx.coroutines.flow.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36986p extends AbstractC36967c<SharedFlowImpl<?>> {

    /* renamed from: a */
    @InterfaceC38922g
    public long f137140a = -1;

    /* renamed from: b */
    @InterfaceC38922g
    @Nullable
    public InterfaceC35446e<? super C35487h2> f137141b;

    @Override // kotlinx.coroutines.flow.internal.AbstractC36967c
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo152272a(@NotNull SharedFlowImpl<?> sharedFlowImpl) {
        if (this.f137140a >= 0) {
            return false;
        }
        this.f137140a = sharedFlowImpl.m152052b0();
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractC36967c
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC35446e<C35487h2>[] mo152273b(@NotNull SharedFlowImpl<?> sharedFlowImpl) {
        long j11 = this.f137140a;
        this.f137140a = -1L;
        this.f137141b = null;
        return sharedFlowImpl.m152050a0(j11);
    }
}
