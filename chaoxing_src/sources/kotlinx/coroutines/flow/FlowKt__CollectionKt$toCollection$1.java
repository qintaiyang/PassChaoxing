package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import java.util.Collection;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p1133ys.C41761b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__CollectionKt", m135786f = "Collection.kt", m135787i = {0}, m135788l = {26}, m135789m = "toCollection", m135790n = {C41761b.f151458f}, m135791s = {"L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__CollectionKt$toCollection$1<T, C extends Collection<? super T>> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C36953g.m152142X1(null, null, this);
    }

    public FlowKt__CollectionKt$toCollection$1(InterfaceC35446e<? super FlowKt__CollectionKt$toCollection$1> interfaceC35446e) {
        super(interfaceC35446e);
    }
}
