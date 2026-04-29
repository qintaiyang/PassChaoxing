package io.reactivex;

import com.coremedia.iso.boxes.FreeSpaceBox;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.flowable.BlockingFlowableIterable;
import io.reactivex.internal.operators.flowable.C34489a0;
import io.reactivex.internal.operators.flowable.C34490a1;
import io.reactivex.internal.operators.flowable.C34491b;
import io.reactivex.internal.operators.flowable.C34492b0;
import io.reactivex.internal.operators.flowable.C34493b1;
import io.reactivex.internal.operators.flowable.C34494c;
import io.reactivex.internal.operators.flowable.C34495c0;
import io.reactivex.internal.operators.flowable.C34496c1;
import io.reactivex.internal.operators.flowable.C34497d;
import io.reactivex.internal.operators.flowable.C34499d1;
import io.reactivex.internal.operators.flowable.C34500e;
import io.reactivex.internal.operators.flowable.C34503f;
import io.reactivex.internal.operators.flowable.C34504f0;
import io.reactivex.internal.operators.flowable.C34505f1;
import io.reactivex.internal.operators.flowable.C34508g1;
import io.reactivex.internal.operators.flowable.C34509h;
import io.reactivex.internal.operators.flowable.C34510h0;
import io.reactivex.internal.operators.flowable.C34511h1;
import io.reactivex.internal.operators.flowable.C34512i;
import io.reactivex.internal.operators.flowable.C34513i0;
import io.reactivex.internal.operators.flowable.C34514i1;
import io.reactivex.internal.operators.flowable.C34515j;
import io.reactivex.internal.operators.flowable.C34516j0;
import io.reactivex.internal.operators.flowable.C34517j1;
import io.reactivex.internal.operators.flowable.C34518k;
import io.reactivex.internal.operators.flowable.C34519k0;
import io.reactivex.internal.operators.flowable.C34520k1;
import io.reactivex.internal.operators.flowable.C34521l;
import io.reactivex.internal.operators.flowable.C34522l0;
import io.reactivex.internal.operators.flowable.C34523l1;
import io.reactivex.internal.operators.flowable.C34524m;
import io.reactivex.internal.operators.flowable.C34525m0;
import io.reactivex.internal.operators.flowable.C34527n0;
import io.reactivex.internal.operators.flowable.C34528o;
import io.reactivex.internal.operators.flowable.C34529o0;
import io.reactivex.internal.operators.flowable.C34530p;
import io.reactivex.internal.operators.flowable.C34531p0;
import io.reactivex.internal.operators.flowable.C34532q;
import io.reactivex.internal.operators.flowable.C34534r;
import io.reactivex.internal.operators.flowable.C34535r0;
import io.reactivex.internal.operators.flowable.C34536s;
import io.reactivex.internal.operators.flowable.C34538t;
import io.reactivex.internal.operators.flowable.C34539t0;
import io.reactivex.internal.operators.flowable.C34540u;
import io.reactivex.internal.operators.flowable.C34541u0;
import io.reactivex.internal.operators.flowable.C34542v;
import io.reactivex.internal.operators.flowable.C34543v0;
import io.reactivex.internal.operators.flowable.C34544w;
import io.reactivex.internal.operators.flowable.C34545w0;
import io.reactivex.internal.operators.flowable.C34546x;
import io.reactivex.internal.operators.flowable.C34547x0;
import io.reactivex.internal.operators.flowable.C34548y;
import io.reactivex.internal.operators.flowable.C34549y0;
import io.reactivex.internal.operators.flowable.C34550z;
import io.reactivex.internal.operators.flowable.C34551z0;
import io.reactivex.internal.operators.flowable.CallableC34501e0;
import io.reactivex.internal.operators.flowable.FlowableAmb;
import io.reactivex.internal.operators.flowable.FlowableBuffer;
import io.reactivex.internal.operators.flowable.FlowableBufferBoundary;
import io.reactivex.internal.operators.flowable.FlowableCache;
import io.reactivex.internal.operators.flowable.FlowableCombineLatest;
import io.reactivex.internal.operators.flowable.FlowableConcatArray;
import io.reactivex.internal.operators.flowable.FlowableConcatMap;
import io.reactivex.internal.operators.flowable.FlowableConcatMapEager;
import io.reactivex.internal.operators.flowable.FlowableConcatWithCompletable;
import io.reactivex.internal.operators.flowable.FlowableConcatWithMaybe;
import io.reactivex.internal.operators.flowable.FlowableConcatWithSingle;
import io.reactivex.internal.operators.flowable.FlowableCreate;
import io.reactivex.internal.operators.flowable.FlowableDebounce;
import io.reactivex.internal.operators.flowable.FlowableDebounceTimed;
import io.reactivex.internal.operators.flowable.FlowableDelaySubscriptionOther;
import io.reactivex.internal.operators.flowable.FlowableDoFinally;
import io.reactivex.internal.operators.flowable.FlowableFlatMap;
import io.reactivex.internal.operators.flowable.FlowableFlatMapCompletableCompletable;
import io.reactivex.internal.operators.flowable.FlowableFlatMapMaybe;
import io.reactivex.internal.operators.flowable.FlowableFlatMapSingle;
import io.reactivex.internal.operators.flowable.FlowableFlattenIterable;
import io.reactivex.internal.operators.flowable.FlowableFromArray;
import io.reactivex.internal.operators.flowable.FlowableFromIterable;
import io.reactivex.internal.operators.flowable.FlowableGenerate;
import io.reactivex.internal.operators.flowable.FlowableGroupBy;
import io.reactivex.internal.operators.flowable.FlowableGroupJoin;
import io.reactivex.internal.operators.flowable.FlowableInternalHelper;
import io.reactivex.internal.operators.flowable.FlowableInterval;
import io.reactivex.internal.operators.flowable.FlowableIntervalRange;
import io.reactivex.internal.operators.flowable.FlowableJoin;
import io.reactivex.internal.operators.flowable.FlowableLimit;
import io.reactivex.internal.operators.flowable.FlowableMapNotification;
import io.reactivex.internal.operators.flowable.FlowableMaterialize;
import io.reactivex.internal.operators.flowable.FlowableMergeWithCompletable;
import io.reactivex.internal.operators.flowable.FlowableMergeWithMaybe;
import io.reactivex.internal.operators.flowable.FlowableMergeWithSingle;
import io.reactivex.internal.operators.flowable.FlowableObserveOn;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBuffer;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBufferStrategy;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureDrop;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureLatest;
import io.reactivex.internal.operators.flowable.FlowableOnErrorNext;
import io.reactivex.internal.operators.flowable.FlowableOnErrorReturn;
import io.reactivex.internal.operators.flowable.FlowablePublish;
import io.reactivex.internal.operators.flowable.FlowablePublishMulticast;
import io.reactivex.internal.operators.flowable.FlowableRange;
import io.reactivex.internal.operators.flowable.FlowableRangeLong;
import io.reactivex.internal.operators.flowable.FlowableRepeat;
import io.reactivex.internal.operators.flowable.FlowableRepeatUntil;
import io.reactivex.internal.operators.flowable.FlowableRepeatWhen;
import io.reactivex.internal.operators.flowable.FlowableReplay;
import io.reactivex.internal.operators.flowable.FlowableRetryBiPredicate;
import io.reactivex.internal.operators.flowable.FlowableRetryPredicate;
import io.reactivex.internal.operators.flowable.FlowableRetryWhen;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
import io.reactivex.internal.operators.flowable.FlowableSampleTimed;
import io.reactivex.internal.operators.flowable.FlowableScanSeed;
import io.reactivex.internal.operators.flowable.FlowableSequenceEqualSingle;
import io.reactivex.internal.operators.flowable.FlowableSkipLast;
import io.reactivex.internal.operators.flowable.FlowableSkipLastTimed;
import io.reactivex.internal.operators.flowable.FlowableSkipUntil;
import io.reactivex.internal.operators.flowable.FlowableSubscribeOn;
import io.reactivex.internal.operators.flowable.FlowableSwitchMap;
import io.reactivex.internal.operators.flowable.FlowableTake;
import io.reactivex.internal.operators.flowable.FlowableTakeLast;
import io.reactivex.internal.operators.flowable.FlowableTakeLastOne;
import io.reactivex.internal.operators.flowable.FlowableTakeLastTimed;
import io.reactivex.internal.operators.flowable.FlowableTakeUntil;
import io.reactivex.internal.operators.flowable.FlowableThrottleFirstTimed;
import io.reactivex.internal.operators.flowable.FlowableThrottleLatest;
import io.reactivex.internal.operators.flowable.FlowableTimeout;
import io.reactivex.internal.operators.flowable.FlowableTimeoutTimed;
import io.reactivex.internal.operators.flowable.FlowableTimer;
import io.reactivex.internal.operators.flowable.FlowableUnsubscribeOn;
import io.reactivex.internal.operators.flowable.FlowableUsing;
import io.reactivex.internal.operators.flowable.FlowableWindow;
import io.reactivex.internal.operators.flowable.FlowableWindowBoundary;
import io.reactivex.internal.operators.flowable.FlowableWindowBoundarySupplier;
import io.reactivex.internal.operators.flowable.FlowableWithLatestFrom;
import io.reactivex.internal.operators.flowable.FlowableWithLatestFromMany;
import io.reactivex.internal.operators.flowable.FlowableZip;
import io.reactivex.internal.operators.mixed.FlowableConcatMapCompletable;
import io.reactivex.internal.operators.mixed.FlowableConcatMapMaybe;
import io.reactivex.internal.operators.mixed.FlowableConcatMapSingle;
import io.reactivex.internal.operators.mixed.FlowableSwitchMapCompletable;
import io.reactivex.internal.operators.mixed.FlowableSwitchMapMaybe;
import io.reactivex.internal.operators.mixed.FlowableSwitchMapSingle;
import io.reactivex.internal.operators.observable.C34692n0;
import io.reactivex.internal.schedulers.C34782c;
import io.reactivex.internal.subscribers.C34795d;
import io.reactivex.internal.subscribers.C34796e;
import io.reactivex.internal.subscribers.ForEachWhileSubscriber;
import io.reactivex.internal.subscribers.FutureC34797f;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscribers.StrictSubscriber;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.HashMapSupplier;
import io.reactivex.schedulers.C34864b;
import io.reactivex.schedulers.C34866d;
import io.reactivex.subscribers.C34874d;
import io.reactivex.subscribers.TestSubscriber;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import p40.InterfaceC38905a;
import p40.InterfaceC38907c;
import p40.InterfaceC38908d;
import p40.InterfaceC38909e;
import p40.InterfaceC38911g;
import q40.AbstractC39196a;
import q40.AbstractC39197b;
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
import r40.InterfaceC39442q;
import r40.InterfaceC39443r;
import t40.InterfaceCallableC40189m;
import v40.AbstractC40645a;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34821j<T> implements Publisher<T> {
    static final int BUFFER_SIZE = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T, R> AbstractC34821j<R> combineLatest(Publisher<? extends T>[] publisherArr, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        return combineLatest(publisherArr, interfaceC39440o, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T, R> AbstractC34821j<R> combineLatestDelayError(Publisher<? extends T>[] publisherArr, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        return combineLatestDelayError(publisherArr, interfaceC39440o, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> concat(Iterable<? extends Publisher<? extends T>> iterable) {
        C34394a.m138170g(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(Functions.m138130k(), 2, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concatArray(Publisher<? extends T>... publisherArr) {
        return publisherArr.length == 0 ? empty() : publisherArr.length == 1 ? fromPublisher(publisherArr[0]) : C41128a.m166341P(new FlowableConcatArray(publisherArr, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concatArrayDelayError(Publisher<? extends T>... publisherArr) {
        return publisherArr.length == 0 ? empty() : publisherArr.length == 1 ? fromPublisher(publisherArr[0]) : C41128a.m166341P(new FlowableConcatArray(publisherArr, true));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concatArrayEager(Publisher<? extends T>... publisherArr) {
        return concatArrayEager(bufferSize(), bufferSize(), publisherArr);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concatArrayEagerDelayError(Publisher<? extends T>... publisherArr) {
        return concatArrayEagerDelayError(bufferSize(), bufferSize(), publisherArr);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> concatDelayError(Iterable<? extends Publisher<? extends T>> iterable) {
        C34394a.m138170g(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(Functions.m138130k());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concatEager(Publisher<? extends Publisher<? extends T>> publisher) {
        return concatEager(publisher, bufferSize(), bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> error(Callable<? extends Throwable> callable) {
        C34394a.m138170g(callable, "supplier is null");
        return C41128a.m166341P(new C34492b0(callable));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> fromFuture(Future<? extends T> future) {
        C34394a.m138170g(future, "future is null");
        return C41128a.m166341P(new C34504f0(future, 0L, null));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> generate(InterfaceC39432g<InterfaceC34355i<T>> interfaceC39432g) {
        C34394a.m138170g(interfaceC39432g, "generator is null");
        return generate(Functions.m138140u(), FlowableInternalHelper.m138213j(interfaceC39432g), Functions.m138127h());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public static AbstractC34821j<Long> interval(long j11, long j12, TimeUnit timeUnit) {
        return interval(j11, j12, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public static AbstractC34821j<Long> intervalRange(long j11, long j12, long j13, long j14, TimeUnit timeUnit) {
        return intervalRange(j11, j12, j13, j14, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> just(T t11) {
        C34394a.m138170g(t11, "item is null");
        return C41128a.m166341P(new C34522l0(t11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> merge(Iterable<? extends Publisher<? extends T>> iterable, int i11, int i12) {
        return fromIterable(iterable).flatMap(Functions.m138130k(), false, i11, i12);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> mergeArray(int i11, int i12, Publisher<? extends T>... publisherArr) {
        return fromArray(publisherArr).flatMap(Functions.m138130k(), false, i11, i12);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> mergeArrayDelayError(int i11, int i12, Publisher<? extends T>... publisherArr) {
        return fromArray(publisherArr).flatMap(Functions.m138130k(), true, i11, i12);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> mergeDelayError(Iterable<? extends Publisher<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(Functions.m138130k(), true);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34356i0<Boolean> sequenceEqual(Publisher<? extends T> publisher, Publisher<? extends T> publisher2) {
        return sequenceEqual(publisher, publisher2, C34394a.m138167d(), bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> switchOnNext(Publisher<? extends Publisher<? extends T>> publisher, int i11) {
        return fromPublisher(publisher).switchMap(Functions.m138130k(), i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> switchOnNextDelayError(Publisher<? extends Publisher<? extends T>> publisher) {
        return switchOnNextDelayError(publisher, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public static AbstractC34821j<Long> timer(long j11, TimeUnit timeUnit) {
        return timer(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public static <T, D> AbstractC34821j<T> using(Callable<? extends D> callable, InterfaceC39440o<? super D, ? extends Publisher<? extends T>> interfaceC39440o, InterfaceC39432g<? super D> interfaceC39432g) {
        return using(callable, interfaceC39440o, interfaceC39432g, true);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T, R> AbstractC34821j<R> zip(Iterable<? extends Publisher<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "zipper is null");
        C34394a.m138170g(iterable, "sources is null");
        return C41128a.m166341P(new FlowableZip(null, iterable, interfaceC39440o, bufferSize(), false));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T, R> AbstractC34821j<R> zipArray(InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, boolean z11, int i11, Publisher<? extends T>... publisherArr) {
        if (publisherArr.length == 0) {
            return empty();
        }
        C34394a.m138170g(interfaceC39440o, "zipper is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166341P(new FlowableZip(publisherArr, null, interfaceC39440o, i11, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final T blockingFirst() throws InterruptedException {
        C34795d c34795d = new C34795d();
        subscribe((InterfaceC34831o) c34795d);
        T tM138441a = c34795d.m138441a();
        if (tM138441a != null) {
            return tM138441a;
        }
        throw new NoSuchElementException();
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final Iterable<T> blockingIterable() {
        return blockingIterable(bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final T blockingLast() throws InterruptedException {
        C34796e c34796e = new C34796e();
        subscribe((InterfaceC34831o) c34796e);
        T tM138441a = c34796e.m138441a();
        if (tM138441a != null) {
            return tM138441a;
        }
        throw new NoSuchElementException();
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final T blockingSingle() {
        return singleOrError().m138087i();
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final void blockingSubscribe() {
        C34509h.m138256a(this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<List<T>> buffer(int i11) {
        return buffer(i11, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> concatMap(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o) {
        return concatMap(interfaceC39440o, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34329a concatMapCompletable(InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o) {
        return concatMapCompletable(interfaceC39440o, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34329a concatMapCompletableDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o) {
        return concatMapCompletableDelayError(interfaceC39440o, true, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> concatMapDelayError(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o) {
        return concatMapDelayError(interfaceC39440o, 2, true);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> concatMapEager(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o) {
        return concatMapEager(interfaceC39440o, bufferSize(), bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> concatMapEagerDelayError(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, boolean z11) {
        return concatMapEagerDelayError(interfaceC39440o, bufferSize(), bufferSize(), z11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <U> AbstractC34821j<U> concatMapIterable(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o) {
        return concatMapIterable(interfaceC39440o, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> concatMapMaybe(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o) {
        return concatMapMaybe(interfaceC39440o, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> concatMapMaybeDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o) {
        return concatMapMaybeDelayError(interfaceC39440o, true, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> concatMapSingle(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
        return concatMapSingle(interfaceC39440o, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> concatMapSingleDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
        return concatMapSingleDelayError(interfaceC39440o, true, 2);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> concatWith(Publisher<? extends T> publisher) {
        C34394a.m138170g(publisher, "other is null");
        return concat(this, publisher);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34821j<T> debounce(InterfaceC39440o<? super T, ? extends Publisher<U>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "debounceIndicator is null");
        return C41128a.m166341P(new FlowableDebounce(this, interfaceC39440o));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34821j<T> delay(InterfaceC39440o<? super T, ? extends Publisher<U>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "itemDelayIndicator is null");
        return (AbstractC34821j<T>) flatMap(FlowableInternalHelper.m138206c(interfaceC39440o));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34821j<T> delaySubscription(Publisher<U> publisher) {
        C34394a.m138170g(publisher, "subscriptionIndicator is null");
        return C41128a.m166341P(new FlowableDelaySubscriptionOther(this, publisher));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @Deprecated
    @InterfaceC38907c
    public final <T2> AbstractC34821j<T2> dematerialize() {
        return C41128a.m166341P(new C34534r(this, Functions.m138130k()));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> distinct() {
        return distinct(Functions.m138130k(), Functions.m138126g());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> distinctUntilChanged() {
        return distinctUntilChanged(Functions.m138130k());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> doOnEach(InterfaceC39432g<? super C34881y<T>> interfaceC39432g) {
        C34394a.m138170g(interfaceC39432g, "onNotification is null");
        return m138501d(Functions.m138139t(interfaceC39432g), Functions.m138138s(interfaceC39432g), Functions.m138137r(interfaceC39432g), Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34860q<T> elementAt(long j11) {
        if (j11 >= 0) {
            return C41128a.m166342Q(new C34548y(this, j11));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> flatMap(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o) {
        return flatMap((InterfaceC39440o) interfaceC39440o, false, bufferSize(), bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34329a flatMapCompletable(InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o) {
        return flatMapCompletable(interfaceC39440o, false, Integer.MAX_VALUE);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <U> AbstractC34821j<U> flatMapIterable(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o) {
        return flatMapIterable(interfaceC39440o, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final <R> AbstractC34821j<R> flatMapMaybe(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o) {
        return flatMapMaybe(interfaceC39440o, false, Integer.MAX_VALUE);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final <R> AbstractC34821j<R> flatMapSingle(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
        return flatMapSingle(interfaceC39440o, false, Integer.MAX_VALUE);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.NONE)
    public final InterfaceC34340b forEachWhile(InterfaceC39443r<? super T> interfaceC39443r) {
        return forEachWhile(interfaceC39443r, Functions.f129860f, Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <K> AbstractC34821j<AbstractC39197b<K, T>> groupBy(InterfaceC39440o<? super T, ? extends K> interfaceC39440o) {
        return (AbstractC34821j<AbstractC39197b<K, T>>) groupBy(interfaceC39440o, Functions.m138130k(), false, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> mergeWith(Publisher<? extends T> publisher) {
        C34394a.m138170g(publisher, "other is null");
        return merge(this, publisher);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> observeOn(AbstractC34354h0 abstractC34354h0) {
        return observeOn(abstractC34354h0, false, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34821j<T> onBackpressureBuffer() {
        return onBackpressureBuffer(bufferSize(), false, true);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34821j<T> onBackpressureDrop() {
        return C41128a.m166341P(new FlowableOnBackpressureDrop(this));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> onErrorResumeNext(InterfaceC39440o<? super Throwable, ? extends Publisher<? extends T>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "resumeFunction is null");
        return C41128a.m166341P(new FlowableOnErrorNext(this, interfaceC39440o, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC40645a<T> parallel() {
        return AbstractC40645a.m165334y(this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC39196a<T> publish() {
        return publish(bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34860q<T> reduce(InterfaceC39428c<T, T, T> interfaceC39428c) {
        C34394a.m138170g(interfaceC39428c, "reducer is null");
        return C41128a.m166342Q(new C34539t0(this, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> repeat() {
        return repeat(Long.MAX_VALUE);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC39196a<T> replay() {
        return FlowableReplay.m138246w(this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> retry() {
        return retry(Long.MAX_VALUE, Functions.m138122c());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<T> sample(long j11, TimeUnit timeUnit) {
        return sample(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> scan(InterfaceC39428c<T, T, T> interfaceC39428c) {
        C34394a.m138170g(interfaceC39428c, "accumulator is null");
        return C41128a.m166341P(new C34547x0(this, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> skip(long j11) {
        return j11 <= 0 ? C41128a.m166341P(this) : C41128a.m166341P(new C34493b1(this, j11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> skipLast(int i11) {
        if (i11 >= 0) {
            return i11 == 0 ? C41128a.m166341P(this) : C41128a.m166341P(new FlowableSkipLast(this, i11));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> sorted() {
        return toList().m138103s1().map(Functions.m138134o(Functions.m138135p())).flatMapIterable(Functions.m138130k());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> startWith(Iterable<? extends T> iterable) {
        return concatArray(fromIterable(iterable), this);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final InterfaceC34340b subscribe() {
        return subscribe(Functions.m138127h(), Functions.f129860f, Functions.f129857c, FlowableInternalHelper.RequestMax.INSTANCE);
    }

    public abstract void subscribeActual(Subscriber<? super T> subscriber);

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> subscribeOn(@InterfaceC38909e AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return subscribeOn(abstractC34354h0, !(this instanceof FlowableCreate));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> switchMap(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o) {
        return switchMap(interfaceC39440o, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    public final <R> AbstractC34821j<R> switchMapDelayError(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o) {
        return switchMapDelayError(interfaceC39440o, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    public final AbstractC34821j<T> take(long j11) {
        if (j11 >= 0) {
            return C41128a.m166341P(new FlowableTake(this, j11));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> takeLast(int i11) {
        if (i11 >= 0) {
            return i11 == 0 ? C41128a.m166341P(new C34516j0(this)) : i11 == 1 ? C41128a.m166341P(new FlowableTakeLastOne(this)) : C41128a.m166341P(new FlowableTakeLast(this, i11));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + i11);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> takeUntil(InterfaceC39443r<? super T> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "stopPredicate is null");
        return C41128a.m166341P(new C34505f1(this, interfaceC39443r));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final TestSubscriber<T> test() {
        TestSubscriber<T> testSubscriber = new TestSubscriber<>();
        subscribe((InterfaceC34831o) testSubscriber);
        return testSubscriber;
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<T> throttleFirst(long j11, TimeUnit timeUnit) {
        return throttleFirst(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<T> throttleLast(long j11, TimeUnit timeUnit) {
        return sample(j11, timeUnit);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<T> throttleLatest(long j11, TimeUnit timeUnit) {
        return throttleLatest(j11, timeUnit, C34864b.m138666a(), false);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<T> throttleWithTimeout(long j11, TimeUnit timeUnit) {
        return debounce(j11, timeUnit);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<C34866d<T>> timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final <V> AbstractC34821j<T> timeout(InterfaceC39440o<? super T, ? extends Publisher<V>> interfaceC39440o) {
        return m138503f(null, interfaceC39440o, null);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<C34866d<T>> timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34356i0<List<T>> toList() {
        return C41128a.m166344S(new C34514i1(this));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <K> AbstractC34356i0<Map<K, T>> toMap(InterfaceC39440o<? super T, ? extends K> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "keySelector is null");
        return (AbstractC34356i0<Map<K, T>>) collect(HashMapSupplier.asCallable(), Functions.m138117F(interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final <K> AbstractC34356i0<Map<K, Collection<T>>> toMultimap(InterfaceC39440o<? super T, ? extends K> interfaceC39440o) {
        return (AbstractC34356i0<Map<K, Collection<T>>>) toMultimap(interfaceC39440o, Functions.m138130k(), HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34356i0<List<T>> toSortedList() {
        return toSortedList(Functions.m138135p());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<AbstractC34821j<T>> window(long j11) {
        return window(j11, j11, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U, R> AbstractC34821j<R> withLatestFrom(Publisher<? extends U> publisher, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
        C34394a.m138170g(publisher, "other is null");
        C34394a.m138170g(interfaceC39428c, "combiner is null");
        return C41128a.m166341P(new FlowableWithLatestFrom(this, interfaceC39428c, publisher));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U, R> AbstractC34821j<R> zipWith(Iterable<U> iterable, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
        C34394a.m138170g(iterable, "other is null");
        C34394a.m138170g(interfaceC39428c, "zipper is null");
        return C41128a.m166341P(new C34523l1(this, iterable, interfaceC39428c));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> amb(Iterable<? extends Publisher<? extends T>> iterable) {
        C34394a.m138170g(iterable, "sources is null");
        return C41128a.m166341P(new FlowableAmb(null, iterable));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> ambArray(Publisher<? extends T>... publisherArr) {
        C34394a.m138170g(publisherArr, "sources is null");
        int length = publisherArr.length;
        return length == 0 ? empty() : length == 1 ? fromPublisher(publisherArr[0]) : C41128a.m166341P(new FlowableAmb(publisherArr, null));
    }

    public static int bufferSize() {
        return BUFFER_SIZE;
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T, R> AbstractC34821j<R> combineLatest(InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, Publisher<? extends T>... publisherArr) {
        return combineLatest(publisherArr, interfaceC39440o, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T, R> AbstractC34821j<R> combineLatestDelayError(InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, Publisher<? extends T>... publisherArr) {
        return combineLatestDelayError(publisherArr, interfaceC39440o, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> concatArrayEager(int i11, int i12, Publisher<? extends T>... publisherArr) {
        C34394a.m138170g(publisherArr, "sources is null");
        C34394a.m138171h(i11, "maxConcurrency");
        C34394a.m138171h(i12, "prefetch");
        return C41128a.m166341P(new FlowableConcatMapEager(new FlowableFromArray(publisherArr), Functions.m138130k(), i11, i12, ErrorMode.IMMEDIATE));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concatArrayEagerDelayError(int i11, int i12, Publisher<? extends T>... publisherArr) {
        return fromArray(publisherArr).concatMapEagerDelayError(Functions.m138130k(), i11, i12, true);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> concatEager(Publisher<? extends Publisher<? extends T>> publisher, int i11, int i12) {
        C34394a.m138170g(publisher, "sources is null");
        C34394a.m138171h(i11, "maxConcurrency");
        C34394a.m138171h(i12, "prefetch");
        return C41128a.m166341P(new C34524m(publisher, Functions.m138130k(), i11, i12, ErrorMode.IMMEDIATE));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> create(InterfaceC34827m<T> interfaceC34827m, BackpressureStrategy backpressureStrategy) {
        C34394a.m138170g(interfaceC34827m, "source is null");
        C34394a.m138170g(backpressureStrategy, "mode is null");
        return C41128a.m166341P(new FlowableCreate(interfaceC34827m, backpressureStrategy));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> defer(Callable<? extends Publisher<? extends T>> callable) {
        C34394a.m138170g(callable, "supplier is null");
        return C41128a.m166341P(new C34530p(callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public static <T> AbstractC34821j<T> empty() {
        return C41128a.m166341P(C34489a0.INSTANCE);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> fromArray(T... tArr) {
        C34394a.m138170g(tArr, "items is null");
        return tArr.length == 0 ? empty() : tArr.length == 1 ? just(tArr[0]) : C41128a.m166341P(new FlowableFromArray(tArr));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> fromCallable(Callable<? extends T> callable) {
        C34394a.m138170g(callable, "supplier is null");
        return C41128a.m166341P(new CallableC34501e0(callable));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> fromIterable(Iterable<? extends T> iterable) {
        C34394a.m138170g(iterable, "source is null");
        return C41128a.m166341P(new FlowableFromIterable(iterable));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> fromPublisher(Publisher<? extends T> publisher) {
        if (publisher instanceof AbstractC34821j) {
            return C41128a.m166341P((AbstractC34821j) publisher);
        }
        C34394a.m138170g(publisher, "source is null");
        return C41128a.m166341P(new C34510h0(publisher));
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public static AbstractC34821j<Long> interval(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166341P(new FlowableInterval(Math.max(0L, j11), Math.max(0L, j12), timeUnit, abstractC34354h0));
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public static AbstractC34821j<Long> intervalRange(long j11, long j12, long j13, long j14, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        if (j12 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j12);
        }
        if (j12 == 0) {
            return empty().delay(j13, timeUnit, abstractC34354h0);
        }
        long j15 = (j12 - 1) + j11;
        if (j11 > 0 && j15 < 0) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166341P(new FlowableIntervalRange(j11, j15, Math.max(0L, j13), Math.max(0L, j14), timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> merge(Iterable<? extends Publisher<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(Functions.m138130k());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> mergeArray(Publisher<? extends T>... publisherArr) {
        return fromArray(publisherArr).flatMap(Functions.m138130k(), publisherArr.length);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> mergeArrayDelayError(Publisher<? extends T>... publisherArr) {
        return fromArray(publisherArr).flatMap(Functions.m138130k(), true, publisherArr.length);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> mergeDelayError(Iterable<? extends Publisher<? extends T>> iterable, int i11, int i12) {
        return fromIterable(iterable).flatMap(Functions.m138130k(), true, i11, i12);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public static <T> AbstractC34821j<T> never() {
        return C41128a.m166341P(C34535r0.f130605a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static AbstractC34821j<Integer> range(int i11, int i12) {
        if (i12 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + i12);
        }
        if (i12 == 0) {
            return empty();
        }
        if (i12 == 1) {
            return just(Integer.valueOf(i11));
        }
        if (i11 + (i12 - 1) <= 2147483647L) {
            return C41128a.m166341P(new FlowableRange(i11, i12));
        }
        throw new IllegalArgumentException("Integer overflow");
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static AbstractC34821j<Long> rangeLong(long j11, long j12) {
        if (j12 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j12);
        }
        if (j12 == 0) {
            return empty();
        }
        if (j12 == 1) {
            return just(Long.valueOf(j11));
        }
        long j13 = (j12 - 1) + j11;
        if (j11 <= 0 || j13 >= 0) {
            return C41128a.m166341P(new FlowableRangeLong(j11, j12));
        }
        throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34356i0<Boolean> sequenceEqual(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, InterfaceC39429d<? super T, ? super T> interfaceC39429d) {
        return sequenceEqual(publisher, publisher2, interfaceC39429d, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> switchOnNext(Publisher<? extends Publisher<? extends T>> publisher) {
        return fromPublisher(publisher).switchMap(Functions.m138130k());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> switchOnNextDelayError(Publisher<? extends Publisher<? extends T>> publisher, int i11) {
        return fromPublisher(publisher).switchMapDelayError(Functions.m138130k(), i11);
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public static AbstractC34821j<Long> timer(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166341P(new FlowableTimer(Math.max(0L, j11), timeUnit, abstractC34354h0));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.NONE)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> unsafeCreate(Publisher<T> publisher) {
        C34394a.m138170g(publisher, "onSubscribe is null");
        if (publisher instanceof AbstractC34821j) {
            throw new IllegalArgumentException("unsafeCreate(Flowable) should be upgraded");
        }
        return C41128a.m166341P(new C34510h0(publisher));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T, D> AbstractC34821j<T> using(Callable<? extends D> callable, InterfaceC39440o<? super D, ? extends Publisher<? extends T>> interfaceC39440o, InterfaceC39432g<? super D> interfaceC39432g, boolean z11) {
        C34394a.m138170g(callable, "resourceSupplier is null");
        C34394a.m138170g(interfaceC39440o, "sourceSupplier is null");
        C34394a.m138170g(interfaceC39432g, "resourceDisposer is null");
        return C41128a.m166341P(new FlowableUsing(callable, interfaceC39440o, interfaceC39432g, z11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T, R> AbstractC34821j<R> zipIterable(Iterable<? extends Publisher<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, boolean z11, int i11) {
        C34394a.m138170g(interfaceC39440o, "zipper is null");
        C34394a.m138170g(iterable, "sources is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166341P(new FlowableZip(null, iterable, interfaceC39440o, i11, z11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34356i0<Boolean> all(InterfaceC39443r<? super T> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "predicate is null");
        return C41128a.m166344S(new C34500e(this, interfaceC39443r));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> ambWith(Publisher<? extends T> publisher) {
        C34394a.m138170g(publisher, "other is null");
        return ambArray(this, publisher);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34356i0<Boolean> any(InterfaceC39443r<? super T> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "predicate is null");
        return C41128a.m166344S(new C34503f(this, interfaceC39443r));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    /* renamed from: as */
    public final <R> R m138500as(@InterfaceC38909e InterfaceC34823k<T, ? extends R> interfaceC34823k) {
        return (R) ((InterfaceC34823k) C34394a.m138170g(interfaceC34823k, "converter is null")).m138506a(this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final Iterable<T> blockingIterable(int i11) {
        C34394a.m138171h(i11, "bufferSize");
        return new BlockingFlowableIterable(this, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final Iterable<T> blockingLatest() {
        return new C34491b(this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final Iterable<T> blockingMostRecent(T t11) {
        return new C34494c(this, t11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final Iterable<T> blockingNext() {
        return new C34497d(this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final T blockingSingle(T t11) {
        return single(t11).m138087i();
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final void blockingSubscribe(InterfaceC39432g<? super T> interfaceC39432g) {
        C34509h.m138258c(this, interfaceC39432g, Functions.f129860f, Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<List<T>> buffer(int i11, int i12) {
        return (AbstractC34821j<List<T>>) buffer(i11, i12, ArrayListSupplier.asCallable());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> cache() {
        return cacheWithInitialCapacity(16);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> cacheWithInitialCapacity(int i11) {
        C34394a.m138171h(i11, "initialCapacity");
        return C41128a.m166341P(new FlowableCache(this, i11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34821j<U> cast(Class<U> cls) {
        C34394a.m138170g(cls, "clazz is null");
        return (AbstractC34821j<U>) map(Functions.m138124e(cls));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34356i0<U> collect(Callable<? extends U> callable, InterfaceC39427b<? super U, ? super T> interfaceC39427b) {
        C34394a.m138170g(callable, "initialItemSupplier is null");
        C34394a.m138170g(interfaceC39427b, "collector is null");
        return C41128a.m166344S(new C34521l(this, callable, interfaceC39427b));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34356i0<U> collectInto(U u11, InterfaceC39427b<? super U, ? super T> interfaceC39427b) {
        C34394a.m138170g(u11, "initialItem is null");
        return collect(Functions.m138132m(u11), interfaceC39427b);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final <R> AbstractC34821j<R> compose(InterfaceC34852p<? super T, ? extends R> interfaceC34852p) {
        return fromPublisher(((InterfaceC34852p) C34394a.m138170g(interfaceC34852p, "composer is null")).m138591a(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> concatMap(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        if (!(this instanceof InterfaceCallableC40189m)) {
            return C41128a.m166341P(new FlowableConcatMap(this, interfaceC39440o, i11, ErrorMode.IMMEDIATE));
        }
        Object objCall = ((InterfaceCallableC40189m) this).call();
        return objCall == null ? empty() : C34545w0.m138270a(objCall, interfaceC39440o);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34329a concatMapCompletable(InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166340O(new FlowableConcatMapCompletable(this, interfaceC39440o, ErrorMode.IMMEDIATE, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34329a concatMapCompletableDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, boolean z11) {
        return concatMapCompletableDelayError(interfaceC39440o, z11, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> concatMapDelayError(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, int i11, boolean z11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        if (!(this instanceof InterfaceCallableC40189m)) {
            return C41128a.m166341P(new FlowableConcatMap(this, interfaceC39440o, i11, z11 ? ErrorMode.END : ErrorMode.BOUNDARY));
        }
        Object objCall = ((InterfaceCallableC40189m) this).call();
        return objCall == null ? empty() : C34545w0.m138270a(objCall, interfaceC39440o);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> concatMapEager(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, int i11, int i12) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "maxConcurrency");
        C34394a.m138171h(i12, "prefetch");
        return C41128a.m166341P(new FlowableConcatMapEager(this, interfaceC39440o, i11, i12, ErrorMode.IMMEDIATE));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> concatMapEagerDelayError(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, int i11, int i12, boolean z11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "maxConcurrency");
        C34394a.m138171h(i12, "prefetch");
        return C41128a.m166341P(new FlowableConcatMapEager(this, interfaceC39440o, i11, i12, z11 ? ErrorMode.END : ErrorMode.BOUNDARY));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34821j<U> concatMapIterable(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166341P(new FlowableFlattenIterable(this, interfaceC39440o, i11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> concatMapMaybe(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166341P(new FlowableConcatMapMaybe(this, interfaceC39440o, ErrorMode.IMMEDIATE, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> concatMapMaybeDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o, boolean z11) {
        return concatMapMaybeDelayError(interfaceC39440o, z11, 2);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> concatMapSingle(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166341P(new FlowableConcatMapSingle(this, interfaceC39440o, ErrorMode.IMMEDIATE, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> concatMapSingleDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o, boolean z11) {
        return concatMapSingleDelayError(interfaceC39440o, z11, 2);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34356i0<Boolean> contains(Object obj) {
        C34394a.m138170g(obj, "item is null");
        return any(Functions.m138128i(obj));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34356i0<Long> count() {
        return C41128a.m166344S(new C34528o(this));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: d */
    public final AbstractC34821j<T> m138501d(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a, InterfaceC39426a interfaceC39426a2) {
        C34394a.m138170g(interfaceC39432g, "onNext is null");
        C34394a.m138170g(interfaceC39432g2, "onError is null");
        C34394a.m138170g(interfaceC39426a, "onComplete is null");
        C34394a.m138170g(interfaceC39426a2, "onAfterTerminate is null");
        return C41128a.m166341P(new C34544w(this, interfaceC39432g, interfaceC39432g2, interfaceC39426a, interfaceC39426a2));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> defaultIfEmpty(T t11) {
        C34394a.m138170g(t11, "defaultItem is null");
        return switchIfEmpty(just(t11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38908d
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> dematerialize(InterfaceC39440o<? super T, C34881y<R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        return C41128a.m166341P(new C34534r(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <K> AbstractC34821j<T> distinct(InterfaceC39440o<? super T, K> interfaceC39440o) {
        return distinct(interfaceC39440o, Functions.m138126g());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <K> AbstractC34821j<T> distinctUntilChanged(InterfaceC39440o<? super T, K> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "keySelector is null");
        return C41128a.m166341P(new C34540u(this, interfaceC39440o, C34394a.m138167d()));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> doAfterNext(InterfaceC39432g<? super T> interfaceC39432g) {
        C34394a.m138170g(interfaceC39432g, "onAfterNext is null");
        return C41128a.m166341P(new C34542v(this, interfaceC39432g));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> doFinally(InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39426a, "onFinally is null");
        return C41128a.m166341P(new FlowableDoFinally(this, interfaceC39426a));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> doOnLifecycle(InterfaceC39432g<? super Subscription> interfaceC39432g, InterfaceC39442q interfaceC39442q, InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39432g, "onSubscribe is null");
        C34394a.m138170g(interfaceC39442q, "onRequest is null");
        C34394a.m138170g(interfaceC39426a, "onCancel is null");
        return C41128a.m166341P(new C34546x(this, interfaceC39432g, interfaceC39442q, interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> doOnSubscribe(InterfaceC39432g<? super Subscription> interfaceC39432g) {
        return doOnLifecycle(interfaceC39432g, Functions.f129861g, Functions.f129857c);
    }

    /* renamed from: e */
    public final AbstractC34821j<T> m138502e(long j11, TimeUnit timeUnit, Publisher<? extends T> publisher, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "timeUnit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166341P(new FlowableTimeoutTimed(this, j11, timeUnit, abstractC34354h0, publisher));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34356i0<T> elementAtOrError(long j11) {
        if (j11 >= 0) {
            return C41128a.m166344S(new C34550z(this, j11, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j11);
    }

    /* renamed from: f */
    public final <U, V> AbstractC34821j<T> m138503f(Publisher<U> publisher, InterfaceC39440o<? super T, ? extends Publisher<V>> interfaceC39440o, Publisher<? extends T> publisher2) {
        C34394a.m138170g(interfaceC39440o, "itemTimeoutIndicator is null");
        return C41128a.m166341P(new FlowableTimeout(this, publisher, interfaceC39440o, publisher2));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> filter(InterfaceC39443r<? super T> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "predicate is null");
        return C41128a.m166341P(new C34495c0(this, interfaceC39443r));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    public final AbstractC34356i0<T> first(T t11) {
        return elementAt(0L, t11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    public final AbstractC34860q<T> firstElement() {
        return elementAt(0L);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    public final AbstractC34356i0<T> firstOrError() {
        return elementAtOrError(0L);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> flatMap(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, boolean z11) {
        return flatMap(interfaceC39440o, z11, bufferSize(), bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34329a flatMapCompletable(InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, boolean z11, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "maxConcurrency");
        return C41128a.m166340O(new FlowableFlatMapCompletableCompletable(this, interfaceC39440o, z11, i11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34821j<U> flatMapIterable(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166341P(new FlowableFlattenIterable(this, interfaceC39440o, i11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> flatMapMaybe(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o, boolean z11, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "maxConcurrency");
        return C41128a.m166341P(new FlowableFlatMapMaybe(this, interfaceC39440o, z11, i11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> flatMapSingle(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o, boolean z11, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "maxConcurrency");
        return C41128a.m166341P(new FlowableFlatMapSingle(this, interfaceC39440o, z11, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.NONE)
    public final InterfaceC34340b forEachWhile(InterfaceC39443r<? super T> interfaceC39443r, InterfaceC39432g<? super Throwable> interfaceC39432g) {
        return forEachWhile(interfaceC39443r, interfaceC39432g, Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <K> AbstractC34821j<AbstractC39197b<K, T>> groupBy(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, boolean z11) {
        return (AbstractC34821j<AbstractC39197b<K, T>>) groupBy(interfaceC39440o, Functions.m138130k(), z11, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <TRight, TLeftEnd, TRightEnd, R> AbstractC34821j<R> groupJoin(Publisher<? extends TRight> publisher, InterfaceC39440o<? super T, ? extends Publisher<TLeftEnd>> interfaceC39440o, InterfaceC39440o<? super TRight, ? extends Publisher<TRightEnd>> interfaceC39440o2, InterfaceC39428c<? super T, ? super AbstractC34821j<TRight>, ? extends R> interfaceC39428c) {
        C34394a.m138170g(publisher, "other is null");
        C34394a.m138170g(interfaceC39440o, "leftEnd is null");
        C34394a.m138170g(interfaceC39440o2, "rightEnd is null");
        C34394a.m138170g(interfaceC39428c, "resultSelector is null");
        return C41128a.m166341P(new FlowableGroupJoin(this, publisher, interfaceC39440o, interfaceC39440o2, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> hide() {
        return C41128a.m166341P(new C34513i0(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34329a ignoreElements() {
        return C41128a.m166340O(new C34519k0(this));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <TRight, TLeftEnd, TRightEnd, R> AbstractC34821j<R> join(Publisher<? extends TRight> publisher, InterfaceC39440o<? super T, ? extends Publisher<TLeftEnd>> interfaceC39440o, InterfaceC39440o<? super TRight, ? extends Publisher<TRightEnd>> interfaceC39440o2, InterfaceC39428c<? super T, ? super TRight, ? extends R> interfaceC39428c) {
        C34394a.m138170g(publisher, "other is null");
        C34394a.m138170g(interfaceC39440o, "leftEnd is null");
        C34394a.m138170g(interfaceC39440o2, "rightEnd is null");
        C34394a.m138170g(interfaceC39428c, "resultSelector is null");
        return C41128a.m166341P(new FlowableJoin(this, publisher, interfaceC39440o, interfaceC39440o2, interfaceC39428c));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34356i0<T> last(T t11) {
        C34394a.m138170g(t11, "defaultItem");
        return C41128a.m166344S(new C34527n0(this, t11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34860q<T> lastElement() {
        return C41128a.m166342Q(new C34525m0(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34356i0<T> lastOrError() {
        return C41128a.m166344S(new C34527n0(this, null));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> lift(InterfaceC34829n<? extends R, ? super T> interfaceC34829n) {
        C34394a.m138170g(interfaceC34829n, "lifter is null");
        return C41128a.m166341P(new C34529o0(this, interfaceC34829n));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    public final AbstractC34821j<T> limit(long j11) {
        if (j11 >= 0) {
            return C41128a.m166341P(new FlowableLimit(this, j11));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j11);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> map(InterfaceC39440o<? super T, ? extends R> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166341P(new C34531p0(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<C34881y<T>> materialize() {
        return C41128a.m166341P(new FlowableMaterialize(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> observeOn(AbstractC34354h0 abstractC34354h0, boolean z11) {
        return observeOn(abstractC34354h0, z11, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34821j<U> ofType(Class<U> cls) {
        C34394a.m138170g(cls, "clazz is null");
        return filter(Functions.m138131l(cls)).cast(cls);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34821j<T> onBackpressureBuffer(boolean z11) {
        return onBackpressureBuffer(bufferSize(), z11, true);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> onBackpressureDrop(InterfaceC39432g<? super T> interfaceC39432g) {
        C34394a.m138170g(interfaceC39432g, "onDrop is null");
        return C41128a.m166341P(new FlowableOnBackpressureDrop(this, interfaceC39432g));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34821j<T> onBackpressureLatest() {
        return C41128a.m166341P(new FlowableOnBackpressureLatest(this));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> onErrorReturn(InterfaceC39440o<? super Throwable, ? extends T> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "valueSupplier is null");
        return C41128a.m166341P(new FlowableOnErrorReturn(this, interfaceC39440o));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> onErrorReturnItem(T t11) {
        C34394a.m138170g(t11, "item is null");
        return onErrorReturn(Functions.m138133n(t11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> onExceptionResumeNext(Publisher<? extends T> publisher) {
        C34394a.m138170g(publisher, "next is null");
        return C41128a.m166341P(new FlowableOnErrorNext(this, Functions.m138133n(publisher), true));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> onTerminateDetach() {
        return C41128a.m166341P(new C34536s(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC40645a<T> parallel(int i11) {
        C34394a.m138171h(i11, "parallelism");
        return AbstractC40645a.m165335z(this, i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> publish(InterfaceC39440o<? super AbstractC34821j<T>, ? extends Publisher<R>> interfaceC39440o) {
        return publish(interfaceC39440o, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> rebatchRequests(int i11) {
        return observeOn(C34782c.f131945c, true, i11);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34356i0<R> reduceWith(Callable<R> callable, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        C34394a.m138170g(callable, "seedSupplier is null");
        C34394a.m138170g(interfaceC39428c, "reducer is null");
        return C41128a.m166344S(new C34543v0(this, callable, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> repeat(long j11) {
        if (j11 >= 0) {
            return j11 == 0 ? empty() : C41128a.m166341P(new FlowableRepeat(this, j11));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j11);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> repeatUntil(InterfaceC39430e interfaceC39430e) {
        C34394a.m138170g(interfaceC39430e, "stop is null");
        return C41128a.m166341P(new FlowableRepeatUntil(this, interfaceC39430e));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> repeatWhen(InterfaceC39440o<? super AbstractC34821j<Object>, ? extends Publisher<?>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "handler is null");
        return C41128a.m166341P(new FlowableRepeatWhen(this, interfaceC39440o));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> replay(InterfaceC39440o<? super AbstractC34821j<T>, ? extends Publisher<R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        return FlowableReplay.m138247x(FlowableInternalHelper.m138207d(this), interfaceC39440o);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> retry(InterfaceC39429d<? super Integer, ? super Throwable> interfaceC39429d) {
        C34394a.m138170g(interfaceC39429d, "predicate is null");
        return C41128a.m166341P(new FlowableRetryBiPredicate(this, interfaceC39429d));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> retryUntil(InterfaceC39430e interfaceC39430e) {
        C34394a.m138170g(interfaceC39430e, "stop is null");
        return retry(Long.MAX_VALUE, Functions.m138141v(interfaceC39430e));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> retryWhen(InterfaceC39440o<? super AbstractC34821j<Throwable>, ? extends Publisher<?>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "handler is null");
        return C41128a.m166341P(new FlowableRetryWhen(this, interfaceC39440o));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final void safeSubscribe(Subscriber<? super T> subscriber) {
        C34394a.m138170g(subscriber, "s is null");
        if (subscriber instanceof C34874d) {
            subscribe((InterfaceC34831o) subscriber);
        } else {
            subscribe((InterfaceC34831o) new C34874d(subscriber));
        }
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<T> sample(long j11, TimeUnit timeUnit, boolean z11) {
        return sample(j11, timeUnit, C34864b.m138666a(), z11);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> scanWith(Callable<R> callable, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        C34394a.m138170g(callable, "seedSupplier is null");
        C34394a.m138170g(interfaceC39428c, "accumulator is null");
        return C41128a.m166341P(new FlowableScanSeed(this, callable, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> serialize() {
        return C41128a.m166341P(new C34549y0(this));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34356i0<T> single(T t11) {
        C34394a.m138170g(t11, "defaultItem is null");
        return C41128a.m166344S(new C34490a1(this, t11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34860q<T> singleElement() {
        return C41128a.m166342Q(new C34551z0(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34356i0<T> singleOrError() {
        return C41128a.m166344S(new C34490a1(this, null));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34821j<T> skipUntil(Publisher<U> publisher) {
        C34394a.m138170g(publisher, "other is null");
        return C41128a.m166341P(new FlowableSkipUntil(this, publisher));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> skipWhile(InterfaceC39443r<? super T> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "predicate is null");
        return C41128a.m166341P(new C34496c1(this, interfaceC39443r));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> sorted(Comparator<? super T> comparator) {
        C34394a.m138170g(comparator, "sortFunction");
        return toList().m138103s1().map(Functions.m138134o(comparator)).flatMapIterable(Functions.m138130k());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> startWith(Publisher<? extends T> publisher) {
        C34394a.m138170g(publisher, "other is null");
        return concatArray(publisher, this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final InterfaceC34340b subscribe(InterfaceC39432g<? super T> interfaceC39432g) {
        return subscribe(interfaceC39432g, Functions.f129860f, Functions.f129857c, FlowableInternalHelper.RequestMax.INSTANCE);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> switchIfEmpty(Publisher<? extends T> publisher) {
        C34394a.m138170g(publisher, "other is null");
        return C41128a.m166341P(new C34499d1(this, publisher));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> switchMap(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, int i11) {
        return switchMap0(interfaceC39440o, i11, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <R> AbstractC34821j<R> switchMap0(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, int i11, boolean z11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "bufferSize");
        if (!(this instanceof InterfaceCallableC40189m)) {
            return C41128a.m166341P(new FlowableSwitchMap(this, interfaceC39440o, i11, z11));
        }
        Object objCall = ((InterfaceCallableC40189m) this).call();
        return objCall == null ? empty() : C34545w0.m138270a(objCall, interfaceC39440o);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34329a switchMapCompletable(@InterfaceC38909e InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166340O(new FlowableSwitchMapCompletable(this, interfaceC39440o, false));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34329a switchMapCompletableDelayError(@InterfaceC38909e InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166340O(new FlowableSwitchMapCompletable(this, interfaceC39440o, true));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    public final <R> AbstractC34821j<R> switchMapDelayError(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, int i11) {
        return switchMap0(interfaceC39440o, i11, true);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> switchMapMaybe(@InterfaceC38909e InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166341P(new FlowableSwitchMapMaybe(this, interfaceC39440o, false));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> switchMapMaybeDelayError(@InterfaceC38909e InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166341P(new FlowableSwitchMapMaybe(this, interfaceC39440o, true));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> switchMapSingle(@InterfaceC38909e InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166341P(new FlowableSwitchMapSingle(this, interfaceC39440o, false));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> switchMapSingleDelayError(@InterfaceC38909e InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166341P(new FlowableSwitchMapSingle(this, interfaceC39440o, true));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> takeWhile(InterfaceC39443r<? super T> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "predicate is null");
        return C41128a.m166341P(new C34508g1(this, interfaceC39443r));
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> throttleFirst(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166341P(new FlowableThrottleFirstTimed(this, j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<T> throttleLast(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return sample(j11, timeUnit, abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<T> throttleLatest(long j11, TimeUnit timeUnit, boolean z11) {
        return throttleLatest(j11, timeUnit, C34864b.m138666a(), z11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<T> throttleWithTimeout(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return debounce(j11, timeUnit, abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<C34866d<T>> timeInterval(AbstractC34354h0 abstractC34354h0) {
        return timeInterval(TimeUnit.MILLISECONDS, abstractC34354h0);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <V> AbstractC34821j<T> timeout(InterfaceC39440o<? super T, ? extends Publisher<V>> interfaceC39440o, AbstractC34821j<? extends T> abstractC34821j) {
        C34394a.m138170g(abstractC34821j, "other is null");
        return m138503f(null, interfaceC39440o, abstractC34821j);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<C34866d<T>> timestamp(AbstractC34354h0 abstractC34354h0) {
        return timestamp(TimeUnit.MILLISECONDS, abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    /* renamed from: to */
    public final <R> R m138504to(InterfaceC39440o<? super AbstractC34821j<T>, R> interfaceC39440o) {
        try {
            return (R) ((InterfaceC39440o) C34394a.m138170g(interfaceC39440o, "converter is null")).apply(this);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            throw ExceptionHelper.m138447f(th2);
        }
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final Future<T> toFuture() {
        return (Future) subscribeWith(new FutureC34797f());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34356i0<List<T>> toList(int i11) {
        C34394a.m138171h(i11, "capacityHint");
        return C41128a.m166344S(new C34514i1(this, Functions.m138125f(i11)));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34882z<T> toObservable() {
        return C41128a.m166343R(new C34692n0(this));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34356i0<List<T>> toSortedList(Comparator<? super T> comparator) {
        C34394a.m138170g(comparator, "comparator is null");
        return (AbstractC34356i0<List<T>>) toList().m138102s0(Functions.m138134o(comparator));
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> unsubscribeOn(AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166341P(new FlowableUnsubscribeOn(this, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<AbstractC34821j<T>> window(long j11, long j12) {
        return window(j11, j12, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T, R> AbstractC34821j<R> combineLatest(Publisher<? extends T>[] publisherArr, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11) {
        C34394a.m138170g(publisherArr, "sources is null");
        if (publisherArr.length == 0) {
            return empty();
        }
        C34394a.m138170g(interfaceC39440o, "combiner is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166341P(new FlowableCombineLatest((Publisher[]) publisherArr, (InterfaceC39440o) interfaceC39440o, i11, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T, R> AbstractC34821j<R> combineLatestDelayError(InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11, Publisher<? extends T>... publisherArr) {
        return combineLatestDelayError(publisherArr, interfaceC39440o, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concat(Publisher<? extends Publisher<? extends T>> publisher) {
        return concat(publisher, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concatDelayError(Publisher<? extends Publisher<? extends T>> publisher) {
        return concatDelayError(publisher, bufferSize(), true);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> error(Throwable th2) {
        C34394a.m138170g(th2, "throwable is null");
        return error((Callable<? extends Throwable>) Functions.m138132m(th2));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> fromFuture(Future<? extends T> future, long j11, TimeUnit timeUnit) {
        C34394a.m138170g(future, "future is null");
        C34394a.m138170g(timeUnit, "unit is null");
        return C41128a.m166341P(new C34504f0(future, j11, timeUnit));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> just(T t11, T t12) {
        C34394a.m138170g(t11, "item1 is null");
        C34394a.m138170g(t12, "item2 is null");
        return fromArray(t11, t12);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> merge(Iterable<? extends Publisher<? extends T>> iterable, int i11) {
        return fromIterable(iterable).flatMap(Functions.m138130k(), i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> mergeDelayError(Iterable<? extends Publisher<? extends T>> iterable, int i11) {
        return fromIterable(iterable).flatMap(Functions.m138130k(), true, i11);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34356i0<Boolean> sequenceEqual(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, InterfaceC39429d<? super T, ? super T> interfaceC39429d, int i11) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(interfaceC39429d, "isEqual is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166344S(new FlowableSequenceEqualSingle(publisher, publisher2, interfaceC39429d, i11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final void blockingForEach(InterfaceC39432g<? super T> interfaceC39432g) {
        Iterator<T> it = blockingIterable().iterator();
        while (it.hasNext()) {
            try {
                interfaceC39432g.accept(it.next());
            } catch (Throwable th2) {
                C34348a.m137958b(th2);
                ((InterfaceC34340b) it).dispose();
                throw ExceptionHelper.m138447f(th2);
            }
        }
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final void blockingSubscribe(InterfaceC39432g<? super T> interfaceC39432g, int i11) {
        C34509h.m138259d(this, interfaceC39432g, Functions.f129860f, Functions.f129857c, i11);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U extends Collection<? super T>> AbstractC34821j<U> buffer(int i11, int i12, Callable<U> callable) {
        C34394a.m138171h(i11, "count");
        C34394a.m138171h(i12, FreeSpaceBox.TYPE);
        C34394a.m138170g(callable, "bufferSupplier is null");
        return C41128a.m166341P(new FlowableBuffer(this, i11, i12, callable));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34329a concatMapCompletableDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, boolean z11, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166340O(new FlowableConcatMapCompletable(this, interfaceC39440o, z11 ? ErrorMode.END : ErrorMode.BOUNDARY, i11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> concatMapMaybeDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o, boolean z11, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166341P(new FlowableConcatMapMaybe(this, interfaceC39440o, z11 ? ErrorMode.END : ErrorMode.BOUNDARY, i11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> concatMapSingleDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o, boolean z11, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166341P(new FlowableConcatMapSingle(this, interfaceC39440o, z11 ? ErrorMode.END : ErrorMode.BOUNDARY, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> concatWith(@InterfaceC38909e InterfaceC34832o0<? extends T> interfaceC34832o0) {
        C34394a.m138170g(interfaceC34832o0, "other is null");
        return C41128a.m166341P(new FlowableConcatWithSingle(this, interfaceC34832o0));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<T> debounce(long j11, TimeUnit timeUnit) {
        return debounce(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> delay(long j11, TimeUnit timeUnit) {
        return delay(j11, timeUnit, C34864b.m138666a(), false);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> delaySubscription(long j11, TimeUnit timeUnit) {
        return delaySubscription(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <K> AbstractC34821j<T> distinct(InterfaceC39440o<? super T, K> interfaceC39440o, Callable<? extends Collection<? super K>> callable) {
        C34394a.m138170g(interfaceC39440o, "keySelector is null");
        C34394a.m138170g(callable, "collectionSupplier is null");
        return C41128a.m166341P(new C34538t(this, interfaceC39440o, callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> doAfterTerminate(InterfaceC39426a interfaceC39426a) {
        return m138501d(Functions.m138127h(), Functions.m138127h(), Functions.f129857c, interfaceC39426a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> doOnCancel(InterfaceC39426a interfaceC39426a) {
        return doOnLifecycle(Functions.m138127h(), Functions.f129861g, interfaceC39426a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> doOnComplete(InterfaceC39426a interfaceC39426a) {
        return m138501d(Functions.m138127h(), Functions.m138127h(), interfaceC39426a, Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> doOnError(InterfaceC39432g<? super Throwable> interfaceC39432g) {
        InterfaceC39432g<? super T> interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39426a interfaceC39426a = Functions.f129857c;
        return m138501d(interfaceC39432gM138127h, interfaceC39432g, interfaceC39426a, interfaceC39426a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> doOnNext(InterfaceC39432g<? super T> interfaceC39432g) {
        InterfaceC39432g<? super Throwable> interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39426a interfaceC39426a = Functions.f129857c;
        return m138501d(interfaceC39432g, interfaceC39432gM138127h, interfaceC39426a, interfaceC39426a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> doOnRequest(InterfaceC39442q interfaceC39442q) {
        return doOnLifecycle(Functions.m138127h(), interfaceC39442q, Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> doOnTerminate(InterfaceC39426a interfaceC39426a) {
        return m138501d(Functions.m138127h(), Functions.m138120a(interfaceC39426a), interfaceC39426a, Functions.f129857c);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34356i0<T> elementAt(long j11, T t11) {
        if (j11 >= 0) {
            C34394a.m138170g(t11, "defaultItem is null");
            return C41128a.m166344S(new C34550z(this, j11, t11));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> flatMap(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, int i11) {
        return flatMap((InterfaceC39440o) interfaceC39440o, false, i11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.NONE)
    public final InterfaceC34340b forEach(InterfaceC39432g<? super T> interfaceC39432g) {
        return subscribe(interfaceC39432g);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.NONE)
    @InterfaceC38907c
    @InterfaceC38909e
    public final InterfaceC34340b forEachWhile(InterfaceC39443r<? super T> interfaceC39443r, InterfaceC39432g<? super Throwable> interfaceC39432g, InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39443r, "onNext is null");
        C34394a.m138170g(interfaceC39432g, "onError is null");
        C34394a.m138170g(interfaceC39426a, "onComplete is null");
        ForEachWhileSubscriber forEachWhileSubscriber = new ForEachWhileSubscriber(interfaceC39443r, interfaceC39432g, interfaceC39426a);
        subscribe((InterfaceC34831o) forEachWhileSubscriber);
        return forEachWhileSubscriber;
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <K, V> AbstractC34821j<AbstractC39197b<K, V>> groupBy(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2) {
        return groupBy(interfaceC39440o, interfaceC39440o2, false, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34356i0<Boolean> isEmpty() {
        return all(Functions.m138121b());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> mergeWith(@InterfaceC38909e InterfaceC34832o0<? extends T> interfaceC34832o0) {
        C34394a.m138170g(interfaceC34832o0, "other is null");
        return C41128a.m166341P(new FlowableMergeWithSingle(this, interfaceC34832o0));
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> observeOn(AbstractC34354h0 abstractC34354h0, boolean z11, int i11) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166341P(new FlowableObserveOn(this, abstractC34354h0, z11, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<T> onBackpressureBuffer(int i11) {
        return onBackpressureBuffer(i11, false, false);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> onErrorResumeNext(Publisher<? extends T> publisher) {
        C34394a.m138170g(publisher, "next is null");
        return onErrorResumeNext(Functions.m138133n(publisher));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> publish(InterfaceC39440o<? super AbstractC34821j<T>, ? extends Publisher<? extends R>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166341P(new FlowablePublishMulticast(this, interfaceC39440o, i11, false));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34356i0<R> reduce(R r11, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        C34394a.m138170g(r11, "seed is null");
        C34394a.m138170g(interfaceC39428c, "reducer is null");
        return C41128a.m166344S(new C34541u0(this, r11, interfaceC39428c));
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> sample(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166341P(new FlowableSampleTimed(this, j11, timeUnit, abstractC34354h0, false));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> scan(R r11, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        C34394a.m138170g(r11, "initialValue is null");
        return scanWith(Functions.m138132m(r11), interfaceC39428c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> share() {
        return publish().m159613m();
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> skip(long j11, TimeUnit timeUnit) {
        return skipUntil(timer(j11, timeUnit));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> startWithArray(T... tArr) {
        AbstractC34821j abstractC34821jFromArray = fromArray(tArr);
        if (abstractC34821jFromArray == empty()) {
            return C41128a.m166341P(this);
        }
        return concatArray(abstractC34821jFromArray, this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final InterfaceC34340b subscribe(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2) {
        return subscribe(interfaceC39432g, interfaceC39432g2, Functions.f129857c, FlowableInternalHelper.RequestMax.INSTANCE);
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> subscribeOn(@InterfaceC38909e AbstractC34354h0 abstractC34354h0, boolean z11) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166341P(new FlowableSubscribeOn(this, abstractC34354h0, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    public final <E extends Subscriber<? super T>> E subscribeWith(E e11) {
        subscribe(e11);
        return e11;
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> take(long j11, TimeUnit timeUnit) {
        return takeUntil(timer(j11, timeUnit));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34821j<T> takeUntil(Publisher<U> publisher) {
        C34394a.m138170g(publisher, "other is null");
        return C41128a.m166341P(new FlowableTakeUntil(this, publisher));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final TestSubscriber<T> test(long j11) {
        TestSubscriber<T> testSubscriber = new TestSubscriber<>(j11);
        subscribe((InterfaceC34831o) testSubscriber);
        return testSubscriber;
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<T> throttleLatest(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return throttleLatest(j11, timeUnit, abstractC34354h0, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<C34866d<T>> timeInterval(TimeUnit timeUnit) {
        return timeInterval(timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<C34866d<T>> timestamp(TimeUnit timeUnit) {
        return timestamp(timeUnit, C34864b.m138666a());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <K, V> AbstractC34356i0<Map<K, V>> toMap(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2) {
        C34394a.m138170g(interfaceC39440o, "keySelector is null");
        C34394a.m138170g(interfaceC39440o2, "valueSelector is null");
        return (AbstractC34356i0<Map<K, V>>) collect(HashMapSupplier.asCallable(), Functions.m138118G(interfaceC39440o, interfaceC39440o2));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<AbstractC34821j<T>> window(long j11, long j12, int i11) {
        C34394a.m138172i(j12, FreeSpaceBox.TYPE);
        C34394a.m138172i(j11, "count");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166341P(new FlowableWindow(this, j11, j12, i11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T, R> AbstractC34821j<R> combineLatestDelayError(Publisher<? extends T>[] publisherArr, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11) {
        C34394a.m138170g(publisherArr, "sources is null");
        C34394a.m138170g(interfaceC39440o, "combiner is null");
        C34394a.m138171h(i11, "bufferSize");
        if (publisherArr.length == 0) {
            return empty();
        }
        return C41128a.m166341P(new FlowableCombineLatest((Publisher[]) publisherArr, (InterfaceC39440o) interfaceC39440o, i11, true));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concat(Publisher<? extends Publisher<? extends T>> publisher, int i11) {
        return fromPublisher(publisher).concatMap(Functions.m138130k(), i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concatDelayError(Publisher<? extends Publisher<? extends T>> publisher, int i11, boolean z11) {
        return fromPublisher(publisher).concatMapDelayError(Functions.m138130k(), i11, z11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> merge(Publisher<? extends Publisher<? extends T>> publisher) {
        return merge(publisher, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> mergeDelayError(Publisher<? extends Publisher<? extends T>> publisher) {
        return mergeDelayError(publisher, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T, R> AbstractC34821j<R> zip(Publisher<? extends Publisher<? extends T>> publisher, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "zipper is null");
        return fromPublisher(publisher).toList().m138078e0(FlowableInternalHelper.m138217n(interfaceC39440o));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final void blockingSubscribe(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2) {
        C34509h.m138258c(this, interfaceC39432g, interfaceC39432g2, Functions.f129857c);
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> debounce(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166341P(new FlowableDebounceTimed(this, j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> delay(long j11, TimeUnit timeUnit, boolean z11) {
        return delay(j11, timeUnit, C34864b.m138666a(), z11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> delaySubscription(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return delaySubscription(timer(j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> distinctUntilChanged(InterfaceC39429d<? super T, ? super T> interfaceC39429d) {
        C34394a.m138170g(interfaceC39429d, "comparer is null");
        return C41128a.m166341P(new C34540u(this, Functions.m138130k(), interfaceC39429d));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> flatMap(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, boolean z11, int i11) {
        return flatMap(interfaceC39440o, z11, i11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <K, V> AbstractC34821j<AbstractC39197b<K, V>> groupBy(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, boolean z11) {
        return groupBy(interfaceC39440o, interfaceC39440o2, z11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<T> onBackpressureBuffer(int i11, boolean z11) {
        return onBackpressureBuffer(i11, z11, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC40645a<T> parallel(int i11, int i12) {
        C34394a.m138171h(i11, "parallelism");
        C34394a.m138171h(i12, "prefetch");
        return AbstractC40645a.m165332A(this, i11, i12);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> replay(InterfaceC39440o<? super AbstractC34821j<T>, ? extends Publisher<R>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        C34394a.m138171h(i11, "bufferSize");
        return FlowableReplay.m138247x(FlowableInternalHelper.m138208e(this, i11), interfaceC39440o);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> retry(long j11) {
        return retry(j11, Functions.m138122c());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> skip(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return skipUntil(timer(j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34821j<T> skipLast(long j11, TimeUnit timeUnit) {
        return skipLast(j11, timeUnit, C34864b.m138666a(), false, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> startWith(T t11) {
        C34394a.m138170g(t11, "value is null");
        return concatArray(just(t11), this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final InterfaceC34340b subscribe(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a) {
        return subscribe(interfaceC39432g, interfaceC39432g2, interfaceC39426a, FlowableInternalHelper.RequestMax.INSTANCE);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> take(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return takeUntil(timer(j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> throttleLatest(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166341P(new FlowableThrottleLatest(this, j11, timeUnit, abstractC34354h0, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<C34866d<T>> timeInterval(TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166341P(new C34511h1(this, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> timeout(long j11, TimeUnit timeUnit) {
        return m138502e(j11, timeUnit, null, C34864b.m138666a());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<C34866d<T>> timestamp(TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return (AbstractC34821j<C34866d<T>>) map(Functions.m138142w(timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final <U extends Collection<? super T>> AbstractC34356i0<U> toList(Callable<U> callable) {
        C34394a.m138170g(callable, "collectionSupplier is null");
        return C41128a.m166344S(new C34514i1(this, callable));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34356i0<List<T>> toSortedList(Comparator<? super T> comparator, int i11) {
        C34394a.m138170g(comparator, "comparator is null");
        return (AbstractC34356i0<List<T>>) toList(i11).m138102s0(Functions.m138134o(comparator));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <T1, T2, R> AbstractC34821j<R> withLatestFrom(Publisher<T1> publisher, Publisher<T2> publisher2, InterfaceC39433h<? super T, ? super T1, ? super T2, R> interfaceC39433h) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        return withLatestFrom((Publisher<?>[]) new Publisher[]{publisher, publisher2}, Functions.m138144y(interfaceC39433h));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U, R> AbstractC34821j<R> zipWith(Publisher<? extends U> publisher, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
        C34394a.m138170g(publisher, "other is null");
        return zip(this, publisher, interfaceC39428c);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> concat(Publisher<? extends T> publisher, Publisher<? extends T> publisher2) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        return concatArray(publisher, publisher2);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public static AbstractC34821j<Long> interval(long j11, TimeUnit timeUnit) {
        return interval(j11, j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> merge(Publisher<? extends Publisher<? extends T>> publisher, int i11) {
        return fromPublisher(publisher).flatMap(Functions.m138130k(), i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> mergeDelayError(Publisher<? extends Publisher<? extends T>> publisher, int i11) {
        return fromPublisher(publisher).flatMap(Functions.m138130k(), true, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final T blockingFirst(T t11) throws InterruptedException {
        C34795d c34795d = new C34795d();
        subscribe((InterfaceC34831o) c34795d);
        T tM138441a = c34795d.m138441a();
        return tM138441a != null ? tM138441a : t11;
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final T blockingLast(T t11) throws InterruptedException {
        C34796e c34796e = new C34796e();
        subscribe((InterfaceC34831o) c34796e);
        T tM138441a = c34796e.m138441a();
        return tM138441a != null ? tM138441a : t11;
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final void blockingSubscribe(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, int i11) {
        C34509h.m138259d(this, interfaceC39432g, interfaceC39432g2, Functions.f129857c, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> concatWith(@InterfaceC38909e InterfaceC34879w<? extends T> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "other is null");
        return C41128a.m166341P(new FlowableConcatWithMaybe(this, interfaceC34879w));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> delay(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return delay(j11, timeUnit, abstractC34354h0, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> flatMap(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, boolean z11, int i11, int i12) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "maxConcurrency");
        C34394a.m138171h(i12, "bufferSize");
        if (this instanceof InterfaceCallableC40189m) {
            Object objCall = ((InterfaceCallableC40189m) this).call();
            if (objCall == null) {
                return empty();
            }
            return C34545w0.m138270a(objCall, interfaceC39440o);
        }
        return C41128a.m166341P(new FlowableFlatMap(this, interfaceC39440o, z11, i11, i12));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U, V> AbstractC34821j<V> flatMapIterable(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends V> interfaceC39428c) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138170g(interfaceC39428c, "resultSelector is null");
        return (AbstractC34821j<V>) flatMap(FlowableInternalHelper.m138204a(interfaceC39440o), interfaceC39428c, false, bufferSize(), bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <K, V> AbstractC34821j<AbstractC39197b<K, V>> groupBy(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, boolean z11, int i11) {
        C34394a.m138170g(interfaceC39440o, "keySelector is null");
        C34394a.m138170g(interfaceC39440o2, "valueSelector is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166341P(new FlowableGroupBy(this, interfaceC39440o, interfaceC39440o2, i11, z11, null));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> mergeWith(@InterfaceC38909e InterfaceC34879w<? extends T> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "other is null");
        return C41128a.m166341P(new FlowableMergeWithMaybe(this, interfaceC34879w));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    public final AbstractC34821j<T> onBackpressureBuffer(int i11, boolean z11, boolean z12) {
        C34394a.m138171h(i11, "capacity");
        return C41128a.m166341P(new FlowableOnBackpressureBuffer(this, i11, z12, z11, Functions.f129857c));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> retry(long j11, InterfaceC39443r<? super Throwable> interfaceC39443r) {
        if (j11 >= 0) {
            C34394a.m138170g(interfaceC39443r, "predicate is null");
            return C41128a.m166341P(new FlowableRetryPredicate(this, j11, interfaceC39443r));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34821j<T> skipLast(long j11, TimeUnit timeUnit, boolean z11) {
        return skipLast(j11, timeUnit, C34864b.m138666a(), z11, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final InterfaceC34340b subscribe(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a, InterfaceC39432g<? super Subscription> interfaceC39432g3) {
        C34394a.m138170g(interfaceC39432g, "onNext is null");
        C34394a.m138170g(interfaceC39432g2, "onError is null");
        C34394a.m138170g(interfaceC39426a, "onComplete is null");
        C34394a.m138170g(interfaceC39432g3, "onSubscribe is null");
        LambdaSubscriber lambdaSubscriber = new LambdaSubscriber(interfaceC39432g, interfaceC39432g2, interfaceC39426a, interfaceC39432g3);
        subscribe((InterfaceC34831o) lambdaSubscriber);
        return lambdaSubscriber;
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> takeLast(long j11, long j12, TimeUnit timeUnit) {
        return takeLast(j11, j12, timeUnit, C34864b.m138666a(), false, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final TestSubscriber<T> test(long j11, boolean z11) {
        TestSubscriber<T> testSubscriber = new TestSubscriber<>(j11);
        if (z11) {
            testSubscriber.cancel();
        }
        subscribe((InterfaceC34831o) testSubscriber);
        return testSubscriber;
    }

    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> timeout(long j11, TimeUnit timeUnit, Publisher<? extends T> publisher) {
        C34394a.m138170g(publisher, "other is null");
        return m138502e(j11, timeUnit, publisher, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final <K, V> AbstractC34356i0<Map<K, Collection<V>>> toMultimap(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2) {
        return toMultimap(interfaceC39440o, interfaceC39440o2, HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34821j<T> concatEager(Iterable<? extends Publisher<? extends T>> iterable) {
        return concatEager(iterable, bufferSize(), bufferSize());
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> fromFuture(Future<? extends T> future, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return fromFuture(future, j11, timeUnit).subscribeOn(abstractC34354h0);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T, S> AbstractC34821j<T> generate(Callable<S> callable, InterfaceC39427b<S, InterfaceC34355i<T>> interfaceC39427b) {
        C34394a.m138170g(interfaceC39427b, "generator is null");
        return generate(callable, FlowableInternalHelper.m138212i(interfaceC39427b), Functions.m138127h());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public static AbstractC34821j<Long> interval(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return interval(j11, j11, timeUnit, abstractC34354h0);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> just(T t11, T t12, T t13) {
        C34394a.m138170g(t11, "item1 is null");
        C34394a.m138170g(t12, "item2 is null");
        C34394a.m138170g(t13, "item3 is null");
        return fromArray(t11, t12, t13);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> merge(Publisher<? extends T> publisher, Publisher<? extends T> publisher2) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        return fromArray(publisher, publisher2).flatMap(Functions.m138130k(), false, 2);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> mergeDelayError(Publisher<? extends T> publisher, Publisher<? extends T> publisher2) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        return fromArray(publisher, publisher2).flatMap(Functions.m138130k(), true, 2);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, R> AbstractC34821j<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, InterfaceC39428c<? super T1, ? super T2, ? extends R> interfaceC39428c) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        return zipArray(Functions.m138143x(interfaceC39428c), false, bufferSize(), publisher, publisher2);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final void blockingSubscribe(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a) {
        C34509h.m138258c(this, interfaceC39432g, interfaceC39432g2, interfaceC39426a);
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> delay(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166341P(new C34532q(this, Math.max(0L, j11), timeUnit, abstractC34354h0, z11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> doOnEach(Subscriber<? super T> subscriber) {
        C34394a.m138170g(subscriber, "subscriber is null");
        return m138501d(FlowableInternalHelper.m138216m(subscriber), FlowableInternalHelper.m138215l(subscriber), FlowableInternalHelper.m138214k(subscriber), Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC39196a<T> publish(int i11) {
        C34394a.m138171h(i11, "bufferSize");
        return FlowablePublish.m138226s(this, i11);
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> sample(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166341P(new FlowableSampleTimed(this, j11, timeUnit, abstractC34354h0, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34821j<T> skipLast(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return skipLast(j11, timeUnit, abstractC34354h0, false, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> takeLast(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return takeLast(j11, j12, timeUnit, abstractC34354h0, false, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <K, V> AbstractC34356i0<Map<K, V>> toMap(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, Callable<? extends Map<K, V>> callable) {
        C34394a.m138170g(interfaceC39440o, "keySelector is null");
        C34394a.m138170g(interfaceC39440o2, "valueSelector is null");
        return (AbstractC34356i0<Map<K, V>>) collect(callable, Functions.m138118G(interfaceC39440o, interfaceC39440o2));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34356i0<List<T>> toSortedList(int i11) {
        return toSortedList(Functions.m138135p(), i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <U, R> AbstractC34821j<R> zipWith(Publisher<? extends U> publisher, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, boolean z11) {
        return zip(this, publisher, interfaceC39428c, z11);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> concatEager(Iterable<? extends Publisher<? extends T>> iterable, int i11, int i12) {
        C34394a.m138170g(iterable, "sources is null");
        C34394a.m138171h(i11, "maxConcurrency");
        C34394a.m138171h(i12, "prefetch");
        return C41128a.m166341P(new FlowableConcatMapEager(new FlowableFromIterable(iterable), Functions.m138130k(), i11, i12, ErrorMode.IMMEDIATE));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final void blockingSubscribe(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a, int i11) {
        C34509h.m138259d(this, interfaceC39432g, interfaceC39432g2, interfaceC39426a, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <U extends Collection<? super T>> AbstractC34821j<U> buffer(int i11, Callable<U> callable) {
        return buffer(i11, i11, callable);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> concatWith(@InterfaceC38909e InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(interfaceC34351g, "other is null");
        return C41128a.m166341P(new FlowableConcatWithCompletable(this, interfaceC34351g));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> mergeWith(@InterfaceC38909e InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(interfaceC34351g, "other is null");
        return C41128a.m166341P(new FlowableMergeWithCompletable(this, interfaceC34351g));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> onBackpressureBuffer(int i11, boolean z11, boolean z12, InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39426a, "onOverflow is null");
        C34394a.m138171h(i11, "capacity");
        return C41128a.m166341P(new FlowableOnBackpressureBuffer(this, i11, z12, z11, interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> replay(InterfaceC39440o<? super AbstractC34821j<T>, ? extends Publisher<R>> interfaceC39440o, int i11, long j11, TimeUnit timeUnit) {
        return replay(interfaceC39440o, i11, j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final AbstractC34821j<T> skipLast(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        return skipLast(j11, timeUnit, abstractC34354h0, z11, bufferSize());
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> takeLast(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11, int i11) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138171h(i11, "bufferSize");
        if (j11 >= 0) {
            return C41128a.m166341P(new FlowableTakeLastTimed(this, j11, j12, timeUnit, abstractC34354h0, i11, z11));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + j11);
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> timeout(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, Publisher<? extends T> publisher) {
        C34394a.m138170g(publisher, "other is null");
        return m138502e(j11, timeUnit, publisher, abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<AbstractC34821j<T>> window(long j11, long j12, TimeUnit timeUnit) {
        return window(j11, j12, timeUnit, C34864b.m138666a(), bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <U, R> AbstractC34821j<R> zipWith(Publisher<? extends U> publisher, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, boolean z11, int i11) {
        return zip(this, publisher, interfaceC39428c, z11, i11);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> concat(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, Publisher<? extends T> publisher3) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        return concatArray(publisher, publisher2, publisher3);
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> fromFuture(Future<? extends T> future, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return fromFuture(future).subscribeOn(abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T> AbstractC34356i0<Boolean> sequenceEqual(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, int i11) {
        return sequenceEqual(publisher, publisher2, C34394a.m138167d(), i11);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    public final void blockingSubscribe(Subscriber<? super T> subscriber) {
        C34509h.m138257b(this, subscriber);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<List<T>> buffer(long j11, long j12, TimeUnit timeUnit) {
        return (AbstractC34821j<List<T>>) buffer(j11, j12, timeUnit, C34864b.m138666a(), ArrayListSupplier.asCallable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U, V> AbstractC34821j<V> flatMapIterable(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends V> interfaceC39428c, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138170g(interfaceC39428c, "resultSelector is null");
        return (AbstractC34821j<V>) flatMap(FlowableInternalHelper.m138204a(interfaceC39440o), interfaceC39428c, false, bufferSize(), i11);
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> replay(InterfaceC39440o<? super AbstractC34821j<T>, ? extends Publisher<R>> interfaceC39440o, int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138171h(i11, "bufferSize");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return FlowableReplay.m138247x(FlowableInternalHelper.m138209f(this, i11, j11, timeUnit, abstractC34354h0), interfaceC39440o);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> retry(InterfaceC39443r<? super Throwable> interfaceC39443r) {
        return retry(Long.MAX_VALUE, interfaceC39443r);
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> skipLast(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11, int i11) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166341P(new FlowableSkipLastTimed(this, j11, timeUnit, abstractC34354h0, i11 << 1, z11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <K, V> AbstractC34356i0<Map<K, Collection<V>>> toMultimap(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, Callable<? extends Map<K, Collection<V>>> callable, InterfaceC39440o<? super K, ? extends Collection<? super V>> interfaceC39440o3) {
        C34394a.m138170g(interfaceC39440o, "keySelector is null");
        C34394a.m138170g(interfaceC39440o2, "valueSelector is null");
        C34394a.m138170g(callable, "mapSupplier is null");
        C34394a.m138170g(interfaceC39440o3, "collectionFactory is null");
        return (AbstractC34356i0<Map<K, Collection<V>>>) collect(callable, Functions.m138119H(interfaceC39440o, interfaceC39440o2, interfaceC39440o3));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<AbstractC34821j<T>> window(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return window(j11, j12, timeUnit, abstractC34354h0, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <T1, T2, T3, R> AbstractC34821j<R> withLatestFrom(Publisher<T1> publisher, Publisher<T2> publisher2, Publisher<T3> publisher3, InterfaceC39434i<? super T, ? super T1, ? super T2, ? super T3, R> interfaceC39434i) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        return withLatestFrom((Publisher<?>[]) new Publisher[]{publisher, publisher2, publisher3}, Functions.m138145z(interfaceC39434i));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T, R> AbstractC34821j<R> combineLatest(Iterable<? extends Publisher<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        return combineLatest(iterable, interfaceC39440o, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> merge(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, Publisher<? extends T> publisher3) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        return fromArray(publisher, publisher2, publisher3).flatMap(Functions.m138130k(), false, 3);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> mergeDelayError(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, Publisher<? extends T> publisher3) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        return fromArray(publisher, publisher2, publisher3).flatMap(Functions.m138130k(), true, 3);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, R> AbstractC34821j<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, InterfaceC39428c<? super T1, ? super T2, ? extends R> interfaceC39428c, boolean z11) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        return zipArray(Functions.m138143x(interfaceC39428c), z11, bufferSize(), publisher, publisher2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<List<T>> buffer(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return (AbstractC34821j<List<T>>) buffer(j11, j12, timeUnit, abstractC34354h0, ArrayListSupplier.asCallable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <U, V> AbstractC34821j<T> delay(Publisher<U> publisher, InterfaceC39440o<? super T, ? extends Publisher<V>> interfaceC39440o) {
        return delaySubscription(publisher).delay(interfaceC39440o);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <K, V> AbstractC34821j<AbstractC39197b<K, V>> groupBy(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, boolean z11, int i11, InterfaceC39440o<? super InterfaceC39432g<Object>, ? extends Map<K, Object>> interfaceC39440o3) {
        C34394a.m138170g(interfaceC39440o, "keySelector is null");
        C34394a.m138170g(interfaceC39440o2, "valueSelector is null");
        C34394a.m138171h(i11, "bufferSize");
        C34394a.m138170g(interfaceC39440o3, "evictingMapFactory is null");
        return C41128a.m166341P(new FlowableGroupBy(this, interfaceC39440o, interfaceC39440o2, i11, z11, interfaceC39440o3));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34821j<T> sample(Publisher<U> publisher) {
        C34394a.m138170g(publisher, "sampler is null");
        return C41128a.m166341P(new FlowableSamplePublisher(this, publisher, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    public final AbstractC34821j<T> timeout(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return m138502e(j11, timeUnit, null, abstractC34354h0);
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<AbstractC34821j<T>> window(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11) {
        C34394a.m138171h(i11, "bufferSize");
        C34394a.m138172i(j11, "timespan");
        C34394a.m138172i(j12, "timeskip");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138170g(timeUnit, "unit is null");
        return C41128a.m166341P(new C34520k1(this, j11, j12, timeUnit, abstractC34354h0, Long.MAX_VALUE, i11, false));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T, R> AbstractC34821j<R> combineLatest(Iterable<? extends Publisher<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11) {
        C34394a.m138170g(iterable, "sources is null");
        C34394a.m138170g(interfaceC39440o, "combiner is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166341P(new FlowableCombineLatest((Iterable) iterable, (InterfaceC39440o) interfaceC39440o, i11, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T, R> AbstractC34821j<R> combineLatestDelayError(Iterable<? extends Publisher<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        return combineLatestDelayError(iterable, interfaceC39440o, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T, S> AbstractC34821j<T> generate(Callable<S> callable, InterfaceC39427b<S, InterfaceC34355i<T>> interfaceC39427b, InterfaceC39432g<? super S> interfaceC39432g) {
        C34394a.m138170g(interfaceC39427b, "generator is null");
        return generate(callable, FlowableInternalHelper.m138212i(interfaceC39427b), interfaceC39432g);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> just(T t11, T t12, T t13, T t14) {
        C34394a.m138170g(t11, "item1 is null");
        C34394a.m138170g(t12, "item2 is null");
        C34394a.m138170g(t13, "item3 is null");
        C34394a.m138170g(t14, "item4 is null");
        return fromArray(t11, t12, t13, t14);
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U extends Collection<? super T>> AbstractC34821j<U> buffer(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, Callable<U> callable) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138170g(callable, "bufferSupplier is null");
        return C41128a.m166341P(new C34518k(this, j11, j12, timeUnit, abstractC34354h0, callable, Integer.MAX_VALUE, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<T> onBackpressureBuffer(int i11, InterfaceC39426a interfaceC39426a) {
        return onBackpressureBuffer(i11, false, false, interfaceC39426a);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U, V> AbstractC34821j<T> timeout(Publisher<U> publisher, InterfaceC39440o<? super T, ? extends Publisher<V>> interfaceC39440o) {
        C34394a.m138170g(publisher, "firstTimeoutIndicator is null");
        return m138503f(publisher, interfaceC39440o, null);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T, R> AbstractC34821j<R> combineLatestDelayError(Iterable<? extends Publisher<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11) {
        C34394a.m138170g(iterable, "sources is null");
        C34394a.m138170g(interfaceC39440o, "combiner is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166341P(new FlowableCombineLatest((Iterable) iterable, (InterfaceC39440o) interfaceC39440o, i11, true));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<T> onBackpressureBuffer(long j11, InterfaceC39426a interfaceC39426a, BackpressureOverflowStrategy backpressureOverflowStrategy) {
        C34394a.m138170g(backpressureOverflowStrategy, "overflowStrategy is null");
        C34394a.m138172i(j11, "capacity");
        return C41128a.m166341P(new FlowableOnBackpressureBufferStrategy(this, j11, interfaceC39426a, backpressureOverflowStrategy));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U> AbstractC34821j<T> sample(Publisher<U> publisher, boolean z11) {
        C34394a.m138170g(publisher, "sampler is null");
        return C41128a.m166341P(new FlowableSamplePublisher(this, publisher, z11));
    }

    @Override // org.reactivestreams.Publisher
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    public final void subscribe(Subscriber<? super T> subscriber) {
        if (subscriber instanceof InterfaceC34831o) {
            subscribe((InterfaceC34831o) subscriber);
        } else {
            C34394a.m138170g(subscriber, "s is null");
            subscribe((InterfaceC34831o) new StrictSubscriber(subscriber));
        }
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> concat(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, Publisher<? extends T> publisher3, Publisher<? extends T> publisher4) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        return concatArray(publisher, publisher2, publisher3, publisher4);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T, S> AbstractC34821j<T> generate(Callable<S> callable, InterfaceC39428c<S, InterfaceC34355i<T>, S> interfaceC39428c) {
        return generate(callable, interfaceC39428c, Functions.m138127h());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, R> AbstractC34821j<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, InterfaceC39428c<? super T1, ? super T2, ? extends R> interfaceC39428c, boolean z11, int i11) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        return zipArray(Functions.m138143x(interfaceC39428c), z11, i11, publisher, publisher2);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> takeLast(long j11, TimeUnit timeUnit) {
        return takeLast(j11, timeUnit, C34864b.m138666a(), false, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U, V> AbstractC34821j<T> timeout(Publisher<U> publisher, InterfaceC39440o<? super T, ? extends Publisher<V>> interfaceC39440o, Publisher<? extends T> publisher2) {
        C34394a.m138170g(publisher, "firstTimeoutSelector is null");
        C34394a.m138170g(publisher2, "other is null");
        return m138503f(publisher, interfaceC39440o, publisher2);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T, S> AbstractC34821j<T> generate(Callable<S> callable, InterfaceC39428c<S, InterfaceC34355i<T>, S> interfaceC39428c, InterfaceC39432g<? super S> interfaceC39432g) {
        C34394a.m138170g(callable, "initialState is null");
        C34394a.m138170g(interfaceC39428c, "generator is null");
        C34394a.m138170g(interfaceC39432g, "disposeState is null");
        return C41128a.m166341P(new FlowableGenerate(callable, interfaceC39428c, interfaceC39432g));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> merge(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, Publisher<? extends T> publisher3, Publisher<? extends T> publisher4) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        return fromArray(publisher, publisher2, publisher3, publisher4).flatMap(Functions.m138130k(), false, 4);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> mergeDelayError(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, Publisher<? extends T> publisher3, Publisher<? extends T> publisher4) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        return fromArray(publisher, publisher2, publisher3, publisher4).flatMap(Functions.m138130k(), true, 4);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> flatMap(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, InterfaceC39440o<? super Throwable, ? extends Publisher<? extends R>> interfaceC39440o2, Callable<? extends Publisher<? extends R>> callable) {
        C34394a.m138170g(interfaceC39440o, "onNextMapper is null");
        C34394a.m138170g(interfaceC39440o2, "onErrorMapper is null");
        C34394a.m138170g(callable, "onCompleteSupplier is null");
        return merge(new FlowableMapNotification(this, interfaceC39440o, interfaceC39440o2, callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> takeLast(long j11, TimeUnit timeUnit, boolean z11) {
        return takeLast(j11, timeUnit, C34864b.m138666a(), z11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    public final <K, V> AbstractC34356i0<Map<K, Collection<V>>> toMultimap(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, Callable<Map<K, Collection<V>>> callable) {
        return toMultimap(interfaceC39440o, interfaceC39440o2, callable, ArrayListSupplier.asFunction());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <T1, T2, T3, T4, R> AbstractC34821j<R> withLatestFrom(Publisher<T1> publisher, Publisher<T2> publisher2, Publisher<T3> publisher3, Publisher<T4> publisher4, InterfaceC39435j<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> interfaceC39435j) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        return withLatestFrom((Publisher<?>[]) new Publisher[]{publisher, publisher2, publisher3, publisher4}, Functions.m138112A(interfaceC39435j));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public static <T1, T2, R> AbstractC34821j<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, InterfaceC39428c<? super T1, ? super T2, ? extends R> interfaceC39428c) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        return combineLatest(Functions.m138143x(interfaceC39428c), publisher, publisher2);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<List<T>> buffer(long j11, TimeUnit timeUnit) {
        return buffer(j11, timeUnit, C34864b.m138666a(), Integer.MAX_VALUE);
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> replay(InterfaceC39440o<? super AbstractC34821j<T>, ? extends Publisher<R>> interfaceC39440o, int i11, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138171h(i11, "bufferSize");
        return FlowableReplay.m138247x(FlowableInternalHelper.m138208e(this, i11), FlowableInternalHelper.m138211h(interfaceC39440o, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> takeLast(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return takeLast(j11, timeUnit, abstractC34354h0, false, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> just(T t11, T t12, T t13, T t14, T t15) {
        C34394a.m138170g(t11, "item1 is null");
        C34394a.m138170g(t12, "item2 is null");
        C34394a.m138170g(t13, "item3 is null");
        C34394a.m138170g(t14, "item4 is null");
        C34394a.m138170g(t15, "item5 is null");
        return fromArray(t11, t12, t13, t14, t15);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, T3, R> AbstractC34821j<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, InterfaceC39433h<? super T1, ? super T2, ? super T3, ? extends R> interfaceC39433h) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        return zipArray(Functions.m138144y(interfaceC39433h), false, bufferSize(), publisher, publisher2, publisher3);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<List<T>> buffer(long j11, TimeUnit timeUnit, int i11) {
        return buffer(j11, timeUnit, C34864b.m138666a(), i11);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    public final void subscribe(InterfaceC34831o<? super T> interfaceC34831o) {
        C34394a.m138170g(interfaceC34831o, "s is null");
        try {
            Subscriber<? super T> subscriberM166367h0 = C41128a.m166367h0(this, interfaceC34831o);
            C34394a.m138170g(subscriberM166367h0, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(subscriberM166367h0);
        } catch (NullPointerException e11) {
            throw e11;
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            C41128a.m166350Y(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> takeLast(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        return takeLast(j11, timeUnit, abstractC34354h0, z11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<AbstractC34821j<T>> window(long j11, TimeUnit timeUnit) {
        return window(j11, timeUnit, C34864b.m138666a(), Long.MAX_VALUE, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<List<T>> buffer(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11) {
        return (AbstractC34821j<List<T>>) buffer(j11, timeUnit, abstractC34354h0, i11, ArrayListSupplier.asCallable(), false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC34821j<T> takeLast(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11, int i11) {
        return takeLast(Long.MAX_VALUE, j11, timeUnit, abstractC34354h0, z11, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<AbstractC34821j<T>> window(long j11, TimeUnit timeUnit, long j12) {
        return window(j11, timeUnit, C34864b.m138666a(), j12, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final <U extends Collection<? super T>> AbstractC34821j<U> buffer(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11, Callable<U> callable, boolean z11) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138170g(callable, "bufferSupplier is null");
        C34394a.m138171h(i11, "count");
        return C41128a.m166341P(new C34518k(this, j11, j11, timeUnit, abstractC34354h0, callable, i11, z11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> flatMap(InterfaceC39440o<? super T, ? extends Publisher<? extends R>> interfaceC39440o, InterfaceC39440o<Throwable, ? extends Publisher<? extends R>> interfaceC39440o2, Callable<? extends Publisher<? extends R>> callable, int i11) {
        C34394a.m138170g(interfaceC39440o, "onNextMapper is null");
        C34394a.m138170g(interfaceC39440o2, "onErrorMapper is null");
        C34394a.m138170g(callable, "onCompleteSupplier is null");
        return merge(new FlowableMapNotification(this, interfaceC39440o, interfaceC39440o2, callable), i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<AbstractC34821j<T>> window(long j11, TimeUnit timeUnit, long j12, boolean z11) {
        return window(j11, timeUnit, C34864b.m138666a(), j12, z11);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, T3, R> AbstractC34821j<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, InterfaceC39433h<? super T1, ? super T2, ? super T3, ? extends R> interfaceC39433h) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        return combineLatest(Functions.m138144y(interfaceC39433h), publisher, publisher2, publisher3);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<AbstractC34821j<T>> window(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return window(j11, timeUnit, abstractC34354h0, Long.MAX_VALUE, false);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, T3, T4, R> AbstractC34821j<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, InterfaceC39434i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> interfaceC39434i) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        return zipArray(Functions.m138145z(interfaceC39434i), false, bufferSize(), publisher, publisher2, publisher3, publisher4);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<AbstractC34821j<T>> window(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, long j12) {
        return window(j11, timeUnit, abstractC34354h0, j12, false);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> withLatestFrom(Publisher<?>[] publisherArr, InterfaceC39440o<? super Object[], R> interfaceC39440o) {
        C34394a.m138170g(publisherArr, "others is null");
        C34394a.m138170g(interfaceC39440o, "combiner is null");
        return C41128a.m166341P(new FlowableWithLatestFromMany(this, publisherArr, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <R> AbstractC34821j<R> replay(InterfaceC39440o<? super AbstractC34821j<T>, ? extends Publisher<R>> interfaceC39440o, long j11, TimeUnit timeUnit) {
        return replay(interfaceC39440o, j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<AbstractC34821j<T>> window(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, long j12, boolean z11) {
        return window(j11, timeUnit, abstractC34354h0, j12, z11, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> just(T t11, T t12, T t13, T t14, T t15, T t16) {
        C34394a.m138170g(t11, "item1 is null");
        C34394a.m138170g(t12, "item2 is null");
        C34394a.m138170g(t13, "item3 is null");
        C34394a.m138170g(t14, "item4 is null");
        C34394a.m138170g(t15, "item5 is null");
        C34394a.m138170g(t16, "item6 is null");
        return fromArray(t11, t12, t13, t14, t15, t16);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <U, R> AbstractC34821j<R> flatMap(InterfaceC39440o<? super T, ? extends Publisher<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
        return flatMap(interfaceC39440o, interfaceC39428c, false, bufferSize(), bufferSize());
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> replay(InterfaceC39440o<? super AbstractC34821j<T>, ? extends Publisher<R>> interfaceC39440o, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return FlowableReplay.m138247x(FlowableInternalHelper.m138210g(this, j11, timeUnit, abstractC34354h0), interfaceC39440o);
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final AbstractC34821j<AbstractC34821j<T>> window(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, long j12, boolean z11, int i11) {
        C34394a.m138171h(i11, "bufferSize");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138172i(j12, "count");
        return C41128a.m166341P(new C34520k1(this, j11, j11, timeUnit, abstractC34354h0, j12, i11, z11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, T3, T4, R> AbstractC34821j<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, InterfaceC39434i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> interfaceC39434i) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        return combineLatest(Functions.m138145z(interfaceC39434i), publisher, publisher2, publisher3, publisher4);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final AbstractC34821j<List<T>> buffer(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return (AbstractC34821j<List<T>>) buffer(j11, timeUnit, abstractC34354h0, Integer.MAX_VALUE, ArrayListSupplier.asCallable(), false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <U, R> AbstractC34821j<R> flatMap(InterfaceC39440o<? super T, ? extends Publisher<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, boolean z11) {
        return flatMap(interfaceC39440o, interfaceC39428c, z11, bufferSize(), bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.PASS_THROUGH)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> withLatestFrom(Iterable<? extends Publisher<?>> iterable, InterfaceC39440o<? super Object[], R> interfaceC39440o) {
        C34394a.m138170g(iterable, "others is null");
        C34394a.m138170g(interfaceC39440o, "combiner is null");
        return C41128a.m166341P(new FlowableWithLatestFromMany(this, iterable, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final <TOpening, TClosing> AbstractC34821j<List<T>> buffer(AbstractC34821j<? extends TOpening> abstractC34821j, InterfaceC39440o<? super TOpening, ? extends Publisher<? extends TClosing>> interfaceC39440o) {
        return (AbstractC34821j<List<T>>) buffer(abstractC34821j, interfaceC39440o, ArrayListSupplier.asCallable());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <U, R> AbstractC34821j<R> flatMap(InterfaceC39440o<? super T, ? extends Publisher<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, boolean z11, int i11) {
        return flatMap(interfaceC39440o, interfaceC39428c, z11, i11, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, R> AbstractC34821j<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, InterfaceC39435j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> interfaceC39435j) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        C34394a.m138170g(publisher5, "source5 is null");
        return zipArray(Functions.m138112A(interfaceC39435j), false, bufferSize(), publisher, publisher2, publisher3, publisher4, publisher5);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final <TOpening, TClosing, U extends Collection<? super T>> AbstractC34821j<U> buffer(AbstractC34821j<? extends TOpening> abstractC34821j, InterfaceC39440o<? super TOpening, ? extends Publisher<? extends TClosing>> interfaceC39440o, Callable<U> callable) {
        C34394a.m138170g(abstractC34821j, "openingIndicator is null");
        C34394a.m138170g(interfaceC39440o, "closingIndicator is null");
        C34394a.m138170g(callable, "bufferSupplier is null");
        return C41128a.m166341P(new FlowableBufferBoundary(this, abstractC34821j, interfaceC39440o, callable));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U, R> AbstractC34821j<R> flatMap(InterfaceC39440o<? super T, ? extends Publisher<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, boolean z11, int i11, int i12) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138170g(interfaceC39428c, "combiner is null");
        C34394a.m138171h(i11, "maxConcurrency");
        C34394a.m138171h(i12, "bufferSize");
        return flatMap(FlowableInternalHelper.m138205b(interfaceC39440o, interfaceC39428c), z11, i11, i12);
    }

    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <R> AbstractC34821j<R> replay(InterfaceC39440o<? super AbstractC34821j<T>, ? extends Publisher<R>> interfaceC39440o, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return FlowableReplay.m138247x(FlowableInternalHelper.m138207d(this), FlowableInternalHelper.m138211h(interfaceC39440o, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final <B> AbstractC34821j<AbstractC34821j<T>> window(Publisher<B> publisher) {
        return window(publisher, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, R> AbstractC34821j<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, InterfaceC39435j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> interfaceC39435j) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        C34394a.m138170g(publisher5, "source5 is null");
        return combineLatest(Functions.m138112A(interfaceC39435j), publisher, publisher2, publisher3, publisher4, publisher5);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <B> AbstractC34821j<AbstractC34821j<T>> window(Publisher<B> publisher, int i11) {
        C34394a.m138170g(publisher, "boundaryIndicator is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166341P(new FlowableWindowBoundary(this, publisher, i11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> just(T t11, T t12, T t13, T t14, T t15, T t16, T t17) {
        C34394a.m138170g(t11, "item1 is null");
        C34394a.m138170g(t12, "item2 is null");
        C34394a.m138170g(t13, "item3 is null");
        C34394a.m138170g(t14, "item4 is null");
        C34394a.m138170g(t15, "item5 is null");
        C34394a.m138170g(t16, "item6 is null");
        C34394a.m138170g(t17, "item7 is null");
        return fromArray(t11, t12, t13, t14, t15, t16, t17);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final <B> AbstractC34821j<List<T>> buffer(Publisher<B> publisher) {
        return (AbstractC34821j<List<T>>) buffer(publisher, ArrayListSupplier.asCallable());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final <B> AbstractC34821j<List<T>> buffer(Publisher<B> publisher, int i11) {
        C34394a.m138171h(i11, "initialCapacity");
        return (AbstractC34821j<List<T>>) buffer(publisher, Functions.m138125f(i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final <U, R> AbstractC34821j<R> flatMap(InterfaceC39440o<? super T, ? extends Publisher<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, int i11) {
        return flatMap(interfaceC39440o, interfaceC39428c, false, i11, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, R> AbstractC34821j<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, InterfaceC39436k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC39436k) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        C34394a.m138170g(publisher5, "source5 is null");
        C34394a.m138170g(publisher6, "source6 is null");
        return zipArray(Functions.m138113B(interfaceC39436k), false, bufferSize(), publisher, publisher2, publisher3, publisher4, publisher5, publisher6);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC39196a<T> replay(int i11) {
        C34394a.m138171h(i11, "bufferSize");
        return FlowableReplay.m138242s(this, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final <U, V> AbstractC34821j<AbstractC34821j<T>> window(Publisher<U> publisher, InterfaceC39440o<? super U, ? extends Publisher<V>> interfaceC39440o) {
        return window(publisher, interfaceC39440o, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final <B, U extends Collection<? super T>> AbstractC34821j<U> buffer(Publisher<B> publisher, Callable<U> callable) {
        C34394a.m138170g(publisher, "boundaryIndicator is null");
        C34394a.m138170g(callable, "bufferSupplier is null");
        return C41128a.m166341P(new C34515j(this, publisher, callable));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <U, V> AbstractC34821j<AbstractC34821j<T>> window(Publisher<U> publisher, InterfaceC39440o<? super U, ? extends Publisher<V>> interfaceC39440o, int i11) {
        C34394a.m138170g(publisher, "openingIndicator is null");
        C34394a.m138170g(interfaceC39440o, "closingIndicator is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166341P(new C34517j1(this, publisher, interfaceC39440o, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC39196a<T> replay(int i11, long j11, TimeUnit timeUnit) {
        return replay(i11, j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, R> AbstractC34821j<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, InterfaceC39436k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC39436k) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        C34394a.m138170g(publisher5, "source5 is null");
        C34394a.m138170g(publisher6, "source6 is null");
        return combineLatest(Functions.m138113B(interfaceC39436k), publisher, publisher2, publisher3, publisher4, publisher5, publisher6);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC39196a<T> replay(int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138171h(i11, "bufferSize");
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138171h(i11, "bufferSize");
        return FlowableReplay.m138244u(this, j11, timeUnit, abstractC34354h0, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final <B> AbstractC34821j<List<T>> buffer(Callable<? extends Publisher<B>> callable) {
        return (AbstractC34821j<List<T>>) buffer(callable, ArrayListSupplier.asCallable());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final <B, U extends Collection<? super T>> AbstractC34821j<U> buffer(Callable<? extends Publisher<B>> callable, Callable<U> callable2) {
        C34394a.m138170g(callable, "boundaryIndicatorSupplier is null");
        C34394a.m138170g(callable2, "bufferSupplier is null");
        return C41128a.m166341P(new C34512i(this, callable, callable2));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    public final <B> AbstractC34821j<AbstractC34821j<T>> window(Callable<? extends Publisher<B>> callable) {
        return window(callable, bufferSize());
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> just(T t11, T t12, T t13, T t14, T t15, T t16, T t17, T t18) {
        C34394a.m138170g(t11, "item1 is null");
        C34394a.m138170g(t12, "item2 is null");
        C34394a.m138170g(t13, "item3 is null");
        C34394a.m138170g(t14, "item4 is null");
        C34394a.m138170g(t15, "item5 is null");
        C34394a.m138170g(t16, "item6 is null");
        C34394a.m138170g(t17, "item7 is null");
        C34394a.m138170g(t18, "item8 is null");
        return fromArray(t11, t12, t13, t14, t15, t16, t17, t18);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.ERROR)
    @InterfaceC38907c
    @InterfaceC38909e
    public final <B> AbstractC34821j<AbstractC34821j<T>> window(Callable<? extends Publisher<B>> callable, int i11) {
        C34394a.m138170g(callable, "boundaryIndicatorSupplier is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166341P(new FlowableWindowBoundarySupplier(this, callable, i11));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, T7, R> AbstractC34821j<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Publisher<? extends T7> publisher7, InterfaceC39437l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> interfaceC39437l) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        C34394a.m138170g(publisher5, "source5 is null");
        C34394a.m138170g(publisher6, "source6 is null");
        C34394a.m138170g(publisher7, "source7 is null");
        return zipArray(Functions.m138114C(interfaceC39437l), false, bufferSize(), publisher, publisher2, publisher3, publisher4, publisher5, publisher6, publisher7);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC39196a<T> replay(int i11, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return FlowableReplay.m138248y(replay(i11), abstractC34354h0);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, T7, R> AbstractC34821j<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Publisher<? extends T7> publisher7, InterfaceC39437l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> interfaceC39437l) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        C34394a.m138170g(publisher5, "source5 is null");
        C34394a.m138170g(publisher6, "source6 is null");
        C34394a.m138170g(publisher7, "source7 is null");
        return combineLatest(Functions.m138114C(interfaceC39437l), publisher, publisher2, publisher3, publisher4, publisher5, publisher6, publisher7);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC39196a<T> replay(long j11, TimeUnit timeUnit) {
        return replay(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC39196a<T> replay(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return FlowableReplay.m138243t(this, j11, timeUnit, abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38905a(BackpressureKind.FULL)
    public final AbstractC39196a<T> replay(AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return FlowableReplay.m138248y(replay(), abstractC34354h0);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> just(T t11, T t12, T t13, T t14, T t15, T t16, T t17, T t18, T t19) {
        C34394a.m138170g(t11, "item1 is null");
        C34394a.m138170g(t12, "item2 is null");
        C34394a.m138170g(t13, "item3 is null");
        C34394a.m138170g(t14, "item4 is null");
        C34394a.m138170g(t15, "item5 is null");
        C34394a.m138170g(t16, "item6 is null");
        C34394a.m138170g(t17, "item7 is null");
        C34394a.m138170g(t18, "item8 is null");
        C34394a.m138170g(t19, "item9 is null");
        return fromArray(t11, t12, t13, t14, t15, t16, t17, t18, t19);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> AbstractC34821j<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Publisher<? extends T7> publisher7, Publisher<? extends T8> publisher8, InterfaceC39438m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC39438m) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        C34394a.m138170g(publisher5, "source5 is null");
        C34394a.m138170g(publisher6, "source6 is null");
        C34394a.m138170g(publisher7, "source7 is null");
        C34394a.m138170g(publisher8, "source8 is null");
        return zipArray(Functions.m138115D(interfaceC39438m), false, bufferSize(), publisher, publisher2, publisher3, publisher4, publisher5, publisher6, publisher7, publisher8);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> AbstractC34821j<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Publisher<? extends T7> publisher7, Publisher<? extends T8> publisher8, InterfaceC39438m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC39438m) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        C34394a.m138170g(publisher5, "source5 is null");
        C34394a.m138170g(publisher6, "source6 is null");
        C34394a.m138170g(publisher7, "source7 is null");
        C34394a.m138170g(publisher8, "source8 is null");
        return combineLatest(Functions.m138115D(interfaceC39438m), publisher, publisher2, publisher3, publisher4, publisher5, publisher6, publisher7, publisher8);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> AbstractC34821j<R> zip(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Publisher<? extends T7> publisher7, Publisher<? extends T8> publisher8, Publisher<? extends T9> publisher9, InterfaceC39439n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> interfaceC39439n) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        C34394a.m138170g(publisher5, "source5 is null");
        C34394a.m138170g(publisher6, "source6 is null");
        C34394a.m138170g(publisher7, "source7 is null");
        C34394a.m138170g(publisher8, "source8 is null");
        C34394a.m138170g(publisher9, "source9 is null");
        return zipArray(Functions.m138116E(interfaceC39439n), false, bufferSize(), publisher, publisher2, publisher3, publisher4, publisher5, publisher6, publisher7, publisher8, publisher9);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34821j<T> just(T t11, T t12, T t13, T t14, T t15, T t16, T t17, T t18, T t19, T t21) {
        C34394a.m138170g(t11, "item1 is null");
        C34394a.m138170g(t12, "item2 is null");
        C34394a.m138170g(t13, "item3 is null");
        C34394a.m138170g(t14, "item4 is null");
        C34394a.m138170g(t15, "item5 is null");
        C34394a.m138170g(t16, "item6 is null");
        C34394a.m138170g(t17, "item7 is null");
        C34394a.m138170g(t18, "item8 is null");
        C34394a.m138170g(t19, "item9 is null");
        C34394a.m138170g(t21, "item10 is null");
        return fromArray(t11, t12, t13, t14, t15, t16, t17, t18, t19, t21);
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> AbstractC34821j<R> combineLatest(Publisher<? extends T1> publisher, Publisher<? extends T2> publisher2, Publisher<? extends T3> publisher3, Publisher<? extends T4> publisher4, Publisher<? extends T5> publisher5, Publisher<? extends T6> publisher6, Publisher<? extends T7> publisher7, Publisher<? extends T8> publisher8, Publisher<? extends T9> publisher9, InterfaceC39439n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> interfaceC39439n) {
        C34394a.m138170g(publisher, "source1 is null");
        C34394a.m138170g(publisher2, "source2 is null");
        C34394a.m138170g(publisher3, "source3 is null");
        C34394a.m138170g(publisher4, "source4 is null");
        C34394a.m138170g(publisher5, "source5 is null");
        C34394a.m138170g(publisher6, "source6 is null");
        C34394a.m138170g(publisher7, "source7 is null");
        C34394a.m138170g(publisher8, "source8 is null");
        C34394a.m138170g(publisher9, "source9 is null");
        return combineLatest(Functions.m138116E(interfaceC39439n), publisher, publisher2, publisher3, publisher4, publisher5, publisher6, publisher7, publisher8, publisher9);
    }
}
