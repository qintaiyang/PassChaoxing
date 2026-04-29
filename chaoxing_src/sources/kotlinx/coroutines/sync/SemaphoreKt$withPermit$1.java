package kotlinx.coroutines.sync;

import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSemaphore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreKt$withPermit$1\n*L\n1#1,397:1\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.sync.SemaphoreKt", m135786f = "Semaphore.kt", m135787i = {0, 0}, m135788l = {86}, m135789m = "withPermit", m135790n = {"$this$withPermit", "action"}, m135791s = {"L$0", "L$1"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SemaphoreKt$withPermit$1<T> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SemaphoreKt.m153143k(null, null, this);
    }

    public SemaphoreKt$withPermit$1(InterfaceC35446e<? super SemaphoreKt$withPermit$1> interfaceC35446e) {
        super(interfaceC35446e);
    }
}
