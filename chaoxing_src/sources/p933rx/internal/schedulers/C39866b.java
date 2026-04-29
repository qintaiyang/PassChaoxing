package p933rx.internal.schedulers;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39672h;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;
import p933rx.internal.util.C39919l;
import p933rx.internal.util.RxThreadFactory;
import p933rx.subscriptions.C39947b;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39866b extends AbstractC39672h implements InterfaceC39873i {

    /* renamed from: c */
    public static final String f145409c = "rx.scheduler.max-computation-threads";

    /* renamed from: d */
    public static final int f145410d;

    /* renamed from: e */
    public static final c f145411e;

    /* renamed from: f */
    public static final b f145412f;

    /* renamed from: a */
    public final ThreadFactory f145413a;

    /* renamed from: b */
    public final AtomicReference<b> f145414b = new AtomicReference<>(f145412f);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.b$a */
    public static final class a extends AbstractC39672h.a {

        /* renamed from: a */
        public final C39919l f145415a;

        /* renamed from: b */
        public final C39947b f145416b;

        /* renamed from: c */
        public final C39919l f145417c;

        /* renamed from: d */
        public final c f145418d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.schedulers.b$a$a, reason: collision with other inner class name */
        public class C42314a implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC39645a f145419a;

            public C42314a(InterfaceC39645a interfaceC39645a) {
                this.f145419a = interfaceC39645a;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.isUnsubscribed()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    this.f145419a.call();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.schedulers.b$a$b */
        public class b implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC39645a f145421a;

            public b(InterfaceC39645a interfaceC39645a) {
                this.f145421a = interfaceC39645a;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.isUnsubscribed()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    this.f145421a.call();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        @Override // p933rx.AbstractC39672h.a
        public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a) {
            return isUnsubscribed() ? C39950e.m162414e() : this.f145418d.m162088K(new C42314a(interfaceC39645a), 0L, null, this.f145415a);
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.f145417c.isUnsubscribed();
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            this.f145417c.unsubscribe();
        }

        public a(c cVar) {
            C39919l c39919l = new C39919l();
            this.f145415a = c39919l;
            C39947b c39947b = new C39947b();
            this.f145416b = c39947b;
            this.f145417c = new C39919l(c39919l, c39947b);
            this.f145418d = cVar;
        }

        @Override // p933rx.AbstractC39672h.a
        public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a, long j11, TimeUnit timeUnit) {
            if (isUnsubscribed()) {
                return C39950e.m162414e();
            }
            return this.f145418d.m162089Q(new b(interfaceC39645a), j11, timeUnit, this.f145416b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.b$b */
    public static final class b {

        /* renamed from: a */
        public final int f145423a;

        /* renamed from: b */
        public final c[] f145424b;

        /* renamed from: c */
        public long f145425c;

        /* renamed from: a */
        public c m162079a() {
            int i11 = this.f145423a;
            if (i11 == 0) {
                return C39866b.f145411e;
            }
            c[] cVarArr = this.f145424b;
            long j11 = this.f145425c;
            this.f145425c = 1 + j11;
            return cVarArr[(int) (j11 % i11)];
        }

        /* renamed from: b */
        public void m162080b() {
            for (c cVar : this.f145424b) {
                cVar.unsubscribe();
            }
        }

        public b(ThreadFactory threadFactory, int i11) {
            this.f145423a = i11;
            this.f145424b = new c[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                this.f145424b[i12] = new c(threadFactory);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.b$c */
    public static final class c extends C39871g {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        int iIntValue = Integer.getInteger(f145409c, 0).intValue();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iIntValue <= 0 || iIntValue > iAvailableProcessors) {
            iIntValue = iAvailableProcessors;
        }
        f145410d = iIntValue;
        c cVar = new c(RxThreadFactory.NONE);
        f145411e = cVar;
        cVar.unsubscribe();
        f145412f = new b(null, 0);
    }

    @Override // p933rx.AbstractC39672h
    /* renamed from: a */
    public AbstractC39672h.a mo135074a() {
        return new a(this.f145414b.get().m162079a());
    }

    /* renamed from: d */
    public InterfaceC39924m m162078d(InterfaceC39645a interfaceC39645a) {
        return this.f145414b.get().m162079a().m162087J(interfaceC39645a, -1L, TimeUnit.NANOSECONDS);
    }

    @Override // p933rx.internal.schedulers.InterfaceC39873i
    public void shutdown() {
        b bVar;
        b bVar2;
        do {
            bVar = this.f145414b.get();
            bVar2 = f145412f;
            if (bVar == bVar2) {
                return;
            }
        } while (!C0959k.m1530a(this.f145414b, bVar, bVar2));
        bVar.m162080b();
    }

    @Override // p933rx.internal.schedulers.InterfaceC39873i
    public void start() {
        b bVar = new b(this.f145413a, f145410d);
        if (C0959k.m1530a(this.f145414b, f145412f, bVar)) {
            return;
        }
        bVar.m162080b();
    }

    public C39866b(ThreadFactory threadFactory) {
        this.f145413a = threadFactory;
        start();
    }
}
