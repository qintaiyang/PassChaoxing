package kotlin.sequences;

import h50.C33543a;
import h50.C33553k;
import h50.InterfaceC33546d;
import java.util.Iterator;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35381h0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1", m135786f = "Sequences.kt", m135787i = {0, 0, 0, 0}, m135788l = {383}, m135789m = "invokeSuspend", m135790n = {"$this$sequence", "element", "result", "index"}, m135791s = {"L$0", "L$2", "L$3", "I$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SequencesKt__SequencesKt$flatMapIndexed$1<R> extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super R>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC39210l<C, Iterator<R>> $iterator;
    final /* synthetic */ InterfaceC36625m<T> $source;
    final /* synthetic */ InterfaceC39214p<Integer, T, C> $transform;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SequencesKt__SequencesKt$flatMapIndexed$1(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39214p<? super Integer, ? super T, ? extends C> interfaceC39214p, InterfaceC39210l<? super C, ? extends Iterator<? extends R>> interfaceC39210l, InterfaceC35446e<? super SequencesKt__SequencesKt$flatMapIndexed$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$source = interfaceC36625m;
        this.$transform = interfaceC39214p;
        this.$iterator = interfaceC39210l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        SequencesKt__SequencesKt$flatMapIndexed$1 sequencesKt__SequencesKt$flatMapIndexed$1 = new SequencesKt__SequencesKt$flatMapIndexed$1(this.$source, this.$transform, this.$iterator, interfaceC35446e);
        sequencesKt__SequencesKt$flatMapIndexed$1.L$0 = obj;
        return sequencesKt__SequencesKt$flatMapIndexed$1;
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(AbstractC36629o<? super R> abstractC36629o, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((SequencesKt__SequencesKt$flatMapIndexed$1) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i11;
        Iterator it;
        AbstractC36629o abstractC36629o = (AbstractC36629o) this.L$0;
        Object objM143544l = C35460b.m143544l();
        int i12 = this.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            i11 = 0;
            it = this.$source.iterator();
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = this.I$0;
            it = (Iterator) this.L$1;
            C35328a1.m140697n(obj);
        }
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC39214p<Integer, T, C> interfaceC39214p = this.$transform;
            int i13 = i11 + 1;
            if (i11 < 0) {
                C35381h0.m142553b0();
            }
            Object objInvoke = interfaceC39214p.invoke(C33543a.m135782f(i11), next);
            Iterator<R> itInvoke = this.$iterator.invoke(objInvoke);
            this.L$0 = abstractC36629o;
            this.L$1 = it;
            this.L$2 = C33553k.m135813a(next);
            this.L$3 = C33553k.m135813a(objInvoke);
            this.I$0 = i13;
            this.label = 1;
            if (abstractC36629o.mo149570d(itInvoke, this) == objM143544l) {
                return objM143544l;
            }
            i11 = i13;
        }
        return C35487h2.f133515a;
    }
}
