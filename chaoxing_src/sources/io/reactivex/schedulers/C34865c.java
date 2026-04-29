package io.reactivex.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.disposables.C34341c;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import p40.InterfaceC38909e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.schedulers.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34865c extends AbstractC34354h0 {

    /* renamed from: c */
    public final Queue<b> f132170c = new PriorityBlockingQueue(11);

    /* renamed from: d */
    public long f132171d;

    /* renamed from: e */
    public volatile long f132172e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.schedulers.c$a */
    public final class a extends AbstractC34354h0.c {

        /* renamed from: a */
        public volatile boolean f132173a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.schedulers.c$a$a, reason: collision with other inner class name */
        public final class RunnableC42244a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final b timedAction;

            public RunnableC42244a(b bVar) {
                this.timedAction = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C34865c.this.f132170c.remove(this.timedAction);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f132173a = true;
        }

        @Override // io.reactivex.AbstractC34354h0.c
        @InterfaceC38909e
        public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable, long j11, @InterfaceC38909e TimeUnit timeUnit) {
            if (this.f132173a) {
                return EmptyDisposable.INSTANCE;
            }
            long nanos = C34865c.this.f132172e + timeUnit.toNanos(j11);
            C34865c c34865c = C34865c.this;
            long j12 = c34865c.f132171d;
            c34865c.f132171d = 1 + j12;
            b bVar = new b(this, nanos, runnable, j12);
            C34865c.this.f132170c.add(bVar);
            return C34341c.m137950f(new RunnableC42244a(bVar));
        }

        public a() {
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f132173a;
        }

        @Override // io.reactivex.AbstractC34354h0.c
        public long now(@InterfaceC38909e TimeUnit timeUnit) {
            return C34865c.this.mo137965e(timeUnit);
        }

        @Override // io.reactivex.AbstractC34354h0.c
        @InterfaceC38909e
        public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable) {
            if (this.f132173a) {
                return EmptyDisposable.INSTANCE;
            }
            C34865c c34865c = C34865c.this;
            long j11 = c34865c.f132171d;
            c34865c.f132171d = 1 + j11;
            b bVar = new b(this, 0L, runnable, j11);
            C34865c.this.f132170c.add(bVar);
            return C34341c.m137950f(new RunnableC42244a(bVar));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.schedulers.c$b */
    public static final class b implements Comparable<b> {

        /* renamed from: a */
        public final long f132175a;

        /* renamed from: b */
        public final Runnable f132176b;

        /* renamed from: c */
        public final a f132177c;

        /* renamed from: d */
        public final long f132178d;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            long j11 = this.f132175a;
            long j12 = bVar.f132175a;
            return j11 == j12 ? C34394a.m138165b(this.f132178d, bVar.f132178d) : C34394a.m138165b(j11, j12);
        }

        public String toString() {
            return String.format("TimedRunnable(time = %d, run = %s)", Long.valueOf(this.f132175a), this.f132176b.toString());
        }

        public b(a aVar, long j11, Runnable runnable, long j12) {
            this.f132175a = j11;
            this.f132176b = runnable;
            this.f132177c = aVar;
            this.f132178d = j12;
        }
    }

    public C34865c() {
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: d */
    public AbstractC34354h0.c mo137964d() {
        return new a();
    }

    @Override // io.reactivex.AbstractC34354h0
    /* renamed from: e */
    public long mo137965e(@InterfaceC38909e TimeUnit timeUnit) {
        return timeUnit.convert(this.f132172e, TimeUnit.NANOSECONDS);
    }

    /* renamed from: l */
    public void m138675l(long j11, TimeUnit timeUnit) {
        m138676m(this.f132172e + timeUnit.toNanos(j11), TimeUnit.NANOSECONDS);
    }

    /* renamed from: n */
    public void m138677n() {
        m138678o(this.f132172e);
    }

    /* renamed from: o */
    public final void m138678o(long j11) {
        while (true) {
            b bVarPeek = this.f132170c.peek();
            if (bVarPeek == null) {
                break;
            }
            long j12 = bVarPeek.f132175a;
            if (j12 > j11) {
                break;
            }
            if (j12 == 0) {
                j12 = this.f132172e;
            }
            this.f132172e = j12;
            this.f132170c.remove(bVarPeek);
            if (!bVarPeek.f132177c.f132173a) {
                bVarPeek.f132176b.run();
            }
        }
        this.f132172e = j11;
    }

    public C34865c(long j11, TimeUnit timeUnit) {
        this.f132172e = timeUnit.toNanos(j11);
    }

    /* renamed from: m */
    public void m138676m(long j11, TimeUnit timeUnit) {
        m138678o(timeUnit.toNanos(j11));
    }
}
