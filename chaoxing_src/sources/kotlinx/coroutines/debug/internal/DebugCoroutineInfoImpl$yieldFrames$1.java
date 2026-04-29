package kotlinx.coroutines.debug.internal;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl", m135786f = "DebugCoroutineInfoImpl.kt", m135787i = {0, 0, 0}, m135788l = {InterfaceC32369r.f125179X0}, m135789m = "yieldFrames", m135790n = {"this", "$this$yieldFrames", TypedValues.AttributesType.S_FRAME}, m135791s = {"L$0", "L$1", "L$2"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DebugCoroutineInfoImpl$yieldFrames$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DebugCoroutineInfoImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugCoroutineInfoImpl$yieldFrames$1(DebugCoroutineInfoImpl debugCoroutineInfoImpl, InterfaceC35446e<? super DebugCoroutineInfoImpl$yieldFrames$1> interfaceC35446e) {
        super(interfaceC35446e);
        this.this$0 = debugCoroutineInfoImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m151665k(null, null, this);
    }
}
