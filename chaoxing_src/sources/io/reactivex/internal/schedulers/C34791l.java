package io.reactivex.internal.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.disposables.C34341c;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p40.InterfaceC38909e;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.schedulers.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34791l extends AbstractC34354h0 {

    /* renamed from: c */
    public static final C34791l f131985c = new C34791l();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.schedulers.l$a */
    public static final class a implements Runnable {
        private final long execTime;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final Runnable run;
        private final c worker;

        public a(Runnable runnable, c cVar, long j11) {
            this.run = runnable;
            this.worker = cVar;
            this.execTime = j11;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!this.worker.f131993d) {
                long jNow = this.worker.now(TimeUnit.MILLISECONDS);
                long j11 = this.execTime;
                if (j11 > jNow) {
                    try {
                        Thread.sleep(j11 - jNow);
                    } catch (InterruptedException e11) {
                        Thread.currentThread().interrupt();
                        C41128a.m166350Y(e11);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                }
                if (!this.worker.f131993d) {
                    this.run.run();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.schedulers.l$b */
    public static final class b implements Comparable<b> {

        /* renamed from: a */
        public final Runnable f131986a;

        /* renamed from: b */
        public final long f131987b;

        /* renamed from: c */
        public final int f131988c;

        /* renamed from: d */
        public volatile boolean f131989d;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iM138165b = C34394a.m138165b(this.f131987b, bVar.f131987b);
            return iM138165b == 0 ? C34394a.m138164a(this.f131988c, bVar.f131988c) : iM138165b;
        }

        public b(Runnable runnable, Long l11, int i11) {
            this.f131986a = runnable;
            this.f131987b = l11.longValue();
            this.f131988c = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.schedulers.l$c */
    public static final class c extends AbstractC34354h0.c implements InterfaceC34340b {

        /* renamed from: a */
        public final PriorityBlockingQueue<b> f131990a = new PriorityBlockingQueue<>();

        /* renamed from: b */
        public final AtomicInteger f131991b = new AtomicInteger();

        /* renamed from: c */
        public final AtomicInteger f131992c = new AtomicInteger();

        /* renamed from: d */
        public volatile boolean f131993d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.internal.schedulers.l$c$a */
        public final class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final b timedRunnable;

            public a(b bVar) {
                this.timedRunnable = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.timedRunnable.f131989d = true;
                c.this.f131990a.remove(this.timedRunnable);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f131993d = true;
        }

        @Override // io.reactivex.AbstractC34354h0.c
        @InterfaceC38909e
        public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable) {
            return m138432a(runnable, now(TimeUnit.MILLISECONDS));
        }

        /* renamed from: a */
        public InterfaceC34340b m138432a(Runnable runnable, long j11) {
            if (this.f131993d) {
                return EmptyDisposable.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j11), this.f131992c.incrementAndGet());
            this.f131990a.add(bVar);
            if (this.f131991b.getAndIncrement() != 0) {
                return C34341c.m137950f(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.f131993d) {
                b bVarPoll = this.f131990a.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.f131991b.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return EmptyDisposable.INSTANCE;
                    }
                } else if (!bVarPoll.f131989d) {
                    bVarPoll.f131986a.run();
                }
            }
            this.f131990a.clear();
            return EmptyDisposable.INSTANCE;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131993d;
        }

        @Override // io.reactivex.AbstractC34354h0.c
        @InterfaceC38909e
        public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable, long j11, @InterfaceC38909e TimeUnit timeUnit) {
            long jNow = now(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j11);
            return m138432a(new a(runnable, this, jNow), jNow);
        }
    }

    /* renamed from: l */
    public static C34791l m138430l() {
        return f131985c;
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: d */
    public AbstractC34354h0.c mo137964d() {
        return new c();
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: f */
    public InterfaceC34340b mo137966f(@InterfaceC38909e Runnable runnable) {
        C41128a.m166355b0(runnable).run();
        return EmptyDisposable.INSTANCE;
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: g */
    public InterfaceC34340b mo137967g(@InterfaceC38909e Runnable runnable, long j11, TimeUnit timeUnit) throws InterruptedException {
        try {
            timeUnit.sleep(j11);
            C41128a.m166355b0(runnable).run();
        } catch (InterruptedException e11) {
            Thread.currentThread().interrupt();
            C41128a.m166350Y(e11);
        }
        return EmptyDisposable.INSTANCE;
    }
}
