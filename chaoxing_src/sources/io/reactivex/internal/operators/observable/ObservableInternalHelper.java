package io.reactivex.internal.operators.observable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34344e0;
import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34355i;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.functions.Functions;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import r40.InterfaceC39426a;
import r40.InterfaceC39427b;
import r40.InterfaceC39428c;
import r40.InterfaceC39432g;
import r40.InterfaceC39440o;
import u40.AbstractC40440a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ObservableInternalHelper {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MapToInt implements InterfaceC39440o<Object, Object> {
        INSTANCE;

        @Override // r40.InterfaceC39440o
        public Object apply(Object obj) throws Exception {
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$a */
    public static final class CallableC34610a<T> implements Callable<AbstractC40440a<T>> {
        private final int bufferSize;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final AbstractC34882z<T> parent;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC40440a<T> abstractC40440aCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC40440aCall;
        }

        public CallableC34610a(AbstractC34882z<T> abstractC34882z, int i11) {
            this.parent = abstractC34882z;
            this.bufferSize = i11;
        }

        @Override // java.util.concurrent.Callable
        public AbstractC40440a<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC40440a<T> abstractC40440aReplay = this.parent.replay(this.bufferSize);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC40440aReplay;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$b */
    public static final class CallableC34611b<T> implements Callable<AbstractC40440a<T>> {
        private final int bufferSize;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final AbstractC34882z<T> parent;
        private final AbstractC34354h0 scheduler;
        private final long time;
        private final TimeUnit unit;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC40440a<T> abstractC40440aCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC40440aCall;
        }

        public CallableC34611b(AbstractC34882z<T> abstractC34882z, int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.parent = abstractC34882z;
            this.bufferSize = i11;
            this.time = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
        }

        @Override // java.util.concurrent.Callable
        public AbstractC40440a<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC40440a<T> abstractC40440aReplay = this.parent.replay(this.bufferSize, this.time, this.unit, this.scheduler);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC40440aReplay;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$c */
    public static final class C34612c<T, U> implements InterfaceC39440o<T, InterfaceC34344e0<U>> {

        /* renamed from: a */
        public final InterfaceC39440o<? super T, ? extends Iterable<? extends U>> f131033a;

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC34344e0<U> apply(T t11) throws Exception {
            return new C34689m0((Iterable) C34394a.m138170g(this.f131033a.apply(t11), "The mapper returned a null Iterable"));
        }

        public C34612c(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o) {
            this.f131033a = interfaceC39440o;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$d */
    public static final class C34613d<U, R, T> implements InterfaceC39440o<U, R> {

        /* renamed from: a */
        public final InterfaceC39428c<? super T, ? super U, ? extends R> f131034a;

        /* renamed from: b */
        public final T f131035b;

        @Override // r40.InterfaceC39440o
        public R apply(U u11) throws Exception {
            return this.f131034a.apply(this.f131035b, u11);
        }

        public C34613d(InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, T t11) {
            this.f131034a = interfaceC39428c;
            this.f131035b = t11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$e */
    public static final class C34614e<T, R, U> implements InterfaceC39440o<T, InterfaceC34344e0<R>> {

        /* renamed from: a */
        public final InterfaceC39428c<? super T, ? super U, ? extends R> f131036a;

        /* renamed from: b */
        public final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> f131037b;

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC34344e0<R> apply(T t11) throws Exception {
            return new C34722x0((InterfaceC34344e0) C34394a.m138170g(this.f131037b.apply(t11), "The mapper returned a null ObservableSource"), new C34613d(this.f131036a, t11));
        }

        public C34614e(InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c, InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> interfaceC39440o) {
            this.f131036a = interfaceC39428c;
            this.f131037b = interfaceC39440o;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$f */
    public static final class C34615f<T, U> implements InterfaceC39440o<T, InterfaceC34344e0<T>> {

        /* renamed from: a */
        public final InterfaceC39440o<? super T, ? extends InterfaceC34344e0<U>> f131038a;

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC34344e0<T> apply(T t11) throws Exception {
            return new C34702q1((InterfaceC34344e0) C34394a.m138170g(this.f131038a.apply(t11), "The itemDelay returned a null ObservableSource"), 1L).map(Functions.m138133n(t11)).defaultIfEmpty(t11);
        }

        public C34615f(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<U>> interfaceC39440o) {
            this.f131038a = interfaceC39440o;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$g */
    public static final class C34616g<T> implements InterfaceC39426a {

        /* renamed from: a */
        public final InterfaceC34352g0<T> f131039a;

        @Override // r40.InterfaceC39426a
        public void run() throws Exception {
            this.f131039a.onComplete();
        }

        public C34616g(InterfaceC34352g0<T> interfaceC34352g0) {
            this.f131039a = interfaceC34352g0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$h */
    public static final class C34617h<T> implements InterfaceC39432g<Throwable> {

        /* renamed from: a */
        public final InterfaceC34352g0<T> f131040a;

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            this.f131040a.onError(th2);
        }

        public C34617h(InterfaceC34352g0<T> interfaceC34352g0) {
            this.f131040a = interfaceC34352g0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$i */
    public static final class C34618i<T> implements InterfaceC39432g<T> {

        /* renamed from: a */
        public final InterfaceC34352g0<T> f131041a;

        @Override // r40.InterfaceC39432g
        public void accept(T t11) throws Exception {
            this.f131041a.onNext(t11);
        }

        public C34618i(InterfaceC34352g0<T> interfaceC34352g0) {
            this.f131041a = interfaceC34352g0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$j */
    public static final class CallableC34619j<T> implements Callable<AbstractC40440a<T>> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final AbstractC34882z<T> parent;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC40440a<T> abstractC40440aCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC40440aCall;
        }

        public CallableC34619j(AbstractC34882z<T> abstractC34882z) {
            this.parent = abstractC34882z;
        }

        @Override // java.util.concurrent.Callable
        public AbstractC40440a<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC40440a<T> abstractC40440aReplay = this.parent.replay();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC40440aReplay;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$k */
    public static final class C34620k<T, R> implements InterfaceC39440o<AbstractC34882z<T>, InterfaceC34344e0<R>> {

        /* renamed from: a */
        public final InterfaceC39440o<? super AbstractC34882z<T>, ? extends InterfaceC34344e0<R>> f131042a;

        /* renamed from: b */
        public final AbstractC34354h0 f131043b;

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC34344e0<R> apply(AbstractC34882z<T> abstractC34882z) throws Exception {
            return AbstractC34882z.wrap((InterfaceC34344e0) C34394a.m138170g(this.f131042a.apply(abstractC34882z), "The selector returned a null ObservableSource")).observeOn(this.f131043b);
        }

        public C34620k(InterfaceC39440o<? super AbstractC34882z<T>, ? extends InterfaceC34344e0<R>> interfaceC39440o, AbstractC34354h0 abstractC34354h0) {
            this.f131042a = interfaceC39440o;
            this.f131043b = abstractC34354h0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$l */
    public static final class C34621l<T, S> implements InterfaceC39428c<S, InterfaceC34355i<T>, S> {

        /* renamed from: a */
        public final InterfaceC39427b<S, InterfaceC34355i<T>> f131044a;

        @Override // r40.InterfaceC39428c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public S apply(S s11, InterfaceC34355i<T> interfaceC34355i) throws Exception {
            this.f131044a.accept(s11, interfaceC34355i);
            return s11;
        }

        public C34621l(InterfaceC39427b<S, InterfaceC34355i<T>> interfaceC39427b) {
            this.f131044a = interfaceC39427b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$m */
    public static final class C34622m<T, S> implements InterfaceC39428c<S, InterfaceC34355i<T>, S> {

        /* renamed from: a */
        public final InterfaceC39432g<InterfaceC34355i<T>> f131045a;

        @Override // r40.InterfaceC39428c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public S apply(S s11, InterfaceC34355i<T> interfaceC34355i) throws Exception {
            this.f131045a.accept(interfaceC34355i);
            return s11;
        }

        public C34622m(InterfaceC39432g<InterfaceC34355i<T>> interfaceC39432g) {
            this.f131045a = interfaceC39432g;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$n */
    public static final class CallableC34623n<T> implements Callable<AbstractC40440a<T>> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final AbstractC34882z<T> parent;
        private final AbstractC34354h0 scheduler;
        private final long time;
        private final TimeUnit unit;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC40440a<T> abstractC40440aCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC40440aCall;
        }

        public CallableC34623n(AbstractC34882z<T> abstractC34882z, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
            this.parent = abstractC34882z;
            this.time = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC34354h0;
        }

        @Override // java.util.concurrent.Callable
        public AbstractC40440a<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC40440a<T> abstractC40440aReplay = this.parent.replay(this.time, this.unit, this.scheduler);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC40440aReplay;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$o */
    public static final class C34624o<T, R> implements InterfaceC39440o<List<InterfaceC34344e0<? extends T>>, InterfaceC34344e0<? extends R>> {

        /* renamed from: a */
        public final InterfaceC39440o<? super Object[], ? extends R> f131046a;

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC34344e0<? extends R> apply(List<InterfaceC34344e0<? extends T>> list) {
            return AbstractC34882z.zipIterable(list, this.f131046a, false, AbstractC34882z.bufferSize());
        }

        public C34624o(InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
            this.f131046a = interfaceC39440o;
        }
    }

    /* renamed from: a */
    public static <T, U> InterfaceC39440o<T, InterfaceC34344e0<U>> m138301a(InterfaceC39440o<? super T, ? extends Iterable<? extends U>> interfaceC39440o) {
        return new C34612c(interfaceC39440o);
    }

    /* renamed from: b */
    public static <T, U, R> InterfaceC39440o<T, InterfaceC34344e0<R>> m138302b(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<? extends U>> interfaceC39440o, InterfaceC39428c<? super T, ? super U, ? extends R> interfaceC39428c) {
        return new C34614e(interfaceC39428c, interfaceC39440o);
    }

    /* renamed from: c */
    public static <T, U> InterfaceC39440o<T, InterfaceC34344e0<T>> m138303c(InterfaceC39440o<? super T, ? extends InterfaceC34344e0<U>> interfaceC39440o) {
        return new C34615f(interfaceC39440o);
    }

    /* renamed from: d */
    public static <T> InterfaceC39426a m138304d(InterfaceC34352g0<T> interfaceC34352g0) {
        return new C34616g(interfaceC34352g0);
    }

    /* renamed from: e */
    public static <T> InterfaceC39432g<Throwable> m138305e(InterfaceC34352g0<T> interfaceC34352g0) {
        return new C34617h(interfaceC34352g0);
    }

    /* renamed from: f */
    public static <T> InterfaceC39432g<T> m138306f(InterfaceC34352g0<T> interfaceC34352g0) {
        return new C34618i(interfaceC34352g0);
    }

    /* renamed from: g */
    public static <T> Callable<AbstractC40440a<T>> m138307g(AbstractC34882z<T> abstractC34882z) {
        return new CallableC34619j(abstractC34882z);
    }

    /* renamed from: h */
    public static <T> Callable<AbstractC40440a<T>> m138308h(AbstractC34882z<T> abstractC34882z, int i11) {
        return new CallableC34610a(abstractC34882z, i11);
    }

    /* renamed from: i */
    public static <T> Callable<AbstractC40440a<T>> m138309i(AbstractC34882z<T> abstractC34882z, int i11, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return new CallableC34611b(abstractC34882z, i11, j11, timeUnit, abstractC34354h0);
    }

    /* renamed from: j */
    public static <T> Callable<AbstractC40440a<T>> m138310j(AbstractC34882z<T> abstractC34882z, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0) {
        return new CallableC34623n(abstractC34882z, j11, timeUnit, abstractC34354h0);
    }

    /* renamed from: k */
    public static <T, R> InterfaceC39440o<AbstractC34882z<T>, InterfaceC34344e0<R>> m138311k(InterfaceC39440o<? super AbstractC34882z<T>, ? extends InterfaceC34344e0<R>> interfaceC39440o, AbstractC34354h0 abstractC34354h0) {
        return new C34620k(interfaceC39440o, abstractC34354h0);
    }

    /* renamed from: l */
    public static <T, S> InterfaceC39428c<S, InterfaceC34355i<T>, S> m138312l(InterfaceC39427b<S, InterfaceC34355i<T>> interfaceC39427b) {
        return new C34621l(interfaceC39427b);
    }

    /* renamed from: m */
    public static <T, S> InterfaceC39428c<S, InterfaceC34355i<T>, S> m138313m(InterfaceC39432g<InterfaceC34355i<T>> interfaceC39432g) {
        return new C34622m(interfaceC39432g);
    }

    /* renamed from: n */
    public static <T, R> InterfaceC39440o<List<InterfaceC34344e0<? extends T>>, InterfaceC34344e0<? extends R>> m138314n(InterfaceC39440o<? super Object[], ? extends R> interfaceC39440o) {
        return new C34624o(interfaceC39440o);
    }

    public ObservableInternalHelper() {
        throw new IllegalStateException("No instances!");
    }
}
