package io.reactivex.internal.schedulers;

import androidx.camera.view.C0959k;
import io.reactivex.AbstractC34354h0;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C34394a;
import io.reactivex.internal.schedulers.InterfaceC34788i;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38909e;
import s40.C39989b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.schedulers.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34780a extends AbstractC34354h0 implements InterfaceC34788i {

    /* renamed from: e */
    public static final b f131927e;

    /* renamed from: f */
    public static final String f131928f = "RxComputationThreadPool";

    /* renamed from: g */
    public static final RxThreadFactory f131929g;

    /* renamed from: h */
    public static final String f131930h = "rx2.computation-threads";

    /* renamed from: i */
    public static final int f131931i = m138410l(Runtime.getRuntime().availableProcessors(), Integer.getInteger(f131930h, 0).intValue());

    /* renamed from: j */
    public static final c f131932j;

    /* renamed from: k */
    public static final String f131933k = "rx2.computation-priority";

    /* renamed from: c */
    public final ThreadFactory f131934c;

    /* renamed from: d */
    public final AtomicReference<b> f131935d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.schedulers.a$a */
    public static final class a extends AbstractC34354h0.c {

        /* renamed from: a */
        public final C39989b f131936a;

        /* renamed from: b */
        public final C34339a f131937b;

        /* renamed from: c */
        public final C39989b f131938c;

        /* renamed from: d */
        public final c f131939d;

        /* renamed from: e */
        public volatile boolean f131940e;

        @Override // io.reactivex.AbstractC34354h0.c
        @InterfaceC38909e
        public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable) {
            return this.f131940e ? EmptyDisposable.INSTANCE : this.f131939d.m138417a(runnable, 0L, TimeUnit.MILLISECONDS, this.f131936a);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.f131940e) {
                return;
            }
            this.f131940e = true;
            this.f131938c.dispose();
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131940e;
        }

        public a(c cVar) {
            this.f131939d = cVar;
            C39989b c39989b = new C39989b();
            this.f131936a = c39989b;
            C34339a c34339a = new C34339a();
            this.f131937b = c34339a;
            C39989b c39989b2 = new C39989b();
            this.f131938c = c39989b2;
            c39989b2.mo137940c(c39989b);
            c39989b2.mo137940c(c34339a);
        }

        @Override // io.reactivex.AbstractC34354h0.c
        @InterfaceC38909e
        public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable, long j11, @InterfaceC38909e TimeUnit timeUnit) {
            if (this.f131940e) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f131939d.m138417a(runnable, j11, timeUnit, this.f131937b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.schedulers.a$b */
    public static final class b implements InterfaceC34788i {

        /* renamed from: a */
        public final int f131941a;

        /* renamed from: b */
        public final c[] f131942b;

        /* renamed from: c */
        public long f131943c;

        @Override // io.reactivex.internal.schedulers.InterfaceC34788i
        /* renamed from: a */
        public void mo138411a(int i11, InterfaceC34788i.a aVar) {
            int i12 = this.f131941a;
            if (i12 == 0) {
                for (int i13 = 0; i13 < i11; i13++) {
                    aVar.mo138376a(i13, C34780a.f131932j);
                }
                return;
            }
            int i14 = ((int) this.f131943c) % i12;
            for (int i15 = 0; i15 < i11; i15++) {
                aVar.mo138376a(i15, new a(this.f131942b[i14]));
                i14++;
                if (i14 == i12) {
                    i14 = 0;
                }
            }
            this.f131943c = i14;
        }

        /* renamed from: b */
        public c m138412b() {
            int i11 = this.f131941a;
            if (i11 == 0) {
                return C34780a.f131932j;
            }
            c[] cVarArr = this.f131942b;
            long j11 = this.f131943c;
            this.f131943c = 1 + j11;
            return cVarArr[(int) (j11 % i11)];
        }

        /* renamed from: c */
        public void m138413c() {
            for (c cVar : this.f131942b) {
                cVar.dispose();
            }
        }

        public b(int i11, ThreadFactory threadFactory) {
            this.f131941a = i11;
            this.f131942b = new c[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                this.f131942b[i12] = new c(threadFactory);
            }
        }
    }

    public C34780a() {
        this(f131929g);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.schedulers.a$c */
    public static final class c extends C34786g {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    public C34780a(ThreadFactory threadFactory) {
        this.f131934c = threadFactory;
        this.f131935d = new AtomicReference<>(f131927e);
        mo137970j();
    }

    /* renamed from: l */
    public static int m138410l(int i11, int i12) {
        return (i12 <= 0 || i12 > i11) ? i11 : i12;
    }

    @Override // io.reactivex.internal.schedulers.InterfaceC34788i
    /* renamed from: a */
    public void mo138411a(int i11, InterfaceC34788i.a aVar) {
        C34394a.m138171h(i11, "number > 0 required");
        this.f131935d.get().mo138411a(i11, aVar);
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: d */
    public AbstractC34354h0.c mo137964d() {
        return new a(this.f131935d.get().m138412b());
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: g */
    public InterfaceC34340b mo137967g(@InterfaceC38909e Runnable runnable, long j11, TimeUnit timeUnit) {
        return this.f131935d.get().m138412b().m138418b(runnable, j11, timeUnit);
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: h */
    public InterfaceC34340b mo137968h(@InterfaceC38909e Runnable runnable, long j11, long j12, TimeUnit timeUnit) {
        return this.f131935d.get().m138412b().m138419c(runnable, j11, j12, timeUnit);
    }

    @Override // io.reactivex.AbstractC34354h0
    /* renamed from: i */
    public void mo137969i() {
        b bVar;
        b bVar2;
        do {
            bVar = this.f131935d.get();
            bVar2 = f131927e;
            if (bVar == bVar2) {
                return;
            }
        } while (!C0959k.m1530a(this.f131935d, bVar, bVar2));
        bVar.m138413c();
    }

    @Override // io.reactivex.AbstractC34354h0
    /* renamed from: j */
    public void mo137970j() {
        b bVar = new b(f131931i, this.f131934c);
        if (C0959k.m1530a(this.f131935d, f131927e, bVar)) {
            return;
        }
        bVar.m138413c();
    }

    static {
        c cVar = new c(new RxThreadFactory("RxComputationShutdown"));
        f131932j = cVar;
        cVar.dispose();
        RxThreadFactory rxThreadFactory = new RxThreadFactory(f131928f, Math.max(1, Math.min(10, Integer.getInteger(f131933k, 5).intValue())), true);
        f131929g = rxThreadFactory;
        b bVar = new b(0, rxThreadFactory);
        f131927e = bVar;
        bVar.m138413c();
    }
}
