package kotlin.collections;

import com.coremedia.iso.boxes.FreeSpaceBox;
import com.iflytek.cloud.SpeechEvent;
import h50.InterfaceC33546d;
import java.util.Iterator;
import java.util.List;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.sequences.AbstractC36629o;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC33546d(m135785c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", m135786f = "SlidingWindow.kt", m135787i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4}, m135788l = {34, 40, 49, 55, 58}, m135789m = "invokeSuspend", m135790n = {"$this$iterator", SpeechEvent.KEY_EVENT_TTS_BUFFER, "e", "bufferInitialCapacity", "gap", FreeSpaceBox.TYPE, "$this$iterator", SpeechEvent.KEY_EVENT_TTS_BUFFER, "bufferInitialCapacity", "gap", FreeSpaceBox.TYPE, "$this$iterator", SpeechEvent.KEY_EVENT_TTS_BUFFER, "e", "bufferInitialCapacity", "gap", "$this$iterator", SpeechEvent.KEY_EVENT_TTS_BUFFER, "bufferInitialCapacity", "gap", "$this$iterator", SpeechEvent.KEY_EVENT_TTS_BUFFER, "bufferInitialCapacity", "gap"}, m135791s = {"L$0", "L$1", "L$3", "I$0", "I$1", "I$2", "L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "L$1", "L$3", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SlidingWindowKt$windowedIterator$1<T> extends RestrictedSuspendLambda implements InterfaceC39214p<AbstractC36629o<? super List<? extends T>>, InterfaceC35446e<? super C35487h2>, Object> {
    final /* synthetic */ Iterator<T> $iterator;
    final /* synthetic */ boolean $partialWindows;
    final /* synthetic */ boolean $reuseBuffer;
    final /* synthetic */ int $size;
    final /* synthetic */ int $step;
    int I$0;
    int I$1;
    int I$2;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SlidingWindowKt$windowedIterator$1(int i11, int i12, Iterator<? extends T> it, boolean z11, boolean z12, InterfaceC35446e<? super SlidingWindowKt$windowedIterator$1> interfaceC35446e) {
        super(2, interfaceC35446e);
        this.$size = i11;
        this.$step = i12;
        this.$iterator = it;
        this.$reuseBuffer = z11;
        this.$partialWindows = z12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC35446e<C35487h2> create(Object obj, InterfaceC35446e<?> interfaceC35446e) {
        SlidingWindowKt$windowedIterator$1 slidingWindowKt$windowedIterator$1 = new SlidingWindowKt$windowedIterator$1(this.$size, this.$step, this.$iterator, this.$reuseBuffer, this.$partialWindows, interfaceC35446e);
        slidingWindowKt$windowedIterator$1.L$0 = obj;
        return slidingWindowKt$windowedIterator$1;
    }

    @Override // q50.InterfaceC39214p
    public final Object invoke(AbstractC36629o<? super List<? extends T>> abstractC36629o, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return ((SlidingWindowKt$windowedIterator$1) create(abstractC36629o, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00b1 -> B:17:0x0060). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0143 -> B:60:0x0146). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0177 -> B:73:0x017a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.SlidingWindowKt$windowedIterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
