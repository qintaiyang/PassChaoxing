package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p933rx.AbstractC39922k;
import p933rx.C39673i;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39668x;
import p933rx.subscriptions.C39947b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.t3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39828t3 {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.t3$a */
    public static class a<R> implements C39673i.t<R> {

        /* renamed from: a */
        public final /* synthetic */ C39673i[] f145087a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39668x f145088b;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.t3$a$a, reason: collision with other inner class name */
        public class C42304a<T> extends AbstractC39922k<T> {

            /* renamed from: b */
            public final /* synthetic */ Object[] f145089b;

            /* renamed from: c */
            public final /* synthetic */ int f145090c;

            /* renamed from: d */
            public final /* synthetic */ AtomicInteger f145091d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC39922k f145092e;

            /* renamed from: f */
            public final /* synthetic */ AtomicBoolean f145093f;

            public C42304a(Object[] objArr, int i11, AtomicInteger atomicInteger, AbstractC39922k abstractC39922k, AtomicBoolean atomicBoolean) {
                this.f145089b = objArr;
                this.f145090c = i11;
                this.f145091d = atomicInteger;
                this.f145092e = abstractC39922k;
                this.f145093f = atomicBoolean;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p933rx.AbstractC39922k
            /* renamed from: g */
            public void mo135905g(T t11) {
                this.f145089b[this.f145090c] = t11;
                if (this.f145091d.decrementAndGet() == 0) {
                    try {
                        this.f145092e.mo135905g(a.this.f145088b.call(this.f145089b));
                    } catch (Throwable th2) {
                        C39630a.m161402e(th2);
                        onError(th2);
                    }
                }
            }

            @Override // p933rx.AbstractC39922k
            public void onError(Throwable th2) {
                if (this.f145093f.compareAndSet(false, true)) {
                    this.f145092e.onError(th2);
                } else {
                    C33015c.m134136I(th2);
                }
            }
        }

        public a(C39673i[] c39673iArr, InterfaceC39668x interfaceC39668x) {
            this.f145087a = c39673iArr;
            this.f145088b = interfaceC39668x;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161976f((AbstractC39922k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161976f(AbstractC39922k<? super R> abstractC39922k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f145087a.length == 0) {
                abstractC39922k.onError(new NoSuchElementException("Can't zip 0 Singles."));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            AtomicInteger atomicInteger = new AtomicInteger(this.f145087a.length);
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            Object[] objArr = new Object[this.f145087a.length];
            C39947b c39947b = new C39947b();
            abstractC39922k.m162242f(c39947b);
            int i11 = 0;
            while (i11 < this.f145087a.length && !c39947b.isUnsubscribed() && !atomicBoolean.get()) {
                AbstractC39922k<? super R> abstractC39922k2 = abstractC39922k;
                C42304a c42304a = new C42304a(objArr, i11, atomicInteger, abstractC39922k2, atomicBoolean);
                c39947b.m162401a(c42304a);
                if (c39947b.isUnsubscribed() || atomicBoolean.get()) {
                    break;
                }
                this.f145087a[i11].m161531j0(c42304a);
                i11++;
                abstractC39922k = abstractC39922k2;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static <T, R> C39673i<R> m161975a(C39673i<? extends T>[] c39673iArr, InterfaceC39668x<? extends R> interfaceC39668x) {
        return C39673i.m161506n(new a(c39673iArr, interfaceC39668x));
    }

    public C39828t3() {
        throw new IllegalStateException("No instances!");
    }
}
