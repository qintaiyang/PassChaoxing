package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.functions.InterfaceC6862a;
import p336rx.subjects.AbstractC7160d;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class BufferUntilSubscriber<T> extends AbstractC7160d<T, T> {

    /* renamed from: d */
    public static final InterfaceC6848f f20826d = new C6891a();

    /* renamed from: b */
    public final State<T> f20827b;

    /* renamed from: c */
    public boolean f20828c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class State<T> extends AtomicReference<InterfaceC6848f<? super T>> {
        private static final long serialVersionUID = 8026705089538090368L;
        boolean emitting;
        final Object guard = new Object();
        final ConcurrentLinkedQueue<Object> buffer = new ConcurrentLinkedQueue<>();

        public boolean casObserverRef(InterfaceC6848f<? super T> interfaceC6848f, InterfaceC6848f<? super T> interfaceC6848f2) {
            return compareAndSet(interfaceC6848f, interfaceC6848f2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.BufferUntilSubscriber$b */
    public static final class C6892b<T> implements C6842e.a<T> {

        /* renamed from: a */
        public final State<T> f20829a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.BufferUntilSubscriber$b$a */
        public class a implements InterfaceC6862a {
            public a() {
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6892b.this.f20829a.set(BufferUntilSubscriber.f20826d);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C6892b(State<T> state) {
            this.f20829a = state;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23124f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23124f(AbstractC7140l<? super T> abstractC7140l) {
            boolean z9;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f20829a.casObserverRef(null, abstractC7140l)) {
                abstractC7140l.m23799l(C7167e.m23964a(new a()));
                synchronized (this.f20829a.guard) {
                    try {
                        State<T> state = this.f20829a;
                        if (!state.emitting) {
                            z9 = true;
                            state.emitting = true;
                        } else {
                            z9 = false;
                        }
                    } finally {
                    }
                }
                if (z9) {
                    while (true) {
                        Object objPoll = this.f20829a.buffer.poll();
                        if (objPoll != null) {
                            NotificationLite.m23141a(this.f20829a.get(), objPoll);
                        } else {
                            synchronized (this.f20829a.guard) {
                                try {
                                    if (this.f20829a.buffer.isEmpty()) {
                                        break;
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                    this.f20829a.emitting = false;
                }
            } else {
                abstractC7140l.onError(new IllegalStateException("Only one subscriber allowed!"));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public BufferUntilSubscriber(State<T> state) {
        super(new C6892b(state));
        this.f20827b = state;
    }

    /* renamed from: w7 */
    public static <T> BufferUntilSubscriber<T> m23121w7() {
        return new BufferUntilSubscriber<>(new State());
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        if (this.f20828c) {
            this.f20827b.get().onCompleted();
        } else {
            m23123x7(NotificationLite.m23142b());
        }
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        if (this.f20828c) {
            this.f20827b.get().onError(th);
        } else {
            m23123x7(NotificationLite.m23143c(th));
        }
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        if (this.f20828c) {
            this.f20827b.get().onNext(t9);
        } else {
            m23123x7(NotificationLite.m23150j(t9));
        }
    }

    @Override // p336rx.subjects.AbstractC7160d
    /* renamed from: u7 */
    public boolean mo23122u7() {
        boolean z9;
        synchronized (this.f20827b.guard) {
            z9 = this.f20827b.get() != null;
        }
        return z9;
    }

    /* renamed from: x7 */
    public final void m23123x7(Object obj) {
        synchronized (this.f20827b.guard) {
            try {
                this.f20827b.buffer.add(obj);
                if (this.f20827b.get() != null) {
                    State<T> state = this.f20827b;
                    if (!state.emitting) {
                        this.f20828c = true;
                        state.emitting = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!this.f20828c) {
            return;
        }
        while (true) {
            Object objPoll = this.f20827b.buffer.poll();
            if (objPoll == null) {
                return;
            } else {
                NotificationLite.m23141a(this.f20827b.get(), objPoll);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.BufferUntilSubscriber$a */
    public static class C6891a implements InterfaceC6848f {
        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(Object obj) {
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
        }
    }
}
