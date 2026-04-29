package retrofit2;

import h50.InterfaceC33546d;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "retrofit2.KotlinExtensions", m135786f = "KotlinExtensions.kt", m135787i = {0}, m135788l = {119}, m135789m = "suspendAndThrow", m135790n = {"$this$suspendAndThrow"}, m135791s = {"L$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class KotlinExtensions$suspendAndThrow$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return KotlinExtensions.m160352f(null, this);
    }

    public KotlinExtensions$suspendAndThrow$1(InterfaceC35446e<? super KotlinExtensions$suspendAndThrow$1> interfaceC35446e) {
        super(interfaceC35446e);
    }
}
