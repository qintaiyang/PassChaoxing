package kotlinx.coroutines.channels;

import f70.C32987a;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.channels.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36821o<E> extends C36812f<E> {

    /* renamed from: b */
    @NotNull
    public final InterfaceC35446e<C35487h2> f136808b;

    public C36821o(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC36810d<E> interfaceC36810d, @NotNull InterfaceC39214p<? super InterfaceC36823q<? super E>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        super(interfaceC35450i, interfaceC36810d, false);
        this.f136808b = IntrinsicsKt__IntrinsicsJvmKt.m143535c(interfaceC39214p, this, this);
    }

    @Override // kotlinx.coroutines.JobSupport
    public void onStart() throws Throwable {
        C32987a.m134057c(this.f136808b, this);
    }

    @Override // kotlinx.coroutines.channels.C36812f, kotlinx.coroutines.channels.InterfaceC36810d
    @NotNull
    /* renamed from: d */
    public ReceiveChannel<E> mo151187d() {
        ReceiveChannel<E> receiveChannelMo151187d = m151484k0().mo151187d();
        start();
        return receiveChannelMo151187d;
    }
}
