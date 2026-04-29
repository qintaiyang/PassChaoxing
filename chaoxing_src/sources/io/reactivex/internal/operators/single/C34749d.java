package io.reactivex.internal.operators.single;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34356i0;
import io.reactivex.InterfaceC34826l0;
import io.reactivex.InterfaceC34832o0;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.operators.single.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34749d<T> extends AbstractC34356i0<T> {

    /* renamed from: a */
    public final InterfaceC34832o0<? extends T> f131816a;

    /* renamed from: b */
    public final long f131817b;

    /* renamed from: c */
    public final TimeUnit f131818c;

    /* renamed from: d */
    public final AbstractC34354h0 f131819d;

    /* renamed from: e */
    public final boolean f131820e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.operators.single.d$a */
    public final class a implements InterfaceC34826l0<T> {

        /* renamed from: a */
        public final SequentialDisposable f131821a;

        /* renamed from: b */
        public final InterfaceC34826l0<? super T> f131822b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.internal.operators.single.d$a$a, reason: collision with other inner class name */
        public final class RunnableC42243a implements Runnable {

            /* renamed from: e */
            private final Throwable f131824e;
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42243a(Throwable th2) {
                this.f131824e = th2;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a.this.f131822b.onError(this.f131824e);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: io.reactivex.internal.operators.single.d$a$b */
        public final class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            private final T value;

            public b(T t11) {
                this.value = t11;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a.this.f131822b.onSuccess(this.value);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(SequentialDisposable sequentialDisposable, InterfaceC34826l0<? super T> interfaceC34826l0) {
            this.f131821a = sequentialDisposable;
            this.f131822b = interfaceC34826l0;
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onError(Throwable th2) {
            SequentialDisposable sequentialDisposable = this.f131821a;
            AbstractC34354h0 abstractC34354h0 = C34749d.this.f131819d;
            RunnableC42243a runnableC42243a = new RunnableC42243a(th2);
            C34749d c34749d = C34749d.this;
            sequentialDisposable.replace(abstractC34354h0.mo137967g(runnableC42243a, c34749d.f131820e ? c34749d.f131817b : 0L, c34749d.f131818c));
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSubscribe(InterfaceC34340b interfaceC34340b) {
            this.f131821a.replace(interfaceC34340b);
        }

        @Override // io.reactivex.InterfaceC34826l0
        public void onSuccess(T t11) {
            SequentialDisposable sequentialDisposable = this.f131821a;
            AbstractC34354h0 abstractC34354h0 = C34749d.this.f131819d;
            b bVar = new b(t11);
            C34749d c34749d = C34749d.this;
            sequentialDisposable.replace(abstractC34354h0.mo137967g(bVar, c34749d.f131817b, c34749d.f131818c));
        }
    }

    @Override // io.reactivex.AbstractC34356i0
    /* renamed from: b1 */
    public void mo138072b1(InterfaceC34826l0<? super T> interfaceC34826l0) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        interfaceC34826l0.onSubscribe(sequentialDisposable);
        this.f131816a.mo138075d(new a(sequentialDisposable, interfaceC34826l0));
    }

    public C34749d(InterfaceC34832o0<? extends T> interfaceC34832o0, long j11, TimeUnit timeUnit, AbstractC34354h0 abstractC34354h0, boolean z11) {
        this.f131816a = interfaceC34832o0;
        this.f131817b = j11;
        this.f131818c = timeUnit;
        this.f131819d = abstractC34354h0;
        this.f131820e = z11;
    }
}
