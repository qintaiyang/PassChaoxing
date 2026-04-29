package p336rx.internal.operators;

import androidx.camera.view.C0764k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6839b;
import p336rx.C6842e;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.CompositeException;
import p336rx.subscriptions.C7164b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6981h implements C6839b.j0 {

    /* renamed from: a */
    public final C6842e<C6839b> f21416a;

    /* renamed from: b */
    public final int f21417b;

    /* renamed from: c */
    public final boolean f21418c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.h$a */
    public static final class a extends AbstractC7140l<C6839b> {

        /* renamed from: f */
        public final InterfaceC6841d f21419f;

        /* renamed from: h */
        public final boolean f21421h;

        /* renamed from: i */
        public volatile boolean f21422i;

        /* renamed from: g */
        public final C7164b f21420g = new C7164b();

        /* renamed from: l */
        public final AtomicInteger f21425l = new AtomicInteger(1);

        /* renamed from: k */
        public final AtomicBoolean f21424k = new AtomicBoolean();

        /* renamed from: j */
        public final AtomicReference<Queue<Throwable>> f21423j = new AtomicReference<>();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.h$a$a, reason: collision with other inner class name */
        public class C8009a implements InterfaceC6841d {

            /* renamed from: a */
            public InterfaceC7141m f21426a;

            /* renamed from: b */
            public boolean f21427b;

            public C8009a() {
            }

            @Override // p336rx.InterfaceC6841d
            public void onCompleted() {
                if (this.f21427b) {
                    return;
                }
                this.f21427b = true;
                a.this.f21420g.m23959e(this.f21426a);
                a.this.m23389T();
                if (a.this.f21422i) {
                    return;
                }
                a.this.m23798E(1L);
            }

            @Override // p336rx.InterfaceC6841d
            public void onError(Throwable th) {
                if (this.f21427b) {
                    C5874c.m19755I(th);
                    return;
                }
                this.f21427b = true;
                a.this.f21420g.m23959e(this.f21426a);
                a.this.m23387Q().offer(th);
                a.this.m23389T();
                a aVar = a.this;
                if (!aVar.f21421h || aVar.f21422i) {
                    return;
                }
                a.this.m23798E(1L);
            }

            @Override // p336rx.InterfaceC6841d
            public void onSubscribe(InterfaceC7141m interfaceC7141m) {
                this.f21426a = interfaceC7141m;
                a.this.f21420g.m23955a(interfaceC7141m);
            }
        }

        /* renamed from: Q */
        public Queue<Throwable> m23387Q() {
            Queue<Throwable> queue = this.f21423j.get();
            if (queue != null) {
                return queue;
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
            return C0764k.m594a(this.f21423j, null, concurrentLinkedQueue) ? concurrentLinkedQueue : this.f21423j.get();
        }

        @Override // p336rx.InterfaceC6848f
        /* renamed from: S, reason: merged with bridge method [inline-methods] */
        public void onNext(C6839b c6839b) {
            if (this.f21422i) {
                return;
            }
            this.f21425l.getAndIncrement();
            c6839b.m22465G0(new C8009a());
        }

        /* renamed from: T */
        public void m23389T() {
            Queue<Throwable> queue;
            if (this.f21425l.decrementAndGet() != 0) {
                if (this.f21421h || (queue = this.f21423j.get()) == null || queue.isEmpty()) {
                    return;
                }
                Throwable thM23383g = C6981h.m23383g(queue);
                if (this.f21424k.compareAndSet(false, true)) {
                    this.f21419f.onError(thM23383g);
                    return;
                } else {
                    C5874c.m19755I(thM23383g);
                    return;
                }
            }
            Queue<Throwable> queue2 = this.f21423j.get();
            if (queue2 == null || queue2.isEmpty()) {
                this.f21419f.onCompleted();
                return;
            }
            Throwable thM23383g2 = C6981h.m23383g(queue2);
            if (this.f21424k.compareAndSet(false, true)) {
                this.f21419f.onError(thM23383g2);
            } else {
                C5874c.m19755I(thM23383g2);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21422i) {
                return;
            }
            this.f21422i = true;
            m23389T();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21422i) {
                C5874c.m19755I(th);
                return;
            }
            m23387Q().offer(th);
            this.f21422i = true;
            m23389T();
        }

        public a(InterfaceC6841d interfaceC6841d, int i9, boolean z9) {
            this.f21419f = interfaceC6841d;
            this.f21421h = z9;
            if (i9 == Integer.MAX_VALUE) {
                m23798E(Long.MAX_VALUE);
            } else {
                m23798E(i9);
            }
        }
    }

    /* renamed from: g */
    public static Throwable m23383g(Queue<Throwable> queue) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            Throwable thPoll = queue.poll();
            if (thPoll == null) {
                break;
            }
            arrayList.add(thPoll);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList.size() == 1 ? (Throwable) arrayList.get(0) : new CompositeException(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6981h(C6842e<? extends C6839b> c6842e, int i9, boolean z9) {
        this.f21416a = c6842e;
        this.f21417b = i9;
        this.f21418c = z9;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23384f(interfaceC6841d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23384f(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(interfaceC6841d, this.f21417b, this.f21418c);
        interfaceC6841d.onSubscribe(aVar);
        this.f21416a.m22711H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
