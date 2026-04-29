package kotlinx.coroutines.channels;

import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [E] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public /* synthetic */ class BufferedChannelKt$createSegmentFunction$1<E> extends FunctionReferenceImpl implements InterfaceC39214p<Long, C36817k<E>, C36817k<E>> {
    public static final BufferedChannelKt$createSegmentFunction$1 INSTANCE = new BufferedChannelKt$createSegmentFunction$1();

    @Override // q50.InterfaceC39214p
    public /* bridge */ /* synthetic */ Object invoke(Long l11, Object obj) {
        return invoke(l11.longValue(), (C36817k) obj);
    }

    public BufferedChannelKt$createSegmentFunction$1() {
        super(2, BufferedChannelKt.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
    }

    @NotNull
    public final C36817k<E> invoke(long j11, @NotNull C36817k<E> c36817k) {
        return BufferedChannelKt.m151369x(j11, c36817k);
    }
}
