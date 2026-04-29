package io.reactivex;

import io.reactivex.annotations.BackpressureKind;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.C34400f;
import io.reactivex.internal.operators.flowable.C34498d0;
import io.reactivex.internal.operators.flowable.C34526n;
import io.reactivex.internal.operators.maybe.C34566a0;
import io.reactivex.internal.operators.maybe.C34567b;
import io.reactivex.internal.operators.maybe.C34568b0;
import io.reactivex.internal.operators.maybe.C34569c;
import io.reactivex.internal.operators.maybe.C34570c0;
import io.reactivex.internal.operators.maybe.C34571d;
import io.reactivex.internal.operators.maybe.C34572d0;
import io.reactivex.internal.operators.maybe.C34573e;
import io.reactivex.internal.operators.maybe.C34574e0;
import io.reactivex.internal.operators.maybe.C34575f;
import io.reactivex.internal.operators.maybe.C34576f0;
import io.reactivex.internal.operators.maybe.C34577g;
import io.reactivex.internal.operators.maybe.C34578g0;
import io.reactivex.internal.operators.maybe.C34579h;
import io.reactivex.internal.operators.maybe.C34580h0;
import io.reactivex.internal.operators.maybe.C34581i;
import io.reactivex.internal.operators.maybe.C34582i0;
import io.reactivex.internal.operators.maybe.C34583j;
import io.reactivex.internal.operators.maybe.C34584j0;
import io.reactivex.internal.operators.maybe.C34585k;
import io.reactivex.internal.operators.maybe.C34586k0;
import io.reactivex.internal.operators.maybe.C34587l;
import io.reactivex.internal.operators.maybe.C34588m;
import io.reactivex.internal.operators.maybe.C34590o;
import io.reactivex.internal.operators.maybe.C34593r;
import io.reactivex.internal.operators.maybe.C34594s;
import io.reactivex.internal.operators.maybe.C34596u;
import io.reactivex.internal.operators.maybe.C34597v;
import io.reactivex.internal.operators.maybe.C34599x;
import io.reactivex.internal.operators.maybe.C34601z;
import io.reactivex.internal.operators.maybe.CallableC34591p;
import io.reactivex.internal.operators.maybe.CallableC34592q;
import io.reactivex.internal.operators.maybe.CallableC34595t;
import io.reactivex.internal.operators.maybe.MaybeCache;
import io.reactivex.internal.operators.maybe.MaybeCallbackObserver;
import io.reactivex.internal.operators.maybe.MaybeConcatArray;
import io.reactivex.internal.operators.maybe.MaybeConcatArrayDelayError;
import io.reactivex.internal.operators.maybe.MaybeConcatIterable;
import io.reactivex.internal.operators.maybe.MaybeCreate;
import io.reactivex.internal.operators.maybe.MaybeDelay;
import io.reactivex.internal.operators.maybe.MaybeDelayOtherPublisher;
import io.reactivex.internal.operators.maybe.MaybeDelaySubscriptionOtherPublisher;
import io.reactivex.internal.operators.maybe.MaybeDoFinally;
import io.reactivex.internal.operators.maybe.MaybeEqualSingle;
import io.reactivex.internal.operators.maybe.MaybeFlatMapBiSelector;
import io.reactivex.internal.operators.maybe.MaybeFlatMapCompletable;
import io.reactivex.internal.operators.maybe.MaybeFlatMapIterableFlowable;
import io.reactivex.internal.operators.maybe.MaybeFlatMapNotification;
import io.reactivex.internal.operators.maybe.MaybeFlatMapSingle;
import io.reactivex.internal.operators.maybe.MaybeFlatMapSingleElement;
import io.reactivex.internal.operators.maybe.MaybeFlatten;
import io.reactivex.internal.operators.maybe.MaybeMergeArray;
import io.reactivex.internal.operators.maybe.MaybeObserveOn;
import io.reactivex.internal.operators.maybe.MaybeOnErrorNext;
import io.reactivex.internal.operators.maybe.MaybeSubscribeOn;
import io.reactivex.internal.operators.maybe.MaybeSwitchIfEmpty;
import io.reactivex.internal.operators.maybe.MaybeSwitchIfEmptySingle;
import io.reactivex.internal.operators.maybe.MaybeTakeUntilMaybe;
import io.reactivex.internal.operators.maybe.MaybeTakeUntilPublisher;
import io.reactivex.internal.operators.maybe.MaybeTimeoutMaybe;
import io.reactivex.internal.operators.maybe.MaybeTimeoutPublisher;
import io.reactivex.internal.operators.maybe.MaybeTimer;
import io.reactivex.internal.operators.maybe.MaybeToFlowable;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.maybe.MaybeToPublisher;
import io.reactivex.internal.operators.maybe.MaybeUnsubscribeOn;
import io.reactivex.internal.operators.maybe.MaybeUsing;
import io.reactivex.internal.operators.maybe.MaybeZipArray;
import io.reactivex.internal.operators.mixed.MaybeFlatMapObservable;
import io.reactivex.internal.operators.mixed.MaybeFlatMapPublisher;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.TestObserver;
import io.reactivex.schedulers.C34864b;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;
import p40.InterfaceC38905a;
import p40.InterfaceC38907c;
import p40.InterfaceC38908d;
import p40.InterfaceC38909e;
import p40.InterfaceC38911g;
import r40.InterfaceC39426a;
import r40.InterfaceC39427b;
import r40.InterfaceC39428c;
import r40.InterfaceC39429d;
import r40.InterfaceC39430e;
import r40.InterfaceC39432g;
import r40.InterfaceC39433h;
import r40.InterfaceC39434i;
import r40.InterfaceC39435j;
import r40.InterfaceC39436k;
import r40.InterfaceC39437l;
import r40.InterfaceC39438m;
import r40.InterfaceC39439n;
import r40.InterfaceC39440o;
import r40.InterfaceC39443r;
import t40.InterfaceC40178b;
import t40.InterfaceC40180d;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34860q<T> implements InterfaceC34879w<T> {
    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34860q<T> ambArray(InterfaceC34879w<? extends T>... interfaceC34879wArr) {
        return interfaceC34879wArr.length == 0 ? empty() : interfaceC34879wArr.length == 1 ? wrap(interfaceC34879wArr[0]) : C41128a.m166342Q(new C34567b(interfaceC34879wArr, null));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> concat(Iterable<? extends InterfaceC34879w<? extends T>> iterable) {
        C34394a.m138170g(iterable, "sources is null");
        return C41128a.m166341P(new MaybeConcatIterable(iterable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concatArrayDelayError(InterfaceC34879w<? extends T>... interfaceC34879wArr) {
        return interfaceC34879wArr.length == 0 ? AbstractC34821j.empty() : interfaceC34879wArr.length == 1 ? C41128a.m166341P(new MaybeToFlowable(interfaceC34879wArr[0])) : C41128a.m166341P(new MaybeConcatArrayDelayError(interfaceC34879wArr));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> concatDelayError(Iterable<? extends InterfaceC34879w<? extends T>> iterable) {
        C34394a.m138170g(iterable, "sources is null");
        return AbstractC34821j.fromIterable(iterable).concatMapDelayError(MaybeToPublisher.instance());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concatEager(Iterable<? extends InterfaceC34879w<? extends T>> iterable) {
        return AbstractC34821j.fromIterable(iterable).concatMapEager(MaybeToPublisher.instance());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> error(Throwable th2) {
        C34394a.m138170g(th2, "exception is null");
        return C41128a.m166342Q(new C34585k(th2));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> fromFuture(Future<? extends T> future) {
        C34394a.m138170g(future, "future is null");
        return C41128a.m166342Q(new C34594s(future, 0L, null));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> merge(Iterable<? extends InterfaceC34879w<? extends T>> iterable) {
        return merge(AbstractC34821j.fromIterable(iterable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> mergeArrayDelayError(InterfaceC34879w<? extends T>... interfaceC34879wArr) {
        return interfaceC34879wArr.length == 0 ? AbstractC34821j.empty() : AbstractC34821j.fromArray(interfaceC34879wArr).flatMap(MaybeToPublisher.instance(), true, interfaceC34879wArr.length);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> mergeDelayError(Iterable<? extends InterfaceC34879w<? extends T>> iterable) {
        return AbstractC34821j.fromIterable(iterable).flatMap(MaybeToPublisher.instance(), true);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34356i0<Boolean> sequenceEqual(InterfaceC34879w<? extends T> interfaceC34879w, InterfaceC34879w<? extends T> interfaceC34879w2) {
        return sequenceEqual(interfaceC34879w, interfaceC34879w2, C34394a.m138167d());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public static AbstractC34860q<Long> timer(long j11, TimeUnit timeUnit) {
        return timer(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T, D> AbstractC34860q<T> using(Callable<? extends D> callable, InterfaceC39440o<? super D, ? extends InterfaceC34879w<? extends T>> interfaceC39440o, InterfaceC39432g<? super D> interfaceC39432g) {
        return using(callable, interfaceC39440o, interfaceC39432g, true);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T, R> AbstractC34860q<R> zip(Iterable<? extends InterfaceC34879w<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "zipper is null");
        C34394a.m138170g(iterable, "sources is null");
        return C41128a.m166342Q(new C34586k0(iterable, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final T blockingGet() {
        C34400f c34400f = new C34400f();
        subscribe(c34400f);
        return (T) c34400f.m138179b();
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34860q<T> delay(long j11, TimeUnit timeUnit) {
        return delay(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34860q<T> delaySubscription(Publisher<U> publisher) {
        C34394a.m138170g(publisher, "subscriptionIndicator is null");
        return C41128a.m166342Q(new MaybeDelaySubscriptionOtherPublisher(this, publisher));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <R> AbstractC34860q<R> flatMap(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166342Q(new MaybeFlatten(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> onErrorComplete() {
        return onErrorComplete(Functions.m138122c());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> onErrorResumeNext(InterfaceC34879w<? extends T> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "next is null");
        return onErrorResumeNext(Functions.m138133n(interfaceC34879w));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> repeat() {
        return repeat(Long.MAX_VALUE);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> retry() {
        return retry(Long.MAX_VALUE, Functions.m138122c());
    }

    @InterfaceC38911g("none")
    public final InterfaceC34340b subscribe() {
        return subscribe(Functions.m138127h(), Functions.f129860f, Functions.f129857c);
    }

    public abstract void subscribeActual(InterfaceC34876t<? super T> interfaceC34876t);

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> switchIfEmpty(InterfaceC34879w<? extends T> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "other is null");
        return C41128a.m166342Q(new MaybeSwitchIfEmpty(this, interfaceC34879w));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <U> AbstractC34860q<T> takeUntil(InterfaceC34879w<U> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "other is null");
        return C41128a.m166342Q(new MaybeTakeUntilMaybe(this, interfaceC34879w));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final TestObserver<T> test() {
        TestObserver<T> testObserver = new TestObserver<>();
        subscribe(testObserver);
        return testObserver;
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34860q<T> timeout(long j11, TimeUnit timeUnit) {
        return timeout(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34356i0<T> toSingle(T t11) {
        C34394a.m138170g(t11, "defaultValue is null");
        return C41128a.m166344S(new C34582i0(this, t11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> amb(Iterable<? extends InterfaceC34879w<? extends T>> iterable) {
        C34394a.m138170g(iterable, "sources is null");
        return C41128a.m166342Q(new C34567b(null, iterable));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> concatArray(InterfaceC34879w<? extends T>... interfaceC34879wArr) {
        C34394a.m138170g(interfaceC34879wArr, "sources is null");
        return interfaceC34879wArr.length == 0 ? AbstractC34821j.empty() : interfaceC34879wArr.length == 1 ? C41128a.m166341P(new MaybeToFlowable(interfaceC34879wArr[0])) : C41128a.m166341P(new MaybeConcatArray(interfaceC34879wArr));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concatEager(Publisher<? extends InterfaceC34879w<? extends T>> publisher) {
        return AbstractC34821j.fromPublisher(publisher).concatMapEager(MaybeToPublisher.instance());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> create(InterfaceC34877u<T> interfaceC34877u) {
        C34394a.m138170g(interfaceC34877u, "onSubscribe is null");
        return C41128a.m166342Q(new MaybeCreate(interfaceC34877u));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> defer(Callable<? extends InterfaceC34879w<? extends T>> callable) {
        C34394a.m138170g(callable, "maybeSupplier is null");
        return C41128a.m166342Q(new C34573e(callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34860q<T> empty() {
        return C41128a.m166342Q(C34583j.INSTANCE);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> fromAction(InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39426a, "run is null");
        return C41128a.m166342Q(new CallableC34591p(interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> fromCallable(@InterfaceC38909e Callable<? extends T> callable) {
        C34394a.m138170g(callable, "callable is null");
        return C41128a.m166342Q(new CallableC34592q(callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> fromCompletable(InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(interfaceC34351g, "completableSource is null");
        return C41128a.m166342Q(new C34593r(interfaceC34351g));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> fromRunnable(Runnable runnable) {
        C34394a.m138170g(runnable, "run is null");
        return C41128a.m166342Q(new CallableC34595t(runnable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> fromSingle(InterfaceC34832o0<T> interfaceC34832o0) {
        C34394a.m138170g(interfaceC34832o0, "singleSource is null");
        return C41128a.m166342Q(new C34596u(interfaceC34832o0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> just(T t11) {
        C34394a.m138170g(t11, "item is null");
        return C41128a.m166342Q(new C34566a0(t11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> merge(Publisher<? extends InterfaceC34879w<? extends T>> publisher) {
        return merge(publisher, Integer.MAX_VALUE);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> mergeArray(InterfaceC34879w<? extends T>... interfaceC34879wArr) {
        C34394a.m138170g(interfaceC34879wArr, "sources is null");
        return interfaceC34879wArr.length == 0 ? AbstractC34821j.empty() : interfaceC34879wArr.length == 1 ? C41128a.m166341P(new MaybeToFlowable(interfaceC34879wArr[0])) : C41128a.m166341P(new MaybeMergeArray(interfaceC34879wArr));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> mergeDelayError(Publisher<? extends InterfaceC34879w<? extends T>> publisher) {
        return mergeDelayError(publisher, Integer.MAX_VALUE);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34860q<T> never() {
        return C41128a.m166342Q(C34574e0.f130799a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34356i0<Boolean> sequenceEqual(InterfaceC34879w<? extends T> interfaceC34879w, InterfaceC34879w<? extends T> interfaceC34879w2, InterfaceC39429d<? super T, ? super T> interfaceC39429d) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        C34394a.m138170g(interfaceC39429d, "isEqual is null");
        return C41128a.m166344S(new MaybeEqualSingle(interfaceC34879w, interfaceC34879w2, interfaceC39429d));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    public static AbstractC34860q<Long> timer(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166342Q(new MaybeTimer(Math.max(0L, j11), timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> unsafeCreate(InterfaceC34879w<T> interfaceC34879w) {
        if (interfaceC34879w instanceof AbstractC34860q) {
            throw new IllegalArgumentException("unsafeCreate(Maybe) should be upgraded");
        }
        C34394a.m138170g(interfaceC34879w, "onSubscribe is null");
        return C41128a.m166342Q(new C34584j0(interfaceC34879w));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T, D> AbstractC34860q<T> using(Callable<? extends D> callable, InterfaceC39440o<? super D, ? extends InterfaceC34879w<? extends T>> interfaceC39440o, InterfaceC39432g<? super D> interfaceC39432g, boolean z11) {
        C34394a.m138170g(callable, "resourceSupplier is null");
        C34394a.m138170g(interfaceC39440o, "sourceSupplier is null");
        C34394a.m138170g(interfaceC39432g, "disposer is null");
        return C41128a.m166342Q(new MaybeUsing(callable, interfaceC39440o, interfaceC39432g, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> wrap(InterfaceC34879w<T> interfaceC34879w) {
        if (interfaceC34879w instanceof AbstractC34860q) {
            return C41128a.m166342Q((AbstractC34860q) interfaceC34879w);
        }
        C34394a.m138170g(interfaceC34879w, "onSubscribe is null");
        return C41128a.m166342Q(new C34584j0(interfaceC34879w));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T, R> AbstractC34860q<R> zipArray(InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, InterfaceC34879w<? extends T>... interfaceC34879wArr) {
        C34394a.m138170g(interfaceC34879wArr, "sources is null");
        if (interfaceC34879wArr.length == 0) {
            return empty();
        }
        C34394a.m138170g(interfaceC39440o, "zipper is null");
        return C41128a.m166342Q(new MaybeZipArray(interfaceC34879wArr, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> ambWith(InterfaceC34879w<? extends T> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "other is null");
        return ambArray(this, interfaceC34879w);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: as */
    public final <R> R m138663as(@InterfaceC38909e InterfaceC34861r<T, ? extends R> interfaceC34861r) {
        return (R) ((InterfaceC34861r) C34394a.m138170g(interfaceC34861r, "converter is null")).m138665a(this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> cache() {
        return C41128a.m166342Q(new MaybeCache(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <U> AbstractC34860q<U> cast(Class<? extends U> cls) {
        C34394a.m138170g(cls, "clazz is null");
        return (AbstractC34860q<U>) map(Functions.m138124e(cls));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34860q<R> compose(InterfaceC34880x<? super T, ? extends R> interfaceC34880x) {
        return wrap(((InterfaceC34880x) C34394a.m138170g(interfaceC34880x, "transformer is null")).m138797a(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <R> AbstractC34860q<R> concatMap(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166342Q(new MaybeFlatten(this, interfaceC39440o));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> concatWith(InterfaceC34879w<? extends T> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "other is null");
        return concat(this, interfaceC34879w);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34356i0<Boolean> contains(Object obj) {
        C34394a.m138170g(obj, "item is null");
        return C41128a.m166344S(new C34569c(this, obj));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<Long> count() {
        return C41128a.m166344S(new C34571d(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> defaultIfEmpty(T t11) {
        C34394a.m138170g(t11, "defaultItem is null");
        return switchIfEmpty(just(t11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    public final AbstractC34860q<T> delay(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166342Q(new MaybeDelay(this, Math.max(0L, j11), timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> doAfterSuccess(InterfaceC39432g<? super T> interfaceC39432g) {
        C34394a.m138170g(interfaceC39432g, "onAfterSuccess is null");
        return C41128a.m166342Q(new C34577g(this, interfaceC39432g));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> doAfterTerminate(InterfaceC39426a interfaceC39426a) {
        InterfaceC39432g interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h3 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a2 = Functions.f129857c;
        return C41128a.m166342Q(new C34580h0(this, interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39432gM138127h3, interfaceC39426a2, (InterfaceC39426a) C34394a.m138170g(interfaceC39426a, "onAfterTerminate is null"), interfaceC39426a2));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> doFinally(InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39426a, "onFinally is null");
        return C41128a.m166342Q(new MaybeDoFinally(this, interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> doOnComplete(InterfaceC39426a interfaceC39426a) {
        InterfaceC39432g interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h3 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a2 = (InterfaceC39426a) C34394a.m138170g(interfaceC39426a, "onComplete is null");
        InterfaceC39426a interfaceC39426a3 = Functions.f129857c;
        return C41128a.m166342Q(new C34580h0(this, interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39432gM138127h3, interfaceC39426a2, interfaceC39426a3, interfaceC39426a3));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> doOnDispose(InterfaceC39426a interfaceC39426a) {
        InterfaceC39432g interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h3 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a2 = Functions.f129857c;
        return C41128a.m166342Q(new C34580h0(this, interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39432gM138127h3, interfaceC39426a2, interfaceC39426a2, (InterfaceC39426a) C34394a.m138170g(interfaceC39426a, "onDispose is null")));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> doOnError(InterfaceC39432g<? super Throwable> interfaceC39432g) {
        InterfaceC39432g interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39432g interfaceC39432g2 = (InterfaceC39432g) C34394a.m138170g(interfaceC39432g, "onError is null");
        InterfaceC39426a interfaceC39426a = Functions.f129857c;
        return C41128a.m166342Q(new C34580h0(this, interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39432g2, interfaceC39426a, interfaceC39426a, interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> doOnEvent(InterfaceC39427b<? super T, ? super Throwable> interfaceC39427b) {
        C34394a.m138170g(interfaceC39427b, "onEvent is null");
        return C41128a.m166342Q(new C34579h(this, interfaceC39427b));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> doOnSubscribe(InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
        InterfaceC39432g interfaceC39432g2 = (InterfaceC39432g) C34394a.m138170g(interfaceC39432g, "onSubscribe is null");
        InterfaceC39432g interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a = Functions.f129857c;
        return C41128a.m166342Q(new C34580h0(this, interfaceC39432g2, interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39426a, interfaceC39426a, interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> doOnSuccess(InterfaceC39432g<? super T> interfaceC39432g) {
        InterfaceC39432g interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g interfaceC39432g2 = (InterfaceC39432g) C34394a.m138170g(interfaceC39432g, "onSuccess is null");
        InterfaceC39432g interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a = Functions.f129857c;
        return C41128a.m166342Q(new C34580h0(this, interfaceC39432gM138127h, interfaceC39432g2, interfaceC39432gM138127h2, interfaceC39426a, interfaceC39426a, interfaceC39426a));
    }

    @InterfaceC38911g("none")
    @InterfaceC38907c
    @InterfaceC38908d
    @InterfaceC38909e
    public final AbstractC34860q<T> doOnTerminate(InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39426a, "onTerminate is null");
        return C41128a.m166342Q(new C34581i(this, interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> filter(InterfaceC39443r<? super T> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "predicate is null");
        return C41128a.m166342Q(new C34588m(this, interfaceC39443r));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34329a flatMapCompletable(InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166340O(new MaybeFlatMapCompletable(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <R> AbstractC34882z<R> flatMapObservable(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166343R(new MaybeFlatMapObservable(this, interfaceC39440o));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> flatMapPublisher(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166341P(new MaybeFlatMapPublisher(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <R> AbstractC34356i0<R> flatMapSingle(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166344S(new MaybeFlatMapSingle(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <R> AbstractC34860q<R> flatMapSingleElement(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166342Q(new MaybeFlatMapSingleElement(this, interfaceC39440o));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34821j<U> flattenAsFlowable(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166341P(new MaybeFlatMapIterableFlowable(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <U> AbstractC34882z<U> flattenAsObservable(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166343R(new C34590o(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> hide() {
        return C41128a.m166342Q(new C34597v(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34329a ignoreElement() {
        return C41128a.m166340O(new C34599x(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<Boolean> isEmpty() {
        return C41128a.m166344S(new C34601z(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <R> AbstractC34860q<R> lift(InterfaceC34878v<? extends R, ? super T> interfaceC34878v) {
        C34394a.m138170g(interfaceC34878v, "lift is null");
        return C41128a.m166342Q(new C34568b0(this, interfaceC34878v));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <R> AbstractC34860q<R> map(InterfaceC39440o<? super T, ? extends R> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166342Q(new C34570c0(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38908d
    public final AbstractC34356i0<C34881y<T>> materialize() {
        return C41128a.m166344S(new C34572d0(this));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> mergeWith(InterfaceC34879w<? extends T> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "other is null");
        return merge(this, interfaceC34879w);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    public final AbstractC34860q<T> observeOn(AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166342Q(new MaybeObserveOn(this, abstractC34354h0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <U> AbstractC34860q<U> ofType(Class<U> cls) {
        C34394a.m138170g(cls, "clazz is null");
        return filter(Functions.m138131l(cls)).cast(cls);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> onErrorComplete(InterfaceC39443r<? super Throwable> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "predicate is null");
        return C41128a.m166342Q(new C34576f0(this, interfaceC39443r));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> onErrorReturn(InterfaceC39440o<? super Throwable, ? extends T> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "valueSupplier is null");
        return C41128a.m166342Q(new C34578g0(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> onErrorReturnItem(T t11) {
        C34394a.m138170g(t11, "item is null");
        return onErrorReturn(Functions.m138133n(t11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> onExceptionResumeNext(InterfaceC34879w<? extends T> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "next is null");
        return C41128a.m166342Q(new MaybeOnErrorNext(this, Functions.m138133n(interfaceC34879w), false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> onTerminateDetach() {
        return C41128a.m166342Q(new C34575f(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> repeat(long j11) {
        return toFlowable().repeat(j11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> retry(InterfaceC39429d<? super Integer, ? super Throwable> interfaceC39429d) {
        return toFlowable().retry(interfaceC39429d).singleElement();
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> retryUntil(InterfaceC39430e interfaceC39430e) {
        C34394a.m138170g(interfaceC39430e, "stop is null");
        return retry(Long.MAX_VALUE, Functions.m138141v(interfaceC39430e));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final InterfaceC34340b subscribe(InterfaceC39432g<? super T> interfaceC39432g) {
        return subscribe(interfaceC39432g, Functions.f129860f, Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    public final AbstractC34860q<T> subscribeOn(AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166342Q(new MaybeSubscribeOn(this, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38909e
    public final AbstractC34860q<T> timeout(long j11, TimeUnit timeUnit, InterfaceC34879w<? extends T> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "fallback is null");
        return timeout(j11, timeUnit, C34864b.m138666a(), interfaceC34879w);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: to */
    public final <R> R m138664to(InterfaceC39440o<? super AbstractC34860q<T>, R> interfaceC39440o) {
        try {
            return (R) ((InterfaceC39440o) C34394a.m138170g(interfaceC39440o, "convert is null")).apply(this);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            throw ExceptionHelper.m138447f(th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> toFlowable() {
        return this instanceof InterfaceC40178b ? ((InterfaceC40178b) this).mo138200c() : C41128a.m166341P(new MaybeToFlowable(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> toObservable() {
        return this instanceof InterfaceC40180d ? ((InterfaceC40180d) this).mo138299a() : C41128a.m166343R(new MaybeToObservable(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    public final AbstractC34860q<T> unsubscribeOn(AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166342Q(new MaybeUnsubscribeOn(this, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <U, R> AbstractC34860q<R> zipWith(InterfaceC34879w<? extends U> interfaceC34879w, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
        C34394a.m138170g(interfaceC34879w, "other is null");
        return zip(this, interfaceC34879w, interfaceC39428c);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> concat(InterfaceC34879w<? extends T> interfaceC34879w, InterfaceC34879w<? extends T> interfaceC34879w2) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        return concatArray(interfaceC34879w, interfaceC34879w2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concatArrayEager(InterfaceC34879w<? extends T>... interfaceC34879wArr) {
        return AbstractC34821j.fromArray(interfaceC34879wArr).concatMapEager(MaybeToPublisher.instance());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concatDelayError(Publisher<? extends InterfaceC34879w<? extends T>> publisher) {
        return AbstractC34821j.fromPublisher(publisher).concatMapDelayError(MaybeToPublisher.instance());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> error(Callable<? extends Throwable> callable) {
        C34394a.m138170g(callable, "errorSupplier is null");
        return C41128a.m166342Q(new C34587l(callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> fromFuture(Future<? extends T> future, long j11, TimeUnit timeUnit) {
        C34394a.m138170g(future, "future is null");
        C34394a.m138170g(timeUnit, "unit is null");
        return C41128a.m166342Q(new C34594s(future, j11, timeUnit));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> merge(Publisher<? extends InterfaceC34879w<? extends T>> publisher, int i11) {
        C34394a.m138170g(publisher, "source is null");
        C34394a.m138171h(i11, "maxConcurrency");
        return C41128a.m166341P(new C34498d0(publisher, MaybeToPublisher.instance(), false, i11, 1));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> mergeDelayError(Publisher<? extends InterfaceC34879w<? extends T>> publisher, int i11) {
        C34394a.m138170g(publisher, "source is null");
        C34394a.m138171h(i11, "maxConcurrency");
        return C41128a.m166341P(new C34498d0(publisher, MaybeToPublisher.instance(), true, i11, 1));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34860q<T> delaySubscription(long j11, TimeUnit timeUnit) {
        return delaySubscription(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <R> AbstractC34860q<R> flatMap(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o, InterfaceC39440o<? super Throwable, ? extends InterfaceC34879w<? extends R>> interfaceC39440o2, Callable<? extends InterfaceC34879w<? extends R>> callable) {
        C34394a.m138170g(interfaceC39440o, "onSuccessMapper is null");
        C34394a.m138170g(interfaceC39440o2, "onErrorMapper is null");
        C34394a.m138170g(callable, "onCompleteSupplier is null");
        return C41128a.m166342Q(new MaybeFlatMapNotification(this, interfaceC39440o, interfaceC39440o2, callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34860q<T> onErrorResumeNext(InterfaceC39440o<? super Throwable, ? extends InterfaceC34879w<? extends T>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "resumeFunction is null");
        return C41128a.m166342Q(new MaybeOnErrorNext(this, interfaceC39440o, true));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> repeatUntil(InterfaceC39430e interfaceC39430e) {
        return toFlowable().repeatUntil(interfaceC39430e);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> repeatWhen(InterfaceC39440o<? super AbstractC34821j<Object>, ? extends Publisher<?>> interfaceC39440o) {
        return toFlowable().repeatWhen(interfaceC39440o);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> retry(long j11) {
        return retry(j11, Functions.m138122c());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> retryWhen(InterfaceC39440o<? super AbstractC34821j<Throwable>, ? extends Publisher<?>> interfaceC39440o) {
        return toFlowable().retryWhen(interfaceC39440o).singleElement();
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final InterfaceC34340b subscribe(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2) {
        return subscribe(interfaceC39432g, interfaceC39432g2, Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <E extends InterfaceC34876t<? super T>> E subscribeWith(E e11) {
        subscribe(e11);
        return e11;
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final AbstractC34356i0<T> switchIfEmpty(InterfaceC34832o0<? extends T> interfaceC34832o0) {
        C34394a.m138170g(interfaceC34832o0, "other is null");
        return C41128a.m166344S(new MaybeSwitchIfEmptySingle(this, interfaceC34832o0));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34860q<T> takeUntil(Publisher<U> publisher) {
        C34394a.m138170g(publisher, "other is null");
        return C41128a.m166342Q(new MaybeTakeUntilPublisher(this, publisher));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final TestObserver<T> test(boolean z11) {
        TestObserver<T> testObserver = new TestObserver<>();
        if (z11) {
            testObserver.cancel();
        }
        subscribe(testObserver);
        return testObserver;
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<T> toSingle() {
        return C41128a.m166344S(new C34582i0(this, null));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, R> AbstractC34860q<R> zip(InterfaceC34879w<? extends T1> interfaceC34879w, InterfaceC34879w<? extends T2> interfaceC34879w2, InterfaceC39428c<? super T1, ? super T2, ? extends R> interfaceC39428c) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        return zipArray(Functions.m138143x(interfaceC39428c), interfaceC34879w, interfaceC34879w2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final T blockingGet(T t11) {
        C34394a.m138170g(t11, "defaultValue is null");
        C34400f c34400f = new C34400f();
        subscribe(c34400f);
        return (T) c34400f.m138180c(t11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34860q<T> delaySubscription(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return delaySubscription(AbstractC34821j.timer(j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> retry(long j11, InterfaceC39443r<? super Throwable> interfaceC39443r) {
        return toFlowable().retry(j11, interfaceC39443r).singleElement();
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final InterfaceC34340b subscribe(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39432g, "onSuccess is null");
        C34394a.m138170g(interfaceC39432g2, "onError is null");
        C34394a.m138170g(interfaceC39426a, "onComplete is null");
        return (InterfaceC34340b) subscribeWith(new MaybeCallbackObserver(interfaceC39432g, interfaceC39432g2, interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    public final AbstractC34860q<T> timeout(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, InterfaceC34879w<? extends T> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "fallback is null");
        return timeout(timer(j11, timeUnit, abstractC34354h0), interfaceC34879w);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U, V> AbstractC34860q<T> delay(Publisher<U> publisher) {
        C34394a.m138170g(publisher, "delayIndicator is null");
        return C41128a.m166342Q(new MaybeDelayOtherPublisher(this, publisher));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> retry(InterfaceC39443r<? super Throwable> interfaceC39443r) {
        return retry(Long.MAX_VALUE, interfaceC39443r);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> concat(InterfaceC34879w<? extends T> interfaceC34879w, InterfaceC34879w<? extends T> interfaceC34879w2, InterfaceC34879w<? extends T> interfaceC34879w3) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        C34394a.m138170g(interfaceC34879w3, "source3 is null");
        return concatArray(interfaceC34879w, interfaceC34879w2, interfaceC34879w3);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34860q<T> merge(InterfaceC34879w<? extends InterfaceC34879w<? extends T>> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "source is null");
        return C41128a.m166342Q(new MaybeFlatten(interfaceC34879w, Functions.m138130k()));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> mergeDelayError(InterfaceC34879w<? extends T> interfaceC34879w, InterfaceC34879w<? extends T> interfaceC34879w2) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        return mergeArrayDelayError(interfaceC34879w, interfaceC34879w2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34860q<T> timeout(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return timeout(timer(j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, T3, R> AbstractC34860q<R> zip(InterfaceC34879w<? extends T1> interfaceC34879w, InterfaceC34879w<? extends T2> interfaceC34879w2, InterfaceC34879w<? extends T3> interfaceC34879w3, InterfaceC39433h<? super T1, ? super T2, ? super T3, ? extends R> interfaceC39433h) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        C34394a.m138170g(interfaceC34879w3, "source3 is null");
        return zipArray(Functions.m138144y(interfaceC39433h), interfaceC34879w, interfaceC34879w2, interfaceC34879w3);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <U, R> AbstractC34860q<R> flatMap(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138170g(interfaceC39428c, "resultSelector is null");
        return C41128a.m166342Q(new MaybeFlatMapBiSelector(this, interfaceC39440o, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <U> AbstractC34860q<T> timeout(InterfaceC34879w<U> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "timeoutIndicator is null");
        return C41128a.m166342Q(new MaybeTimeoutMaybe(this, interfaceC34879w, null));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> merge(InterfaceC34879w<? extends T> interfaceC34879w, InterfaceC34879w<? extends T> interfaceC34879w2) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        return mergeArray(interfaceC34879w, interfaceC34879w2);
    }

    @Override // io.reactivex.InterfaceC34879w
    @InterfaceC38911g("none")
    public final void subscribe(InterfaceC34876t<? super T> interfaceC34876t) {
        C34394a.m138170g(interfaceC34876t, "observer is null");
        InterfaceC34876t<? super T> interfaceC34876tM166361e0 = C41128a.m166361e0(this, interfaceC34876t);
        C34394a.m138170g(interfaceC34876tM166361e0, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            subscribeActual(interfaceC34876tM166361e0);
        } catch (NullPointerException e11) {
            throw e11;
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> mergeDelayError(InterfaceC34879w<? extends T> interfaceC34879w, InterfaceC34879w<? extends T> interfaceC34879w2, InterfaceC34879w<? extends T> interfaceC34879w3) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        C34394a.m138170g(interfaceC34879w3, "source3 is null");
        return mergeArrayDelayError(interfaceC34879w, interfaceC34879w2, interfaceC34879w3);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <U> AbstractC34860q<T> timeout(InterfaceC34879w<U> interfaceC34879w, InterfaceC34879w<? extends T> interfaceC34879w2) {
        C34394a.m138170g(interfaceC34879w, "timeoutIndicator is null");
        C34394a.m138170g(interfaceC34879w2, "fallback is null");
        return C41128a.m166342Q(new MaybeTimeoutMaybe(this, interfaceC34879w, interfaceC34879w2));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> concat(InterfaceC34879w<? extends T> interfaceC34879w, InterfaceC34879w<? extends T> interfaceC34879w2, InterfaceC34879w<? extends T> interfaceC34879w3, InterfaceC34879w<? extends T> interfaceC34879w4) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        C34394a.m138170g(interfaceC34879w3, "source3 is null");
        C34394a.m138170g(interfaceC34879w4, "source4 is null");
        return concatArray(interfaceC34879w, interfaceC34879w2, interfaceC34879w3, interfaceC34879w4);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> merge(InterfaceC34879w<? extends T> interfaceC34879w, InterfaceC34879w<? extends T> interfaceC34879w2, InterfaceC34879w<? extends T> interfaceC34879w3) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        C34394a.m138170g(interfaceC34879w3, "source3 is null");
        return mergeArray(interfaceC34879w, interfaceC34879w2, interfaceC34879w3);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, T3, T4, R> AbstractC34860q<R> zip(InterfaceC34879w<? extends T1> interfaceC34879w, InterfaceC34879w<? extends T2> interfaceC34879w2, InterfaceC34879w<? extends T3> interfaceC34879w3, InterfaceC34879w<? extends T4> interfaceC34879w4, InterfaceC39434i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> interfaceC39434i) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        C34394a.m138170g(interfaceC34879w3, "source3 is null");
        C34394a.m138170g(interfaceC34879w4, "source4 is null");
        return zipArray(Functions.m138145z(interfaceC39434i), interfaceC34879w, interfaceC34879w2, interfaceC34879w3, interfaceC34879w4);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34860q<T> timeout(Publisher<U> publisher) {
        C34394a.m138170g(publisher, "timeoutIndicator is null");
        return C41128a.m166342Q(new MaybeTimeoutPublisher(this, publisher, null));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> mergeDelayError(InterfaceC34879w<? extends T> interfaceC34879w, InterfaceC34879w<? extends T> interfaceC34879w2, InterfaceC34879w<? extends T> interfaceC34879w3, InterfaceC34879w<? extends T> interfaceC34879w4) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        C34394a.m138170g(interfaceC34879w3, "source3 is null");
        C34394a.m138170g(interfaceC34879w4, "source4 is null");
        return mergeArrayDelayError(interfaceC34879w, interfaceC34879w2, interfaceC34879w3, interfaceC34879w4);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34860q<T> timeout(Publisher<U> publisher, InterfaceC34879w<? extends T> interfaceC34879w) {
        C34394a.m138170g(publisher, "timeoutIndicator is null");
        C34394a.m138170g(interfaceC34879w, "fallback is null");
        return C41128a.m166342Q(new MaybeTimeoutPublisher(this, publisher, interfaceC34879w));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concat(Publisher<? extends InterfaceC34879w<? extends T>> publisher) {
        return concat(publisher, 2);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> merge(InterfaceC34879w<? extends T> interfaceC34879w, InterfaceC34879w<? extends T> interfaceC34879w2, InterfaceC34879w<? extends T> interfaceC34879w3, InterfaceC34879w<? extends T> interfaceC34879w4) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        C34394a.m138170g(interfaceC34879w3, "source3 is null");
        C34394a.m138170g(interfaceC34879w4, "source4 is null");
        return mergeArray(interfaceC34879w, interfaceC34879w2, interfaceC34879w3, interfaceC34879w4);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> concat(Publisher<? extends InterfaceC34879w<? extends T>> publisher, int i11) {
        C34394a.m138170g(publisher, "sources is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166341P(new C34526n(publisher, MaybeToPublisher.instance(), i11, ErrorMode.IMMEDIATE));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, R> AbstractC34860q<R> zip(InterfaceC34879w<? extends T1> interfaceC34879w, InterfaceC34879w<? extends T2> interfaceC34879w2, InterfaceC34879w<? extends T3> interfaceC34879w3, InterfaceC34879w<? extends T4> interfaceC34879w4, InterfaceC34879w<? extends T5> interfaceC34879w5, InterfaceC39435j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> interfaceC39435j) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        C34394a.m138170g(interfaceC34879w3, "source3 is null");
        C34394a.m138170g(interfaceC34879w4, "source4 is null");
        C34394a.m138170g(interfaceC34879w5, "source5 is null");
        return zipArray(Functions.m138112A(interfaceC39435j), interfaceC34879w, interfaceC34879w2, interfaceC34879w3, interfaceC34879w4, interfaceC34879w5);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, R> AbstractC34860q<R> zip(InterfaceC34879w<? extends T1> interfaceC34879w, InterfaceC34879w<? extends T2> interfaceC34879w2, InterfaceC34879w<? extends T3> interfaceC34879w3, InterfaceC34879w<? extends T4> interfaceC34879w4, InterfaceC34879w<? extends T5> interfaceC34879w5, InterfaceC34879w<? extends T6> interfaceC34879w6, InterfaceC39436k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC39436k) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        C34394a.m138170g(interfaceC34879w3, "source3 is null");
        C34394a.m138170g(interfaceC34879w4, "source4 is null");
        C34394a.m138170g(interfaceC34879w5, "source5 is null");
        C34394a.m138170g(interfaceC34879w6, "source6 is null");
        return zipArray(Functions.m138113B(interfaceC39436k), interfaceC34879w, interfaceC34879w2, interfaceC34879w3, interfaceC34879w4, interfaceC34879w5, interfaceC34879w6);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, T7, R> AbstractC34860q<R> zip(InterfaceC34879w<? extends T1> interfaceC34879w, InterfaceC34879w<? extends T2> interfaceC34879w2, InterfaceC34879w<? extends T3> interfaceC34879w3, InterfaceC34879w<? extends T4> interfaceC34879w4, InterfaceC34879w<? extends T5> interfaceC34879w5, InterfaceC34879w<? extends T6> interfaceC34879w6, InterfaceC34879w<? extends T7> interfaceC34879w7, InterfaceC39437l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> interfaceC39437l) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        C34394a.m138170g(interfaceC34879w3, "source3 is null");
        C34394a.m138170g(interfaceC34879w4, "source4 is null");
        C34394a.m138170g(interfaceC34879w5, "source5 is null");
        C34394a.m138170g(interfaceC34879w6, "source6 is null");
        C34394a.m138170g(interfaceC34879w7, "source7 is null");
        return zipArray(Functions.m138114C(interfaceC39437l), interfaceC34879w, interfaceC34879w2, interfaceC34879w3, interfaceC34879w4, interfaceC34879w5, interfaceC34879w6, interfaceC34879w7);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> AbstractC34860q<R> zip(InterfaceC34879w<? extends T1> interfaceC34879w, InterfaceC34879w<? extends T2> interfaceC34879w2, InterfaceC34879w<? extends T3> interfaceC34879w3, InterfaceC34879w<? extends T4> interfaceC34879w4, InterfaceC34879w<? extends T5> interfaceC34879w5, InterfaceC34879w<? extends T6> interfaceC34879w6, InterfaceC34879w<? extends T7> interfaceC34879w7, InterfaceC34879w<? extends T8> interfaceC34879w8, InterfaceC39438m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC39438m) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        C34394a.m138170g(interfaceC34879w3, "source3 is null");
        C34394a.m138170g(interfaceC34879w4, "source4 is null");
        C34394a.m138170g(interfaceC34879w5, "source5 is null");
        C34394a.m138170g(interfaceC34879w6, "source6 is null");
        C34394a.m138170g(interfaceC34879w7, "source7 is null");
        C34394a.m138170g(interfaceC34879w8, "source8 is null");
        return zipArray(Functions.m138115D(interfaceC39438m), interfaceC34879w, interfaceC34879w2, interfaceC34879w3, interfaceC34879w4, interfaceC34879w5, interfaceC34879w6, interfaceC34879w7, interfaceC34879w8);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> AbstractC34860q<R> zip(InterfaceC34879w<? extends T1> interfaceC34879w, InterfaceC34879w<? extends T2> interfaceC34879w2, InterfaceC34879w<? extends T3> interfaceC34879w3, InterfaceC34879w<? extends T4> interfaceC34879w4, InterfaceC34879w<? extends T5> interfaceC34879w5, InterfaceC34879w<? extends T6> interfaceC34879w6, InterfaceC34879w<? extends T7> interfaceC34879w7, InterfaceC34879w<? extends T8> interfaceC34879w8, InterfaceC34879w<? extends T9> interfaceC34879w9, InterfaceC39439n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> interfaceC39439n) {
        C34394a.m138170g(interfaceC34879w, "source1 is null");
        C34394a.m138170g(interfaceC34879w2, "source2 is null");
        C34394a.m138170g(interfaceC34879w3, "source3 is null");
        C34394a.m138170g(interfaceC34879w4, "source4 is null");
        C34394a.m138170g(interfaceC34879w5, "source5 is null");
        C34394a.m138170g(interfaceC34879w6, "source6 is null");
        C34394a.m138170g(interfaceC34879w7, "source7 is null");
        C34394a.m138170g(interfaceC34879w8, "source8 is null");
        C34394a.m138170g(interfaceC34879w9, "source9 is null");
        return zipArray(Functions.m138116E(interfaceC39439n), interfaceC34879w, interfaceC34879w2, interfaceC34879w3, interfaceC34879w4, interfaceC34879w5, interfaceC34879w6, interfaceC34879w7, interfaceC34879w8, interfaceC34879w9);
    }
}
