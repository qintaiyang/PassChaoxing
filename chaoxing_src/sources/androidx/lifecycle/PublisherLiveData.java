package androidx.lifecycle;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.camera.view.C0959k;
import androidx.lifecycle.PublisherLiveData;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class PublisherLiveData<T> extends LiveData<T> {

    @NotNull
    private final Publisher<T> publisher;

    @NotNull
    private final AtomicReference<PublisherLiveData<T>.LiveDataSubscriber> subscriber;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class LiveDataSubscriber extends AtomicReference<Subscription> implements Subscriber<T> {
        public LiveDataSubscriber() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onError$lambda$0(Throwable ex2) {
            C35645f0.m144276p(ex2, "$ex");
            throw new RuntimeException("LiveData does not handle errors. Errors from publishers should be handled upstream and propagated as state", ex2);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            C0959k.m1530a(PublisherLiveData.this.getSubscriber(), this, null);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(@NotNull final Throwable ex2) {
            C35645f0.m144276p(ex2, "ex");
            C0959k.m1530a(PublisherLiveData.this.getSubscriber(), this, null);
            ArchTaskExecutor.getInstance().executeOnMainThread(new Runnable() { // from class: androidx.lifecycle.k
                @Override // java.lang.Runnable
                public final void run() {
                    PublisherLiveData.LiveDataSubscriber.onError$lambda$0(ex2);
                }
            });
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t11) {
            PublisherLiveData.this.postValue(t11);
        }

        @Override // org.reactivestreams.Subscriber
        public void onSubscribe(@NotNull Subscription s11) {
            C35645f0.m144276p(s11, "s");
            if (compareAndSet(null, s11)) {
                s11.request(Long.MAX_VALUE);
            } else {
                s11.cancel();
            }
        }

        public final void cancelSubscription() {
            Subscription subscription = get();
            if (subscription != null) {
                subscription.cancel();
            }
        }
    }

    public PublisherLiveData(@NotNull Publisher<T> publisher) {
        C35645f0.m144276p(publisher, "publisher");
        this.publisher = publisher;
        this.subscriber = new AtomicReference<>();
    }

    @NotNull
    public final AtomicReference<PublisherLiveData<T>.LiveDataSubscriber> getSubscriber() {
        return this.subscriber;
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        super.onActive();
        PublisherLiveData<T>.LiveDataSubscriber liveDataSubscriber = new LiveDataSubscriber();
        this.subscriber.set(liveDataSubscriber);
        this.publisher.subscribe(liveDataSubscriber);
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        super.onInactive();
        PublisherLiveData<T>.LiveDataSubscriber andSet = this.subscriber.getAndSet(null);
        if (andSet != null) {
            andSet.cancelSubscription();
        }
    }
}
