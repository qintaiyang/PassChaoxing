package kotlinx.coroutines;

import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p559ez.C32920e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.TimeoutKt", m135786f = "Timeout.kt", m135787i = {0, 0, 0}, m135788l = {104}, m135789m = "withTimeoutOrNull", m135790n = {C32920e.f126849e, "coroutine", "timeMillis"}, m135791s = {"L$0", "L$1", "J$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TimeoutKt$withTimeoutOrNull$1<T> extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return TimeoutKt.m151082e(0L, null, this);
    }

    public TimeoutKt$withTimeoutOrNull$1(InterfaceC35446e<? super TimeoutKt$withTimeoutOrNull$1> interfaceC35446e) {
        super(interfaceC35446e);
    }
}
