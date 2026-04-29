package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.functions.InterfaceC39645a;
import p933rx.subjects.AbstractC39943d;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class BufferUntilSubscriber<T> extends AbstractC39943d<T, T> {

    /* renamed from: d */
    public static final InterfaceC39631f f144050d = new C39674a();

    /* renamed from: b */
    public final State<T> f144051b;

    /* renamed from: c */
    public boolean f144052c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class State<T> extends AtomicReference<InterfaceC39631f<? super T>> {
        private static final long serialVersionUID = 8026705089538090368L;
        boolean emitting;
        final Object guard = new Object();
        final ConcurrentLinkedQueue<Object> buffer = new ConcurrentLinkedQueue<>();

        public boolean casObserverRef(InterfaceC39631f<? super T> interfaceC39631f, InterfaceC39631f<? super T> interfaceC39631f2) {
            return compareAndSet(interfaceC39631f, interfaceC39631f2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.BufferUntilSubscriber$b */
    public static final class C39675b<T> implements C39625e.a<T> {

        /* renamed from: a */
        public final State<T> f144053a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.BufferUntilSubscriber$b$a */
        public class a implements InterfaceC39645a {
            public a() {
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C39675b.this.f144053a.set(BufferUntilSubscriber.f144050d);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C39675b(State<T> state) {
            this.f144053a = state;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161570f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161570f(AbstractC39923l<? super T> abstractC39923l) {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f144053a.casObserverRef(null, abstractC39923l)) {
                abstractC39923l.m162245l(C39950e.m162410a(new a()));
                synchronized (this.f144053a.guard) {
                    try {
                        State<T> state = this.f144053a;
                        if (!state.emitting) {
                            z11 = true;
                            state.emitting = true;
                        } else {
                            z11 = false;
                        }
                    } finally {
                    }
                }
                if (z11) {
                    while (true) {
                        Object objPoll = this.f144053a.buffer.poll();
                        if (objPoll != null) {
                            NotificationLite.m161587a(this.f144053a.get(), objPoll);
                        } else {
                            synchronized (this.f144053a.guard) {
                                try {
                                    if (this.f144053a.buffer.isEmpty()) {
                                        break;
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                    this.f144053a.emitting = false;
                }
            } else {
                abstractC39923l.onError(new IllegalStateException("Only one subscriber allowed!"));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public BufferUntilSubscriber(State<T> state) {
        super(new C39675b(state));
        this.f144051b = state;
    }

    /* renamed from: w7 */
    public static <T> BufferUntilSubscriber<T> m161567w7() {
        return new BufferUntilSubscriber<>(new State());
    }

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        if (this.f144052c) {
            this.f144051b.get().onCompleted();
        } else {
            m161569x7(NotificationLite.m161588b());
        }
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        if (this.f144052c) {
            this.f144051b.get().onError(th2);
        } else {
            m161569x7(NotificationLite.m161589c(th2));
        }
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        if (this.f144052c) {
            this.f144051b.get().onNext(t11);
        } else {
            m161569x7(NotificationLite.m161596j(t11));
        }
    }

    @Override // p933rx.subjects.AbstractC39943d
    /* renamed from: u7 */
    public boolean mo161568u7() {
        boolean z11;
        synchronized (this.f144051b.guard) {
            z11 = this.f144051b.get() != null;
        }
        return z11;
    }

    /* renamed from: x7 */
    public final void m161569x7(Object obj) {
        synchronized (this.f144051b.guard) {
            try {
                this.f144051b.buffer.add(obj);
                if (this.f144051b.get() != null) {
                    State<T> state = this.f144051b;
                    if (!state.emitting) {
                        this.f144052c = true;
                        state.emitting = true;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!this.f144052c) {
            return;
        }
        while (true) {
            Object objPoll = this.f144051b.buffer.poll();
            if (objPoll == null) {
                return;
            } else {
                NotificationLite.m161587a(this.f144051b.get(), objPoll);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.BufferUntilSubscriber$a */
    public static class C39674a implements InterfaceC39631f {
        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(Object obj) {
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
        }
    }
}
