package kotlin.sequences;

import com.iflytek.cloud.SpeechEvent;
import h50.C33553k;
import h50.InterfaceC33546d;
import java.util.List;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.collections.C35396m0;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.random.Random;
import p501d1.InterfaceC32369r;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlin.sequences.SequencesKt__SequencesKt$shuffled$1", m135786f = "Sequences.kt", m135787i = {0, 0, 0, 0, 0}, m135788l = {InterfaceC32369r.f125198e1}, m135789m = "invokeSuspend", m135790n = {"$this$sequence", SpeechEvent.KEY_EVENT_TTS_BUFFER, "last", "value", "j"}, m135791s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SequencesKt__SequencesKt$shuffled$1<T> extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super T>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ Random $random;
    final /* synthetic */ InterfaceC36625m<T> $this_shuffled;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SequencesKt__SequencesKt$shuffled$1(InterfaceC36625m<? extends T> interfaceC36625m, Random random, InterfaceC35446e<? super SequencesKt__SequencesKt$shuffled$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$this_shuffled = interfaceC36625m;
        this.$random = random;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        SequencesKt__SequencesKt$shuffled$1 sequencesKt__SequencesKt$shuffled$1 = new SequencesKt__SequencesKt$shuffled$1(this.$this_shuffled, this.$random, interfaceC35446e);
        sequencesKt__SequencesKt$shuffled$1.L$0 = obj;
        return sequencesKt__SequencesKt$shuffled$1;
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(AbstractC36629o<? super T> abstractC36629o, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((SequencesKt__SequencesKt$shuffled$1) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        List listM149339J3;
        AbstractC36629o abstractC36629o = (AbstractC36629o) this.L$0;
        Object objM143544l = C35460b.m143544l();
        int i11 = this.label;
        if (i11 == 0) {
            C35328a1.m140697n(obj);
            listM149339J3 = SequencesKt___SequencesKt.m149339J3(this.$this_shuffled);
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            listM149339J3 = (List) this.L$1;
            C35328a1.m140697n(obj);
        }
        while (!listM149339J3.isEmpty()) {
            int iNextInt = this.$random.nextInt(listM149339J3.size());
            Object objM142720Q0 = C35396m0.m142720Q0(listM149339J3);
            Object obj2 = iNextInt < listM149339J3.size() ? listM149339J3.set(iNextInt, objM142720Q0) : objM142720Q0;
            this.L$0 = abstractC36629o;
            this.L$1 = listM149339J3;
            this.L$2 = C33553k.m135813a(objM142720Q0);
            this.L$3 = C33553k.m135813a(obj2);
            this.I$0 = iNextInt;
            this.label = 1;
            if (abstractC36629o.mo149569a(obj2, this) == objM143544l) {
                return objM143544l;
            }
        }
        return C35487h2.f133515a;
    }
}
