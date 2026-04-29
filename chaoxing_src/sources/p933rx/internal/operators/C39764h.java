package p933rx.internal.operators;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39622b;
import p933rx.C39625e;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.CompositeException;
import p933rx.subscriptions.C39947b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39764h implements C39622b.j0 {

    /* renamed from: a */
    public final C39625e<C39622b> f144640a;

    /* renamed from: b */
    public final int f144641b;

    /* renamed from: c */
    public final boolean f144642c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.h$a */
    public static final class a extends AbstractC39923l<C39622b> {

        /* renamed from: f */
        public final InterfaceC39624d f144643f;

        /* renamed from: h */
        public final boolean f144645h;

        /* renamed from: i */
        public volatile boolean f144646i;

        /* renamed from: g */
        public final C39947b f144644g = new C39947b();

        /* renamed from: l */
        public final AtomicInteger f144649l = new AtomicInteger(1);

        /* renamed from: k */
        public final AtomicBoolean f144648k = new AtomicBoolean();

        /* renamed from: j */
        public final AtomicReference<Queue<Throwable>> f144647j = new AtomicReference<>();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.h$a$a, reason: collision with other inner class name */
        public class C42297a implements InterfaceC39624d {

            /* renamed from: a */
            public InterfaceC39924m f144650a;

            /* renamed from: b */
            public boolean f144651b;

            public C42297a() {
            }

            @Override // p933rx.InterfaceC39624d
            public void onCompleted() {
                if (this.f144651b) {
                    return;
                }
                this.f144651b = true;
                a.this.f144644g.m162405e(this.f144650a);
                a.this.m161835T();
                if (a.this.f144646i) {
                    return;
                }
                a.this.m162244E(1L);
            }

            @Override // p933rx.InterfaceC39624d
            public void onError(Throwable th2) {
                if (this.f144651b) {
                    C33015c.m134136I(th2);
                    return;
                }
                this.f144651b = true;
                a.this.f144644g.m162405e(this.f144650a);
                a.this.m161833Q().offer(th2);
                a.this.m161835T();
                a aVar = a.this;
                if (!aVar.f144645h || aVar.f144646i) {
                    return;
                }
                a.this.m162244E(1L);
            }

            @Override // p933rx.InterfaceC39624d
            public void onSubscribe(InterfaceC39924m interfaceC39924m) {
                this.f144650a = interfaceC39924m;
                a.this.f144644g.m162401a(interfaceC39924m);
            }
        }

        /* renamed from: Q */
        public Queue<Throwable> m161833Q() {
            Queue<Throwable> queue = this.f144647j.get();
            if (queue != null) {
                return queue;
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
            return C0959k.m1530a(this.f144647j, null, concurrentLinkedQueue) ? concurrentLinkedQueue : this.f144647j.get();
        }

        @Override // p933rx.InterfaceC39631f
        /* renamed from: S, reason: merged with bridge method [inline-methods] */
        public void onNext(C39622b c39622b) {
            if (this.f144646i) {
                return;
            }
            this.f144649l.getAndIncrement();
            c39622b.m160911G0(new C42297a());
        }

        /* renamed from: T */
        public void m161835T() {
            Queue<Throwable> queue;
            if (this.f144649l.decrementAndGet() != 0) {
                if (this.f144645h || (queue = this.f144647j.get()) == null || queue.isEmpty()) {
                    return;
                }
                Throwable thM161829g = C39764h.m161829g(queue);
                if (this.f144648k.compareAndSet(false, true)) {
                    this.f144643f.onError(thM161829g);
                    return;
                } else {
                    C33015c.m134136I(thM161829g);
                    return;
                }
            }
            Queue<Throwable> queue2 = this.f144647j.get();
            if (queue2 == null || queue2.isEmpty()) {
                this.f144643f.onCompleted();
                return;
            }
            Throwable thM161829g2 = C39764h.m161829g(queue2);
            if (this.f144648k.compareAndSet(false, true)) {
                this.f144643f.onError(thM161829g2);
            } else {
                C33015c.m134136I(thM161829g2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144646i) {
                return;
            }
            this.f144646i = true;
            m161835T();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144646i) {
                C33015c.m134136I(th2);
                return;
            }
            m161833Q().offer(th2);
            this.f144646i = true;
            m161835T();
        }

        public a(InterfaceC39624d interfaceC39624d, int i11, boolean z11) {
            this.f144643f = interfaceC39624d;
            this.f144645h = z11;
            if (i11 == Integer.MAX_VALUE) {
                m162244E(Long.MAX_VALUE);
            } else {
                m162244E(i11);
            }
        }
    }

    /* renamed from: g */
    public static Throwable m161829g(Queue<Throwable> queue) {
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
    public C39764h(C39625e<? extends C39622b> c39625e, int i11, boolean z11) {
        this.f144640a = c39625e;
        this.f144641b = i11;
        this.f144642c = z11;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161830f(interfaceC39624d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161830f(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(interfaceC39624d, this.f144641b, this.f144642c);
        interfaceC39624d.onSubscribe(aVar);
        this.f144640a.m161157H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
