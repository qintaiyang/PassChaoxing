package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p933rx.C39622b;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;
import p933rx.subscriptions.C39947b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39769i implements C39622b.j0 {

    /* renamed from: a */
    public final C39622b[] f144686a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.i$a */
    public class a implements InterfaceC39624d {

        /* renamed from: a */
        public final /* synthetic */ C39947b f144687a;

        /* renamed from: b */
        public final /* synthetic */ AtomicBoolean f144688b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39624d f144689c;

        /* renamed from: d */
        public final /* synthetic */ AtomicInteger f144690d;

        public a(C39947b c39947b, AtomicBoolean atomicBoolean, InterfaceC39624d interfaceC39624d, AtomicInteger atomicInteger) {
            this.f144687a = c39947b;
            this.f144688b = atomicBoolean;
            this.f144689c = interfaceC39624d;
            this.f144690d = atomicInteger;
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            if (this.f144690d.decrementAndGet() == 0 && this.f144688b.compareAndSet(false, true)) {
                this.f144689c.onCompleted();
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            this.f144687a.unsubscribe();
            if (this.f144688b.compareAndSet(false, true)) {
                this.f144689c.onError(th2);
            } else {
                C33015c.m134136I(th2);
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
            this.f144687a.m162401a(interfaceC39924m);
        }
    }

    public C39769i(C39622b[] c39622bArr) {
        this.f144686a = c39622bArr;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161848f(interfaceC39624d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161848f(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C39947b c39947b = new C39947b();
        AtomicInteger atomicInteger = new AtomicInteger(this.f144686a.length + 1);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        interfaceC39624d.onSubscribe(c39947b);
        for (C39622b c39622b : this.f144686a) {
            if (c39947b.isUnsubscribed()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (c39622b == null) {
                c39947b.unsubscribe();
                Throwable nullPointerException = new NullPointerException("A completable source is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    interfaceC39624d.onError(nullPointerException);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                C33015c.m134136I(nullPointerException);
            }
            c39622b.m160911G0(new a(c39947b, atomicBoolean, interfaceC39624d, atomicInteger));
        }
        if (atomicInteger.decrementAndGet() == 0 && atomicBoolean.compareAndSet(false, true)) {
            interfaceC39624d.onCompleted();
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
