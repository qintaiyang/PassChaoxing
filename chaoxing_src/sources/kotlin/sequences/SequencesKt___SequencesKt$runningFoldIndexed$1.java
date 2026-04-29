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
import q50.InterfaceC39214p;
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1", m135786f = "_Sequences.kt", m135787i = {0, 1, 1, 1, 1}, m135788l = {2451, 2456}, m135789m = "invokeSuspend", m135790n = {"$this$sequence", "$this$sequence", "accumulator", "element", "index"}, m135791s = {"L$0", "L$0", "L$1", "L$3", "I$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SequencesKt___SequencesKt$runningFoldIndexed$1<R> extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super R>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ R $initial;
    final /* synthetic */ InterfaceC39215q<Integer, R, T, R> $operation;
    final /* synthetic */ InterfaceC36625m<T> $this_runningFoldIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SequencesKt___SequencesKt$runningFoldIndexed$1(R r11, InterfaceC36625m<? extends T> interfaceC36625m, InterfaceC39215q<? super Integer, ? super R, ? super T, ? extends R> interfaceC39215q, InterfaceC35446e<? super SequencesKt___SequencesKt$runningFoldIndexed$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$initial = r11;
        this.$this_runningFoldIndexed = interfaceC36625m;
        this.$operation = interfaceC39215q;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        SequencesKt___SequencesKt$runningFoldIndexed$1 sequencesKt___SequencesKt$runningFoldIndexed$1 = new SequencesKt___SequencesKt$runningFoldIndexed$1(this.$initial, this.$this_runningFoldIndexed, this.$operation, interfaceC35446e);
        sequencesKt___SequencesKt$runningFoldIndexed$1.L$0 = obj;
        return sequencesKt___SequencesKt$runningFoldIndexed$1;
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(AbstractC36629o<? super R> abstractC36629o, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((SequencesKt___SequencesKt$runningFoldIndexed$1) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        if (r0.mo149569a(r9, r8) == r1) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objInvoke;
        Iterator it;
        int i11;
        AbstractC36629o abstractC36629o = (AbstractC36629o) this.L$0;
        Object objM143544l = C35460b.m143544l();
        int i12 = this.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            R r11 = this.$initial;
            this.L$0 = abstractC36629o;
            this.label = 1;
        } else {
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i11 = this.I$0;
                it = (Iterator) this.L$2;
                Object obj2 = this.L$1;
                C35328a1.m140697n(obj);
                objInvoke = obj2;
                while (it.hasNext()) {
                    Object next = it.next();
                    InterfaceC39215q<Integer, R, T, R> interfaceC39215q = this.$operation;
                    int i13 = i11 + 1;
                    if (i11 < 0) {
                        C35381h0.m142553b0();
                    }
                    objInvoke = interfaceC39215q.invoke(C33543a.m135782f(i11), objInvoke, next);
                    this.L$0 = abstractC36629o;
                    this.L$1 = objInvoke;
                    this.L$2 = it;
                    this.L$3 = C33553k.m135813a(next);
                    this.I$0 = i13;
                    this.label = 2;
                    if (abstractC36629o.mo149569a(objInvoke, this) == objM143544l) {
                        return objM143544l;
                    }
                    i11 = i13;
                }
                return C35487h2.f133515a;
            }
            C35328a1.m140697n(obj);
        }
        objInvoke = this.$initial;
        it = this.$this_runningFoldIndexed.iterator();
        i11 = 0;
        while (it.hasNext()) {
        }
        return C35487h2.f133515a;
    }
}
