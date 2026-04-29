package kotlinx.coroutines.flow;

import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.flow.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36987q<T> {

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public final InterfaceC36951e<T> f137142a;

    /* renamed from: b */
    @InterfaceC38922g
    public final int f137143b;

    /* renamed from: c */
    @InterfaceC38922g
    @NotNull
    public final BufferOverflow f137144c;

    /* renamed from: d */
    @InterfaceC38922g
    @NotNull
    public final InterfaceC35450i f137145d;

    /* JADX WARN: Multi-variable type inference failed */
    public C36987q(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, int i11, @NotNull BufferOverflow bufferOverflow, @NotNull InterfaceC35450i interfaceC35450i) {
        this.f137142a = interfaceC36951e;
        this.f137143b = i11;
        this.f137144c = bufferOverflow;
        this.f137145d = interfaceC35450i;
    }
}
