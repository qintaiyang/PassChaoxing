package androidx.room;

import androidx.room.TriggerBasedInvalidationTracker$createFlow$1;
import h50.InterfaceC33546d;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2", m135786f = "InvalidationTracker.kt", m135787i = {0, 0, 1, 1}, m135788l = {241, 250}, m135789m = "emit", m135790n = {"this", "newVersions", "this", "newVersions"}, m135791s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TriggerBasedInvalidationTracker$createFlow$1$2$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TriggerBasedInvalidationTracker$createFlow$1.C19542<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TriggerBasedInvalidationTracker$createFlow$1$2$emit$1(TriggerBasedInvalidationTracker$createFlow$1.C19542<? super T> c19542, InterfaceC35446e<? super TriggerBasedInvalidationTracker$createFlow$1$2$emit$1> interfaceC35446e) {
        super(interfaceC35446e);
        this.this$0 = c19542;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((int[]) null, (InterfaceC35446e<? super C35487h2>) this);
    }
}
