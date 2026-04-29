package kotlin.sequences;

import h50.C33543a;
import h50.InterfaceC33546d;
import java.util.Iterator;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35381h0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [S] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1", m135786f = "_Sequences.kt", m135787i = {0, 0, 0, 1, 1, 1, 1}, m135788l = {2509, 2513}, m135789m = "invokeSuspend", m135790n = {"$this$sequence", "iterator", "accumulator", "$this$sequence", "iterator", "accumulator", "index"}, m135791s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SequencesKt___SequencesKt$runningReduceIndexed$1<S> extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super S>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC39215q<Integer, S, T, S> $operation;
    final /* synthetic */ InterfaceC36625m<T> $this_runningReduceIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SequencesKt___SequencesKt$runningReduceIndexed$1(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39215q<? super Integer, ? super S, ? super T, ? extends S> interfaceC39215q, InterfaceC35446e<? super SequencesKt___SequencesKt$runningReduceIndexed$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_runningReduceIndexed = interfaceC36625m;
        this.$operation = interfaceC39215q;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        SequencesKt___SequencesKt$runningReduceIndexed$1 sequencesKt___SequencesKt$runningReduceIndexed$1 = new SequencesKt___SequencesKt$runningReduceIndexed$1(this.$this_runningReduceIndexed, this.$operation, interfaceC35446e);
        sequencesKt___SequencesKt$runningReduceIndexed$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningReduceIndexed$1;
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(AbstractC36629o<? super S> abstractC36629o, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((SequencesKt___SequencesKt$runningReduceIndexed$1) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Iterator it;
        Object next;
        AbstractC36629o abstractC36629o = (AbstractC36629o) this.L$0;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        int i12 = 1;
        if (i11 == 0) {
            C35328a1.m140697n(obj);
            it = this.$this_runningReduceIndexed.iterator();
            if (it.hasNext()) {
                next = it.next();
                this.L$0 = abstractC36629o;
                this.L$1 = it;
                this.L$2 = next;
                this.label = 1;
                if (abstractC36629o.mo149569a(next, this) != objM143544l) {
                }
                return objM143544l;
            }
            return C35487h2.f133515a;
        }
        if (i11 == 1) {
            next = this.L$2;
            it = (Iterator) this.L$1;
            C35328a1.m140697n(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i13 = this.I$0;
            Object obj2 = this.L$2;
            it = (Iterator) this.L$1;
            C35328a1.m140697n(obj);
            i12 = i13;
            next = obj2;
        }
        while (it.hasNext()) {
            InterfaceC39215q<Integer, S, T, S> interfaceC39215q = this.$operation;
            int i14 = i12 + 1;
            if (i12 < 0) {
                C35381h0.m142553b0();
            }
            Object objInvoke = interfaceC39215q.invoke(C33543a.m135782f(i12), next, it.next());
            this.L$0 = abstractC36629o;
            this.L$1 = it;
            this.L$2 = objInvoke;
            this.I$0 = i14;
            this.label = 2;
            if (abstractC36629o.mo149569a(objInvoke, this) == objM143544l) {
                return objM143544l;
            }
            next = objInvoke;
            i12 = i14;
        }
        return C35487h2.f133515a;
    }
}
