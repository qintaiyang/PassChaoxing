package kotlin.sequences;

import h50.C33553k;
import h50.InterfaceC33546d;
import java.util.Iterator;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import q50.InterfaceC39199a;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1", m135786f = "Sequences.kt", m135787i = {0, 0, 1, 1}, m135788l = {102, 104}, m135789m = "invokeSuspend", m135790n = {"$this$sequence", "iterator", "$this$sequence", "iterator"}, m135791s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SequencesKt__SequencesKt$ifEmpty$1<T> extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super T>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ InterfaceC39199a<InterfaceC36625m<T>> $defaultValue;
    final /* synthetic */ InterfaceC36625m<T> $this_ifEmpty;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SequencesKt__SequencesKt$ifEmpty$1(InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39199a<? extends InterfaceC36625m<? extends T>> interfaceC39199a, InterfaceC35446e<? super SequencesKt__SequencesKt$ifEmpty$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_ifEmpty = interfaceC36625m;
        this.$defaultValue = interfaceC39199a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        SequencesKt__SequencesKt$ifEmpty$1 sequencesKt__SequencesKt$ifEmpty$1 = new SequencesKt__SequencesKt$ifEmpty$1(this.$this_ifEmpty, this.$defaultValue, interfaceC35446e);
        sequencesKt__SequencesKt$ifEmpty$1.L$0 = obj;
        return sequencesKt__SequencesKt$ifEmpty$1;
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(AbstractC36629o<? super T> abstractC36629o, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((SequencesKt__SequencesKt$ifEmpty$1) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        if (r0.mo149570d(r6, r5) == r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0062, code lost:
    
        if (r0.m149584h(r2, r5) == r1) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0064, code lost:
    
        return r1;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        AbstractC36629o abstractC36629o = (AbstractC36629o) this.L$0;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 == 0) {
            C35328a1.m140697n(obj);
            Iterator<? extends T> it = this.$this_ifEmpty.iterator();
            if (it.hasNext()) {
                this.L$0 = C33553k.m135813a(abstractC36629o);
                this.L$1 = C33553k.m135813a(it);
                this.label = 1;
            } else {
                InterfaceC36625m<T> interfaceC36625mInvoke = this.$defaultValue.invoke();
                this.L$0 = C33553k.m135813a(abstractC36629o);
                this.L$1 = C33553k.m135813a(it);
                this.label = 2;
            }
        } else {
            if (i11 != 1 && i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
        }
        return C35487h2.f133515a;
    }
}
