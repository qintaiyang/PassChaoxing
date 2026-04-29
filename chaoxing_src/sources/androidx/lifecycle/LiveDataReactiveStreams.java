package androidx.lifecycle;

import android.annotation.SuppressLint;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.reactivestreams.Publisher;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC38925j(name = "LiveDataReactiveStreams")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class LiveDataReactiveStreams {
    @SuppressLint({"LambdaLast"})
    @NotNull
    public static final <T> Publisher<T> toPublisher(@NotNull LifecycleOwner lifecycle, @NotNull LiveData<T> liveData) {
        C35645f0.m144276p(lifecycle, "lifecycle");
        C35645f0.m144276p(liveData, "liveData");
        return new LiveDataPublisher(lifecycle, liveData);
    }

    @InterfaceC38925j(name = "fromPublisher")
    @NotNull
    public static final <T> LiveData<T> fromPublisher(@NotNull Publisher<T> publisher) {
        C35645f0.m144276p(publisher, "<this>");
        return new PublisherLiveData(publisher);
    }

    @InterfaceC38925j(name = "toPublisher")
    @SuppressLint({"LambdaLast"})
    @NotNull
    public static final <T> Publisher<T> toPublisher(@NotNull LiveData<T> liveData, @NotNull LifecycleOwner lifecycle) {
        C35645f0.m144276p(liveData, "<this>");
        C35645f0.m144276p(lifecycle, "lifecycle");
        return new LiveDataPublisher(lifecycle, liveData);
    }
}
