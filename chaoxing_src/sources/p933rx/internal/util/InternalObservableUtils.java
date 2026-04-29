package p933rx.internal.util;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.C39625e;
import p933rx.Notification;
import p933rx.exceptions.OnErrorNotImplementedException;
import p933rx.functions.InterfaceC39646b;
import p933rx.functions.InterfaceC39647c;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceC39660p;
import p933rx.functions.InterfaceCallableC39658n;
import p933rx.internal.operators.C39835v0;
import p933rx.observables.AbstractC39933c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public enum InternalObservableUtils {
    ;

    public static final C39884h LONG_COUNTER = new C39884h();
    public static final C39882f OBJECT_EQUALS = new C39882f();
    public static final C39893q TO_ARRAY = new C39893q();
    static final C39891o RETURNS_VOID = new C39891o();
    public static final C39883g COUNTER = new C39883g();
    static final C39881e ERROR_EXTRACTOR = new C39881e();
    public static final InterfaceC39646b<Throwable> ERROR_NOT_IMPLEMENTED = new InterfaceC39646b<Throwable>() { // from class: rx.internal.util.InternalObservableUtils.c
        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162095f(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162095f(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            OnErrorNotImplementedException onErrorNotImplementedException = new OnErrorNotImplementedException(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw onErrorNotImplementedException;
        }
    };
    public static final C39625e.b<Boolean, Object> IS_EMPTY = new C39835v0(UtilityFunctions.m162117b(), true);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$j */
    public static final class C39886j<T> implements InterfaceCallableC39658n<AbstractC39933c<T>> {
        private final int bufferSize;
        private final C39625e<T> source;

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39933c<T> abstractC39933cCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39933cCall;
        }

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public AbstractC39933c<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39933c<T> abstractC39933cM161366t4 = this.source.m161366t4(this.bufferSize);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39933cM161366t4;
        }

        public C39886j(C39625e<T> c39625e, int i11) {
            this.source = c39625e;
            this.bufferSize = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$k */
    public static final class C39887k<T> implements InterfaceCallableC39658n<AbstractC39933c<T>> {
        private final AbstractC39672h scheduler;
        private final C39625e<T> source;
        private final long time;
        private final TimeUnit unit;

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39933c<T> abstractC39933cCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39933cCall;
        }

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public AbstractC39933c<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39933c<T> abstractC39933cM161388y4 = this.source.m161388y4(this.time, this.unit, this.scheduler);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39933cM161388y4;
        }

        public C39887k(C39625e<T> c39625e, long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
            this.unit = timeUnit;
            this.source = c39625e;
            this.time = j11;
            this.scheduler = abstractC39672h;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$l */
    public static final class C39888l<T> implements InterfaceCallableC39658n<AbstractC39933c<T>> {
        private final C39625e<T> source;

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39933c<T> abstractC39933cCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39933cCall;
        }

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public AbstractC39933c<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39933c<T> abstractC39933cM161361s4 = this.source.m161361s4();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39933cM161361s4;
        }

        public C39888l(C39625e<T> c39625e) {
            this.source = c39625e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$m */
    public static final class C39889m<T> implements InterfaceCallableC39658n<AbstractC39933c<T>> {
        private final int bufferSize;
        private final AbstractC39672h scheduler;
        private final C39625e<T> source;
        private final long time;
        private final TimeUnit unit;

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39933c<T> abstractC39933cCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39933cCall;
        }

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public AbstractC39933c<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39933c<T> abstractC39933cM161375v4 = this.source.m161375v4(this.bufferSize, this.time, this.unit, this.scheduler);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39933cM161375v4;
        }

        public C39889m(C39625e<T> c39625e, int i11, long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
            this.time = j11;
            this.unit = timeUnit;
            this.scheduler = abstractC39672h;
            this.bufferSize = i11;
            this.source = c39625e;
        }
    }

    public static <T> InterfaceCallableC39658n<AbstractC39933c<T>> createReplaySupplier(C39625e<T> c39625e) {
        return new C39888l(c39625e);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$a */
    public static final class C39877a<T, R> implements InterfaceC39660p<R, T, R> {

        /* renamed from: a */
        public final InterfaceC39647c<R, ? super T> f145477a;

        public C39877a(InterfaceC39647c<R, ? super T> interfaceC39647c) {
            this.f145477a = interfaceC39647c;
        }

        @Override // p933rx.functions.InterfaceC39660p
        /* renamed from: j */
        public R mo134209j(R r11, T t11) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145477a.mo161446j(r11, t11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$b */
    public static final class C39878b implements InterfaceC39659o<Object, Boolean> {

        /* renamed from: a */
        public final Object f145478a;

        public C39878b(Object obj) {
            this.f145478a = obj;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Boolean call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM162094f = m162094f(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM162094f;
        }

        /* renamed from: f */
        public Boolean m162094f(Object obj) {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            Object obj2 = this.f145478a;
            if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
                z11 = false;
            } else {
                z11 = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$d */
    public static final class C39880d implements InterfaceC39659o<Object, Boolean> {

        /* renamed from: a */
        public final Class<?> f145479a;

        public C39880d(Class<?> cls) {
            this.f145479a = cls;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Boolean call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM162096f = m162096f(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM162096f;
        }

        /* renamed from: f */
        public Boolean m162096f(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolValueOf = Boolean.valueOf(this.f145479a.isInstance(obj));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$e */
    public static final class C39881e implements InterfaceC39659o<Notification<?>, Throwable> {
        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Throwable call(Notification<?> notification) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Throwable thM162097f = m162097f(notification);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return thM162097f;
        }

        /* renamed from: f */
        public Throwable m162097f(Notification<?> notification) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Throwable thM160862g = notification.m160862g();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return thM160862g;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$f */
    public static final class C39882f implements InterfaceC39660p<Object, Object, Boolean> {
        /* renamed from: f */
        public Boolean m162098f(Object obj, Object obj2) {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
                z11 = false;
            } else {
                z11 = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p933rx.functions.InterfaceC39660p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Boolean mo134209j(Object obj, Object obj2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM162098f = m162098f(obj, obj2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM162098f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$g */
    public static final class C39883g implements InterfaceC39660p<Integer, Object, Integer> {
        /* renamed from: f */
        public Integer m162099f(Integer num, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numValueOf = Integer.valueOf(num.intValue() + 1);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }

        @Override // p933rx.functions.InterfaceC39660p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Integer mo134209j(Integer num, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM162099f = m162099f(num, obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM162099f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$h */
    public static final class C39884h implements InterfaceC39660p<Long, Object, Long> {
        /* renamed from: f */
        public Long m162100f(Long l11, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lValueOf = Long.valueOf(l11.longValue() + 1);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lValueOf;
        }

        @Override // p933rx.functions.InterfaceC39660p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Long mo134209j(Long l11, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lM162100f = m162100f(l11, obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lM162100f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$i */
    public static final class C39885i implements InterfaceC39659o<C39625e<? extends Notification<?>>, C39625e<?>> {

        /* renamed from: a */
        public final InterfaceC39659o<? super C39625e<? extends Void>, ? extends C39625e<?>> f145480a;

        public C39885i(InterfaceC39659o<? super C39625e<? extends Void>, ? extends C39625e<?>> interfaceC39659o) {
            this.f145480a = interfaceC39659o;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ C39625e<?> call(C39625e<? extends Notification<?>> c39625e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<?> c39625eM162101f = m162101f(c39625e);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM162101f;
        }

        /* renamed from: f */
        public C39625e<?> m162101f(C39625e<? extends Notification<?>> c39625e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<?> c39625eCall = this.f145480a.call(c39625e.m161267a3(InternalObservableUtils.RETURNS_VOID));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eCall;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$n */
    public static final class C39890n implements InterfaceC39659o<C39625e<? extends Notification<?>>, C39625e<?>> {

        /* renamed from: a */
        public final InterfaceC39659o<? super C39625e<? extends Throwable>, ? extends C39625e<?>> f145481a;

        public C39890n(InterfaceC39659o<? super C39625e<? extends Throwable>, ? extends C39625e<?>> interfaceC39659o) {
            this.f145481a = interfaceC39659o;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ C39625e<?> call(C39625e<? extends Notification<?>> c39625e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<?> c39625eM162102f = m162102f(c39625e);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM162102f;
        }

        /* renamed from: f */
        public C39625e<?> m162102f(C39625e<? extends Notification<?>> c39625e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<?> c39625eCall = this.f145481a.call(c39625e.m161267a3(InternalObservableUtils.ERROR_EXTRACTOR));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eCall;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$o */
    public static final class C39891o implements InterfaceC39659o<Object, Void> {
        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM162103f = m162103f(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM162103f;
        }

        /* renamed from: f */
        public Void m162103f(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$p */
    public static final class C39892p<T, R> implements InterfaceC39659o<C39625e<T>, C39625e<R>> {

        /* renamed from: a */
        public final InterfaceC39659o<? super C39625e<T>, ? extends C39625e<R>> f145482a;

        /* renamed from: b */
        public final AbstractC39672h f145483b;

        public C39892p(InterfaceC39659o<? super C39625e<T>, ? extends C39625e<R>> interfaceC39659o, AbstractC39672h abstractC39672h) {
            this.f145482a = interfaceC39659o;
            this.f145483b = abstractC39672h;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Object call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<R> c39625eM162104f = m162104f((C39625e) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM162104f;
        }

        /* renamed from: f */
        public C39625e<R> m162104f(C39625e<T> c39625e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<R> c39625eM161150G3 = this.f145482a.call(c39625e).m161150G3(this.f145483b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM161150G3;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$q */
    public static final class C39893q implements InterfaceC39659o<List<? extends C39625e<?>>, C39625e<?>[]> {
        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ C39625e<?>[] call(List<? extends C39625e<?>> list) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<?>[] c39625eArrM162105f = m162105f(list);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eArrM162105f;
        }

        /* renamed from: f */
        public C39625e<?>[] m162105f(List<? extends C39625e<?>> list) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<?>[] c39625eArr = (C39625e[]) list.toArray(new C39625e[list.size()]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eArr;
        }
    }

    public static <T, R> InterfaceC39660p<R, T, R> createCollectorCaller(InterfaceC39647c<R, ? super T> interfaceC39647c) {
        return new C39877a(interfaceC39647c);
    }

    public static InterfaceC39659o<C39625e<? extends Notification<?>>, C39625e<?>> createRepeatDematerializer(InterfaceC39659o<? super C39625e<? extends Void>, ? extends C39625e<?>> interfaceC39659o) {
        return new C39885i(interfaceC39659o);
    }

    public static <T, R> InterfaceC39659o<C39625e<T>, C39625e<R>> createReplaySelectorAndObserveOn(InterfaceC39659o<? super C39625e<T>, ? extends C39625e<R>> interfaceC39659o, AbstractC39672h abstractC39672h) {
        return new C39892p(interfaceC39659o, abstractC39672h);
    }

    public static <T> InterfaceCallableC39658n<AbstractC39933c<T>> createReplaySupplier(C39625e<T> c39625e, int i11) {
        return new C39886j(c39625e, i11);
    }

    public static InterfaceC39659o<C39625e<? extends Notification<?>>, C39625e<?>> createRetryDematerializer(InterfaceC39659o<? super C39625e<? extends Throwable>, ? extends C39625e<?>> interfaceC39659o) {
        return new C39890n(interfaceC39659o);
    }

    public static InterfaceC39659o<Object, Boolean> equalsWith(Object obj) {
        return new C39878b(obj);
    }

    public static InterfaceC39659o<Object, Boolean> isInstanceOf(Class<?> cls) {
        return new C39880d(cls);
    }

    public static <T> InterfaceCallableC39658n<AbstractC39933c<T>> createReplaySupplier(C39625e<T> c39625e, long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        return new C39887k(c39625e, j11, timeUnit, abstractC39672h);
    }

    public static <T> InterfaceCallableC39658n<AbstractC39933c<T>> createReplaySupplier(C39625e<T> c39625e, int i11, long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        return new C39889m(c39625e, i11, j11, timeUnit, abstractC39672h);
    }
}
