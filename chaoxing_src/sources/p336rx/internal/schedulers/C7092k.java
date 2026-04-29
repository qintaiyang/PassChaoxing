package p336rx.internal.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p336rx.AbstractC6889h;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;
import p336rx.subscriptions.C7163a;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7092k extends AbstractC6889h {

    /* renamed from: a */
    public static final C7092k f22243a = new C7092k();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.k$a */
    public static final class a extends AbstractC6889h.a implements InterfaceC7141m {

        /* renamed from: a */
        public final AtomicInteger f22244a = new AtomicInteger();

        /* renamed from: b */
        public final PriorityBlockingQueue<b> f22245b = new PriorityBlockingQueue<>();

        /* renamed from: c */
        public final C7163a f22246c = new C7163a();

        /* renamed from: d */
        public final AtomicInteger f22247d = new AtomicInteger();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.schedulers.k$a$a, reason: collision with other inner class name */
        public class C8028a implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ b f22248a;

            public C8028a(b bVar) {
                this.f22248a = bVar;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a.this.f22245b.remove(this.f22248a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // p336rx.AbstractC6889h.a
        public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a) {
            return m23646g(interfaceC6862a, now());
        }

        /* renamed from: g */
        public final InterfaceC7141m m23646g(InterfaceC6862a interfaceC6862a, long j9) {
            if (this.f22246c.isUnsubscribed()) {
                return C7167e.m23968e();
            }
            b bVar = new b(interfaceC6862a, Long.valueOf(j9), this.f22244a.incrementAndGet());
            this.f22245b.add(bVar);
            if (this.f22247d.getAndIncrement() != 0) {
                return C7167e.m23964a(new C8028a(bVar));
            }
            do {
                b bVarPoll = this.f22245b.poll();
                if (bVarPoll != null) {
                    bVarPoll.f22250a.call();
                }
            } while (this.f22247d.decrementAndGet() > 0);
            return C7167e.m23968e();
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.f22246c.isUnsubscribed();
        }

        @Override // p336rx.AbstractC6889h.a
        public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a, long j9, TimeUnit timeUnit) {
            long jNow = now() + timeUnit.toMillis(j9);
            return m23646g(new C7091j(interfaceC6862a, this, jNow), jNow);
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            this.f22246c.unsubscribe();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.k$b */
    public static final class b implements Comparable<b> {

        /* renamed from: a */
        public final InterfaceC6862a f22250a;

        /* renamed from: b */
        public final Long f22251b;

        /* renamed from: c */
        public final int f22252c;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iCompareTo = this.f22251b.compareTo(bVar.f22251b);
            return iCompareTo == 0 ? C7092k.m23645d(this.f22252c, bVar.f22252c) : iCompareTo;
        }

        public b(InterfaceC6862a interfaceC6862a, Long l9, int i9) {
            this.f22250a = interfaceC6862a;
            this.f22251b = l9;
            this.f22252c = i9;
        }
    }

    /* renamed from: d */
    public static int m23645d(int i9, int i10) {
        if (i9 < i10) {
            return -1;
        }
        return i9 == i10 ? 0 : 1;
    }

    @Override // p336rx.AbstractC6889h
    /* renamed from: a */
    public AbstractC6889h.a mo19979a() {
        return new a();
    }
}
