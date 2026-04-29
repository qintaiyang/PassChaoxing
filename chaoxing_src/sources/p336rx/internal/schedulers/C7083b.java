package p336rx.internal.schedulers;

import androidx.camera.view.C0764k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC6889h;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;
import p336rx.internal.util.C7136l;
import p336rx.internal.util.RxThreadFactory;
import p336rx.subscriptions.C7164b;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7083b extends AbstractC6889h implements InterfaceC7090i {

    /* renamed from: c */
    public static final String f22185c = "rx.scheduler.max-computation-threads";

    /* renamed from: d */
    public static final int f22186d;

    /* renamed from: e */
    public static final c f22187e;

    /* renamed from: f */
    public static final b f22188f;

    /* renamed from: a */
    public final ThreadFactory f22189a;

    /* renamed from: b */
    public final AtomicReference<b> f22190b = new AtomicReference<>(f22188f);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.b$a */
    public static final class a extends AbstractC6889h.a {

        /* renamed from: a */
        public final C7136l f22191a;

        /* renamed from: b */
        public final C7164b f22192b;

        /* renamed from: c */
        public final C7136l f22193c;

        /* renamed from: d */
        public final c f22194d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.schedulers.b$a$a, reason: collision with other inner class name */
        public class C8026a implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC6862a f22195a;

            public C8026a(InterfaceC6862a interfaceC6862a) {
                this.f22195a = interfaceC6862a;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.isUnsubscribed()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    this.f22195a.call();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.schedulers.b$a$b */
        public class b implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC6862a f22197a;

            public b(InterfaceC6862a interfaceC6862a) {
                this.f22197a = interfaceC6862a;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (a.this.isUnsubscribed()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    this.f22197a.call();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        @Override // p336rx.AbstractC6889h.a
        public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a) {
            return isUnsubscribed() ? C7167e.m23968e() : this.f22194d.m23642K(new C8026a(interfaceC6862a), 0L, null, this.f22191a);
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.f22193c.isUnsubscribed();
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            this.f22193c.unsubscribe();
        }

        public a(c cVar) {
            C7136l c7136l = new C7136l();
            this.f22191a = c7136l;
            C7164b c7164b = new C7164b();
            this.f22192b = c7164b;
            this.f22193c = new C7136l(c7136l, c7164b);
            this.f22194d = cVar;
        }

        @Override // p336rx.AbstractC6889h.a
        public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a, long j9, TimeUnit timeUnit) {
            if (isUnsubscribed()) {
                return C7167e.m23968e();
            }
            return this.f22194d.m23643Q(new b(interfaceC6862a), j9, timeUnit, this.f22192b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.b$b */
    public static final class b {

        /* renamed from: a */
        public final int f22199a;

        /* renamed from: b */
        public final c[] f22200b;

        /* renamed from: c */
        public long f22201c;

        /* renamed from: a */
        public c m23633a() {
            int i9 = this.f22199a;
            if (i9 == 0) {
                return C7083b.f22187e;
            }
            c[] cVarArr = this.f22200b;
            long j9 = this.f22201c;
            this.f22201c = 1 + j9;
            return cVarArr[(int) (j9 % i9)];
        }

        /* renamed from: b */
        public void m23634b() {
            for (c cVar : this.f22200b) {
                cVar.unsubscribe();
            }
        }

        public b(ThreadFactory threadFactory, int i9) {
            this.f22199a = i9;
            this.f22200b = new c[i9];
            for (int i10 = 0; i10 < i9; i10++) {
                this.f22200b[i10] = new c(threadFactory);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.b$c */
    public static final class c extends C7088g {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        int iIntValue = Integer.getInteger(f22185c, 0).intValue();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iIntValue <= 0 || iIntValue > iAvailableProcessors) {
            iIntValue = iAvailableProcessors;
        }
        f22186d = iIntValue;
        c cVar = new c(RxThreadFactory.NONE);
        f22187e = cVar;
        cVar.unsubscribe();
        f22188f = new b(null, 0);
    }

    @Override // p336rx.AbstractC6889h
    /* renamed from: a */
    public AbstractC6889h.a mo19979a() {
        return new a(this.f22190b.get().m23633a());
    }

    /* renamed from: d */
    public InterfaceC7141m m23632d(InterfaceC6862a interfaceC6862a) {
        return this.f22190b.get().m23633a().m23641J(interfaceC6862a, -1L, TimeUnit.NANOSECONDS);
    }

    @Override // p336rx.internal.schedulers.InterfaceC7090i
    public void shutdown() {
        b bVar;
        b bVar2;
        do {
            bVar = this.f22190b.get();
            bVar2 = f22188f;
            if (bVar == bVar2) {
                return;
            }
        } while (!C0764k.m594a(this.f22190b, bVar, bVar2));
        bVar.m23634b();
    }

    @Override // p336rx.internal.schedulers.InterfaceC7090i
    public void start() {
        b bVar = new b(this.f22189a, f22186d);
        if (C0764k.m594a(this.f22190b, f22188f, bVar)) {
            return;
        }
        bVar.m23634b();
    }

    public C7083b(ThreadFactory threadFactory) {
        this.f22189a = threadFactory;
        start();
    }
}
