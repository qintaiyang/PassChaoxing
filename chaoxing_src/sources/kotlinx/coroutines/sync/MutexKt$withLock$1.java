package kotlinx.coroutines.sync;

import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexKt$withLock$1\n*L\n1#1,310:1\n*E\n"})
@InterfaceC33546d(m135785c = "kotlinx.coroutines.sync.MutexKt", m135786f = "Mutex.kt", m135787i = {0, 0, 0}, m135788l = {125}, m135789m = "withLock", m135790n = {"$this$withLock", "owner", "action"}, m135791s = {"L$0", "L$1", "L$2"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MutexKt$withLock$1<T> extends ContinuationImpl {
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
        return MutexKt.m153115e(null, null, null, this);
    }

    public MutexKt$withLock$1(InterfaceC35446e<? super MutexKt$withLock$1> interfaceC35446e) {
        super(interfaceC35446e);
    }
}
