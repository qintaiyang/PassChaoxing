package kotlin.sequences;

import androidx.test.internal.runner.listener.InstrumentationResultPrinter;
import h50.C33553k;
import h50.InterfaceC33546d;
import java.util.Iterator;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlin.sequences.SequencesKt___SequencesKt$zipWithNext$2", m135786f = "_Sequences.kt", m135787i = {0, 0, 0, 0}, m135788l = {2979}, m135789m = "invokeSuspend", m135790n = {"$this$result", "iterator", InstrumentationResultPrinter.REPORT_KEY_NUM_CURRENT, "next"}, m135791s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SequencesKt___SequencesKt$zipWithNext$2<R> extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super R>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC36625m<T> $this_zipWithNext;
    final /* synthetic */ InterfaceC39214p<T, T, R> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SequencesKt___SequencesKt$zipWithNext$2(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39214p<? super T, ? super T, ? extends R> interfaceC39214p, InterfaceC35446e<? super SequencesKt___SequencesKt$zipWithNext$2> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_zipWithNext = interfaceC36625m;
        this.$transform = interfaceC39214p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        SequencesKt___SequencesKt$zipWithNext$2 sequencesKt___SequencesKt$zipWithNext$2 = new SequencesKt___SequencesKt$zipWithNext$2(this.$this_zipWithNext, this.$transform, interfaceC35446e);
        sequencesKt___SequencesKt$zipWithNext$2.L$0 = obj;
        return sequencesKt___SequencesKt$zipWithNext$2;
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(AbstractC36629o<? super R> abstractC36629o, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((SequencesKt___SequencesKt$zipWithNext$2) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object next;
        Iterator it;
        AbstractC36629o abstractC36629o = (AbstractC36629o) this.L$0;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 == 0) {
            C35328a1.m140697n(obj);
            Iterator it2 = this.$this_zipWithNext.iterator();
            if (!it2.hasNext()) {
                return C35487h2.f133515a;
            }
            next = it2.next();
            it = it2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            next = this.L$3;
            it = (Iterator) this.L$1;
            C35328a1.m140697n(obj);
        }
        while (it.hasNext()) {
            Object next2 = it.next();
            R rInvoke = this.$transform.invoke(next, next2);
            this.L$0 = abstractC36629o;
            this.L$1 = it;
            this.L$2 = C33553k.m135813a(next);
            this.L$3 = next2;
            this.label = 1;
            if (abstractC36629o.mo149569a(rInvoke, this) == objM143544l) {
                return objM143544l;
            }
            next = next2;
        }
        return C35487h2.f133515a;
    }
}
