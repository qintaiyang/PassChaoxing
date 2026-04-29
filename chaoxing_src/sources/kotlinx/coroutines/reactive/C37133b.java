package kotlinx.coroutines.reactive;

import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.flow.InterfaceC36951e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.reactive.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37133b<T> implements Publisher<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36951e<T> f137355a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC35450i f137356b;

    /* JADX WARN: Multi-variable type inference failed */
    public C37133b(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35450i interfaceC35450i) {
        this.f137355a = interfaceC36951e;
        this.f137356b = interfaceC35450i;
    }

    @Override // org.reactivestreams.Publisher
    public void subscribe(@Nullable Subscriber<? super T> subscriber) {
        subscriber.getClass();
        subscriber.onSubscribe(new FlowSubscription(this.f137355a, subscriber, this.f137356b));
    }
}
