package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p933rx.C39622b;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;
import p933rx.subscriptions.C39947b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39784l implements C39622b.j0 {

    /* renamed from: a */
    public final Iterable<? extends C39622b> f144781a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.l$a */
    public class a implements InterfaceC39624d {

        /* renamed from: a */
        public final /* synthetic */ C39947b f144782a;

        /* renamed from: b */
        public final /* synthetic */ AtomicBoolean f144783b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39624d f144784c;

        /* renamed from: d */
        public final /* synthetic */ AtomicInteger f144785d;

        public a(C39947b c39947b, AtomicBoolean atomicBoolean, InterfaceC39624d interfaceC39624d, AtomicInteger atomicInteger) {
            this.f144782a = c39947b;
            this.f144783b = atomicBoolean;
            this.f144784c = interfaceC39624d;
            this.f144785d = atomicInteger;
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            if (this.f144785d.decrementAndGet() == 0 && this.f144783b.compareAndSet(false, true)) {
                this.f144784c.onCompleted();
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            this.f144782a.unsubscribe();
            if (this.f144783b.compareAndSet(false, true)) {
                this.f144784c.onError(th2);
            } else {
                C33015c.m134136I(th2);
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
            this.f144782a.m162401a(interfaceC39924m);
        }
    }

    public C39784l(Iterable<? extends C39622b> iterable) {
        this.f144781a = iterable;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161885f(interfaceC39624d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161885f(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C39947b c39947b = new C39947b();
        interfaceC39624d.onSubscribe(c39947b);
        try {
            Iterator<? extends C39622b> it = this.f144781a.iterator();
            if (it == null) {
                interfaceC39624d.onError(new NullPointerException("The source iterator returned is null"));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            AtomicInteger atomicInteger = new AtomicInteger(1);
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            while (!c39947b.isUnsubscribed()) {
                try {
                    if (!it.hasNext()) {
                        if (atomicInteger.decrementAndGet() == 0 && atomicBoolean.compareAndSet(false, true)) {
                            interfaceC39624d.onCompleted();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (c39947b.isUnsubscribed()) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    try {
                        C39622b next = it.next();
                        if (c39947b.isUnsubscribed()) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        if (next == null) {
                            c39947b.unsubscribe();
                            Throwable nullPointerException = new NullPointerException("A completable source is null");
                            if (atomicBoolean.compareAndSet(false, true)) {
                                interfaceC39624d.onError(nullPointerException);
                            } else {
                                C33015c.m134136I(nullPointerException);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        next.m160911G0(new a(c39947b, atomicBoolean, interfaceC39624d, atomicInteger));
                    } catch (Throwable th2) {
                        c39947b.unsubscribe();
                        if (atomicBoolean.compareAndSet(false, true)) {
                            interfaceC39624d.onError(th2);
                        } else {
                            C33015c.m134136I(th2);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } catch (Throwable th3) {
                    c39947b.unsubscribe();
                    if (atomicBoolean.compareAndSet(false, true)) {
                        interfaceC39624d.onError(th3);
                    } else {
                        C33015c.m134136I(th3);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th4) {
            interfaceC39624d.onError(th4);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
