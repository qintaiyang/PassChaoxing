package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.Notification;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39806p1<T> implements C39625e.b<Notification<T>, T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.p1$a */
    public class a implements InterfaceC39671g {

        /* renamed from: a */
        public final /* synthetic */ c f144934a;

        public a(c cVar) {
            this.f144934a = cVar;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (j11 > 0) {
                this.f144934a.m161929Q(j11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.p1$b */
    public static final class b {

        /* renamed from: a */
        public static final C39806p1<Object> f144936a = new C39806p1<>();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.p1$c */
    public static class c<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super Notification<T>> f144937f;

        /* renamed from: g */
        public volatile Notification<T> f144938g;

        /* renamed from: h */
        public boolean f144939h;

        /* renamed from: i */
        public boolean f144940i;

        /* renamed from: j */
        public final AtomicLong f144941j = new AtomicLong();

        /* renamed from: K */
        private void m161927K() {
            synchronized (this) {
                try {
                    if (this.f144939h) {
                        this.f144940i = true;
                        return;
                    }
                    this.f144939h = true;
                    AtomicLong atomicLong = this.f144941j;
                    while (!this.f144937f.isUnsubscribed()) {
                        Notification<T> notification = this.f144938g;
                        if (notification != null && atomicLong.get() > 0) {
                            this.f144938g = null;
                            this.f144937f.onNext(notification);
                            if (this.f144937f.isUnsubscribed()) {
                                return;
                            }
                            this.f144937f.onCompleted();
                            return;
                        }
                        synchronized (this) {
                            try {
                                if (!this.f144940i) {
                                    this.f144939h = false;
                                    return;
                                }
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        /* renamed from: J */
        public final void m161928J() {
            long j11;
            AtomicLong atomicLong = this.f144941j;
            do {
                j11 = atomicLong.get();
                if (j11 == Long.MAX_VALUE) {
                    return;
                }
            } while (!atomicLong.compareAndSet(j11, j11 - 1));
        }

        /* renamed from: Q */
        public void m161929Q(long j11) {
            C39729a.m161739b(this.f144941j, j11);
            m162244E(j11);
            m161927K();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144937f.onNext(Notification.m160859e(t11));
            m161928J();
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(0L);
        }

        public c(AbstractC39923l<? super Notification<T>> abstractC39923l) {
            this.f144937f = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144938g = Notification.m160856b();
            m161927K();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144938g = Notification.m160858d(th2);
            C33015c.m134136I(th2);
            m161927K();
        }
    }

    /* renamed from: g */
    public static <T> C39806p1<T> m161925g() {
        return (C39806p1<T>) b.f144936a;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161926f = m161926f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161926f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161926f(AbstractC39923l<? super Notification<T>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        c cVar = new c(abstractC39923l);
        abstractC39923l.m162245l(cVar);
        abstractC39923l.setProducer(new a(cVar));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return cVar;
    }
}
