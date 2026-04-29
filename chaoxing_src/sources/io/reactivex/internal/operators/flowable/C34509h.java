package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.subscribers.BlockingSubscriber;
import io.reactivex.internal.subscribers.BoundedSubscriber;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.util.C34807c;
import io.reactivex.internal.util.C34808d;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.LinkedBlockingQueue;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import r40.InterfaceC39426a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.flowable.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34509h {
    /* renamed from: a */
    public static <T> void m138256a(Publisher<? extends T> publisher) {
        C34808d c34808d = new C34808d();
        LambdaSubscriber lambdaSubscriber = new LambdaSubscriber(Functions.m138127h(), c34808d, c34808d, Functions.f129866l);
        publisher.subscribe(lambdaSubscriber);
        C34807c.m138460a(c34808d, lambdaSubscriber);
        Throwable th2 = c34808d.f132035a;
        if (th2 != null) {
            throw ExceptionHelper.m138447f(th2);
        }
    }

    /* renamed from: b */
    public static <T> void m138257b(Publisher<? extends T> publisher, Subscriber<? super T> subscriber) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        BlockingSubscriber blockingSubscriber = new BlockingSubscriber(linkedBlockingQueue);
        publisher.subscribe(blockingSubscriber);
        while (!blockingSubscriber.isCancelled()) {
            try {
                Object objPoll = linkedBlockingQueue.poll();
                if (objPoll == null) {
                    if (blockingSubscriber.isCancelled()) {
                        return;
                    }
                    C34807c.m138461b();
                    objPoll = linkedBlockingQueue.take();
                }
                if (blockingSubscriber.isCancelled() || objPoll == BlockingSubscriber.TERMINATED || NotificationLite.acceptFull(objPoll, subscriber)) {
                    return;
                }
            } catch (InterruptedException e11) {
                blockingSubscriber.cancel();
                subscriber.onError(e11);
                return;
            }
        }
    }

    /* renamed from: c */
    public static <T> void m138258c(Publisher<? extends T> publisher, InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39432g, "onNext is null");
        C34394a.m138170g(interfaceC39432g2, "onError is null");
        C34394a.m138170g(interfaceC39426a, "onComplete is null");
        m138257b(publisher, new LambdaSubscriber(interfaceC39432g, interfaceC39432g2, interfaceC39426a, Functions.f129866l));
    }

    /* renamed from: d */
    public static <T> void m138259d(Publisher<? extends T> publisher, InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a, int i11) {
        C34394a.m138170g(interfaceC39432g, "onNext is null");
        C34394a.m138170g(interfaceC39432g2, "onError is null");
        C34394a.m138170g(interfaceC39426a, "onComplete is null");
        C34394a.m138171h(i11, "number > 0 required");
        m138257b(publisher, new BoundedSubscriber(interfaceC39432g, interfaceC39432g2, interfaceC39426a, Functions.m138123d(i11), i11));
    }

    public C34509h() {
        throw new IllegalStateException("No instances!");
    }
}
