package io.reactivex;

import com.coremedia.iso.boxes.FreeSpaceBox;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.C34398d;
import io.reactivex.internal.observers.C34399e;
import io.reactivex.internal.observers.ForEachWhileObserver;
import io.reactivex.internal.observers.FutureC34402h;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.operators.flowable.C34507g0;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureError;
import io.reactivex.internal.operators.mixed.ObservableConcatMapCompletable;
import io.reactivex.internal.operators.mixed.ObservableConcatMapMaybe;
import io.reactivex.internal.operators.mixed.ObservableConcatMapSingle;
import io.reactivex.internal.operators.mixed.ObservableSwitchMapCompletable;
import io.reactivex.internal.operators.mixed.ObservableSwitchMapMaybe;
import io.reactivex.internal.operators.mixed.ObservableSwitchMapSingle;
import io.reactivex.internal.operators.observable.BlockingObservableIterable;
import io.reactivex.internal.operators.observable.C34653a0;
import io.reactivex.internal.operators.observable.C34654a1;
import io.reactivex.internal.operators.observable.C34655b;
import io.reactivex.internal.operators.observable.C34656b0;
import io.reactivex.internal.operators.observable.C34657b1;
import io.reactivex.internal.operators.observable.C34658c;
import io.reactivex.internal.operators.observable.C34660c1;
import io.reactivex.internal.operators.observable.C34661d;
import io.reactivex.internal.operators.observable.C34662d0;
import io.reactivex.internal.operators.observable.C34665e0;
import io.reactivex.internal.operators.observable.C34666e1;
import io.reactivex.internal.operators.observable.C34667f;
import io.reactivex.internal.operators.observable.C34668f0;
import io.reactivex.internal.operators.observable.C34669f1;
import io.reactivex.internal.operators.observable.C34671g0;
import io.reactivex.internal.operators.observable.C34672g1;
import io.reactivex.internal.operators.observable.C34673h;
import io.reactivex.internal.operators.observable.C34674h0;
import io.reactivex.internal.operators.observable.C34675h1;
import io.reactivex.internal.operators.observable.C34677i0;
import io.reactivex.internal.operators.observable.C34678i1;
import io.reactivex.internal.operators.observable.C34679j;
import io.reactivex.internal.operators.observable.C34680j0;
import io.reactivex.internal.operators.observable.C34681j1;
import io.reactivex.internal.operators.observable.C34682k;
import io.reactivex.internal.operators.observable.C34684k1;
import io.reactivex.internal.operators.observable.C34685l;
import io.reactivex.internal.operators.observable.C34686l0;
import io.reactivex.internal.operators.observable.C34687l1;
import io.reactivex.internal.operators.observable.C34688m;
import io.reactivex.internal.operators.observable.C34689m0;
import io.reactivex.internal.operators.observable.C34690m1;
import io.reactivex.internal.operators.observable.C34692n0;
import io.reactivex.internal.operators.observable.C34693n1;
import io.reactivex.internal.operators.observable.C34694o;
import io.reactivex.internal.operators.observable.C34695o0;
import io.reactivex.internal.operators.observable.C34696o1;
import io.reactivex.internal.operators.observable.C34698p0;
import io.reactivex.internal.operators.observable.C34699p1;
import io.reactivex.internal.operators.observable.C34700q;
import io.reactivex.internal.operators.observable.C34701q0;
import io.reactivex.internal.operators.observable.C34702q1;
import io.reactivex.internal.operators.observable.C34703r;
import io.reactivex.internal.operators.observable.C34704r0;
import io.reactivex.internal.operators.observable.C34705r1;
import io.reactivex.internal.operators.observable.C34706s;
import io.reactivex.internal.operators.observable.C34707s0;
import io.reactivex.internal.operators.observable.C34708s1;
import io.reactivex.internal.operators.observable.C34709t;
import io.reactivex.internal.operators.observable.C34710t0;
import io.reactivex.internal.operators.observable.C34711t1;
import io.reactivex.internal.operators.observable.C34712u;
import io.reactivex.internal.operators.observable.C34713u0;
import io.reactivex.internal.operators.observable.C34714u1;
import io.reactivex.internal.operators.observable.C34715v;
import io.reactivex.internal.operators.observable.C34716v0;
import io.reactivex.internal.operators.observable.C34717v1;
import io.reactivex.internal.operators.observable.C34718w;
import io.reactivex.internal.operators.observable.C34719w0;
import io.reactivex.internal.operators.observable.C34720w1;
import io.reactivex.internal.operators.observable.C34721x;
import io.reactivex.internal.operators.observable.C34722x0;
import io.reactivex.internal.operators.observable.C34723x1;
import io.reactivex.internal.operators.observable.C34724y;
import io.reactivex.internal.operators.observable.C34725y0;
import io.reactivex.internal.operators.observable.C34726y1;
import io.reactivex.internal.operators.observable.C34727z;
import io.reactivex.internal.operators.observable.C34728z0;
import io.reactivex.internal.operators.observable.C34729z1;
import io.reactivex.internal.operators.observable.CallableC34683k0;
import io.reactivex.internal.operators.observable.ObservableAmb;
import io.reactivex.internal.operators.observable.ObservableBuffer;
import io.reactivex.internal.operators.observable.ObservableBufferBoundary;
import io.reactivex.internal.operators.observable.ObservableCache;
import io.reactivex.internal.operators.observable.ObservableCombineLatest;
import io.reactivex.internal.operators.observable.ObservableConcatMap;
import io.reactivex.internal.operators.observable.ObservableConcatMapEager;
import io.reactivex.internal.operators.observable.ObservableConcatWithCompletable;
import io.reactivex.internal.operators.observable.ObservableConcatWithMaybe;
import io.reactivex.internal.operators.observable.ObservableConcatWithSingle;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.ObservableDebounceTimed;
import io.reactivex.internal.operators.observable.ObservableDoFinally;
import io.reactivex.internal.operators.observable.ObservableFlatMap;
import io.reactivex.internal.operators.observable.ObservableFlatMapCompletableCompletable;
import io.reactivex.internal.operators.observable.ObservableFlatMapMaybe;
import io.reactivex.internal.operators.observable.ObservableFlatMapSingle;
import io.reactivex.internal.operators.observable.ObservableGroupBy;
import io.reactivex.internal.operators.observable.ObservableGroupJoin;
import io.reactivex.internal.operators.observable.ObservableInternalHelper;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.internal.operators.observable.ObservableIntervalRange;
import io.reactivex.internal.operators.observable.ObservableJoin;
import io.reactivex.internal.operators.observable.ObservableMergeWithCompletable;
import io.reactivex.internal.operators.observable.ObservableMergeWithMaybe;
import io.reactivex.internal.operators.observable.ObservableMergeWithSingle;
import io.reactivex.internal.operators.observable.ObservableObserveOn;
import io.reactivex.internal.operators.observable.ObservablePublish;
import io.reactivex.internal.operators.observable.ObservablePublishSelector;
import io.reactivex.internal.operators.observable.ObservableRange;
import io.reactivex.internal.operators.observable.ObservableRangeLong;
import io.reactivex.internal.operators.observable.ObservableRepeat;
import io.reactivex.internal.operators.observable.ObservableRepeatUntil;
import io.reactivex.internal.operators.observable.ObservableRepeatWhen;
import io.reactivex.internal.operators.observable.ObservableReplay;
import io.reactivex.internal.operators.observable.ObservableRetryBiPredicate;
import io.reactivex.internal.operators.observable.ObservableRetryPredicate;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.internal.operators.observable.ObservableSampleTimed;
import io.reactivex.internal.operators.observable.ObservableSampleWithObservable;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle;
import io.reactivex.internal.operators.observable.ObservableSkipLast;
import io.reactivex.internal.operators.observable.ObservableSkipLastTimed;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.internal.operators.observable.ObservableSwitchMap;
import io.reactivex.internal.operators.observable.ObservableTakeLast;
import io.reactivex.internal.operators.observable.ObservableTakeLastTimed;
import io.reactivex.internal.operators.observable.ObservableTakeUntil;
import io.reactivex.internal.operators.observable.ObservableThrottleFirstTimed;
import io.reactivex.internal.operators.observable.ObservableThrottleLatest;
import io.reactivex.internal.operators.observable.ObservableTimeout;
import io.reactivex.internal.operators.observable.ObservableTimeoutTimed;
import io.reactivex.internal.operators.observable.ObservableTimer;
import io.reactivex.internal.operators.observable.ObservableUnsubscribeOn;
import io.reactivex.internal.operators.observable.ObservableUsing;
import io.reactivex.internal.operators.observable.ObservableWindow;
import io.reactivex.internal.operators.observable.ObservableWindowBoundary;
import io.reactivex.internal.operators.observable.ObservableWindowBoundarySupplier;
import io.reactivex.internal.operators.observable.ObservableWithLatestFrom;
import io.reactivex.internal.operators.observable.ObservableWithLatestFromMany;
import io.reactivex.internal.operators.observable.ObservableZip;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.HashMapSupplier;
import io.reactivex.observers.C34850k;
import io.reactivex.observers.TestObserver;
import io.reactivex.schedulers.C34864b;
import io.reactivex.schedulers.C34866d;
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
import t40.InterfaceCallableC40189m;
import u40.AbstractC40440a;
import u40.AbstractC40441b;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34882z<T> implements InterfaceC34344e0<T> {
    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T, R> AbstractC34882z<R> combineLatest(InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11, InterfaceC34344e0<? extends T>... interfaceC34344e0Arr) {
        return combineLatest(interfaceC34344e0Arr, interfaceC39440o, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T, R> AbstractC34882z<R> combineLatestDelayError(InterfaceC34344e0<? extends T>[] interfaceC34344e0Arr, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        return combineLatestDelayError(interfaceC34344e0Arr, interfaceC39440o, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> concat(Iterable<? extends InterfaceC34344e0<? extends T>> iterable) {
        C34394a.m138170g(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(Functions.m138130k(), bufferSize(), false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> concatArray(InterfaceC34344e0<? extends T>... interfaceC34344e0Arr) {
        return interfaceC34344e0Arr.length == 0 ? empty() : interfaceC34344e0Arr.length == 1 ? wrap(interfaceC34344e0Arr[0]) : C41128a.m166343R(new ObservableConcatMap(fromArray(interfaceC34344e0Arr), Functions.m138130k(), bufferSize(), ErrorMode.BOUNDARY));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> concatArrayDelayError(InterfaceC34344e0<? extends T>... interfaceC34344e0Arr) {
        return interfaceC34344e0Arr.length == 0 ? empty() : interfaceC34344e0Arr.length == 1 ? wrap(interfaceC34344e0Arr[0]) : concatDelayError(fromArray(interfaceC34344e0Arr));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> concatArrayEager(InterfaceC34344e0<? extends T>... interfaceC34344e0Arr) {
        return concatArrayEager(bufferSize(), bufferSize(), interfaceC34344e0Arr);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> concatArrayEagerDelayError(InterfaceC34344e0<? extends T>... interfaceC34344e0Arr) {
        return concatArrayEagerDelayError(bufferSize(), bufferSize(), interfaceC34344e0Arr);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> concatDelayError(Iterable<? extends InterfaceC34344e0<? extends T>> iterable) {
        C34394a.m138170g(iterable, "sources is null");
        return concatDelayError(fromIterable(iterable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> concatEager(InterfaceC34344e0<? extends InterfaceC34344e0<? extends T>> interfaceC34344e0) {
        return concatEager(interfaceC34344e0, bufferSize(), bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> error(Callable<? extends Throwable> callable) {
        C34394a.m138170g(callable, "errorSupplier is null");
        return C41128a.m166343R(new C34671g0(callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> fromFuture(Future<? extends T> future) {
        C34394a.m138170g(future, "future is null");
        return C41128a.m166343R(new C34686l0(future, 0L, null));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> generate(InterfaceC39432g<InterfaceC34355i<T>> interfaceC39432g) {
        C34394a.m138170g(interfaceC39432g, "generator is null");
        return generate(Functions.m138140u(), ObservableInternalHelper.m138313m(interfaceC39432g), Functions.m138127h());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public static AbstractC34882z<Long> interval(long j11, long j12, TimeUnit timeUnit) {
        return interval(j11, j12, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public static AbstractC34882z<Long> intervalRange(long j11, long j12, long j13, long j14, TimeUnit timeUnit) {
        return intervalRange(j11, j12, j13, j14, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> just(T t11) {
        C34394a.m138170g(t11, "item is null");
        return C41128a.m166343R(new C34710t0(t11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> merge(Iterable<? extends InterfaceC34344e0<? extends T>> iterable, int i11, int i12) {
        return fromIterable(iterable).flatMap(Functions.m138130k(), false, i11, i12);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> mergeArray(int i11, int i12, InterfaceC34344e0<? extends T>... interfaceC34344e0Arr) {
        return fromArray(interfaceC34344e0Arr).flatMap(Functions.m138130k(), false, i11, i12);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> mergeArrayDelayError(int i11, int i12, InterfaceC34344e0<? extends T>... interfaceC34344e0Arr) {
        return fromArray(interfaceC34344e0Arr).flatMap(Functions.m138130k(), true, i11, i12);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> mergeDelayError(Iterable<? extends InterfaceC34344e0<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(Functions.m138130k(), true);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34356i0<Boolean> sequenceEqual(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02) {
        return sequenceEqual(interfaceC34344e0, interfaceC34344e02, C34394a.m138167d(), bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> switchOnNext(InterfaceC34344e0<? extends InterfaceC34344e0<? extends T>> interfaceC34344e0, int i11) {
        C34394a.m138170g(interfaceC34344e0, "sources is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166343R(new ObservableSwitchMap(interfaceC34344e0, Functions.m138130k(), i11, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> switchOnNextDelayError(InterfaceC34344e0<? extends InterfaceC34344e0<? extends T>> interfaceC34344e0) {
        return switchOnNextDelayError(interfaceC34344e0, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public static AbstractC34882z<Long> timer(long j11, TimeUnit timeUnit) {
        return timer(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T, D> AbstractC34882z<T> using(Callable<? extends D> callable, InterfaceC39440o<? super D, ? extends InterfaceC34344e0<? extends T>> interfaceC39440o, InterfaceC39432g<? super D> interfaceC39432g) {
        return using(callable, interfaceC39440o, interfaceC39432g, true);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T, R> AbstractC34882z<R> zip(Iterable<? extends InterfaceC34344e0<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "zipper is null");
        C34394a.m138170g(iterable, "sources is null");
        return C41128a.m166343R(new ObservableZip(null, iterable, interfaceC39440o, bufferSize(), false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T, R> AbstractC34882z<R> zipArray(InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, boolean z11, int i11, InterfaceC34344e0<? extends T>... interfaceC34344e0Arr) {
        if (interfaceC34344e0Arr.length == 0) {
            return empty();
        }
        C34394a.m138170g(interfaceC39440o, "zipper is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166343R(new ObservableZip(interfaceC34344e0Arr, null, interfaceC39440o, i11, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final T blockingFirst() throws InterruptedException {
        C34398d c34398d = new C34398d();
        subscribe(c34398d);
        T tM138177a = c34398d.m138177a();
        if (tM138177a != null) {
            return tM138177a;
        }
        throw new NoSuchElementException();
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final Iterable<T> blockingIterable() {
        return blockingIterable(bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final T blockingLast() throws InterruptedException {
        C34399e c34399e = new C34399e();
        subscribe(c34399e);
        T tM138177a = c34399e.m138177a();
        if (tM138177a != null) {
            return tM138177a;
        }
        throw new NoSuchElementException();
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final T blockingSingle() {
        T tBlockingGet = singleElement().blockingGet();
        if (tBlockingGet != null) {
            return tBlockingGet;
        }
        throw new NoSuchElementException();
    }

    @InterfaceC38911g("none")
    public final void blockingSubscribe() {
        C34679j.m138350a(this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<List<T>> buffer(int i11) {
        return buffer(i11, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o) {
        return concatMap(interfaceC39440o, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34329a concatMapCompletable(InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o) {
        return concatMapCompletable(interfaceC39440o, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34329a concatMapCompletableDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o) {
        return concatMapCompletableDelayError(interfaceC39440o, true, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o) {
        return concatMapDelayError(interfaceC39440o, bufferSize(), true);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapEager(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o) {
        return concatMapEager(interfaceC39440o, Integer.MAX_VALUE, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapEagerDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, boolean z11) {
        return concatMapEagerDelayError(interfaceC39440o, Integer.MAX_VALUE, bufferSize(), z11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U> AbstractC34882z<U> concatMapIterable(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166343R(new C34677i0(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapMaybe(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o) {
        return concatMapMaybe(interfaceC39440o, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapMaybeDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o) {
        return concatMapMaybeDelayError(interfaceC39440o, true, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapSingle(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
        return concatMapSingle(interfaceC39440o, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapSingleDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
        return concatMapSingleDelayError(interfaceC39440o, true, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> concatWith(InterfaceC34344e0<? extends T> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "other is null");
        return concat(this, interfaceC34344e0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U> AbstractC34882z<T> debounce(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<U>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "debounceSelector is null");
        return C41128a.m166343R(new C34703r(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U> AbstractC34882z<T> delay(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<U>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "itemDelay is null");
        return (AbstractC34882z<T>) flatMap(ObservableInternalHelper.m138303c(interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U> AbstractC34882z<T> delaySubscription(InterfaceC34344e0<U> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "other is null");
        return C41128a.m166343R(new C34712u(this, interfaceC34344e0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @Deprecated
    public final <T2> AbstractC34882z<T2> dematerialize() {
        return C41128a.m166343R(new C34715v(this, Functions.m138130k()));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> distinct() {
        return distinct(Functions.m138130k(), Functions.m138126g());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> distinctUntilChanged() {
        return distinctUntilChanged(Functions.m138130k());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> doOnEach(InterfaceC39432g<? super C34881y<T>> interfaceC39432g) {
        C34394a.m138170g(interfaceC39432g, "onNotification is null");
        return m138807c(Functions.m138139t(interfaceC39432g), Functions.m138138s(interfaceC39432g), Functions.m138137r(interfaceC39432g), Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> elementAt(long j11) {
        if (j11 >= 0) {
            return C41128a.m166342Q(new C34662d0(this, j11));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> flatMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o) {
        return flatMap((InterfaceC39440o) interfaceC39440o, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34329a flatMapCompletable(InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o) {
        return flatMapCompletable(interfaceC39440o, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U> AbstractC34882z<U> flatMapIterable(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166343R(new C34677i0(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> flatMapMaybe(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o) {
        return flatMapMaybe(interfaceC39440o, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> flatMapSingle(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
        return flatMapSingle(interfaceC39440o, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final InterfaceC34340b forEachWhile(InterfaceC39443r<? super T> interfaceC39443r) {
        return forEachWhile(interfaceC39443r, Functions.f129860f, Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <K> AbstractC34882z<AbstractC40441b<K, T>> groupBy(InterfaceC39440o<? super T, ? extends K> interfaceC39440o) {
        return (AbstractC34882z<AbstractC40441b<K, T>>) groupBy(interfaceC39440o, Functions.m138130k(), false, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> mergeWith(InterfaceC34344e0<? extends T> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "other is null");
        return merge(this, interfaceC34344e0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> observeOn(AbstractC34354h0 abstractC34354h0) {
        return observeOn(abstractC34354h0, false, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> onErrorResumeNext(InterfaceC39440o<? super Throwable, ? extends InterfaceC34344e0<? extends T>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "resumeFunction is null");
        return C41128a.m166343R(new C34657b1(this, interfaceC39440o, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC40440a<T> publish() {
        return ObservablePublish.m138323r(this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> reduce(InterfaceC39428c<T, T, T> interfaceC39428c) {
        C34394a.m138170g(interfaceC39428c, "reducer is null");
        return C41128a.m166342Q(new C34666e1(this, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> repeat() {
        return repeat(Long.MAX_VALUE);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC40440a<T> replay() {
        return ObservableReplay.m138337v(this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> retry() {
        return retry(Long.MAX_VALUE, Functions.m138122c());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<T> sample(long j11, TimeUnit timeUnit) {
        return sample(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> scan(InterfaceC39428c<T, T, T> interfaceC39428c) {
        C34394a.m138170g(interfaceC39428c, "accumulator is null");
        return C41128a.m166343R(new C34675h1(this, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> skip(long j11) {
        return j11 <= 0 ? C41128a.m166343R(this) : C41128a.m166343R(new C34690m1(this, j11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> skipLast(int i11) {
        if (i11 >= 0) {
            return i11 == 0 ? C41128a.m166343R(this) : C41128a.m166343R(new ObservableSkipLast(this, i11));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> sorted() {
        return toList().m138107v1().map(Functions.m138134o(Functions.m138135p())).flatMapIterable(Functions.m138130k());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> startWith(Iterable<? extends T> iterable) {
        return concatArray(fromIterable(iterable), this);
    }

    @InterfaceC38911g("none")
    public final InterfaceC34340b subscribe() {
        return subscribe(Functions.m138127h(), Functions.f129860f, Functions.f129857c, Functions.m138127h());
    }

    public abstract void subscribeActual(InterfaceC34352g0<? super T> interfaceC34352g0);

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> switchMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o) {
        return switchMap(interfaceC39440o, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> switchMapDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o) {
        return switchMapDelayError(interfaceC39440o, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> take(long j11) {
        if (j11 >= 0) {
            return C41128a.m166343R(new C34702q1(this, j11));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> takeLast(int i11) {
        if (i11 >= 0) {
            return i11 == 0 ? C41128a.m166343R(new C34704r0(this)) : i11 == 1 ? C41128a.m166343R(new C34705r1(this)) : C41128a.m166343R(new ObservableTakeLast(this, i11));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U> AbstractC34882z<T> takeUntil(InterfaceC34344e0<U> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "other is null");
        return C41128a.m166343R(new ObservableTakeUntil(this, interfaceC34344e0));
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
    public final AbstractC34882z<T> throttleFirst(long j11, TimeUnit timeUnit) {
        return throttleFirst(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<T> throttleLast(long j11, TimeUnit timeUnit) {
        return sample(j11, timeUnit);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<T> throttleLatest(long j11, TimeUnit timeUnit) {
        return throttleLatest(j11, timeUnit, C34864b.m138666a(), false);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<T> throttleWithTimeout(long j11, TimeUnit timeUnit) {
        return debounce(j11, timeUnit);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<C34866d<T>> timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <V> AbstractC34882z<T> timeout(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<V>> interfaceC39440o) {
        return m138809e(null, interfaceC39440o, null);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<C34866d<T>> timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<List<T>> toList() {
        return toList(16);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <K> AbstractC34356i0<Map<K, T>> toMap(InterfaceC39440o<? super T, ? extends K> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "keySelector is null");
        return (AbstractC34356i0<Map<K, T>>) collect(HashMapSupplier.asCallable(), Functions.m138117F(interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <K> AbstractC34356i0<Map<K, Collection<T>>> toMultimap(InterfaceC39440o<? super T, ? extends K> interfaceC39440o) {
        return (AbstractC34356i0<Map<K, Collection<T>>>) toMultimap(interfaceC39440o, Functions.m138130k(), HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<List<T>> toSortedList() {
        return toSortedList(Functions.m138136q());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<AbstractC34882z<T>> window(long j11) {
        return window(j11, j11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U, R> AbstractC34882z<R> withLatestFrom(InterfaceC34344e0<? extends U> interfaceC34344e0, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
        C34394a.m138170g(interfaceC34344e0, "other is null");
        C34394a.m138170g(interfaceC39428c, "combiner is null");
        return C41128a.m166343R(new ObservableWithLatestFrom(this, interfaceC39428c, interfaceC34344e0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U, R> AbstractC34882z<R> zipWith(Iterable<U> iterable, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
        C34394a.m138170g(iterable, "other is null");
        C34394a.m138170g(interfaceC39428c, "zipper is null");
        return C41128a.m166343R(new C34729z1(this, iterable, interfaceC39428c));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.z$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f132268a;

        static {
            int[] iArr = new int[BackpressureStrategy.values().length];
            f132268a = iArr;
            try {
                iArr[BackpressureStrategy.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f132268a[BackpressureStrategy.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f132268a[BackpressureStrategy.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f132268a[BackpressureStrategy.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> amb(Iterable<? extends InterfaceC34344e0<? extends T>> iterable) {
        C34394a.m138170g(iterable, "sources is null");
        return C41128a.m166343R(new ObservableAmb(null, iterable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> ambArray(InterfaceC34344e0<? extends T>... interfaceC34344e0Arr) {
        C34394a.m138170g(interfaceC34344e0Arr, "sources is null");
        int length = interfaceC34344e0Arr.length;
        return length == 0 ? empty() : length == 1 ? wrap(interfaceC34344e0Arr[0]) : C41128a.m166343R(new ObservableAmb(interfaceC34344e0Arr, null));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T, R> AbstractC34882z<R> combineLatest(Iterable<? extends InterfaceC34344e0<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        return combineLatest(iterable, interfaceC39440o, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T, R> AbstractC34882z<R> combineLatestDelayError(InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11, InterfaceC34344e0<? extends T>... interfaceC34344e0Arr) {
        return combineLatestDelayError(interfaceC34344e0Arr, interfaceC39440o, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> concatArrayEager(int i11, int i12, InterfaceC34344e0<? extends T>... interfaceC34344e0Arr) {
        return fromArray(interfaceC34344e0Arr).concatMapEagerDelayError(Functions.m138130k(), i11, i12, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> concatArrayEagerDelayError(int i11, int i12, InterfaceC34344e0<? extends T>... interfaceC34344e0Arr) {
        return fromArray(interfaceC34344e0Arr).concatMapEagerDelayError(Functions.m138130k(), i11, i12, true);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> concatEager(InterfaceC34344e0<? extends InterfaceC34344e0<? extends T>> interfaceC34344e0, int i11, int i12) {
        return wrap(interfaceC34344e0).concatMapEager(Functions.m138130k(), i11, i12);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> create(InterfaceC34336c0<T> interfaceC34336c0) {
        C34394a.m138170g(interfaceC34336c0, "source is null");
        return C41128a.m166343R(new ObservableCreate(interfaceC34336c0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> defer(Callable<? extends InterfaceC34344e0<? extends T>> callable) {
        C34394a.m138170g(callable, "supplier is null");
        return C41128a.m166343R(new C34706s(callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> empty() {
        return C41128a.m166343R(C34668f0.INSTANCE);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> fromArray(T... tArr) {
        C34394a.m138170g(tArr, "items is null");
        return tArr.length == 0 ? empty() : tArr.length == 1 ? just(tArr[0]) : C41128a.m166343R(new C34680j0(tArr));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> fromCallable(Callable<? extends T> callable) {
        C34394a.m138170g(callable, "supplier is null");
        return C41128a.m166343R(new CallableC34683k0(callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> fromIterable(Iterable<? extends T> iterable) {
        C34394a.m138170g(iterable, "source is null");
        return C41128a.m166343R(new C34689m0(iterable));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> fromPublisher(Publisher<? extends T> publisher) {
        C34394a.m138170g(publisher, "publisher is null");
        return C41128a.m166343R(new C34692n0(publisher));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    public static AbstractC34882z<Long> interval(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166343R(new ObservableInterval(Math.max(0L, j11), Math.max(0L, j12), timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    public static AbstractC34882z<Long> intervalRange(long j11, long j12, long j13, long j14, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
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
        return C41128a.m166343R(new ObservableIntervalRange(j11, j15, Math.max(0L, j13), Math.max(0L, j14), timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> merge(Iterable<? extends InterfaceC34344e0<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(Functions.m138130k());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> mergeArray(InterfaceC34344e0<? extends T>... interfaceC34344e0Arr) {
        return fromArray(interfaceC34344e0Arr).flatMap(Functions.m138130k(), interfaceC34344e0Arr.length);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> mergeArrayDelayError(InterfaceC34344e0<? extends T>... interfaceC34344e0Arr) {
        return fromArray(interfaceC34344e0Arr).flatMap(Functions.m138130k(), true, interfaceC34344e0Arr.length);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> mergeDelayError(Iterable<? extends InterfaceC34344e0<? extends T>> iterable, int i11, int i12) {
        return fromIterable(iterable).flatMap(Functions.m138130k(), true, i11, i12);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> never() {
        return C41128a.m166343R(C34654a1.f131231a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static AbstractC34882z<Integer> range(int i11, int i12) {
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
            return C41128a.m166343R(new ObservableRange(i11, i12));
        }
        throw new IllegalArgumentException("Integer overflow");
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static AbstractC34882z<Long> rangeLong(long j11, long j12) {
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
            return C41128a.m166343R(new ObservableRangeLong(j11, j12));
        }
        throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34356i0<Boolean> sequenceEqual(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02, InterfaceC39429d<? super T, ? super T> interfaceC39429d) {
        return sequenceEqual(interfaceC34344e0, interfaceC34344e02, interfaceC39429d, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> switchOnNextDelayError(InterfaceC34344e0<? extends InterfaceC34344e0<? extends T>> interfaceC34344e0, int i11) {
        C34394a.m138170g(interfaceC34344e0, "sources is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166343R(new ObservableSwitchMap(interfaceC34344e0, Functions.m138130k(), i11, true));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public static AbstractC34882z<Long> timer(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166343R(new ObservableTimer(Math.max(j11, 0L), timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> unsafeCreate(InterfaceC34344e0<T> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "onSubscribe is null");
        if (interfaceC34344e0 instanceof AbstractC34882z) {
            throw new IllegalArgumentException("unsafeCreate(Observable) should be upgraded");
        }
        return C41128a.m166343R(new C34695o0(interfaceC34344e0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T, D> AbstractC34882z<T> using(Callable<? extends D> callable, InterfaceC39440o<? super D, ? extends InterfaceC34344e0<? extends T>> interfaceC39440o, InterfaceC39432g<? super D> interfaceC39432g, boolean z11) {
        C34394a.m138170g(callable, "resourceSupplier is null");
        C34394a.m138170g(interfaceC39440o, "sourceSupplier is null");
        C34394a.m138170g(interfaceC39432g, "disposer is null");
        return C41128a.m166343R(new ObservableUsing(callable, interfaceC39440o, interfaceC39432g, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> wrap(InterfaceC34344e0<T> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "source is null");
        return interfaceC34344e0 instanceof AbstractC34882z ? C41128a.m166343R((AbstractC34882z) interfaceC34344e0) : C41128a.m166343R(new C34695o0(interfaceC34344e0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T, R> AbstractC34882z<R> zipIterable(Iterable<? extends InterfaceC34344e0<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, boolean z11, int i11) {
        C34394a.m138170g(interfaceC39440o, "zipper is null");
        C34394a.m138170g(iterable, "sources is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166343R(new ObservableZip(null, iterable, interfaceC39440o, i11, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<Boolean> all(InterfaceC39443r<? super T> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "predicate is null");
        return C41128a.m166344S(new C34667f(this, interfaceC39443r));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> ambWith(InterfaceC34344e0<? extends T> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "other is null");
        return ambArray(this, interfaceC34344e0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<Boolean> any(InterfaceC39443r<? super T> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "predicate is null");
        return C41128a.m166344S(new C34673h(this, interfaceC39443r));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: as */
    public final <R> R m138806as(@InterfaceC38909e InterfaceC34330a0<T, ? extends R> interfaceC34330a0) {
        return (R) ((InterfaceC34330a0) C34394a.m138170g(interfaceC34330a0, "converter is null")).m137933a(this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final Iterable<T> blockingIterable(int i11) {
        C34394a.m138171h(i11, "bufferSize");
        return new BlockingObservableIterable(this, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final Iterable<T> blockingLatest() {
        return new C34655b(this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final Iterable<T> blockingMostRecent(T t11) {
        return new C34658c(this, t11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final Iterable<T> blockingNext() {
        return new C34661d(this);
    }

    @InterfaceC38911g("none")
    public final void blockingSubscribe(InterfaceC39432g<? super T> interfaceC39432g) {
        C34679j.m138352c(this, interfaceC39432g, Functions.f129860f, Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<List<T>> buffer(int i11, int i12) {
        return (AbstractC34882z<List<T>>) buffer(i11, i12, ArrayListSupplier.asCallable());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: c */
    public final AbstractC34882z<T> m138807c(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a, InterfaceC39426a interfaceC39426a2) {
        C34394a.m138170g(interfaceC39432g, "onNext is null");
        C34394a.m138170g(interfaceC39432g2, "onError is null");
        C34394a.m138170g(interfaceC39426a, "onComplete is null");
        C34394a.m138170g(interfaceC39426a2, "onAfterTerminate is null");
        return C41128a.m166343R(new C34653a0(this, interfaceC39432g, interfaceC39432g2, interfaceC39426a, interfaceC39426a2));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> cache() {
        return cacheWithInitialCapacity(16);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> cacheWithInitialCapacity(int i11) {
        C34394a.m138171h(i11, "initialCapacity");
        return C41128a.m166343R(new ObservableCache(this, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U> AbstractC34882z<U> cast(Class<U> cls) {
        C34394a.m138170g(cls, "clazz is null");
        return (AbstractC34882z<U>) map(Functions.m138124e(cls));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U> AbstractC34356i0<U> collect(Callable<? extends U> callable, InterfaceC39427b<? super U, ? super T> interfaceC39427b) {
        C34394a.m138170g(callable, "initialValueSupplier is null");
        C34394a.m138170g(interfaceC39427b, "collector is null");
        return C41128a.m166344S(new C34694o(this, callable, interfaceC39427b));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U> AbstractC34356i0<U> collectInto(U u11, InterfaceC39427b<? super U, ? super T> interfaceC39427b) {
        C34394a.m138170g(u11, "initialValue is null");
        return collect(Functions.m138132m(u11), interfaceC39427b);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> compose(InterfaceC34350f0<? super T, ? extends R> interfaceC34350f0) {
        return wrap(((InterfaceC34350f0) C34394a.m138170g(interfaceC34350f0, "composer is null")).mo137960a(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        if (!(this instanceof InterfaceCallableC40189m)) {
            return C41128a.m166343R(new ObservableConcatMap(this, interfaceC39440o, i11, ErrorMode.IMMEDIATE));
        }
        Object objCall = ((InterfaceCallableC40189m) this).call();
        return objCall == null ? empty() : ObservableScalarXMap.m138341a(objCall, interfaceC39440o);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34329a concatMapCompletable(InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "capacityHint");
        return C41128a.m166340O(new ObservableConcatMapCompletable(this, interfaceC39440o, ErrorMode.IMMEDIATE, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34329a concatMapCompletableDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, boolean z11) {
        return concatMapCompletableDelayError(interfaceC39440o, z11, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, int i11, boolean z11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        if (!(this instanceof InterfaceCallableC40189m)) {
            return C41128a.m166343R(new ObservableConcatMap(this, interfaceC39440o, i11, z11 ? ErrorMode.END : ErrorMode.BOUNDARY));
        }
        Object objCall = ((InterfaceCallableC40189m) this).call();
        return objCall == null ? empty() : ObservableScalarXMap.m138341a(objCall, interfaceC39440o);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapEager(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, int i11, int i12) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "maxConcurrency");
        C34394a.m138171h(i12, "prefetch");
        return C41128a.m166343R(new ObservableConcatMapEager(this, interfaceC39440o, ErrorMode.IMMEDIATE, i11, i12));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapEagerDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, int i11, int i12, boolean z11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "maxConcurrency");
        C34394a.m138171h(i12, "prefetch");
        return C41128a.m166343R(new ObservableConcatMapEager(this, interfaceC39440o, z11 ? ErrorMode.END : ErrorMode.BOUNDARY, i11, i12));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapMaybe(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166343R(new ObservableConcatMapMaybe(this, interfaceC39440o, ErrorMode.IMMEDIATE, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapMaybeDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o, boolean z11) {
        return concatMapMaybeDelayError(interfaceC39440o, z11, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapSingle(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166343R(new ObservableConcatMapSingle(this, interfaceC39440o, ErrorMode.IMMEDIATE, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapSingleDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o, boolean z11) {
        return concatMapSingleDelayError(interfaceC39440o, z11, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<Boolean> contains(Object obj) {
        C34394a.m138170g(obj, "element is null");
        return any(Functions.m138128i(obj));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<Long> count() {
        return C41128a.m166344S(new C34700q(this));
    }

    /* renamed from: d */
    public final AbstractC34882z<T> m138808d(long j11, TimeUnit timeUnit, InterfaceC34344e0<? extends T> interfaceC34344e0, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "timeUnit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166343R(new ObservableTimeoutTimed(this, j11, timeUnit, abstractC34354h0, interfaceC34344e0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> defaultIfEmpty(T t11) {
        C34394a.m138170g(t11, "defaultItem is null");
        return switchIfEmpty(just(t11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38908d
    public final <R> AbstractC34882z<R> dematerialize(InterfaceC39440o<? super T, C34881y<R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        return C41128a.m166343R(new C34715v(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <K> AbstractC34882z<T> distinct(InterfaceC39440o<? super T, K> interfaceC39440o) {
        return distinct(interfaceC39440o, Functions.m138126g());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <K> AbstractC34882z<T> distinctUntilChanged(InterfaceC39440o<? super T, K> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "keySelector is null");
        return C41128a.m166343R(new C34724y(this, interfaceC39440o, C34394a.m138167d()));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> doAfterNext(InterfaceC39432g<? super T> interfaceC39432g) {
        C34394a.m138170g(interfaceC39432g, "onAfterNext is null");
        return C41128a.m166343R(new C34727z(this, interfaceC39432g));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> doAfterTerminate(InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39426a, "onFinally is null");
        return m138807c(Functions.m138127h(), Functions.m138127h(), Functions.f129857c, interfaceC39426a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> doFinally(InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39426a, "onFinally is null");
        return C41128a.m166343R(new ObservableDoFinally(this, interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> doOnLifecycle(InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g, InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39432g, "onSubscribe is null");
        C34394a.m138170g(interfaceC39426a, "onDispose is null");
        return C41128a.m166343R(new C34656b0(this, interfaceC39432g, interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> doOnSubscribe(InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
        return doOnLifecycle(interfaceC39432g, Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> doOnTerminate(InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39426a, "onTerminate is null");
        return m138807c(Functions.m138127h(), Functions.m138120a(interfaceC39426a), interfaceC39426a, Functions.f129857c);
    }

    /* renamed from: e */
    public final <U, V> AbstractC34882z<T> m138809e(InterfaceC34344e0<U> interfaceC34344e0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<V>> interfaceC39440o, InterfaceC34344e0<? extends T> interfaceC34344e02) {
        C34394a.m138170g(interfaceC39440o, "itemTimeoutIndicator is null");
        return C41128a.m166343R(new ObservableTimeout(this, interfaceC34344e0, interfaceC39440o, interfaceC34344e02));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<T> elementAtOrError(long j11) {
        if (j11 >= 0) {
            return C41128a.m166344S(new C34665e0(this, j11, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> filter(InterfaceC39443r<? super T> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "predicate is null");
        return C41128a.m166343R(new C34674h0(this, interfaceC39443r));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<T> first(T t11) {
        return elementAt(0L, t11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> firstElement() {
        return elementAt(0L);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<T> firstOrError() {
        return elementAtOrError(0L);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> flatMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, boolean z11) {
        return flatMap(interfaceC39440o, z11, Integer.MAX_VALUE);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34329a flatMapCompletable(InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, boolean z11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166340O(new ObservableFlatMapCompletableCompletable(this, interfaceC39440o, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> flatMapMaybe(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o, boolean z11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166343R(new ObservableFlatMapMaybe(this, interfaceC39440o, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> flatMapSingle(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o, boolean z11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166343R(new ObservableFlatMapSingle(this, interfaceC39440o, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final InterfaceC34340b forEachWhile(InterfaceC39443r<? super T> interfaceC39443r, InterfaceC39432g<? super Throwable> interfaceC39432g) {
        return forEachWhile(interfaceC39443r, interfaceC39432g, Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <K> AbstractC34882z<AbstractC40441b<K, T>> groupBy(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, boolean z11) {
        return (AbstractC34882z<AbstractC40441b<K, T>>) groupBy(interfaceC39440o, Functions.m138130k(), z11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <TRight, TLeftEnd, TRightEnd, R> AbstractC34882z<R> groupJoin(InterfaceC34344e0<? extends TRight> interfaceC34344e0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<TLeftEnd>> interfaceC39440o, InterfaceC39440o<? super TRight, ? extends InterfaceC34344e0<TRightEnd>> interfaceC39440o2, InterfaceC39428c<? super T, ? super AbstractC34882z<TRight>, ? extends R> interfaceC39428c) {
        C34394a.m138170g(interfaceC34344e0, "other is null");
        C34394a.m138170g(interfaceC39440o, "leftEnd is null");
        C34394a.m138170g(interfaceC39440o2, "rightEnd is null");
        C34394a.m138170g(interfaceC39428c, "resultSelector is null");
        return C41128a.m166343R(new ObservableGroupJoin(this, interfaceC34344e0, interfaceC39440o, interfaceC39440o2, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> hide() {
        return C41128a.m166343R(new C34701q0(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34329a ignoreElements() {
        return C41128a.m166340O(new C34707s0(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <TRight, TLeftEnd, TRightEnd, R> AbstractC34882z<R> join(InterfaceC34344e0<? extends TRight> interfaceC34344e0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<TLeftEnd>> interfaceC39440o, InterfaceC39440o<? super TRight, ? extends InterfaceC34344e0<TRightEnd>> interfaceC39440o2, InterfaceC39428c<? super T, ? super TRight, ? extends R> interfaceC39428c) {
        C34394a.m138170g(interfaceC34344e0, "other is null");
        C34394a.m138170g(interfaceC39440o, "leftEnd is null");
        C34394a.m138170g(interfaceC39440o2, "rightEnd is null");
        C34394a.m138170g(interfaceC39428c, "resultSelector is null");
        return C41128a.m166343R(new ObservableJoin(this, interfaceC34344e0, interfaceC39440o, interfaceC39440o2, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<T> last(T t11) {
        C34394a.m138170g(t11, "defaultItem is null");
        return C41128a.m166344S(new C34716v0(this, t11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> lastElement() {
        return C41128a.m166342Q(new C34713u0(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<T> lastOrError() {
        return C41128a.m166344S(new C34716v0(this, null));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> lift(InterfaceC34338d0<? extends R, ? super T> interfaceC34338d0) {
        C34394a.m138170g(interfaceC34338d0, "lifter is null");
        return C41128a.m166343R(new C34719w0(this, interfaceC34338d0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> map(InterfaceC39440o<? super T, ? extends R> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166343R(new C34722x0(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<C34881y<T>> materialize() {
        return C41128a.m166343R(new C34728z0(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> observeOn(AbstractC34354h0 abstractC34354h0, boolean z11) {
        return observeOn(abstractC34354h0, z11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U> AbstractC34882z<U> ofType(Class<U> cls) {
        C34394a.m138170g(cls, "clazz is null");
        return filter(Functions.m138131l(cls)).cast(cls);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> onErrorReturn(InterfaceC39440o<? super Throwable, ? extends T> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "valueSupplier is null");
        return C41128a.m166343R(new C34660c1(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> onErrorReturnItem(T t11) {
        C34394a.m138170g(t11, "item is null");
        return onErrorReturn(Functions.m138133n(t11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> onExceptionResumeNext(InterfaceC34344e0<? extends T> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "next is null");
        return C41128a.m166343R(new C34657b1(this, Functions.m138133n(interfaceC34344e0), true));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> onTerminateDetach() {
        return C41128a.m166343R(new C34718w(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> publish(InterfaceC39440o<? super AbstractC34882z<T>, ? extends InterfaceC34344e0<R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        return C41128a.m166343R(new ObservablePublishSelector(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34356i0<R> reduceWith(Callable<R> callable, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        C34394a.m138170g(callable, "seedSupplier is null");
        C34394a.m138170g(interfaceC39428c, "reducer is null");
        return C41128a.m166344S(new C34672g1(this, callable, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> repeat(long j11) {
        if (j11 >= 0) {
            return j11 == 0 ? empty() : C41128a.m166343R(new ObservableRepeat(this, j11));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> repeatUntil(InterfaceC39430e interfaceC39430e) {
        C34394a.m138170g(interfaceC39430e, "stop is null");
        return C41128a.m166343R(new ObservableRepeatUntil(this, interfaceC39430e));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> repeatWhen(InterfaceC39440o<? super AbstractC34882z<Object>, ? extends InterfaceC34344e0<?>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "handler is null");
        return C41128a.m166343R(new ObservableRepeatWhen(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> replay(InterfaceC39440o<? super AbstractC34882z<T>, ? extends InterfaceC34344e0<R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        return ObservableReplay.m138338w(ObservableInternalHelper.m138307g(this), interfaceC39440o);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> retry(InterfaceC39429d<? super Integer, ? super Throwable> interfaceC39429d) {
        C34394a.m138170g(interfaceC39429d, "predicate is null");
        return C41128a.m166343R(new ObservableRetryBiPredicate(this, interfaceC39429d));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> retryUntil(InterfaceC39430e interfaceC39430e) {
        C34394a.m138170g(interfaceC39430e, "stop is null");
        return retry(Long.MAX_VALUE, Functions.m138141v(interfaceC39430e));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> retryWhen(InterfaceC39440o<? super AbstractC34882z<Throwable>, ? extends InterfaceC34344e0<?>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "handler is null");
        return C41128a.m166343R(new ObservableRetryWhen(this, interfaceC39440o));
    }

    @InterfaceC38911g("none")
    public final void safeSubscribe(InterfaceC34352g0<? super T> interfaceC34352g0) {
        C34394a.m138170g(interfaceC34352g0, "observer is null");
        if (interfaceC34352g0 instanceof C34850k) {
            subscribe(interfaceC34352g0);
        } else {
            subscribe(new C34850k(interfaceC34352g0));
        }
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<T> sample(long j11, TimeUnit timeUnit, boolean z11) {
        return sample(j11, timeUnit, C34864b.m138666a(), z11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> scanWith(Callable<R> callable, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        C34394a.m138170g(callable, "seedSupplier is null");
        C34394a.m138170g(interfaceC39428c, "accumulator is null");
        return C41128a.m166343R(new C34678i1(this, callable, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> serialize() {
        return C41128a.m166343R(new C34681j1(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<T> single(T t11) {
        C34394a.m138170g(t11, "defaultItem is null");
        return C41128a.m166344S(new C34687l1(this, t11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34860q<T> singleElement() {
        return C41128a.m166342Q(new C34684k1(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<T> singleOrError() {
        return C41128a.m166344S(new C34687l1(this, null));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U> AbstractC34882z<T> skipUntil(InterfaceC34344e0<U> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "other is null");
        return C41128a.m166343R(new C34693n1(this, interfaceC34344e0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> skipWhile(InterfaceC39443r<? super T> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "predicate is null");
        return C41128a.m166343R(new C34696o1(this, interfaceC39443r));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> sorted(Comparator<? super T> comparator) {
        C34394a.m138170g(comparator, "sortFunction is null");
        return toList().m138107v1().map(Functions.m138134o(comparator)).flatMapIterable(Functions.m138130k());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> startWith(InterfaceC34344e0<? extends T> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "other is null");
        return concatArray(interfaceC34344e0, this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final InterfaceC34340b subscribe(InterfaceC39432g<? super T> interfaceC39432g) {
        return subscribe(interfaceC39432g, Functions.f129860f, Functions.f129857c, Functions.m138127h());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> subscribeOn(AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166343R(new ObservableSubscribeOn(this, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> switchIfEmpty(InterfaceC34344e0<? extends T> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "other is null");
        return C41128a.m166343R(new C34699p1(this, interfaceC34344e0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> switchMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "bufferSize");
        if (!(this instanceof InterfaceCallableC40189m)) {
            return C41128a.m166343R(new ObservableSwitchMap(this, interfaceC39440o, i11, false));
        }
        Object objCall = ((InterfaceCallableC40189m) this).call();
        return objCall == null ? empty() : ObservableScalarXMap.m138341a(objCall, interfaceC39440o);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34329a switchMapCompletable(@InterfaceC38909e InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166340O(new ObservableSwitchMapCompletable(this, interfaceC39440o, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34329a switchMapCompletableDelayError(@InterfaceC38909e InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166340O(new ObservableSwitchMapCompletable(this, interfaceC39440o, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> switchMapDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "bufferSize");
        if (!(this instanceof InterfaceCallableC40189m)) {
            return C41128a.m166343R(new ObservableSwitchMap(this, interfaceC39440o, i11, true));
        }
        Object objCall = ((InterfaceCallableC40189m) this).call();
        return objCall == null ? empty() : ObservableScalarXMap.m138341a(objCall, interfaceC39440o);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> switchMapMaybe(@InterfaceC38909e InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166343R(new ObservableSwitchMapMaybe(this, interfaceC39440o, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> switchMapMaybeDelayError(@InterfaceC38909e InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166343R(new ObservableSwitchMapMaybe(this, interfaceC39440o, true));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <R> AbstractC34882z<R> switchMapSingle(@InterfaceC38909e InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166343R(new ObservableSwitchMapSingle(this, interfaceC39440o, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public final <R> AbstractC34882z<R> switchMapSingleDelayError(@InterfaceC38909e InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        return C41128a.m166343R(new ObservableSwitchMapSingle(this, interfaceC39440o, true));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> takeWhile(InterfaceC39443r<? super T> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "predicate is null");
        return C41128a.m166343R(new C34711t1(this, interfaceC39443r));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> throttleFirst(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166343R(new ObservableThrottleFirstTimed(this, j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> throttleLast(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return sample(j11, timeUnit, abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<T> throttleLatest(long j11, TimeUnit timeUnit, boolean z11) {
        return throttleLatest(j11, timeUnit, C34864b.m138666a(), z11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> throttleWithTimeout(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return debounce(j11, timeUnit, abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<C34866d<T>> timeInterval(AbstractC34354h0 abstractC34354h0) {
        return timeInterval(TimeUnit.MILLISECONDS, abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <V> AbstractC34882z<T> timeout(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<V>> interfaceC39440o, InterfaceC34344e0<? extends T> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "other is null");
        return m138809e(null, interfaceC39440o, interfaceC34344e0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<C34866d<T>> timestamp(AbstractC34354h0 abstractC34354h0) {
        return timestamp(TimeUnit.MILLISECONDS, abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: to */
    public final <R> R m138810to(InterfaceC39440o<? super AbstractC34882z<T>, R> interfaceC39440o) {
        try {
            return (R) ((InterfaceC39440o) C34394a.m138170g(interfaceC39440o, "converter is null")).apply(this);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            throw ExceptionHelper.m138447f(th2);
        }
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.SPECIAL)
    public final AbstractC34821j<T> toFlowable(BackpressureStrategy backpressureStrategy) {
        C34507g0 c34507g0 = new C34507g0(this);
        int i11 = a.f132268a[backpressureStrategy.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? c34507g0.onBackpressureBuffer() : C41128a.m166341P(new FlowableOnBackpressureError(c34507g0)) : c34507g0 : c34507g0.onBackpressureLatest() : c34507g0.onBackpressureDrop();
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final Future<T> toFuture() {
        return (Future) subscribeWith(new FutureC34402h());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<List<T>> toList(int i11) {
        C34394a.m138171h(i11, "capacityHint");
        return C41128a.m166344S(new C34720w1(this, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<List<T>> toSortedList(Comparator<? super T> comparator) {
        C34394a.m138170g(comparator, "comparator is null");
        return (AbstractC34356i0<List<T>>) toList().m138102s0(Functions.m138134o(comparator));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> unsubscribeOn(AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166343R(new ObservableUnsubscribeOn(this, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<AbstractC34882z<T>> window(long j11, long j12) {
        return window(j11, j12, bufferSize());
    }

    public static int bufferSize() {
        return AbstractC34821j.bufferSize();
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T, R> AbstractC34882z<R> combineLatest(Iterable<? extends InterfaceC34344e0<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11) {
        C34394a.m138170g(iterable, "sources is null");
        C34394a.m138170g(interfaceC39440o, "combiner is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166343R(new ObservableCombineLatest(null, iterable, interfaceC39440o, i11 << 1, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T, R> AbstractC34882z<R> combineLatestDelayError(InterfaceC34344e0<? extends T>[] interfaceC34344e0Arr, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11) {
        C34394a.m138171h(i11, "bufferSize");
        C34394a.m138170g(interfaceC39440o, "combiner is null");
        if (interfaceC34344e0Arr.length == 0) {
            return empty();
        }
        return C41128a.m166343R(new ObservableCombineLatest(interfaceC34344e0Arr, null, interfaceC39440o, i11 << 1, true));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> concat(InterfaceC34344e0<? extends InterfaceC34344e0<? extends T>> interfaceC34344e0) {
        return concat(interfaceC34344e0, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> concatDelayError(InterfaceC34344e0<? extends InterfaceC34344e0<? extends T>> interfaceC34344e0) {
        return concatDelayError(interfaceC34344e0, bufferSize(), true);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> concatEager(Iterable<? extends InterfaceC34344e0<? extends T>> iterable) {
        return concatEager(iterable, bufferSize(), bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> error(Throwable th2) {
        C34394a.m138170g(th2, "exception is null");
        return error((Callable<? extends Throwable>) Functions.m138132m(th2));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> fromFuture(Future<? extends T> future, long j11, TimeUnit timeUnit) {
        C34394a.m138170g(future, "future is null");
        C34394a.m138170g(timeUnit, "unit is null");
        return C41128a.m166343R(new C34686l0(future, j11, timeUnit));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> just(T t11, T t12) {
        C34394a.m138170g(t11, "item1 is null");
        C34394a.m138170g(t12, "item2 is null");
        return fromArray(t11, t12);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> merge(Iterable<? extends InterfaceC34344e0<? extends T>> iterable, int i11) {
        return fromIterable(iterable).flatMap(Functions.m138130k(), i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> mergeDelayError(Iterable<? extends InterfaceC34344e0<? extends T>> iterable, int i11) {
        return fromIterable(iterable).flatMap(Functions.m138130k(), true, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34356i0<Boolean> sequenceEqual(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02, InterfaceC39429d<? super T, ? super T> interfaceC39429d, int i11) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC39429d, "isEqual is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166344S(new ObservableSequenceEqualSingle(interfaceC34344e0, interfaceC34344e02, interfaceC39429d, i11));
    }

    @InterfaceC38911g("none")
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

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final T blockingSingle(T t11) {
        return single(t11).m138087i();
    }

    @InterfaceC38911g("none")
    public final void blockingSubscribe(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2) {
        C34679j.m138352c(this, interfaceC39432g, interfaceC39432g2, Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U extends Collection<? super T>> AbstractC34882z<U> buffer(int i11, int i12, Callable<U> callable) {
        C34394a.m138171h(i11, "count");
        C34394a.m138171h(i12, FreeSpaceBox.TYPE);
        C34394a.m138170g(callable, "bufferSupplier is null");
        return C41128a.m166343R(new ObservableBuffer(this, i11, i12, callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34329a concatMapCompletableDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34351g> interfaceC39440o, boolean z11, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166340O(new ObservableConcatMapCompletable(this, interfaceC39440o, z11 ? ErrorMode.END : ErrorMode.BOUNDARY, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U> AbstractC34882z<U> concatMapIterable(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        return (AbstractC34882z<U>) concatMap(ObservableInternalHelper.m138301a(interfaceC39440o), i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapMaybeDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34879w<? extends R>> interfaceC39440o, boolean z11, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166343R(new ObservableConcatMapMaybe(this, interfaceC39440o, z11 ? ErrorMode.END : ErrorMode.BOUNDARY, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> concatMapSingleDelayError(InterfaceC39440o<? super T, ? extends InterfaceC34832o0<? extends R>> interfaceC39440o, boolean z11, int i11) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166343R(new ObservableConcatMapSingle(this, interfaceC39440o, z11 ? ErrorMode.END : ErrorMode.BOUNDARY, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> concatWith(@InterfaceC38909e InterfaceC34832o0<? extends T> interfaceC34832o0) {
        C34394a.m138170g(interfaceC34832o0, "other is null");
        return C41128a.m166343R(new ObservableConcatWithSingle(this, interfaceC34832o0));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<T> debounce(long j11, TimeUnit timeUnit) {
        return debounce(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<T> delay(long j11, TimeUnit timeUnit) {
        return delay(j11, timeUnit, C34864b.m138666a(), false);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<T> delaySubscription(long j11, TimeUnit timeUnit) {
        return delaySubscription(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <K> AbstractC34882z<T> distinct(InterfaceC39440o<? super T, K> interfaceC39440o, Callable<? extends Collection<? super K>> callable) {
        C34394a.m138170g(interfaceC39440o, "keySelector is null");
        C34394a.m138170g(callable, "collectionSupplier is null");
        return C41128a.m166343R(new C34721x(this, interfaceC39440o, callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> doOnComplete(InterfaceC39426a interfaceC39426a) {
        return m138807c(Functions.m138127h(), Functions.m138127h(), interfaceC39426a, Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> doOnDispose(InterfaceC39426a interfaceC39426a) {
        return doOnLifecycle(Functions.m138127h(), interfaceC39426a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> doOnError(InterfaceC39432g<? super Throwable> interfaceC39432g) {
        InterfaceC39432g<? super T> interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39426a interfaceC39426a = Functions.f129857c;
        return m138807c(interfaceC39432gM138127h, interfaceC39432g, interfaceC39426a, interfaceC39426a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> doOnNext(InterfaceC39432g<? super T> interfaceC39432g) {
        InterfaceC39432g<? super Throwable> interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39426a interfaceC39426a = Functions.f129857c;
        return m138807c(interfaceC39432g, interfaceC39432gM138127h, interfaceC39426a, interfaceC39426a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<T> elementAt(long j11, T t11) {
        if (j11 >= 0) {
            C34394a.m138170g(t11, "defaultItem is null");
            return C41128a.m166344S(new C34665e0(this, j11, t11));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> flatMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, boolean z11, int i11) {
        return flatMap(interfaceC39440o, z11, i11, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U, V> AbstractC34882z<V> flatMapIterable(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends V> interfaceC39428c) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138170g(interfaceC39428c, "resultSelector is null");
        return (AbstractC34882z<V>) flatMap(ObservableInternalHelper.m138301a(interfaceC39440o), interfaceC39428c, false, bufferSize(), bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final InterfaceC34340b forEach(InterfaceC39432g<? super T> interfaceC39432g) {
        return subscribe(interfaceC39432g);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final InterfaceC34340b forEachWhile(InterfaceC39443r<? super T> interfaceC39443r, InterfaceC39432g<? super Throwable> interfaceC39432g, InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39443r, "onNext is null");
        C34394a.m138170g(interfaceC39432g, "onError is null");
        C34394a.m138170g(interfaceC39426a, "onComplete is null");
        ForEachWhileObserver forEachWhileObserver = new ForEachWhileObserver(interfaceC39443r, interfaceC39432g, interfaceC39426a);
        subscribe(forEachWhileObserver);
        return forEachWhileObserver;
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <K, V> AbstractC34882z<AbstractC40441b<K, V>> groupBy(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2) {
        return groupBy(interfaceC39440o, interfaceC39440o2, false, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<Boolean> isEmpty() {
        return all(Functions.m138121b());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> mergeWith(@InterfaceC38909e InterfaceC34832o0<? extends T> interfaceC34832o0) {
        C34394a.m138170g(interfaceC34832o0, "other is null");
        return C41128a.m166343R(new ObservableMergeWithSingle(this, interfaceC34832o0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> observeOn(AbstractC34354h0 abstractC34354h0, boolean z11, int i11) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166343R(new ObservableObserveOn(this, abstractC34354h0, z11, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> onErrorResumeNext(InterfaceC34344e0<? extends T> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "next is null");
        return onErrorResumeNext(Functions.m138133n(interfaceC34344e0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34356i0<R> reduce(R r11, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        C34394a.m138170g(r11, "seed is null");
        C34394a.m138170g(interfaceC39428c, "reducer is null");
        return C41128a.m166344S(new C34669f1(this, r11, interfaceC39428c));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> sample(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166343R(new ObservableSampleTimed(this, j11, timeUnit, abstractC34354h0, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> scan(R r11, InterfaceC39428c<R, ? super T, R> interfaceC39428c) {
        C34394a.m138170g(r11, "initialValue is null");
        return scanWith(Functions.m138132m(r11), interfaceC39428c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> share() {
        return publish().m164377l();
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<T> skip(long j11, TimeUnit timeUnit) {
        return skipUntil(timer(j11, timeUnit));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> startWithArray(T... tArr) {
        AbstractC34882z abstractC34882zFromArray = fromArray(tArr);
        if (abstractC34882zFromArray == empty()) {
            return C41128a.m166343R(this);
        }
        return concatArray(abstractC34882zFromArray, this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final InterfaceC34340b subscribe(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2) {
        return subscribe(interfaceC39432g, interfaceC39432g2, Functions.f129857c, Functions.m138127h());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <E extends InterfaceC34352g0<? super T>> E subscribeWith(E e11) {
        subscribe(e11);
        return e11;
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> take(long j11, TimeUnit timeUnit) {
        return takeUntil(timer(j11, timeUnit));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> takeUntil(InterfaceC39443r<? super T> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "stopPredicate is null");
        return C41128a.m166343R(new C34708s1(this, interfaceC39443r));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final TestObserver<T> test(boolean z11) {
        TestObserver<T> testObserver = new TestObserver<>();
        if (z11) {
            testObserver.dispose();
        }
        subscribe(testObserver);
        return testObserver;
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> throttleLatest(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return throttleLatest(j11, timeUnit, abstractC34354h0, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<C34866d<T>> timeInterval(TimeUnit timeUnit) {
        return timeInterval(timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<C34866d<T>> timestamp(TimeUnit timeUnit) {
        return timestamp(timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <K, V> AbstractC34356i0<Map<K, V>> toMap(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2) {
        C34394a.m138170g(interfaceC39440o, "keySelector is null");
        C34394a.m138170g(interfaceC39440o2, "valueSelector is null");
        return (AbstractC34356i0<Map<K, V>>) collect(HashMapSupplier.asCallable(), Functions.m138118G(interfaceC39440o, interfaceC39440o2));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<AbstractC34882z<T>> window(long j11, long j12, int i11) {
        C34394a.m138172i(j11, "count");
        C34394a.m138172i(j12, FreeSpaceBox.TYPE);
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166343R(new ObservableWindow(this, j11, j12, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> concat(InterfaceC34344e0<? extends InterfaceC34344e0<? extends T>> interfaceC34344e0, int i11) {
        C34394a.m138170g(interfaceC34344e0, "sources is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166343R(new ObservableConcatMap(interfaceC34344e0, Functions.m138130k(), i11, ErrorMode.IMMEDIATE));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> concatDelayError(InterfaceC34344e0<? extends InterfaceC34344e0<? extends T>> interfaceC34344e0, int i11, boolean z11) {
        C34394a.m138170g(interfaceC34344e0, "sources is null");
        C34394a.m138171h(i11, "prefetch is null");
        return C41128a.m166343R(new ObservableConcatMap(interfaceC34344e0, Functions.m138130k(), i11, z11 ? ErrorMode.END : ErrorMode.BOUNDARY));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> concatEager(Iterable<? extends InterfaceC34344e0<? extends T>> iterable, int i11, int i12) {
        return fromIterable(iterable).concatMapEagerDelayError(Functions.m138130k(), i11, i12, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> merge(InterfaceC34344e0<? extends InterfaceC34344e0<? extends T>> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "sources is null");
        return C41128a.m166343R(new ObservableFlatMap(interfaceC34344e0, Functions.m138130k(), false, Integer.MAX_VALUE, bufferSize()));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> mergeDelayError(InterfaceC34344e0<? extends InterfaceC34344e0<? extends T>> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "sources is null");
        return C41128a.m166343R(new ObservableFlatMap(interfaceC34344e0, Functions.m138130k(), true, Integer.MAX_VALUE, bufferSize()));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> switchOnNext(InterfaceC34344e0<? extends InterfaceC34344e0<? extends T>> interfaceC34344e0) {
        return switchOnNext(interfaceC34344e0, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T, R> AbstractC34882z<R> zip(InterfaceC34344e0<? extends InterfaceC34344e0<? extends T>> interfaceC34344e0, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "zipper is null");
        C34394a.m138170g(interfaceC34344e0, "sources is null");
        return C41128a.m166343R(new C34717v1(interfaceC34344e0, 16).flatMap(ObservableInternalHelper.m138314n(interfaceC39440o)));
    }

    @InterfaceC38911g("none")
    public final void blockingSubscribe(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a) {
        C34679j.m138352c(this, interfaceC39432g, interfaceC39432g2, interfaceC39426a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> debounce(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166343R(new ObservableDebounceTimed(this, j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<T> delay(long j11, TimeUnit timeUnit, boolean z11) {
        return delay(j11, timeUnit, C34864b.m138666a(), z11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> delaySubscription(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return delaySubscription(timer(j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> distinctUntilChanged(InterfaceC39429d<? super T, ? super T> interfaceC39429d) {
        C34394a.m138170g(interfaceC39429d, "comparer is null");
        return C41128a.m166343R(new C34724y(this, Functions.m138130k(), interfaceC39429d));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> flatMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, boolean z11, int i11, int i12) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138171h(i11, "maxConcurrency");
        C34394a.m138171h(i12, "bufferSize");
        if (this instanceof InterfaceCallableC40189m) {
            Object objCall = ((InterfaceCallableC40189m) this).call();
            if (objCall == null) {
                return empty();
            }
            return ObservableScalarXMap.m138341a(objCall, interfaceC39440o);
        }
        return C41128a.m166343R(new ObservableFlatMap(this, interfaceC39440o, z11, i11, i12));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <K, V> AbstractC34882z<AbstractC40441b<K, V>> groupBy(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, boolean z11) {
        return groupBy(interfaceC39440o, interfaceC39440o2, z11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> replay(InterfaceC39440o<? super AbstractC34882z<T>, ? extends InterfaceC34344e0<R>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        C34394a.m138171h(i11, "bufferSize");
        return ObservableReplay.m138338w(ObservableInternalHelper.m138308h(this, i11), interfaceC39440o);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> retry(long j11) {
        return retry(j11, Functions.m138122c());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> skip(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return skipUntil(timer(j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141894V)
    public final AbstractC34882z<T> skipLast(long j11, TimeUnit timeUnit) {
        return skipLast(j11, timeUnit, C34864b.m138674i(), false, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> startWith(T t11) {
        C34394a.m138170g(t11, "item is null");
        return concatArray(just(t11), this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final InterfaceC34340b subscribe(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a) {
        return subscribe(interfaceC39432g, interfaceC39432g2, interfaceC39426a, Functions.m138127h());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> take(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return takeUntil(timer(j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> throttleLatest(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166343R(new ObservableThrottleLatest(this, j11, timeUnit, abstractC34354h0, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<C34866d<T>> timeInterval(TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166343R(new C34714u1(this, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<T> timeout(long j11, TimeUnit timeUnit) {
        return m138808d(j11, timeUnit, null, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<C34866d<T>> timestamp(TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return (AbstractC34882z<C34866d<T>>) map(Functions.m138142w(timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U extends Collection<? super T>> AbstractC34356i0<U> toList(Callable<U> callable) {
        C34394a.m138170g(callable, "collectionSupplier is null");
        return C41128a.m166344S(new C34720w1(this, callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<List<T>> toSortedList(Comparator<? super T> comparator, int i11) {
        C34394a.m138170g(comparator, "comparator is null");
        return (AbstractC34356i0<List<T>>) toList(i11).m138102s0(Functions.m138134o(comparator));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <T1, T2, R> AbstractC34882z<R> withLatestFrom(InterfaceC34344e0<T1> interfaceC34344e0, InterfaceC34344e0<T2> interfaceC34344e02, InterfaceC39433h<? super T, ? super T1, ? super T2, R> interfaceC39433h) {
        C34394a.m138170g(interfaceC34344e0, "o1 is null");
        C34394a.m138170g(interfaceC34344e02, "o2 is null");
        C34394a.m138170g(interfaceC39433h, "combiner is null");
        return withLatestFrom((InterfaceC34344e0<?>[]) new InterfaceC34344e0[]{interfaceC34344e0, interfaceC34344e02}, Functions.m138144y(interfaceC39433h));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U, R> AbstractC34882z<R> zipWith(InterfaceC34344e0<? extends U> interfaceC34344e0, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
        C34394a.m138170g(interfaceC34344e0, "other is null");
        return zip(this, interfaceC34344e0, interfaceC39428c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T, S> AbstractC34882z<T> generate(Callable<S> callable, InterfaceC39427b<S, InterfaceC34355i<T>> interfaceC39427b) {
        C34394a.m138170g(interfaceC39427b, "generator is null");
        return generate(callable, ObservableInternalHelper.m138312l(interfaceC39427b), Functions.m138127h());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public static AbstractC34882z<Long> interval(long j11, TimeUnit timeUnit) {
        return interval(j11, j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final T blockingFirst(T t11) throws InterruptedException {
        C34398d c34398d = new C34398d();
        subscribe(c34398d);
        T tM138177a = c34398d.m138177a();
        return tM138177a != null ? tM138177a : t11;
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final T blockingLast(T t11) throws InterruptedException {
        C34399e c34399e = new C34399e();
        subscribe(c34399e);
        T tM138177a = c34399e.m138177a();
        return tM138177a != null ? tM138177a : t11;
    }

    @InterfaceC38911g("none")
    public final void blockingSubscribe(InterfaceC34352g0<? super T> interfaceC34352g0) {
        C34679j.m138351b(this, interfaceC34352g0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> concatWith(@InterfaceC38909e InterfaceC34879w<? extends T> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "other is null");
        return C41128a.m166343R(new ObservableConcatWithMaybe(this, interfaceC34879w));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> delay(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return delay(j11, timeUnit, abstractC34354h0, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <K, V> AbstractC34882z<AbstractC40441b<K, V>> groupBy(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, boolean z11, int i11) {
        C34394a.m138170g(interfaceC39440o, "keySelector is null");
        C34394a.m138170g(interfaceC39440o2, "valueSelector is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166343R(new ObservableGroupBy(this, interfaceC39440o, interfaceC39440o2, i11, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> mergeWith(@InterfaceC38909e InterfaceC34879w<? extends T> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "other is null");
        return C41128a.m166343R(new ObservableMergeWithMaybe(this, interfaceC34879w));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> retry(long j11, InterfaceC39443r<? super Throwable> interfaceC39443r) {
        if (j11 >= 0) {
            C34394a.m138170g(interfaceC39443r, "predicate is null");
            return C41128a.m166343R(new ObservableRetryPredicate(this, j11, interfaceC39443r));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j11);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141894V)
    public final AbstractC34882z<T> skipLast(long j11, TimeUnit timeUnit, boolean z11) {
        return skipLast(j11, timeUnit, C34864b.m138674i(), z11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final InterfaceC34340b subscribe(InterfaceC39432g<? super T> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a, InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g3) {
        C34394a.m138170g(interfaceC39432g, "onNext is null");
        C34394a.m138170g(interfaceC39432g2, "onError is null");
        C34394a.m138170g(interfaceC39426a, "onComplete is null");
        C34394a.m138170g(interfaceC39432g3, "onSubscribe is null");
        LambdaObserver lambdaObserver = new LambdaObserver(interfaceC39432g, interfaceC39432g2, interfaceC39426a, interfaceC39432g3);
        subscribe(lambdaObserver);
        return lambdaObserver;
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141894V)
    public final AbstractC34882z<T> takeLast(long j11, long j12, TimeUnit timeUnit) {
        return takeLast(j11, j12, timeUnit, C34864b.m138674i(), false, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<T> timeout(long j11, TimeUnit timeUnit, InterfaceC34344e0<? extends T> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "other is null");
        return m138808d(j11, timeUnit, interfaceC34344e0, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <K, V> AbstractC34356i0<Map<K, Collection<V>>> toMultimap(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2) {
        return toMultimap(interfaceC39440o, interfaceC39440o2, HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> fromFuture(Future<? extends T> future, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return fromFuture(future, j11, timeUnit).subscribeOn(abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public static AbstractC34882z<Long> interval(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return interval(j11, j11, timeUnit, abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> just(T t11, T t12, T t13) {
        C34394a.m138170g(t11, "item1 is null");
        C34394a.m138170g(t12, "item2 is null");
        C34394a.m138170g(t13, "item3 is null");
        return fromArray(t11, t12, t13);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> merge(InterfaceC34344e0<? extends InterfaceC34344e0<? extends T>> interfaceC34344e0, int i11) {
        C34394a.m138170g(interfaceC34344e0, "sources is null");
        C34394a.m138171h(i11, "maxConcurrency");
        return C41128a.m166343R(new ObservableFlatMap(interfaceC34344e0, Functions.m138130k(), false, i11, bufferSize()));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> mergeDelayError(InterfaceC34344e0<? extends InterfaceC34344e0<? extends T>> interfaceC34344e0, int i11) {
        C34394a.m138170g(interfaceC34344e0, "sources is null");
        C34394a.m138171h(i11, "maxConcurrency");
        return C41128a.m166343R(new ObservableFlatMap(interfaceC34344e0, Functions.m138130k(), true, i11, bufferSize()));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> delay(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166343R(new C34709t(this, j11, timeUnit, abstractC34354h0, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> doOnEach(InterfaceC34352g0<? super T> interfaceC34352g0) {
        C34394a.m138170g(interfaceC34352g0, "observer is null");
        return m138807c(ObservableInternalHelper.m138306f(interfaceC34352g0), ObservableInternalHelper.m138305e(interfaceC34352g0), ObservableInternalHelper.m138304d(interfaceC34352g0), Functions.f129857c);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> sample(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166343R(new ObservableSampleTimed(this, j11, timeUnit, abstractC34354h0, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> skipLast(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return skipLast(j11, timeUnit, abstractC34354h0, false, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> takeLast(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return takeLast(j11, j12, timeUnit, abstractC34354h0, false, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <K, V> AbstractC34356i0<Map<K, V>> toMap(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, Callable<? extends Map<K, V>> callable) {
        C34394a.m138170g(interfaceC39440o, "keySelector is null");
        C34394a.m138170g(interfaceC39440o2, "valueSelector is null");
        C34394a.m138170g(callable, "mapSupplier is null");
        return (AbstractC34356i0<Map<K, V>>) collect(callable, Functions.m138118G(interfaceC39440o, interfaceC39440o2));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34356i0<List<T>> toSortedList(int i11) {
        return toSortedList(Functions.m138136q(), i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U, R> AbstractC34882z<R> zipWith(InterfaceC34344e0<? extends U> interfaceC34344e0, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, boolean z11) {
        return zip(this, interfaceC34344e0, interfaceC39428c, z11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T, R> AbstractC34882z<R> combineLatest(InterfaceC34344e0<? extends T>[] interfaceC34344e0Arr, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        return combineLatest(interfaceC34344e0Arr, interfaceC39440o, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> concat(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        return concatArray(interfaceC34344e0, interfaceC34344e02);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T, S> AbstractC34882z<T> generate(Callable<S> callable, InterfaceC39427b<S, InterfaceC34355i<T>> interfaceC39427b, InterfaceC39432g<? super S> interfaceC39432g) {
        C34394a.m138170g(interfaceC39427b, "generator is null");
        return generate(callable, ObservableInternalHelper.m138312l(interfaceC39427b), interfaceC39432g);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U extends Collection<? super T>> AbstractC34882z<U> buffer(int i11, Callable<U> callable) {
        return buffer(i11, i11, callable);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> concatWith(@InterfaceC38909e InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(interfaceC34351g, "other is null");
        return C41128a.m166343R(new ObservableConcatWithCompletable(this, interfaceC34351g));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> mergeWith(@InterfaceC38909e InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(interfaceC34351g, "other is null");
        return C41128a.m166343R(new ObservableMergeWithCompletable(this, interfaceC34351g));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final <R> AbstractC34882z<R> replay(InterfaceC39440o<? super AbstractC34882z<T>, ? extends InterfaceC34344e0<R>> interfaceC39440o, int i11, long j11, TimeUnit timeUnit) {
        return replay(interfaceC39440o, i11, j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> skipLast(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        return skipLast(j11, timeUnit, abstractC34354h0, z11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> takeLast(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11, int i11) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138171h(i11, "bufferSize");
        if (j11 >= 0) {
            return C41128a.m166343R(new ObservableTakeLastTimed(this, j11, j12, timeUnit, abstractC34354h0, i11, z11));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + j11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> timeout(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, InterfaceC34344e0<? extends T> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "other is null");
        return m138808d(j11, timeUnit, interfaceC34344e0, abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<AbstractC34882z<T>> window(long j11, long j12, TimeUnit timeUnit) {
        return window(j11, j12, timeUnit, C34864b.m138666a(), bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U, R> AbstractC34882z<R> zipWith(InterfaceC34344e0<? extends U> interfaceC34344e0, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, boolean z11, int i11) {
        return zip(this, interfaceC34344e0, interfaceC39428c, z11, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T, R> AbstractC34882z<R> combineLatest(InterfaceC34344e0<? extends T>[] interfaceC34344e0Arr, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC34344e0Arr, "sources is null");
        if (interfaceC34344e0Arr.length == 0) {
            return empty();
        }
        C34394a.m138170g(interfaceC39440o, "combiner is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166343R(new ObservableCombineLatest(interfaceC34344e0Arr, null, interfaceC39440o, i11 << 1, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T, R> AbstractC34882z<R> combineLatestDelayError(Iterable<? extends InterfaceC34344e0<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        return combineLatestDelayError(iterable, interfaceC39440o, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34356i0<Boolean> sequenceEqual(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02, int i11) {
        return sequenceEqual(interfaceC34344e0, interfaceC34344e02, C34394a.m138167d(), i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<List<T>> buffer(long j11, long j12, TimeUnit timeUnit) {
        return (AbstractC34882z<List<T>>) buffer(j11, j12, timeUnit, C34864b.m138666a(), ArrayListSupplier.asCallable());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final <R> AbstractC34882z<R> replay(InterfaceC39440o<? super AbstractC34882z<T>, ? extends InterfaceC34344e0<R>> interfaceC39440o, int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        C34394a.m138171h(i11, "bufferSize");
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return ObservableReplay.m138338w(ObservableInternalHelper.m138309i(this, i11, j11, timeUnit, abstractC34354h0), interfaceC39440o);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC34882z<T> retry(InterfaceC39443r<? super Throwable> interfaceC39443r) {
        return retry(Long.MAX_VALUE, interfaceC39443r);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> skipLast(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11, int i11) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166343R(new ObservableSkipLastTimed(this, j11, timeUnit, abstractC34354h0, i11 << 1, z11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <K, V> AbstractC34356i0<Map<K, Collection<V>>> toMultimap(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, Callable<? extends Map<K, Collection<V>>> callable, InterfaceC39440o<? super K, ? extends Collection<? super V>> interfaceC39440o3) {
        C34394a.m138170g(interfaceC39440o, "keySelector is null");
        C34394a.m138170g(interfaceC39440o2, "valueSelector is null");
        C34394a.m138170g(callable, "mapSupplier is null");
        C34394a.m138170g(interfaceC39440o3, "collectionFactory is null");
        return (AbstractC34356i0<Map<K, Collection<V>>>) collect(callable, Functions.m138119H(interfaceC39440o, interfaceC39440o2, interfaceC39440o3));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<AbstractC34882z<T>> window(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return window(j11, j12, timeUnit, abstractC34354h0, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T, R> AbstractC34882z<R> combineLatestDelayError(Iterable<? extends InterfaceC34344e0<? extends T>> iterable, InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o, int i11) {
        C34394a.m138170g(iterable, "sources is null");
        C34394a.m138170g(interfaceC39440o, "combiner is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166343R(new ObservableCombineLatest(null, iterable, interfaceC39440o, i11 << 1, true));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> fromFuture(Future<? extends T> future, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return fromFuture(future).subscribeOn(abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T, S> AbstractC34882z<T> generate(Callable<S> callable, InterfaceC39428c<S, InterfaceC34355i<T>, S> interfaceC39428c) {
        return generate(callable, interfaceC39428c, Functions.m138127h());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> merge(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        return fromArray(interfaceC34344e0, interfaceC34344e02).flatMap(Functions.m138130k(), false, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> mergeDelayError(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        return fromArray(interfaceC34344e0, interfaceC34344e02).flatMap(Functions.m138130k(), true, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T1, T2, R> AbstractC34882z<R> zip(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC39428c<? super T1, ? super T2, ? extends R> interfaceC39428c) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        return zipArray(Functions.m138143x(interfaceC39428c), false, bufferSize(), interfaceC34344e0, interfaceC34344e02);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<List<T>> buffer(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return (AbstractC34882z<List<T>>) buffer(j11, j12, timeUnit, abstractC34354h0, ArrayListSupplier.asCallable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U, V> AbstractC34882z<T> delay(InterfaceC34344e0<U> interfaceC34344e0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<V>> interfaceC39440o) {
        return delaySubscription(interfaceC34344e0).delay(interfaceC39440o);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U> AbstractC34882z<T> sample(InterfaceC34344e0<U> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "sampler is null");
        return C41128a.m166343R(new ObservableSampleWithObservable(this, interfaceC34344e0, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> timeout(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return m138808d(j11, timeUnit, null, abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<AbstractC34882z<T>> window(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11) {
        C34394a.m138172i(j11, "timespan");
        C34394a.m138172i(j12, "timeskip");
        C34394a.m138171h(i11, "bufferSize");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138170g(timeUnit, "unit is null");
        return C41128a.m166343R(new C34726y1(this, j11, j12, timeUnit, abstractC34354h0, Long.MAX_VALUE, i11, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <T1, T2, T3, R> AbstractC34882z<R> withLatestFrom(InterfaceC34344e0<T1> interfaceC34344e0, InterfaceC34344e0<T2> interfaceC34344e02, InterfaceC34344e0<T3> interfaceC34344e03, InterfaceC39434i<? super T, ? super T1, ? super T2, ? super T3, R> interfaceC39434i) {
        C34394a.m138170g(interfaceC34344e0, "o1 is null");
        C34394a.m138170g(interfaceC34344e02, "o2 is null");
        C34394a.m138170g(interfaceC34344e03, "o3 is null");
        C34394a.m138170g(interfaceC39434i, "combiner is null");
        return withLatestFrom((InterfaceC34344e0<?>[]) new InterfaceC34344e0[]{interfaceC34344e0, interfaceC34344e02, interfaceC34344e03}, Functions.m138145z(interfaceC39434i));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> concat(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02, InterfaceC34344e0<? extends T> interfaceC34344e03) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        return concatArray(interfaceC34344e0, interfaceC34344e02, interfaceC34344e03);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T, S> AbstractC34882z<T> generate(Callable<S> callable, InterfaceC39428c<S, InterfaceC34355i<T>, S> interfaceC39428c, InterfaceC39432g<? super S> interfaceC39432g) {
        C34394a.m138170g(callable, "initialState is null");
        C34394a.m138170g(interfaceC39428c, "generator is null");
        C34394a.m138170g(interfaceC39432g, "disposeState is null");
        return C41128a.m166343R(new C34698p0(callable, interfaceC39428c, interfaceC39432g));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> just(T t11, T t12, T t13, T t14) {
        C34394a.m138170g(t11, "item1 is null");
        C34394a.m138170g(t12, "item2 is null");
        C34394a.m138170g(t13, "item3 is null");
        C34394a.m138170g(t14, "item4 is null");
        return fromArray(t11, t12, t13, t14);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final <U extends Collection<? super T>> AbstractC34882z<U> buffer(long j11, long j12, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, Callable<U> callable) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138170g(callable, "bufferSupplier is null");
        return C41128a.m166343R(new C34688m(this, j11, j12, timeUnit, abstractC34354h0, callable, Integer.MAX_VALUE, false));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U, V> AbstractC34882z<T> timeout(InterfaceC34344e0<U> interfaceC34344e0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<V>> interfaceC39440o) {
        C34394a.m138170g(interfaceC34344e0, "firstTimeoutIndicator is null");
        return m138809e(interfaceC34344e0, interfaceC39440o, null);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U> AbstractC34882z<T> sample(InterfaceC34344e0<U> interfaceC34344e0, boolean z11) {
        C34394a.m138170g(interfaceC34344e0, "sampler is null");
        return C41128a.m166343R(new ObservableSampleWithObservable(this, interfaceC34344e0, z11));
    }

    @Override // io.reactivex.InterfaceC34344e0
    @InterfaceC38911g("none")
    public final void subscribe(InterfaceC34352g0<? super T> interfaceC34352g0) {
        C34394a.m138170g(interfaceC34352g0, "observer is null");
        try {
            InterfaceC34352g0<? super T> interfaceC34352g0M166363f0 = C41128a.m166363f0(this, interfaceC34352g0);
            C34394a.m138170g(interfaceC34352g0M166363f0, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(interfaceC34352g0M166363f0);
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
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> merge(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02, InterfaceC34344e0<? extends T> interfaceC34344e03) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        return fromArray(interfaceC34344e0, interfaceC34344e02, interfaceC34344e03).flatMap(Functions.m138130k(), false, 3);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> mergeDelayError(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02, InterfaceC34344e0<? extends T> interfaceC34344e03) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        return fromArray(interfaceC34344e0, interfaceC34344e02, interfaceC34344e03).flatMap(Functions.m138130k(), true, 3);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T1, T2, R> AbstractC34882z<R> zip(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC39428c<? super T1, ? super T2, ? extends R> interfaceC39428c, boolean z11) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        return zipArray(Functions.m138143x(interfaceC39428c), z11, bufferSize(), interfaceC34344e0, interfaceC34344e02);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> flatMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, InterfaceC39440o<? super Throwable, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o2, Callable<? extends InterfaceC34344e0<? extends R>> callable) {
        C34394a.m138170g(interfaceC39440o, "onNextMapper is null");
        C34394a.m138170g(interfaceC39440o2, "onErrorMapper is null");
        C34394a.m138170g(callable, "onCompleteSupplier is null");
        return merge(new C34725y0(this, interfaceC39440o, interfaceC39440o2, callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141894V)
    public final AbstractC34882z<T> takeLast(long j11, TimeUnit timeUnit) {
        return takeLast(j11, timeUnit, C34864b.m138674i(), false, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U, V> AbstractC34882z<T> timeout(InterfaceC34344e0<U> interfaceC34344e0, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<V>> interfaceC39440o, InterfaceC34344e0<? extends T> interfaceC34344e02) {
        C34394a.m138170g(interfaceC34344e0, "firstTimeoutIndicator is null");
        C34394a.m138170g(interfaceC34344e02, "other is null");
        return m138809e(interfaceC34344e0, interfaceC39440o, interfaceC34344e02);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141894V)
    public final AbstractC34882z<T> takeLast(long j11, TimeUnit timeUnit, boolean z11) {
        return takeLast(j11, timeUnit, C34864b.m138674i(), z11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <K, V> AbstractC34356i0<Map<K, Collection<V>>> toMultimap(InterfaceC39440o<? super T, ? extends K> interfaceC39440o, InterfaceC39440o<? super T, ? extends V> interfaceC39440o2, Callable<Map<K, Collection<V>>> callable) {
        return toMultimap(interfaceC39440o, interfaceC39440o2, callable, ArrayListSupplier.asFunction());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, R> AbstractC34882z<R> combineLatest(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC39428c<? super T1, ? super T2, ? extends R> interfaceC39428c) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        return combineLatest(Functions.m138143x(interfaceC39428c), bufferSize(), interfaceC34344e0, interfaceC34344e02);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> concat(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02, InterfaceC34344e0<? extends T> interfaceC34344e03, InterfaceC34344e0<? extends T> interfaceC34344e04) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        C34394a.m138170g(interfaceC34344e04, "source4 is null");
        return concatArray(interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<List<T>> buffer(long j11, TimeUnit timeUnit) {
        return buffer(j11, timeUnit, C34864b.m138666a(), Integer.MAX_VALUE);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final <R> AbstractC34882z<R> replay(InterfaceC39440o<? super AbstractC34882z<T>, ? extends InterfaceC34344e0<R>> interfaceC39440o, int i11, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138171h(i11, "bufferSize");
        return ObservableReplay.m138338w(ObservableInternalHelper.m138308h(this, i11), ObservableInternalHelper.m138311k(interfaceC39440o, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> takeLast(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return takeLast(j11, timeUnit, abstractC34354h0, false, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> just(T t11, T t12, T t13, T t14, T t15) {
        C34394a.m138170g(t11, "item1 is null");
        C34394a.m138170g(t12, "item2 is null");
        C34394a.m138170g(t13, "item3 is null");
        C34394a.m138170g(t14, "item4 is null");
        C34394a.m138170g(t15, "item5 is null");
        return fromArray(t11, t12, t13, t14, t15);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T1, T2, R> AbstractC34882z<R> zip(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC39428c<? super T1, ? super T2, ? extends R> interfaceC39428c, boolean z11, int i11) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        return zipArray(Functions.m138143x(interfaceC39428c), z11, i11, interfaceC34344e0, interfaceC34344e02);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<List<T>> buffer(long j11, TimeUnit timeUnit, int i11) {
        return buffer(j11, timeUnit, C34864b.m138666a(), i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> takeLast(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        return takeLast(j11, timeUnit, abstractC34354h0, z11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<AbstractC34882z<T>> window(long j11, TimeUnit timeUnit) {
        return window(j11, timeUnit, C34864b.m138666a(), Long.MAX_VALUE, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <T1, T2, T3, T4, R> AbstractC34882z<R> withLatestFrom(InterfaceC34344e0<T1> interfaceC34344e0, InterfaceC34344e0<T2> interfaceC34344e02, InterfaceC34344e0<T3> interfaceC34344e03, InterfaceC34344e0<T4> interfaceC34344e04, InterfaceC39435j<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> interfaceC39435j) {
        C34394a.m138170g(interfaceC34344e0, "o1 is null");
        C34394a.m138170g(interfaceC34344e02, "o2 is null");
        C34394a.m138170g(interfaceC34344e03, "o3 is null");
        C34394a.m138170g(interfaceC34344e04, "o4 is null");
        C34394a.m138170g(interfaceC39435j, "combiner is null");
        return withLatestFrom((InterfaceC34344e0<?>[]) new InterfaceC34344e0[]{interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04}, Functions.m138112A(interfaceC39435j));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> merge(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02, InterfaceC34344e0<? extends T> interfaceC34344e03, InterfaceC34344e0<? extends T> interfaceC34344e04) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        C34394a.m138170g(interfaceC34344e04, "source4 is null");
        return fromArray(interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04).flatMap(Functions.m138130k(), false, 4);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T> AbstractC34882z<T> mergeDelayError(InterfaceC34344e0<? extends T> interfaceC34344e0, InterfaceC34344e0<? extends T> interfaceC34344e02, InterfaceC34344e0<? extends T> interfaceC34344e03, InterfaceC34344e0<? extends T> interfaceC34344e04) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        C34394a.m138170g(interfaceC34344e04, "source4 is null");
        return fromArray(interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04).flatMap(Functions.m138130k(), true, 4);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<List<T>> buffer(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11) {
        return (AbstractC34882z<List<T>>) buffer(j11, timeUnit, abstractC34354h0, i11, ArrayListSupplier.asCallable(), false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> flatMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, InterfaceC39440o<Throwable, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o2, Callable<? extends InterfaceC34344e0<? extends R>> callable, int i11) {
        C34394a.m138170g(interfaceC39440o, "onNextMapper is null");
        C34394a.m138170g(interfaceC39440o2, "onErrorMapper is null");
        C34394a.m138170g(callable, "onCompleteSupplier is null");
        return merge(new C34725y0(this, interfaceC39440o, interfaceC39440o2, callable), i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<T> takeLast(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11, int i11) {
        return takeLast(Long.MAX_VALUE, j11, timeUnit, abstractC34354h0, z11, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<AbstractC34882z<T>> window(long j11, TimeUnit timeUnit, long j12) {
        return window(j11, timeUnit, C34864b.m138666a(), j12, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, T3, R> AbstractC34882z<R> combineLatest(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC34344e0<? extends T3> interfaceC34344e03, InterfaceC39433h<? super T1, ? super T2, ? super T3, ? extends R> interfaceC39433h) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        return combineLatest(Functions.m138144y(interfaceC39433h), bufferSize(), interfaceC34344e0, interfaceC34344e02, interfaceC34344e03);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final <U extends Collection<? super T>> AbstractC34882z<U> buffer(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, int i11, Callable<U> callable, boolean z11) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138170g(callable, "bufferSupplier is null");
        C34394a.m138171h(i11, "count");
        return C41128a.m166343R(new C34688m(this, j11, j11, timeUnit, abstractC34354h0, callable, i11, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC34882z<AbstractC34882z<T>> window(long j11, TimeUnit timeUnit, long j12, boolean z11) {
        return window(j11, timeUnit, C34864b.m138666a(), j12, z11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T1, T2, T3, R> AbstractC34882z<R> zip(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC34344e0<? extends T3> interfaceC34344e03, InterfaceC39433h<? super T1, ? super T2, ? super T3, ? extends R> interfaceC39433h) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        return zipArray(Functions.m138144y(interfaceC39433h), false, bufferSize(), interfaceC34344e0, interfaceC34344e02, interfaceC34344e03);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<AbstractC34882z<T>> window(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return window(j11, timeUnit, abstractC34354h0, Long.MAX_VALUE, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<AbstractC34882z<T>> window(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, long j12) {
        return window(j11, timeUnit, abstractC34354h0, j12, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> flatMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends R>> interfaceC39440o, int i11) {
        return flatMap((InterfaceC39440o) interfaceC39440o, false, i11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final <R> AbstractC34882z<R> replay(InterfaceC39440o<? super AbstractC34882z<T>, ? extends InterfaceC34344e0<R>> interfaceC39440o, long j11, TimeUnit timeUnit) {
        return replay(interfaceC39440o, j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<AbstractC34882z<T>> window(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, long j12, boolean z11) {
        return window(j11, timeUnit, abstractC34354h0, j12, z11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, T3, T4, R> AbstractC34882z<R> combineLatest(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC34344e0<? extends T3> interfaceC34344e03, InterfaceC34344e0<? extends T4> interfaceC34344e04, InterfaceC39434i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> interfaceC39434i) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        C34394a.m138170g(interfaceC34344e04, "source4 is null");
        return combineLatest(Functions.m138145z(interfaceC39434i), bufferSize(), interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> just(T t11, T t12, T t13, T t14, T t15, T t16) {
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
    public final <U, R> AbstractC34882z<R> flatMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
        return flatMap(interfaceC39440o, interfaceC39428c, false, bufferSize(), bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final <R> AbstractC34882z<R> replay(InterfaceC39440o<? super AbstractC34882z<T>, ? extends InterfaceC34344e0<R>> interfaceC39440o, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return ObservableReplay.m138338w(ObservableInternalHelper.m138310j(this, j11, timeUnit, abstractC34354h0), interfaceC39440o);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<AbstractC34882z<T>> window(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, long j12, boolean z11, int i11) {
        C34394a.m138171h(i11, "bufferSize");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138172i(j12, "count");
        return C41128a.m166343R(new C34726y1(this, j11, j11, timeUnit, abstractC34354h0, j12, i11, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T1, T2, T3, T4, R> AbstractC34882z<R> zip(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC34344e0<? extends T3> interfaceC34344e03, InterfaceC34344e0<? extends T4> interfaceC34344e04, InterfaceC39434i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> interfaceC39434i) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        C34394a.m138170g(interfaceC34344e04, "source4 is null");
        return zipArray(Functions.m138145z(interfaceC39434i), false, bufferSize(), interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC34882z<List<T>> buffer(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return (AbstractC34882z<List<T>>) buffer(j11, timeUnit, abstractC34354h0, Integer.MAX_VALUE, ArrayListSupplier.asCallable(), false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U, R> AbstractC34882z<R> flatMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, boolean z11) {
        return flatMap(interfaceC39440o, interfaceC39428c, z11, bufferSize(), bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> withLatestFrom(InterfaceC34344e0<?>[] interfaceC34344e0Arr, InterfaceC39440o<? super Object[], R> interfaceC39440o) {
        C34394a.m138170g(interfaceC34344e0Arr, "others is null");
        C34394a.m138170g(interfaceC39440o, "combiner is null");
        return C41128a.m166343R(new ObservableWithLatestFromMany(this, interfaceC34344e0Arr, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <TOpening, TClosing> AbstractC34882z<List<T>> buffer(InterfaceC34344e0<? extends TOpening> interfaceC34344e0, InterfaceC39440o<? super TOpening, ? extends InterfaceC34344e0<? extends TClosing>> interfaceC39440o) {
        return (AbstractC34882z<List<T>>) buffer(interfaceC34344e0, interfaceC39440o, ArrayListSupplier.asCallable());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U, R> AbstractC34882z<R> flatMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, boolean z11, int i11) {
        return flatMap(interfaceC39440o, interfaceC39428c, z11, i11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <TOpening, TClosing, U extends Collection<? super T>> AbstractC34882z<U> buffer(InterfaceC34344e0<? extends TOpening> interfaceC34344e0, InterfaceC39440o<? super TOpening, ? extends InterfaceC34344e0<? extends TClosing>> interfaceC39440o, Callable<U> callable) {
        C34394a.m138170g(interfaceC34344e0, "openingIndicator is null");
        C34394a.m138170g(interfaceC39440o, "closingIndicator is null");
        C34394a.m138170g(callable, "bufferSupplier is null");
        return C41128a.m166343R(new ObservableBufferBoundary(this, interfaceC34344e0, interfaceC39440o, callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U, R> AbstractC34882z<R> flatMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, boolean z11, int i11, int i12) {
        C34394a.m138170g(interfaceC39440o, "mapper is null");
        C34394a.m138170g(interfaceC39428c, "combiner is null");
        return flatMap(ObservableInternalHelper.m138302b(interfaceC39440o, interfaceC39428c), z11, i11, i12);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final <R> AbstractC34882z<R> replay(InterfaceC39440o<? super AbstractC34882z<T>, ? extends InterfaceC34344e0<R>> interfaceC39440o, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(interfaceC39440o, "selector is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return ObservableReplay.m138338w(ObservableInternalHelper.m138307g(this), ObservableInternalHelper.m138311k(interfaceC39440o, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <R> AbstractC34882z<R> withLatestFrom(Iterable<? extends InterfaceC34344e0<?>> iterable, InterfaceC39440o<? super Object[], R> interfaceC39440o) {
        C34394a.m138170g(iterable, "others is null");
        C34394a.m138170g(interfaceC39440o, "combiner is null");
        return C41128a.m166343R(new ObservableWithLatestFromMany(this, iterable, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, R> AbstractC34882z<R> combineLatest(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC34344e0<? extends T3> interfaceC34344e03, InterfaceC34344e0<? extends T4> interfaceC34344e04, InterfaceC34344e0<? extends T5> interfaceC34344e05, InterfaceC39435j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> interfaceC39435j) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        C34394a.m138170g(interfaceC34344e04, "source4 is null");
        C34394a.m138170g(interfaceC34344e05, "source5 is null");
        return combineLatest(Functions.m138112A(interfaceC39435j), bufferSize(), interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04, interfaceC34344e05);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <B> AbstractC34882z<AbstractC34882z<T>> window(InterfaceC34344e0<B> interfaceC34344e0) {
        return window(interfaceC34344e0, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T1, T2, T3, T4, T5, R> AbstractC34882z<R> zip(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC34344e0<? extends T3> interfaceC34344e03, InterfaceC34344e0<? extends T4> interfaceC34344e04, InterfaceC34344e0<? extends T5> interfaceC34344e05, InterfaceC39435j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> interfaceC39435j) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        C34394a.m138170g(interfaceC34344e04, "source4 is null");
        C34394a.m138170g(interfaceC34344e05, "source5 is null");
        return zipArray(Functions.m138112A(interfaceC39435j), false, bufferSize(), interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04, interfaceC34344e05);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U, R> AbstractC34882z<R> flatMap(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, int i11) {
        return flatMap(interfaceC39440o, interfaceC39428c, false, i11, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <B> AbstractC34882z<AbstractC34882z<T>> window(InterfaceC34344e0<B> interfaceC34344e0, int i11) {
        C34394a.m138170g(interfaceC34344e0, "boundary is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166343R(new ObservableWindowBoundary(this, interfaceC34344e0, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> just(T t11, T t12, T t13, T t14, T t15, T t16, T t17) {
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
    public final <B> AbstractC34882z<List<T>> buffer(InterfaceC34344e0<B> interfaceC34344e0) {
        return (AbstractC34882z<List<T>>) buffer(interfaceC34344e0, ArrayListSupplier.asCallable());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <B> AbstractC34882z<List<T>> buffer(InterfaceC34344e0<B> interfaceC34344e0, int i11) {
        C34394a.m138171h(i11, "initialCapacity");
        return (AbstractC34882z<List<T>>) buffer(interfaceC34344e0, Functions.m138125f(i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final AbstractC40440a<T> replay(int i11) {
        C34394a.m138171h(i11, "bufferSize");
        return ObservableReplay.m138333r(this, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U, V> AbstractC34882z<AbstractC34882z<T>> window(InterfaceC34344e0<U> interfaceC34344e0, InterfaceC39440o<? super U, ? extends InterfaceC34344e0<V>> interfaceC39440o) {
        return window(interfaceC34344e0, interfaceC39440o, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <B, U extends Collection<? super T>> AbstractC34882z<U> buffer(InterfaceC34344e0<B> interfaceC34344e0, Callable<U> callable) {
        C34394a.m138170g(interfaceC34344e0, "boundary is null");
        C34394a.m138170g(callable, "bufferSupplier is null");
        return C41128a.m166343R(new C34685l(this, interfaceC34344e0, callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <U, V> AbstractC34882z<AbstractC34882z<T>> window(InterfaceC34344e0<U> interfaceC34344e0, InterfaceC39440o<? super U, ? extends InterfaceC34344e0<V>> interfaceC39440o, int i11) {
        C34394a.m138170g(interfaceC34344e0, "openingIndicator is null");
        C34394a.m138170g(interfaceC39440o, "closingIndicator is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166343R(new C34723x1(this, interfaceC34344e0, interfaceC39440o, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, R> AbstractC34882z<R> combineLatest(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC34344e0<? extends T3> interfaceC34344e03, InterfaceC34344e0<? extends T4> interfaceC34344e04, InterfaceC34344e0<? extends T5> interfaceC34344e05, InterfaceC34344e0<? extends T6> interfaceC34344e06, InterfaceC39436k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC39436k) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        C34394a.m138170g(interfaceC34344e04, "source4 is null");
        C34394a.m138170g(interfaceC34344e05, "source5 is null");
        C34394a.m138170g(interfaceC34344e06, "source6 is null");
        return combineLatest(Functions.m138113B(interfaceC39436k), bufferSize(), interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04, interfaceC34344e05, interfaceC34344e06);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC40440a<T> replay(int i11, long j11, TimeUnit timeUnit) {
        return replay(i11, j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T1, T2, T3, T4, T5, T6, R> AbstractC34882z<R> zip(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC34344e0<? extends T3> interfaceC34344e03, InterfaceC34344e0<? extends T4> interfaceC34344e04, InterfaceC34344e0<? extends T5> interfaceC34344e05, InterfaceC34344e0<? extends T6> interfaceC34344e06, InterfaceC39436k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC39436k) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        C34394a.m138170g(interfaceC34344e04, "source4 is null");
        C34394a.m138170g(interfaceC34344e05, "source5 is null");
        C34394a.m138170g(interfaceC34344e06, "source6 is null");
        return zipArray(Functions.m138113B(interfaceC39436k), false, bufferSize(), interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04, interfaceC34344e05, interfaceC34344e06);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC40440a<T> replay(int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138171h(i11, "bufferSize");
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return ObservableReplay.m138335t(this, j11, timeUnit, abstractC34354h0, i11);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <B> AbstractC34882z<List<T>> buffer(Callable<? extends InterfaceC34344e0<B>> callable) {
        return (AbstractC34882z<List<T>>) buffer(callable, ArrayListSupplier.asCallable());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <B, U extends Collection<? super T>> AbstractC34882z<U> buffer(Callable<? extends InterfaceC34344e0<B>> callable, Callable<U> callable2) {
        C34394a.m138170g(callable, "boundarySupplier is null");
        C34394a.m138170g(callable2, "bufferSupplier is null");
        return C41128a.m166343R(new C34682k(this, callable, callable2));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <B> AbstractC34882z<AbstractC34882z<T>> window(Callable<? extends InterfaceC34344e0<B>> callable) {
        return window(callable, bufferSize());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> just(T t11, T t12, T t13, T t14, T t15, T t16, T t17, T t18) {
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

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public final <B> AbstractC34882z<AbstractC34882z<T>> window(Callable<? extends InterfaceC34344e0<B>> callable, int i11) {
        C34394a.m138170g(callable, "boundary is null");
        C34394a.m138171h(i11, "bufferSize");
        return C41128a.m166343R(new ObservableWindowBoundarySupplier(this, callable, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC40440a<T> replay(int i11, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138171h(i11, "bufferSize");
        return ObservableReplay.m138339x(replay(i11), abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, T7, R> AbstractC34882z<R> combineLatest(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC34344e0<? extends T3> interfaceC34344e03, InterfaceC34344e0<? extends T4> interfaceC34344e04, InterfaceC34344e0<? extends T5> interfaceC34344e05, InterfaceC34344e0<? extends T6> interfaceC34344e06, InterfaceC34344e0<? extends T7> interfaceC34344e07, InterfaceC39437l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> interfaceC39437l) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        C34394a.m138170g(interfaceC34344e04, "source4 is null");
        C34394a.m138170g(interfaceC34344e05, "source5 is null");
        C34394a.m138170g(interfaceC34344e06, "source6 is null");
        C34394a.m138170g(interfaceC34344e07, "source7 is null");
        return combineLatest(Functions.m138114C(interfaceC39437l), bufferSize(), interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04, interfaceC34344e05, interfaceC34344e06, interfaceC34344e07);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    public final AbstractC40440a<T> replay(long j11, TimeUnit timeUnit) {
        return replay(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T1, T2, T3, T4, T5, T6, T7, R> AbstractC34882z<R> zip(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC34344e0<? extends T3> interfaceC34344e03, InterfaceC34344e0<? extends T4> interfaceC34344e04, InterfaceC34344e0<? extends T5> interfaceC34344e05, InterfaceC34344e0<? extends T6> interfaceC34344e06, InterfaceC34344e0<? extends T7> interfaceC34344e07, InterfaceC39437l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> interfaceC39437l) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        C34394a.m138170g(interfaceC34344e04, "source4 is null");
        C34394a.m138170g(interfaceC34344e05, "source5 is null");
        C34394a.m138170g(interfaceC34344e06, "source6 is null");
        C34394a.m138170g(interfaceC34344e07, "source7 is null");
        return zipArray(Functions.m138114C(interfaceC39437l), false, bufferSize(), interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04, interfaceC34344e05, interfaceC34344e06, interfaceC34344e07);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC40440a<T> replay(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return ObservableReplay.m138334s(this, j11, timeUnit, abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    public final AbstractC40440a<T> replay(AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return ObservableReplay.m138339x(replay(), abstractC34354h0);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> just(T t11, T t12, T t13, T t14, T t15, T t16, T t17, T t18, T t19) {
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

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> AbstractC34882z<R> combineLatest(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC34344e0<? extends T3> interfaceC34344e03, InterfaceC34344e0<? extends T4> interfaceC34344e04, InterfaceC34344e0<? extends T5> interfaceC34344e05, InterfaceC34344e0<? extends T6> interfaceC34344e06, InterfaceC34344e0<? extends T7> interfaceC34344e07, InterfaceC34344e0<? extends T8> interfaceC34344e08, InterfaceC39438m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC39438m) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        C34394a.m138170g(interfaceC34344e04, "source4 is null");
        C34394a.m138170g(interfaceC34344e05, "source5 is null");
        C34394a.m138170g(interfaceC34344e06, "source6 is null");
        C34394a.m138170g(interfaceC34344e07, "source7 is null");
        C34394a.m138170g(interfaceC34344e08, "source8 is null");
        return combineLatest(Functions.m138115D(interfaceC39438m), bufferSize(), interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04, interfaceC34344e05, interfaceC34344e06, interfaceC34344e07, interfaceC34344e08);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> AbstractC34882z<R> zip(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC34344e0<? extends T3> interfaceC34344e03, InterfaceC34344e0<? extends T4> interfaceC34344e04, InterfaceC34344e0<? extends T5> interfaceC34344e05, InterfaceC34344e0<? extends T6> interfaceC34344e06, InterfaceC34344e0<? extends T7> interfaceC34344e07, InterfaceC34344e0<? extends T8> interfaceC34344e08, InterfaceC39438m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC39438m) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        C34394a.m138170g(interfaceC34344e04, "source4 is null");
        C34394a.m138170g(interfaceC34344e05, "source5 is null");
        C34394a.m138170g(interfaceC34344e06, "source6 is null");
        C34394a.m138170g(interfaceC34344e07, "source7 is null");
        C34394a.m138170g(interfaceC34344e08, "source8 is null");
        return zipArray(Functions.m138115D(interfaceC39438m), false, bufferSize(), interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04, interfaceC34344e05, interfaceC34344e06, interfaceC34344e07, interfaceC34344e08);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T> AbstractC34882z<T> just(T t11, T t12, T t13, T t14, T t15, T t16, T t17, T t18, T t19, T t21) {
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

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> AbstractC34882z<R> combineLatest(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC34344e0<? extends T3> interfaceC34344e03, InterfaceC34344e0<? extends T4> interfaceC34344e04, InterfaceC34344e0<? extends T5> interfaceC34344e05, InterfaceC34344e0<? extends T6> interfaceC34344e06, InterfaceC34344e0<? extends T7> interfaceC34344e07, InterfaceC34344e0<? extends T8> interfaceC34344e08, InterfaceC34344e0<? extends T9> interfaceC34344e09, InterfaceC39439n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> interfaceC39439n) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        C34394a.m138170g(interfaceC34344e04, "source4 is null");
        C34394a.m138170g(interfaceC34344e05, "source5 is null");
        C34394a.m138170g(interfaceC34344e06, "source6 is null");
        C34394a.m138170g(interfaceC34344e07, "source7 is null");
        C34394a.m138170g(interfaceC34344e08, "source8 is null");
        C34394a.m138170g(interfaceC34344e09, "source9 is null");
        return combineLatest(Functions.m138116E(interfaceC39439n), bufferSize(), interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04, interfaceC34344e05, interfaceC34344e06, interfaceC34344e07, interfaceC34344e08, interfaceC34344e09);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> AbstractC34882z<R> zip(InterfaceC34344e0<? extends T1> interfaceC34344e0, InterfaceC34344e0<? extends T2> interfaceC34344e02, InterfaceC34344e0<? extends T3> interfaceC34344e03, InterfaceC34344e0<? extends T4> interfaceC34344e04, InterfaceC34344e0<? extends T5> interfaceC34344e05, InterfaceC34344e0<? extends T6> interfaceC34344e06, InterfaceC34344e0<? extends T7> interfaceC34344e07, InterfaceC34344e0<? extends T8> interfaceC34344e08, InterfaceC34344e0<? extends T9> interfaceC34344e09, InterfaceC39439n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> interfaceC39439n) {
        C34394a.m138170g(interfaceC34344e0, "source1 is null");
        C34394a.m138170g(interfaceC34344e02, "source2 is null");
        C34394a.m138170g(interfaceC34344e03, "source3 is null");
        C34394a.m138170g(interfaceC34344e04, "source4 is null");
        C34394a.m138170g(interfaceC34344e05, "source5 is null");
        C34394a.m138170g(interfaceC34344e06, "source6 is null");
        C34394a.m138170g(interfaceC34344e07, "source7 is null");
        C34394a.m138170g(interfaceC34344e08, "source8 is null");
        C34394a.m138170g(interfaceC34344e09, "source9 is null");
        return zipArray(Functions.m138116E(interfaceC39439n), false, bufferSize(), interfaceC34344e0, interfaceC34344e02, interfaceC34344e03, interfaceC34344e04, interfaceC34344e05, interfaceC34344e06, interfaceC34344e07, interfaceC34344e08, interfaceC34344e09);
    }
}
