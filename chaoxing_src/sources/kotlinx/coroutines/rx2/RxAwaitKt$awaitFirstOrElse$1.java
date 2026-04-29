package kotlinx.coroutines.rx2;

import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.rx2.RxAwaitKt", m135786f = "RxAwait.kt", m135787i = {0}, m135788l = {200}, m135789m = "awaitFirstOrElse", m135790n = {"defaultValue"}, m135791s = {"L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class RxAwaitKt$awaitFirstOrElse$1<T> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return RxAwaitKt.m152839g(null, null, this);
    }

    public RxAwaitKt$awaitFirstOrElse$1(InterfaceC35446e<? super RxAwaitKt$awaitFirstOrElse$1> interfaceC35446e) {
        super(interfaceC35446e);
    }
}
