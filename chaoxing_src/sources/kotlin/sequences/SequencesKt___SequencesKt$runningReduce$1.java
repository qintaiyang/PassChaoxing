package kotlin.sequences;

import h50.InterfaceC33546d;
import java.util.Iterator;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [S] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduce$1", m135786f = "_Sequences.kt", m135787i = {0, 0, 0, 1, 1, 1}, m135788l = {2480, 2483}, m135789m = "invokeSuspend", m135790n = {"$this$sequence", "iterator", "accumulator", "$this$sequence", "iterator", "accumulator"}, m135791s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SequencesKt___SequencesKt$runningReduce$1<S> extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super S>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC39214p<S, T, S> $operation;
    final /* synthetic */ InterfaceC36625m<T> $this_runningReduce;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SequencesKt___SequencesKt$runningReduce$1(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39214p<? super S, ? super T, ? extends S> interfaceC39214p, InterfaceC35446e<? super SequencesKt___SequencesKt$runningReduce$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_runningReduce = interfaceC36625m;
        this.$operation = interfaceC39214p;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        SequencesKt___SequencesKt$runningReduce$1 sequencesKt___SequencesKt$runningReduce$1 = new SequencesKt___SequencesKt$runningReduce$1(this.$this_runningReduce, this.$operation, interfaceC35446e);
        sequencesKt___SequencesKt$runningReduce$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningReduce$1;
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(AbstractC36629o<? super S> abstractC36629o, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((SequencesKt___SequencesKt$runningReduce$1) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object next;
        Iterator it;
        AbstractC36629o abstractC36629o = (AbstractC36629o) this.L$0;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 == 0) {
            C35328a1.m140697n(obj);
            Iterator it2 = this.$this_runningReduce.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                this.L$0 = abstractC36629o;
                this.L$1 = it2;
                this.L$2 = next;
                this.label = 1;
                if (abstractC36629o.mo149569a(next, this) != objM143544l) {
                    it = it2;
                }
                return objM143544l;
            }
            return C35487h2.f133515a;
        }
        if (i11 != 1 && i11 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        next = this.L$2;
        it = (Iterator) this.L$1;
        C35328a1.m140697n(obj);
        while (it.hasNext()) {
            next = this.$operation.invoke(next, it.next());
            this.L$0 = abstractC36629o;
            this.L$1 = it;
            this.L$2 = next;
            this.label = 2;
            if (abstractC36629o.mo149569a(next, this) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
