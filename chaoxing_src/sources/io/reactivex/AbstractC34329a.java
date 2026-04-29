package io.reactivex;

import io.reactivex.annotations.BackpressureKind;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.exceptions.C34348a;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.C34400f;
import io.reactivex.internal.observers.CallbackCompletableObserver;
import io.reactivex.internal.observers.EmptyCompletableObserver;
import io.reactivex.internal.operators.completable.C34412a;
import io.reactivex.internal.operators.completable.C34413a0;
import io.reactivex.internal.operators.completable.C34414b;
import io.reactivex.internal.operators.completable.C34415c;
import io.reactivex.internal.operators.completable.C34416d;
import io.reactivex.internal.operators.completable.C34417e;
import io.reactivex.internal.operators.completable.C34418f;
import io.reactivex.internal.operators.completable.C34419g;
import io.reactivex.internal.operators.completable.C34420h;
import io.reactivex.internal.operators.completable.C34421i;
import io.reactivex.internal.operators.completable.C34422j;
import io.reactivex.internal.operators.completable.C34423k;
import io.reactivex.internal.operators.completable.C34424l;
import io.reactivex.internal.operators.completable.C34425m;
import io.reactivex.internal.operators.completable.C34426n;
import io.reactivex.internal.operators.completable.C34427o;
import io.reactivex.internal.operators.completable.C34428p;
import io.reactivex.internal.operators.completable.C34429q;
import io.reactivex.internal.operators.completable.C34430r;
import io.reactivex.internal.operators.completable.C34431s;
import io.reactivex.internal.operators.completable.C34432t;
import io.reactivex.internal.operators.completable.C34433u;
import io.reactivex.internal.operators.completable.C34434v;
import io.reactivex.internal.operators.completable.C34435w;
import io.reactivex.internal.operators.completable.C34436x;
import io.reactivex.internal.operators.completable.C34437y;
import io.reactivex.internal.operators.completable.C34438z;
import io.reactivex.internal.operators.completable.CompletableAndThenCompletable;
import io.reactivex.internal.operators.completable.CompletableCache;
import io.reactivex.internal.operators.completable.CompletableConcat;
import io.reactivex.internal.operators.completable.CompletableConcatArray;
import io.reactivex.internal.operators.completable.CompletableConcatIterable;
import io.reactivex.internal.operators.completable.CompletableCreate;
import io.reactivex.internal.operators.completable.CompletableDelay;
import io.reactivex.internal.operators.completable.CompletableDoFinally;
import io.reactivex.internal.operators.completable.CompletableMerge;
import io.reactivex.internal.operators.completable.CompletableMergeArray;
import io.reactivex.internal.operators.completable.CompletableMergeIterable;
import io.reactivex.internal.operators.completable.CompletableObserveOn;
import io.reactivex.internal.operators.completable.CompletableResumeNext;
import io.reactivex.internal.operators.completable.CompletableSubscribeOn;
import io.reactivex.internal.operators.completable.CompletableTakeUntilCompletable;
import io.reactivex.internal.operators.completable.CompletableTimer;
import io.reactivex.internal.operators.completable.CompletableUsing;
import io.reactivex.internal.operators.maybe.C34593r;
import io.reactivex.internal.operators.maybe.C34599x;
import io.reactivex.internal.operators.maybe.MaybeDelayWithCompletable;
import io.reactivex.internal.operators.mixed.CompletableAndThenObservable;
import io.reactivex.internal.operators.mixed.CompletableAndThenPublisher;
import io.reactivex.internal.operators.single.SingleDelayWithCompletable;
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
import p40.InterfaceC38910f;
import p40.InterfaceC38911g;
import r40.InterfaceC39426a;
import r40.InterfaceC39429d;
import r40.InterfaceC39430e;
import r40.InterfaceC39432g;
import r40.InterfaceC39440o;
import r40.InterfaceC39443r;
import t40.InterfaceC40178b;
import t40.InterfaceC40179c;
import t40.InterfaceC40180d;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC34329a implements InterfaceC34351g {
    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    /* renamed from: e0 */
    public static AbstractC34329a m137843e0(Publisher<? extends InterfaceC34351g> publisher, int i11) {
        return m137846f0(publisher, i11, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: e1 */
    public static <R> AbstractC34329a m137844e1(Callable<R> callable, InterfaceC39440o<? super R, ? extends InterfaceC34351g> interfaceC39440o, InterfaceC39432g<? super R> interfaceC39432g) {
        return m137847f1(callable, interfaceC39440o, interfaceC39432g, true);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    /* renamed from: k0 */
    public static AbstractC34329a m137853k0(Publisher<? extends InterfaceC34351g> publisher, int i11) {
        return m137846f0(publisher, i11, true);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    /* renamed from: v */
    public static AbstractC34329a m137857v(Publisher<? extends InterfaceC34351g> publisher) {
        return m137858w(publisher, 2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    /* renamed from: C */
    public final AbstractC34329a m137864C(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return m137866D(j11, timeUnit, abstractC34354h0, false);
    }

    /* renamed from: I0 */
    public abstract void mo137877I0(InterfaceC34337d interfaceC34337d);

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    /* renamed from: Q0 */
    public final AbstractC34329a m137891Q0(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return m137893S0(j11, timeUnit, abstractC34354h0, null);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: A */
    public static AbstractC34329a m137825A(Callable<? extends InterfaceC34351g> callable) {
        C34394a.m138170g(callable, "completableSupplier");
        return C41128a.m166340O(new C34414b(callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: P */
    public static AbstractC34329a m137826P(Throwable th2) {
        C34394a.m138170g(th2, "error is null");
        return C41128a.m166340O(new C34419g(th2));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: Q */
    public static AbstractC34329a m137827Q(Callable<? extends Throwable> callable) {
        C34394a.m138170g(callable, "errorSupplier is null");
        return C41128a.m166340O(new C34420h(callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: R */
    public static AbstractC34329a m137828R(InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39426a, "run is null");
        return C41128a.m166340O(new C34421i(interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: S */
    public static AbstractC34329a m137829S(Callable<?> callable) {
        C34394a.m138170g(callable, "callable is null");
        return C41128a.m166340O(new C34422j(callable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: T */
    public static AbstractC34329a m137830T(Future<?> future) {
        C34394a.m138170g(future, "future is null");
        return m137828R(Functions.m138129j(future));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: U */
    public static <T> AbstractC34329a m137832U(InterfaceC34879w<T> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "maybe is null");
        return C41128a.m166340O(new C34599x(interfaceC34879w));
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    /* renamed from: U0 */
    public static AbstractC34329a m137833U0(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166340O(new CompletableTimer(j11, timeUnit, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: V */
    public static <T> AbstractC34329a m137834V(InterfaceC34344e0<T> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "observable is null");
        return C41128a.m166340O(new C34423k(interfaceC34344e0));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: W */
    public static <T> AbstractC34329a m137835W(Publisher<T> publisher) {
        C34394a.m138170g(publisher, "publisher is null");
        return C41128a.m166340O(new C34424l(publisher));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: X */
    public static AbstractC34329a m137836X(Runnable runnable) {
        C34394a.m138170g(runnable, "run is null");
        return C41128a.m166340O(new C34425m(runnable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: Y */
    public static <T> AbstractC34329a m137837Y(InterfaceC34832o0<T> interfaceC34832o0) {
        C34394a.m138170g(interfaceC34832o0, "single is null");
        return C41128a.m166340O(new C34426n(interfaceC34832o0));
    }

    /* renamed from: Y0 */
    public static NullPointerException m137838Y0(Throwable th2) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th2);
        return nullPointerException;
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: c0 */
    public static AbstractC34329a m137839c0(Iterable<? extends InterfaceC34351g> iterable) {
        C34394a.m138170g(iterable, "sources is null");
        return C41128a.m166340O(new CompletableMergeIterable(iterable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: c1 */
    public static AbstractC34329a m137840c1(InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(interfaceC34351g, "source is null");
        if (interfaceC34351g instanceof AbstractC34329a) {
            throw new IllegalArgumentException("Use of unsafeCreate(Completable)!");
        }
        return C41128a.m166340O(new C34427o(interfaceC34351g));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: e */
    public static AbstractC34329a m137842e(Iterable<? extends InterfaceC34351g> iterable) {
        C34394a.m138170g(iterable, "sources is null");
        return C41128a.m166340O(new C34412a(null, iterable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: f */
    public static AbstractC34329a m137845f(InterfaceC34351g... interfaceC34351gArr) {
        C34394a.m138170g(interfaceC34351gArr, "sources is null");
        return interfaceC34351gArr.length == 0 ? m137855s() : interfaceC34351gArr.length == 1 ? m137849g1(interfaceC34351gArr[0]) : C41128a.m166340O(new C34412a(interfaceC34351gArr, null));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: f0 */
    public static AbstractC34329a m137846f0(Publisher<? extends InterfaceC34351g> publisher, int i11, boolean z11) {
        C34394a.m138170g(publisher, "sources is null");
        C34394a.m138171h(i11, "maxConcurrency");
        return C41128a.m166340O(new CompletableMerge(publisher, i11, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: f1 */
    public static <R> AbstractC34329a m137847f1(Callable<R> callable, InterfaceC39440o<? super R, ? extends InterfaceC34351g> interfaceC39440o, InterfaceC39432g<? super R> interfaceC39432g, boolean z11) {
        C34394a.m138170g(callable, "resourceSupplier is null");
        C34394a.m138170g(interfaceC39440o, "completableFunction is null");
        C34394a.m138170g(interfaceC39432g, "disposer is null");
        return C41128a.m166340O(new CompletableUsing(callable, interfaceC39440o, interfaceC39432g, z11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: g0 */
    public static AbstractC34329a m137848g0(InterfaceC34351g... interfaceC34351gArr) {
        C34394a.m138170g(interfaceC34351gArr, "sources is null");
        return interfaceC34351gArr.length == 0 ? m137855s() : interfaceC34351gArr.length == 1 ? m137849g1(interfaceC34351gArr[0]) : C41128a.m166340O(new CompletableMergeArray(interfaceC34351gArr));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: g1 */
    public static AbstractC34329a m137849g1(InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(interfaceC34351g, "source is null");
        return interfaceC34351g instanceof AbstractC34329a ? C41128a.m166340O((AbstractC34329a) interfaceC34351g) : C41128a.m166340O(new C34427o(interfaceC34351g));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: h0 */
    public static AbstractC34329a m137850h0(InterfaceC34351g... interfaceC34351gArr) {
        C34394a.m138170g(interfaceC34351gArr, "sources is null");
        return C41128a.m166340O(new C34431s(interfaceC34351gArr));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: i0 */
    public static AbstractC34329a m137851i0(Iterable<? extends InterfaceC34351g> iterable) {
        C34394a.m138170g(iterable, "sources is null");
        return C41128a.m166340O(new C34432t(iterable));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: m0 */
    public static AbstractC34329a m137854m0() {
        return C41128a.m166340O(C34433u.f130022a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: s */
    public static AbstractC34329a m137855s() {
        return C41128a.m166340O(C34418f.f129996a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: u */
    public static AbstractC34329a m137856u(Iterable<? extends InterfaceC34351g> iterable) {
        C34394a.m138170g(iterable, "sources is null");
        return C41128a.m166340O(new CompletableConcatIterable(iterable));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: w */
    public static AbstractC34329a m137858w(Publisher<? extends InterfaceC34351g> publisher, int i11) {
        C34394a.m138170g(publisher, "sources is null");
        C34394a.m138171h(i11, "prefetch");
        return C41128a.m166340O(new CompletableConcat(publisher, i11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: x */
    public static AbstractC34329a m137859x(InterfaceC34351g... interfaceC34351gArr) {
        C34394a.m138170g(interfaceC34351gArr, "sources is null");
        return interfaceC34351gArr.length == 0 ? m137855s() : interfaceC34351gArr.length == 1 ? m137849g1(interfaceC34351gArr[0]) : C41128a.m166340O(new CompletableConcatArray(interfaceC34351gArr));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: z */
    public static AbstractC34329a m137860z(InterfaceC34343e interfaceC34343e) {
        C34394a.m138170g(interfaceC34343e, "source is null");
        return C41128a.m166340O(new CompletableCreate(interfaceC34343e));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: C0 */
    public final AbstractC34329a m137865C0(InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(interfaceC34351g, "other is null");
        return m137859x(interfaceC34351g, this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    /* renamed from: D */
    public final AbstractC34329a m137866D(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166340O(new CompletableDelay(this, j11, timeUnit, abstractC34354h0, z11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: D0 */
    public final <T> AbstractC34821j<T> m137867D0(Publisher<T> publisher) {
        C34394a.m138170g(publisher, "other is null");
        return m137895W0().startWith((Publisher) publisher);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: E0 */
    public final <T> AbstractC34882z<T> m137869E0(AbstractC34882z<T> abstractC34882z) {
        C34394a.m138170g(abstractC34882z, "other is null");
        return abstractC34882z.concatWith(m137898Z0());
    }

    @InterfaceC38911g("none")
    /* renamed from: F0 */
    public final InterfaceC34340b m137871F0() {
        EmptyCompletableObserver emptyCompletableObserver = new EmptyCompletableObserver();
        mo137903d(emptyCompletableObserver);
        return emptyCompletableObserver;
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: G0 */
    public final InterfaceC34340b m137873G0(InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39426a, "onComplete is null");
        CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(interfaceC39426a);
        mo137903d(callbackCompletableObserver);
        return callbackCompletableObserver;
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: H */
    public final AbstractC34329a m137874H(InterfaceC39426a interfaceC39426a) {
        C34394a.m138170g(interfaceC39426a, "onFinally is null");
        return C41128a.m166340O(new CompletableDoFinally(this, interfaceC39426a));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: H0 */
    public final InterfaceC34340b m137875H0(InterfaceC39426a interfaceC39426a, InterfaceC39432g<? super Throwable> interfaceC39432g) {
        C34394a.m138170g(interfaceC39432g, "onError is null");
        C34394a.m138170g(interfaceC39426a, "onComplete is null");
        CallbackCompletableObserver callbackCompletableObserver = new CallbackCompletableObserver(interfaceC39432g, interfaceC39426a);
        mo137903d(callbackCompletableObserver);
        return callbackCompletableObserver;
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    /* renamed from: J0 */
    public final AbstractC34329a m137879J0(AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166340O(new CompletableSubscribeOn(this, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: L */
    public final AbstractC34329a m137882L(InterfaceC39432g<? super Throwable> interfaceC39432g) {
        C34394a.m138170g(interfaceC39432g, "onEvent is null");
        return C41128a.m166340O(new C34417e(this, interfaceC39432g));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: L0 */
    public final AbstractC34329a m137883L0(InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(interfaceC34351g, "other is null");
        return C41128a.m166340O(new CompletableTakeUntilCompletable(this, interfaceC34351g));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: M */
    public final AbstractC34329a m137884M(InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g, InterfaceC39432g<? super Throwable> interfaceC39432g2, InterfaceC39426a interfaceC39426a, InterfaceC39426a interfaceC39426a2, InterfaceC39426a interfaceC39426a3, InterfaceC39426a interfaceC39426a4) {
        C34394a.m138170g(interfaceC39432g, "onSubscribe is null");
        C34394a.m138170g(interfaceC39432g2, "onError is null");
        C34394a.m138170g(interfaceC39426a, "onComplete is null");
        C34394a.m138170g(interfaceC39426a2, "onTerminate is null");
        C34394a.m138170g(interfaceC39426a3, "onAfterTerminate is null");
        C34394a.m138170g(interfaceC39426a4, "onDispose is null");
        return C41128a.m166340O(new C34435w(this, interfaceC39432g, interfaceC39432g2, interfaceC39426a, interfaceC39426a2, interfaceC39426a3, interfaceC39426a4));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: M0 */
    public final TestObserver<Void> m137885M0() {
        TestObserver<Void> testObserver = new TestObserver<>();
        mo137903d(testObserver);
        return testObserver;
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: N0 */
    public final TestObserver<Void> m137887N0(boolean z11) {
        TestObserver<Void> testObserver = new TestObserver<>();
        if (z11) {
            testObserver.cancel();
        }
        mo137903d(testObserver);
        return testObserver;
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38909e
    /* renamed from: P0 */
    public final AbstractC34329a m137890P0(long j11, TimeUnit timeUnit, InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(interfaceC34351g, "other is null");
        return m137893S0(j11, timeUnit, C34864b.m138666a(), interfaceC34351g);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    /* renamed from: R0 */
    public final AbstractC34329a m137892R0(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(interfaceC34351g, "other is null");
        return m137893S0(j11, timeUnit, abstractC34354h0, interfaceC34351g);
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    /* renamed from: S0 */
    public final AbstractC34329a m137893S0(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166340O(new C34436x(this, j11, timeUnit, abstractC34354h0, interfaceC34351g));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: V0 */
    public final <U> U m137894V0(InterfaceC39440o<? super AbstractC34329a, U> interfaceC39440o) {
        try {
            return (U) ((InterfaceC39440o) C34394a.m138170g(interfaceC39440o, "converter is null")).apply(this);
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            throw ExceptionHelper.m138447f(th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    /* renamed from: W0 */
    public final <T> AbstractC34821j<T> m137895W0() {
        return this instanceof InterfaceC40178b ? ((InterfaceC40178b) this).mo138200c() : C41128a.m166341P(new C34437y(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: X0 */
    public final <T> AbstractC34860q<T> m137896X0() {
        return this instanceof InterfaceC40179c ? ((InterfaceC40179c) this).mo138279b() : C41128a.m166342Q(new C34593r(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: Z */
    public final AbstractC34329a m137897Z() {
        return C41128a.m166340O(new C34428p(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: Z0 */
    public final <T> AbstractC34882z<T> m137898Z0() {
        return this instanceof InterfaceC40180d ? ((InterfaceC40180d) this).mo138299a() : C41128a.m166343R(new C34438z(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: a0 */
    public final AbstractC34329a m137899a0(InterfaceC34349f interfaceC34349f) {
        C34394a.m138170g(interfaceC34349f, "onLift is null");
        return C41128a.m166340O(new C34429q(this, interfaceC34349f));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: a1 */
    public final <T> AbstractC34356i0<T> m137900a1(Callable<? extends T> callable) {
        C34394a.m138170g(callable, "completionValueSupplier is null");
        return C41128a.m166344S(new C34413a0(this, callable, null));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38908d
    /* renamed from: b0 */
    public final <T> AbstractC34356i0<C34881y<T>> m137901b0() {
        return C41128a.m166344S(new C34430r(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: b1 */
    public final <T> AbstractC34356i0<T> m137902b1(T t11) {
        C34394a.m138170g(t11, "completionValue is null");
        return C41128a.m166344S(new C34413a0(this, null, t11));
    }

    @Override // io.reactivex.InterfaceC34351g
    @InterfaceC38911g("none")
    /* renamed from: d */
    public final void mo137903d(InterfaceC34337d interfaceC34337d) {
        C34394a.m138170g(interfaceC34337d, "observer is null");
        try {
            InterfaceC34337d interfaceC34337dM166359d0 = C41128a.m166359d0(this, interfaceC34337d);
            C34394a.m138170g(interfaceC34337dM166359d0, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo137877I0(interfaceC34337dM166359d0);
        } catch (NullPointerException e11) {
            throw e11;
        } catch (Throwable th2) {
            C34348a.m137958b(th2);
            C41128a.m166350Y(th2);
            throw m137838Y0(th2);
        }
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    /* renamed from: d1 */
    public final AbstractC34329a m137904d1(AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166340O(new C34416d(this, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: g */
    public final AbstractC34329a m137905g(InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(interfaceC34351g, "other is null");
        return m137845f(this, interfaceC34351g);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: h */
    public final AbstractC34329a m137906h(InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(interfaceC34351g, "next is null");
        return C41128a.m166340O(new CompletableAndThenCompletable(this, interfaceC34351g));
    }

    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.FULL)
    @InterfaceC38907c
    @InterfaceC38909e
    /* renamed from: i */
    public final <T> AbstractC34821j<T> m137907i(Publisher<T> publisher) {
        C34394a.m138170g(publisher, "next is null");
        return C41128a.m166341P(new CompletableAndThenPublisher(this, publisher));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: j */
    public final <T> AbstractC34860q<T> m137908j(InterfaceC34879w<T> interfaceC34879w) {
        C34394a.m138170g(interfaceC34879w, "next is null");
        return C41128a.m166342Q(new MaybeDelayWithCompletable(interfaceC34879w, this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: k */
    public final <T> AbstractC34882z<T> m137909k(InterfaceC34344e0<T> interfaceC34344e0) {
        C34394a.m138170g(interfaceC34344e0, "next is null");
        return C41128a.m166343R(new CompletableAndThenObservable(this, interfaceC34344e0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: l */
    public final <T> AbstractC34356i0<T> m137910l(InterfaceC34832o0<T> interfaceC34832o0) {
        C34394a.m138170g(interfaceC34832o0, "next is null");
        return C41128a.m166344S(new SingleDelayWithCompletable(interfaceC34832o0, this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: l0 */
    public final AbstractC34329a m137911l0(InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(interfaceC34351g, "other is null");
        return m137848g0(this, interfaceC34351g);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: m */
    public final <R> R m137912m(@InterfaceC38909e InterfaceC34333b<? extends R> interfaceC34333b) {
        return (R) ((InterfaceC34333b) C34394a.m138170g(interfaceC34333b, "converter is null")).m137936a(this);
    }

    @InterfaceC38911g("none")
    /* renamed from: n */
    public final void m137913n() throws InterruptedException {
        C34400f c34400f = new C34400f();
        mo137903d(c34400f);
        c34400f.m138179b();
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38909e
    /* renamed from: n0 */
    public final AbstractC34329a m137914n0(AbstractC34354h0 abstractC34354h0) {
        C34394a.m138170g(abstractC34354h0, "scheduler is null");
        return C41128a.m166340O(new CompletableObserveOn(this, abstractC34354h0));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: o */
    public final boolean m137915o(long j11, TimeUnit timeUnit) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34400f c34400f = new C34400f();
        mo137903d(c34400f);
        return c34400f.m138178a(j11, timeUnit);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38910f
    /* renamed from: p */
    public final Throwable m137917p() {
        C34400f c34400f = new C34400f();
        mo137903d(c34400f);
        return c34400f.m138181d();
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: p0 */
    public final AbstractC34329a m137918p0(InterfaceC39443r<? super Throwable> interfaceC39443r) {
        C34394a.m138170g(interfaceC39443r, "predicate is null");
        return C41128a.m166340O(new C34434v(this, interfaceC39443r));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38910f
    /* renamed from: q */
    public final Throwable m137919q(long j11, TimeUnit timeUnit) {
        C34394a.m138170g(timeUnit, "unit is null");
        C34400f c34400f = new C34400f();
        mo137903d(c34400f);
        return c34400f.m138182e(j11, timeUnit);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: q0 */
    public final AbstractC34329a m137920q0(InterfaceC39440o<? super Throwable, ? extends InterfaceC34351g> interfaceC39440o) {
        C34394a.m138170g(interfaceC39440o, "errorMapper is null");
        return C41128a.m166340O(new CompletableResumeNext(this, interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: r */
    public final AbstractC34329a m137921r() {
        return C41128a.m166340O(new CompletableCache(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: r0 */
    public final AbstractC34329a m137922r0() {
        return C41128a.m166340O(new C34415c(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: t */
    public final AbstractC34329a m137924t(InterfaceC34353h interfaceC34353h) {
        return m137849g1(((InterfaceC34353h) C34394a.m138170g(interfaceC34353h, "transformer is null")).m137961a(this));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38909e
    /* renamed from: y */
    public final AbstractC34329a m137930y(InterfaceC34351g interfaceC34351g) {
        C34394a.m138170g(interfaceC34351g, "other is null");
        return C41128a.m166340O(new CompletableAndThenCompletable(this, interfaceC34351g));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    /* renamed from: T0 */
    public static AbstractC34329a m137831T0(long j11, TimeUnit timeUnit) {
        return m137833U0(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    /* renamed from: d0 */
    public static AbstractC34329a m137841d0(Publisher<? extends InterfaceC34351g> publisher) {
        return m137846f0(publisher, Integer.MAX_VALUE, false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    @InterfaceC38905a(BackpressureKind.UNBOUNDED_IN)
    /* renamed from: j0 */
    public static AbstractC34329a m137852j0(Publisher<? extends InterfaceC34351g> publisher) {
        return m137846f0(publisher, Integer.MAX_VALUE, true);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: A0 */
    public final AbstractC34329a m137861A0(InterfaceC39443r<? super Throwable> interfaceC39443r) {
        return m137835W(m137895W0().retry(interfaceC39443r));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    /* renamed from: B */
    public final AbstractC34329a m137862B(long j11, TimeUnit timeUnit) {
        return m137866D(j11, timeUnit, C34864b.m138666a(), false);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: B0 */
    public final AbstractC34329a m137863B0(InterfaceC39440o<? super AbstractC34821j<Throwable>, ? extends Publisher<?>> interfaceC39440o) {
        return m137835W(m137895W0().retryWhen(interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    @InterfaceC38908d
    /* renamed from: E */
    public final AbstractC34329a m137868E(long j11, TimeUnit timeUnit) {
        return m137870F(j11, timeUnit, C34864b.m138666a());
    }

    @InterfaceC38907c
    @InterfaceC38911g("custom")
    @InterfaceC38908d
    /* renamed from: F */
    public final AbstractC34329a m137870F(long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return m137833U0(j11, timeUnit, abstractC34354h0).m137906h(this);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: G */
    public final AbstractC34329a m137872G(InterfaceC39426a interfaceC39426a) {
        InterfaceC39432g<? super InterfaceC34340b> interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g<? super Throwable> interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a2 = Functions.f129857c;
        return m137884M(interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39426a2, interfaceC39426a2, interfaceC39426a, interfaceC39426a2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: I */
    public final AbstractC34329a m137876I(InterfaceC39426a interfaceC39426a) {
        InterfaceC39432g<? super InterfaceC34340b> interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g<? super Throwable> interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a2 = Functions.f129857c;
        return m137884M(interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39426a, interfaceC39426a2, interfaceC39426a2, interfaceC39426a2);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: J */
    public final AbstractC34329a m137878J(InterfaceC39426a interfaceC39426a) {
        InterfaceC39432g<? super InterfaceC34340b> interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g<? super Throwable> interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a2 = Functions.f129857c;
        return m137884M(interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39426a2, interfaceC39426a2, interfaceC39426a2, interfaceC39426a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: K */
    public final AbstractC34329a m137880K(InterfaceC39432g<? super Throwable> interfaceC39432g) {
        InterfaceC39432g<? super InterfaceC34340b> interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39426a interfaceC39426a = Functions.f129857c;
        return m137884M(interfaceC39432gM138127h, interfaceC39432g, interfaceC39426a, interfaceC39426a, interfaceC39426a, interfaceC39426a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: K0 */
    public final <E extends InterfaceC34337d> E m137881K0(E e11) {
        mo137903d(e11);
        return e11;
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: N */
    public final AbstractC34329a m137886N(InterfaceC39432g<? super InterfaceC34340b> interfaceC39432g) {
        InterfaceC39432g<? super Throwable> interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39426a interfaceC39426a = Functions.f129857c;
        return m137884M(interfaceC39432g, interfaceC39432gM138127h, interfaceC39426a, interfaceC39426a, interfaceC39426a, interfaceC39426a);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: O */
    public final AbstractC34329a m137888O(InterfaceC39426a interfaceC39426a) {
        InterfaceC39432g<? super InterfaceC34340b> interfaceC39432gM138127h = Functions.m138127h();
        InterfaceC39432g<? super Throwable> interfaceC39432gM138127h2 = Functions.m138127h();
        InterfaceC39426a interfaceC39426a2 = Functions.f129857c;
        return m137884M(interfaceC39432gM138127h, interfaceC39432gM138127h2, interfaceC39426a2, interfaceC39426a, interfaceC39426a2, interfaceC39426a2);
    }

    @InterfaceC38907c
    @InterfaceC38911g(InterfaceC38911g.f141891S)
    /* renamed from: O0 */
    public final AbstractC34329a m137889O0(long j11, TimeUnit timeUnit) {
        return m137893S0(j11, timeUnit, C34864b.m138666a(), null);
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: o0 */
    public final AbstractC34329a m137916o0() {
        return m137918p0(Functions.m138122c());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: s0 */
    public final AbstractC34329a m137923s0() {
        return m137835W(m137895W0().repeat());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: t0 */
    public final AbstractC34329a m137925t0(long j11) {
        return m137835W(m137895W0().repeat(j11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: u0 */
    public final AbstractC34329a m137926u0(InterfaceC39430e interfaceC39430e) {
        return m137835W(m137895W0().repeatUntil(interfaceC39430e));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: v0 */
    public final AbstractC34329a m137927v0(InterfaceC39440o<? super AbstractC34821j<Object>, ? extends Publisher<?>> interfaceC39440o) {
        return m137835W(m137895W0().repeatWhen(interfaceC39440o));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: w0 */
    public final AbstractC34329a m137928w0() {
        return m137835W(m137895W0().retry());
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: x0 */
    public final AbstractC34329a m137929x0(long j11) {
        return m137835W(m137895W0().retry(j11));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: y0 */
    public final AbstractC34329a m137931y0(long j11, InterfaceC39443r<? super Throwable> interfaceC39443r) {
        return m137835W(m137895W0().retry(j11, interfaceC39443r));
    }

    @InterfaceC38907c
    @InterfaceC38911g("none")
    /* renamed from: z0 */
    public final AbstractC34329a m137932z0(InterfaceC39429d<? super Integer, ? super Throwable> interfaceC39429d) {
        return m137835W(m137895W0().retry(interfaceC39429d));
    }
}
