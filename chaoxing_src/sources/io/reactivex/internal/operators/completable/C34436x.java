package io.reactivex.internal.operators.completable;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34329a;
import io.reactivex.AbstractC34354h0;
import io.reactivex.InterfaceC34337d;
import io.reactivex.InterfaceC34351g;
import io.reactivex.disposables.C34339a;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.completable.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34436x extends AbstractC34329a {

    /* renamed from: a */
    public final InterfaceC34351g f130037a;

    /* renamed from: b */
    public final long f130038b;

    /* renamed from: c */
    public final TimeUnit f130039c;

    /* renamed from: d */
    public final AbstractC34354h0 f130040d;

    /* renamed from: e */
    public final InterfaceC34351g f130041e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.operators.completable.x$a */
    public final class a implements Runnable {
        final InterfaceC34337d downstream;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final AtomicBoolean once;
        final C34339a set;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.operators.completable.x$a$a, reason: collision with other inner class name */
        public final class C42234a implements InterfaceC34337d {
            public C42234a() {
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onComplete() {
                a.this.set.dispose();
                a.this.downstream.onComplete();
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onError(Throwable th2) {
                a.this.set.dispose();
                a.this.downstream.onError(th2);
            }

            @Override // io.reactivex.InterfaceC34337d
            public void onSubscribe(InterfaceC34340b interfaceC34340b) {
                a.this.set.mo137940c(interfaceC34340b);
            }
        }

        public a(AtomicBoolean atomicBoolean, C34339a c34339a, InterfaceC34337d interfaceC34337d) {
            this.once = atomicBoolean;
            this.set = c34339a;
            this.downstream = interfaceC34337d;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.once.compareAndSet(false, true)) {
                this.set.m137942e();
                InterfaceC34351g interfaceC34351g = C34436x.this.f130041e;
                if (interfaceC34351g == null) {
                    InterfaceC34337d interfaceC34337d = this.downstream;
                    C34436x c34436x = C34436x.this;
                    interfaceC34337d.onError(new TimeoutException(ExceptionHelper.m138446e(c34436x.f130038b, c34436x.f130039c)));
                } else {
                    interfaceC34351g.mo137903d(new C42234a());
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.completable.x$b */
    public static final class b implements InterfaceC34337d {

        /* renamed from: a */
        public final C34339a f130043a;

        /* renamed from: b */
        public final AtomicBoolean f130044b;

        /* renamed from: c */
        public final InterfaceC34337d f130045c;

        @Override // io.reactivex.InterfaceC34337d
        public void onComplete() {
            if (this.f130044b.compareAndSet(false, true)) {
                this.f130043a.dispose();
                this.f130045c.onComplete();
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onError(Throwable th2) {
            if (!this.f130044b.compareAndSet(false, true)) {
                C41128a.m166350Y(th2);
            } else {
                this.f130043a.dispose();
                this.f130045c.onError(th2);
            }
        }

        @Override // io.reactivex.InterfaceC34337d
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f130043a.mo137940c(interfaceC34340b);
        }

        public b(C34339a c34339a, AtomicBoolean atomicBoolean, InterfaceC34337d interfaceC34337d) {
            this.f130043a = c34339a;
            this.f130044b = atomicBoolean;
            this.f130045c = interfaceC34337d;
        }
    }

    @Override // io.reactivex.AbstractC34329a
    /* renamed from: I0 */
    public void mo137877I0(InterfaceC34337d interfaceC34337d) {
        C34339a c34339a = new C34339a();
        interfaceC34337d.onSubscribe(c34339a);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        c34339a.mo137940c(this.f130040d.mo137967g(new a(atomicBoolean, c34339a, interfaceC34337d), this.f130038b, this.f130039c));
        this.f130037a.mo137903d(new b(c34339a, atomicBoolean, interfaceC34337d));
    }

    public C34436x(InterfaceC34351g interfaceC34351g, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, InterfaceC34351g interfaceC34351g2) {
        this.f130037a = interfaceC34351g;
        this.f130038b = j11;
        this.f130039c = timeUnit;
        this.f130040d = abstractC34354h0;
        this.f130041e = interfaceC34351g2;
    }
}
