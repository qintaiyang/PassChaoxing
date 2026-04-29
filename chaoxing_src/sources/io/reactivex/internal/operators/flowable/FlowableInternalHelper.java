package io.reactivex.internal.operators.flowable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34355i;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.functions.Functions;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import q40.AbstractC39196a;
import r40.InterfaceC39426a;
import r40.InterfaceC39427b;
import r40.InterfaceC39428c;
import r40.InterfaceC39432g;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowableInternalHelper {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum RequestMax implements InterfaceC39432g<Subscription> {
        INSTANCE;

        @Override // r40.InterfaceC39432g
        public void accept(Subscription subscription) throws Exception {
            subscription.request(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$a */
    public static final class CallableC34450a<T> implements Callable<AbstractC39196a<T>> {
        private final int bufferSize;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final AbstractC34821j<T> parent;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39196a<T> abstractC39196aCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39196aCall;
        }

        public CallableC34450a(AbstractC34821j<T> abstractC34821j, int i11) {
            this.parent = abstractC34821j;
            this.bufferSize = i11;
        }

        @Override // java.util.concurrent.Callable
        public AbstractC39196a<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39196a<T> abstractC39196aReplay = this.parent.replay(this.bufferSize);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39196aReplay;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$b */
    public static final class CallableC34451b<T> implements Callable<AbstractC39196a<T>> {
        private final int bufferSize;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final AbstractC34821j<T> parent;
        private final AbstractC34354h0 scheduler;
        private final long time;
        private final TimeUnit unit;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39196a<T> abstractC39196aCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39196aCall;
        }

        public CallableC34451b(AbstractC34821j<T> abstractC34821j, int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.parent = abstractC34821j;
            this.bufferSize = i11;
            this.time = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
        }

        @Override // java.util.concurrent.Callable
        public AbstractC39196a<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39196a<T> abstractC39196aReplay = this.parent.replay(this.bufferSize, this.time, this.unit, this.scheduler);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39196aReplay;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$c */
    public static final class C34452c<T, U> implements InterfaceC39440o<T, Publisher<U>> {

        /* renamed from: a */
        public final InterfaceC39440o<? super T, ? extends Iterable<? extends U>> f130164a;

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Publisher<U> apply(T t11) throws Exception {
            return new FlowableFromIterable((Iterable) C34394a.m138170g(this.f130164a.apply(t11), "The mapper returned a null Iterable"));
        }

        public C34452c(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o) {
            this.f130164a = interfaceC39440o;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$d */
    public static final class C34453d<U, R, T> implements InterfaceC39440o<U, R> {

        /* renamed from: a */
        public final InterfaceC39428c<? super T, ? super U, ? extends R> f130165a;

        /* renamed from: b */
        public final T f130166b;

        @Override // r40.InterfaceC39440o
        public R apply(U u11) throws Exception {
            return this.f130165a.apply(this.f130166b, u11);
        }

        public C34453d(InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, T t11) {
            this.f130165a = interfaceC39428c;
            this.f130166b = t11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$e */
    public static final class C34454e<T, R, U> implements InterfaceC39440o<T, Publisher<R>> {

        /* renamed from: a */
        public final InterfaceC39428c<? super T, ? super U, ? extends R> f130167a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends Publisher<? extends U>> f130168b;

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Publisher<R> apply(T t11) throws Exception {
            return new C34533q0((Publisher) C34394a.m138170g(this.f130168b.apply(t11), "The mapper returned a null Publisher"), new C34453d(this.f130167a, t11));
        }

        public C34454e(InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, InterfaceC39440o<? super T, ? extends Publisher<? extends U>> interfaceC39440o) {
            this.f130167a = interfaceC39428c;
            this.f130168b = interfaceC39440o;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$f */
    public static final class C34455f<T, U> implements InterfaceC39440o<T, Publisher<T>> {

        /* renamed from: a */
        public final InterfaceC39440o<? super T, ? extends Publisher<U>> f130169a;

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Publisher<T> apply(T t11) throws Exception {
            return new C34502e1((Publisher) C34394a.m138170g(this.f130169a.apply(t11), "The itemDelay returned a null Publisher"), 1L).map(Functions.m138133n(t11)).defaultIfEmpty(t11);
        }

        public C34455f(InterfaceC39440o<? super T, ? extends Publisher<U>> interfaceC39440o) {
            this.f130169a = interfaceC39440o;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$g */
    public static final class CallableC34456g<T> implements Callable<AbstractC39196a<T>> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final AbstractC34821j<T> parent;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39196a<T> abstractC39196aCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39196aCall;
        }

        public CallableC34456g(AbstractC34821j<T> abstractC34821j) {
            this.parent = abstractC34821j;
        }

        @Override // java.util.concurrent.Callable
        public AbstractC39196a<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39196a<T> abstractC39196aReplay = this.parent.replay();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39196aReplay;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$h */
    public static final class C34457h<T, R> implements InterfaceC39440o<AbstractC34821j<T>, Publisher<R>> {

        /* renamed from: a */
        public final InterfaceC39440o<? super AbstractC34821j<T>, ? extends Publisher<R>> f130170a;

        /* renamed from: b */
        public final AbstractC34354h0 f130171b;

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Publisher<R> apply(AbstractC34821j<T> abstractC34821j) throws Exception {
            return AbstractC34821j.fromPublisher((Publisher) C34394a.m138170g(this.f130170a.apply(abstractC34821j), "The selector returned a null Publisher")).observeOn(this.f130171b);
        }

        public C34457h(InterfaceC39440o<? super AbstractC34821j<T>, ? extends Publisher<R>> interfaceC39440o, AbstractC34354h0 abstractC34354h0) {
            this.f130170a = interfaceC39440o;
            this.f130171b = abstractC34354h0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$i */
    public static final class C34458i<T, S> implements InterfaceC39428c<S, InterfaceC34355i<T>, S> {

        /* renamed from: a */
        public final InterfaceC39427b<S, InterfaceC34355i<T>> f130172a;

        @Override // r40.InterfaceC39428c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public S apply(S s11, InterfaceC34355i<T> interfaceC34355i) throws Exception {
            this.f130172a.accept(s11, interfaceC34355i);
            return s11;
        }

        public C34458i(InterfaceC39427b<S, InterfaceC34355i<T>> interfaceC39427b) {
            this.f130172a = interfaceC39427b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$j */
    public static final class C34459j<T, S> implements InterfaceC39428c<S, InterfaceC34355i<T>, S> {

        /* renamed from: a */
        public final InterfaceC39432g<InterfaceC34355i<T>> f130173a;

        @Override // r40.InterfaceC39428c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public S apply(S s11, InterfaceC34355i<T> interfaceC34355i) throws Exception {
            this.f130173a.accept(interfaceC34355i);
            return s11;
        }

        public C34459j(InterfaceC39432g<InterfaceC34355i<T>> interfaceC39432g) {
            this.f130173a = interfaceC39432g;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$k */
    public static final class C34460k<T> implements InterfaceC39426a {

        /* renamed from: a */
        public final Subscriber<T> f130174a;

        @Override // r40.InterfaceC39426a
        public void run() throws Exception {
            this.f130174a.onComplete();
        }

        public C34460k(Subscriber<T> subscriber) {
            this.f130174a = subscriber;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$l */
    public static final class C34461l<T> implements InterfaceC39432g<Throwable> {

        /* renamed from: a */
        public final Subscriber<T> f130175a;

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            this.f130175a.onError(th2);
        }

        public C34461l(Subscriber<T> subscriber) {
            this.f130175a = subscriber;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$m */
    public static final class C34462m<T> implements InterfaceC39432g<T> {

        /* renamed from: a */
        public final Subscriber<T> f130176a;

        @Override // r40.InterfaceC39432g
        public void accept(T t11) throws Exception {
            this.f130176a.onNext(t11);
        }

        public C34462m(Subscriber<T> subscriber) {
            this.f130176a = subscriber;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$n */
    public static final class CallableC34463n<T> implements Callable<AbstractC39196a<T>> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final AbstractC34821j<T> parent;
        private final AbstractC34354h0 scheduler;
        private final long time;
        private final TimeUnit unit;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39196a<T> abstractC39196aCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39196aCall;
        }

        public CallableC34463n(AbstractC34821j<T> abstractC34821j, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.parent = abstractC34821j;
            this.time = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
        }

        @Override // java.util.concurrent.Callable
        public AbstractC39196a<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39196a<T> abstractC39196aReplay = this.parent.replay(this.time, this.unit, this.scheduler);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39196aReplay;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$o */
    public static final class C34464o<T, R> implements InterfaceC39440o<List<Publisher<? extends T>>, Publisher<? extends R>> {

        /* renamed from: a */
        public final InterfaceC39440o<? super Object[], ? extends R> f130177a;

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Publisher<? extends R> apply(List<Publisher<? extends T>> list) {
            return AbstractC34821j.zipIterable(list, this.f130177a, false, AbstractC34821j.bufferSize());
        }

        public C34464o(InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
            this.f130177a = interfaceC39440o;
        }
    }

    /* renamed from: a */
    public static <T, U> InterfaceC39440o<T, Publisher<U>> m138204a(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o) {
        return new C34452c(interfaceC39440o);
    }

    /* renamed from: b */
    public static <T, U, R> InterfaceC39440o<T, Publisher<R>> m138205b(InterfaceC39440o<? super T, ? extends Publisher<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
        return new C34454e(interfaceC39428c, interfaceC39440o);
    }

    /* renamed from: c */
    public static <T, U> InterfaceC39440o<T, Publisher<T>> m138206c(InterfaceC39440o<? super T, ? extends Publisher<U>> interfaceC39440o) {
        return new C34455f(interfaceC39440o);
    }

    /* renamed from: d */
    public static <T> Callable<AbstractC39196a<T>> m138207d(AbstractC34821j<T> abstractC34821j) {
        return new CallableC34456g(abstractC34821j);
    }

    /* renamed from: e */
    public static <T> Callable<AbstractC39196a<T>> m138208e(AbstractC34821j<T> abstractC34821j, int i11) {
        return new CallableC34450a(abstractC34821j, i11);
    }

    /* renamed from: f */
    public static <T> Callable<AbstractC39196a<T>> m138209f(AbstractC34821j<T> abstractC34821j, int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return new CallableC34451b(abstractC34821j, i11, j11, timeUnit, abstractC34354h0);
    }

    /* renamed from: g */
    public static <T> Callable<AbstractC39196a<T>> m138210g(AbstractC34821j<T> abstractC34821j, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return new CallableC34463n(abstractC34821j, j11, timeUnit, abstractC34354h0);
    }

    /* renamed from: h */
    public static <T, R> InterfaceC39440o<AbstractC34821j<T>, Publisher<R>> m138211h(InterfaceC39440o<? super AbstractC34821j<T>, ? extends Publisher<R>> interfaceC39440o, AbstractC34354h0 abstractC34354h0) {
        return new C34457h(interfaceC39440o, abstractC34354h0);
    }

    /* renamed from: i */
    public static <T, S> InterfaceC39428c<S, InterfaceC34355i<T>, S> m138212i(InterfaceC39427b<S, InterfaceC34355i<T>> interfaceC39427b) {
        return new C34458i(interfaceC39427b);
    }

    /* renamed from: j */
    public static <T, S> InterfaceC39428c<S, InterfaceC34355i<T>, S> m138213j(InterfaceC39432g<InterfaceC34355i<T>> interfaceC39432g) {
        return new C34459j(interfaceC39432g);
    }

    /* renamed from: k */
    public static <T> InterfaceC39426a m138214k(Subscriber<T> subscriber) {
        return new C34460k(subscriber);
    }

    /* renamed from: l */
    public static <T> InterfaceC39432g<Throwable> m138215l(Subscriber<T> subscriber) {
        return new C34461l(subscriber);
    }

    /* renamed from: m */
    public static <T> InterfaceC39432g<T> m138216m(Subscriber<T> subscriber) {
        return new C34462m(subscriber);
    }

    /* renamed from: n */
    public static <T, R> InterfaceC39440o<List<Publisher<? extends T>>, Publisher<? extends R>> m138217n(InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        return new C34464o(interfaceC39440o);
    }

    public FlowableInternalHelper() {
        throw new IllegalStateException("No instances!");
    }
}
