package p336rx.internal.util;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.C6842e;
import p336rx.Notification;
import p336rx.exceptions.OnErrorNotImplementedException;
import p336rx.functions.InterfaceC6863b;
import p336rx.functions.InterfaceC6864c;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceC6877p;
import p336rx.functions.InterfaceCallableC6875n;
import p336rx.internal.operators.C7052v0;
import p336rx.observables.AbstractC7150c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public enum InternalObservableUtils {
    ;

    public static final C7101h LONG_COUNTER = new C7101h();
    public static final C7099f OBJECT_EQUALS = new C7099f();
    public static final C7110q TO_ARRAY = new C7110q();
    static final C7108o RETURNS_VOID = new C7108o();
    public static final C7100g COUNTER = new C7100g();
    static final C7098e ERROR_EXTRACTOR = new C7098e();
    public static final InterfaceC6863b<Throwable> ERROR_NOT_IMPLEMENTED = new InterfaceC6863b<Throwable>() { // from class: rx.internal.util.InternalObservableUtils.c
        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23649f(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23649f(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            OnErrorNotImplementedException onErrorNotImplementedException = new OnErrorNotImplementedException(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw onErrorNotImplementedException;
        }
    };
    public static final C6842e.b<Boolean, Object> IS_EMPTY = new C7052v0(UtilityFunctions.m23671b(), true);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$j */
    public static final class C7103j<T> implements InterfaceCallableC6875n<AbstractC7150c<T>> {
        private final int bufferSize;
        private final C6842e<T> source;

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC7150c<T> abstractC7150cCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC7150cCall;
        }

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public AbstractC7150c<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC7150c<T> abstractC7150cM22920t4 = this.source.m22920t4(this.bufferSize);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC7150cM22920t4;
        }

        public C7103j(C6842e<T> c6842e, int i9) {
            this.source = c6842e;
            this.bufferSize = i9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$k */
    public static final class C7104k<T> implements InterfaceCallableC6875n<AbstractC7150c<T>> {
        private final AbstractC6889h scheduler;
        private final C6842e<T> source;
        private final long time;
        private final TimeUnit unit;

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC7150c<T> abstractC7150cCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC7150cCall;
        }

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public AbstractC7150c<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC7150c<T> abstractC7150cM22942y4 = this.source.m22942y4(this.time, this.unit, this.scheduler);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC7150cM22942y4;
        }

        public C7104k(C6842e<T> c6842e, long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
            this.unit = timeUnit;
            this.source = c6842e;
            this.time = j9;
            this.scheduler = abstractC6889h;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$l */
    public static final class C7105l<T> implements InterfaceCallableC6875n<AbstractC7150c<T>> {
        private final C6842e<T> source;

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC7150c<T> abstractC7150cCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC7150cCall;
        }

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public AbstractC7150c<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC7150c<T> abstractC7150cM22915s4 = this.source.m22915s4();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC7150cM22915s4;
        }

        public C7105l(C6842e<T> c6842e) {
            this.source = c6842e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$m */
    public static final class C7106m<T> implements InterfaceCallableC6875n<AbstractC7150c<T>> {
        private final int bufferSize;
        private final AbstractC6889h scheduler;
        private final C6842e<T> source;
        private final long time;
        private final TimeUnit unit;

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC7150c<T> abstractC7150cCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC7150cCall;
        }

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public AbstractC7150c<T> call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC7150c<T> abstractC7150cM22929v4 = this.source.m22929v4(this.bufferSize, this.time, this.unit, this.scheduler);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC7150cM22929v4;
        }

        public C7106m(C6842e<T> c6842e, int i9, long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
            this.time = j9;
            this.unit = timeUnit;
            this.scheduler = abstractC6889h;
            this.bufferSize = i9;
            this.source = c6842e;
        }
    }

    public static <T> InterfaceCallableC6875n<AbstractC7150c<T>> createReplaySupplier(C6842e<T> c6842e) {
        return new C7105l(c6842e);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$a */
    public static final class C7094a<T, R> implements InterfaceC6877p<R, T, R> {

        /* renamed from: a */
        public final InterfaceC6864c<R, ? super T> f22253a;

        public C7094a(InterfaceC6864c<R, ? super T> interfaceC6864c) {
            this.f22253a = interfaceC6864c;
        }

        @Override // p336rx.functions.InterfaceC6877p
        /* renamed from: j */
        public R mo19828j(R r9, T t9) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22253a.mo23000j(r9, t9);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$b */
    public static final class C7095b implements InterfaceC6876o<Object, Boolean> {

        /* renamed from: a */
        public final Object f22254a;

        public C7095b(Object obj) {
            this.f22254a = obj;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ Boolean call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM23648f = m23648f(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM23648f;
        }

        /* renamed from: f */
        public Boolean m23648f(Object obj) {
            boolean z9;
            NBSRunnableInstrumentation.preRunMethod(this);
            Object obj2 = this.f22254a;
            if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
                z9 = false;
            } else {
                z9 = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z9);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$d */
    public static final class C7097d implements InterfaceC6876o<Object, Boolean> {

        /* renamed from: a */
        public final Class<?> f22255a;

        public C7097d(Class<?> cls) {
            this.f22255a = cls;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ Boolean call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM23650f = m23650f(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM23650f;
        }

        /* renamed from: f */
        public Boolean m23650f(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolValueOf = Boolean.valueOf(this.f22255a.isInstance(obj));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$e */
    public static final class C7098e implements InterfaceC6876o<Notification<?>, Throwable> {
        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ Throwable call(Notification<?> notification) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Throwable thM23651f = m23651f(notification);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return thM23651f;
        }

        /* renamed from: f */
        public Throwable m23651f(Notification<?> notification) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Throwable thM22416g = notification.m22416g();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return thM22416g;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$f */
    public static final class C7099f implements InterfaceC6877p<Object, Object, Boolean> {
        /* renamed from: f */
        public Boolean m23652f(Object obj, Object obj2) {
            boolean z9;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
                z9 = false;
            } else {
                z9 = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z9);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p336rx.functions.InterfaceC6877p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Boolean mo19828j(Object obj, Object obj2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM23652f = m23652f(obj, obj2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM23652f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$g */
    public static final class C7100g implements InterfaceC6877p<Integer, Object, Integer> {
        /* renamed from: f */
        public Integer m23653f(Integer num, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numValueOf = Integer.valueOf(num.intValue() + 1);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }

        @Override // p336rx.functions.InterfaceC6877p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Integer mo19828j(Integer num, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM23653f = m23653f(num, obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM23653f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$h */
    public static final class C7101h implements InterfaceC6877p<Long, Object, Long> {
        /* renamed from: f */
        public Long m23654f(Long l9, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lValueOf = Long.valueOf(l9.longValue() + 1);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lValueOf;
        }

        @Override // p336rx.functions.InterfaceC6877p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Long mo19828j(Long l9, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lM23654f = m23654f(l9, obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lM23654f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$i */
    public static final class C7102i implements InterfaceC6876o<C6842e<? extends Notification<?>>, C6842e<?>> {

        /* renamed from: a */
        public final InterfaceC6876o<? super C6842e<? extends Void>, ? extends C6842e<?>> f22256a;

        public C7102i(InterfaceC6876o<? super C6842e<? extends Void>, ? extends C6842e<?>> interfaceC6876o) {
            this.f22256a = interfaceC6876o;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ C6842e<?> call(C6842e<? extends Notification<?>> c6842e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<?> c6842eM23655f = m23655f(c6842e);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM23655f;
        }

        /* renamed from: f */
        public C6842e<?> m23655f(C6842e<? extends Notification<?>> c6842e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<?> c6842eCall = this.f22256a.call(c6842e.m22821a3(InternalObservableUtils.RETURNS_VOID));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eCall;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$n */
    public static final class C7107n implements InterfaceC6876o<C6842e<? extends Notification<?>>, C6842e<?>> {

        /* renamed from: a */
        public final InterfaceC6876o<? super C6842e<? extends Throwable>, ? extends C6842e<?>> f22257a;

        public C7107n(InterfaceC6876o<? super C6842e<? extends Throwable>, ? extends C6842e<?>> interfaceC6876o) {
            this.f22257a = interfaceC6876o;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ C6842e<?> call(C6842e<? extends Notification<?>> c6842e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<?> c6842eM23656f = m23656f(c6842e);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM23656f;
        }

        /* renamed from: f */
        public C6842e<?> m23656f(C6842e<? extends Notification<?>> c6842e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<?> c6842eCall = this.f22257a.call(c6842e.m22821a3(InternalObservableUtils.ERROR_EXTRACTOR));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eCall;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$o */
    public static final class C7108o implements InterfaceC6876o<Object, Void> {
        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ Void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM23657f = m23657f(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM23657f;
        }

        /* renamed from: f */
        public Void m23657f(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$p */
    public static final class C7109p<T, R> implements InterfaceC6876o<C6842e<T>, C6842e<R>> {

        /* renamed from: a */
        public final InterfaceC6876o<? super C6842e<T>, ? extends C6842e<R>> f22258a;

        /* renamed from: b */
        public final AbstractC6889h f22259b;

        public C7109p(InterfaceC6876o<? super C6842e<T>, ? extends C6842e<R>> interfaceC6876o, AbstractC6889h abstractC6889h) {
            this.f22258a = interfaceC6876o;
            this.f22259b = abstractC6889h;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ Object call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<R> c6842eM23658f = m23658f((C6842e) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM23658f;
        }

        /* renamed from: f */
        public C6842e<R> m23658f(C6842e<T> c6842e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<R> c6842eM22704G3 = this.f22258a.call(c6842e).m22704G3(this.f22259b);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM22704G3;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.util.InternalObservableUtils$q */
    public static final class C7110q implements InterfaceC6876o<List<? extends C6842e<?>>, C6842e<?>[]> {
        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ C6842e<?>[] call(List<? extends C6842e<?>> list) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<?>[] c6842eArrM23659f = m23659f(list);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eArrM23659f;
        }

        /* renamed from: f */
        public C6842e<?>[] m23659f(List<? extends C6842e<?>> list) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<?>[] c6842eArr = (C6842e[]) list.toArray(new C6842e[list.size()]);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eArr;
        }
    }

    public static <T, R> InterfaceC6877p<R, T, R> createCollectorCaller(InterfaceC6864c<R, ? super T> interfaceC6864c) {
        return new C7094a(interfaceC6864c);
    }

    public static InterfaceC6876o<C6842e<? extends Notification<?>>, C6842e<?>> createRepeatDematerializer(InterfaceC6876o<? super C6842e<? extends Void>, ? extends C6842e<?>> interfaceC6876o) {
        return new C7102i(interfaceC6876o);
    }

    public static <T, R> InterfaceC6876o<C6842e<T>, C6842e<R>> createReplaySelectorAndObserveOn(InterfaceC6876o<? super C6842e<T>, ? extends C6842e<R>> interfaceC6876o, AbstractC6889h abstractC6889h) {
        return new C7109p(interfaceC6876o, abstractC6889h);
    }

    public static <T> InterfaceCallableC6875n<AbstractC7150c<T>> createReplaySupplier(C6842e<T> c6842e, int i9) {
        return new C7103j(c6842e, i9);
    }

    public static InterfaceC6876o<C6842e<? extends Notification<?>>, C6842e<?>> createRetryDematerializer(InterfaceC6876o<? super C6842e<? extends Throwable>, ? extends C6842e<?>> interfaceC6876o) {
        return new C7107n(interfaceC6876o);
    }

    public static InterfaceC6876o<Object, Boolean> equalsWith(Object obj) {
        return new C7095b(obj);
    }

    public static InterfaceC6876o<Object, Boolean> isInstanceOf(Class<?> cls) {
        return new C7097d(cls);
    }

    public static <T> InterfaceCallableC6875n<AbstractC7150c<T>> createReplaySupplier(C6842e<T> c6842e, long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        return new C7104k(c6842e, j9, timeUnit, abstractC6889h);
    }

    public static <T> InterfaceCallableC6875n<AbstractC7150c<T>> createReplaySupplier(C6842e<T> c6842e, int i9, long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        return new C7106m(c6842e, i9, j9, timeUnit, abstractC6889h);
    }
}
