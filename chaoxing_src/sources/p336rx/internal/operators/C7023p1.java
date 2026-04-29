package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.Notification;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7023p1<T> implements C6842e.b<Notification<T>, T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.p1$a */
    public class a implements InterfaceC6888g {

        /* renamed from: a */
        public final /* synthetic */ c f21710a;

        public a(c cVar) {
            this.f21710a = cVar;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (j9 > 0) {
                this.f21710a.m23483Q(j9);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.p1$b */
    public static final class b {

        /* renamed from: a */
        public static final C7023p1<Object> f21712a = new C7023p1<>();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.p1$c */
    public static class c<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super Notification<T>> f21713f;

        /* renamed from: g */
        public volatile Notification<T> f21714g;

        /* renamed from: h */
        public boolean f21715h;

        /* renamed from: i */
        public boolean f21716i;

        /* renamed from: j */
        public final AtomicLong f21717j = new AtomicLong();

        /* renamed from: K */
        private void m23481K() {
            synchronized (this) {
                try {
                    if (this.f21715h) {
                        this.f21716i = true;
                        return;
                    }
                    this.f21715h = true;
                    AtomicLong atomicLong = this.f21717j;
                    while (!this.f21713f.isUnsubscribed()) {
                        Notification<T> notification = this.f21714g;
                        if (notification != null && atomicLong.get() > 0) {
                            this.f21714g = null;
                            this.f21713f.onNext(notification);
                            if (this.f21713f.isUnsubscribed()) {
                                return;
                            }
                            this.f21713f.onCompleted();
                            return;
                        }
                        synchronized (this) {
                            try {
                                if (!this.f21716i) {
                                    this.f21715h = false;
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
        public final void m23482J() {
            long j9;
            AtomicLong atomicLong = this.f21717j;
            do {
                j9 = atomicLong.get();
                if (j9 == Long.MAX_VALUE) {
                    return;
                }
            } while (!atomicLong.compareAndSet(j9, j9 - 1));
        }

        /* renamed from: Q */
        public void m23483Q(long j9) {
            C6946a.m23293b(this.f21717j, j9);
            m23798E(j9);
            m23481K();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21713f.onNext(Notification.m22413e(t9));
            m23482J();
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(0L);
        }

        public c(AbstractC7140l<? super Notification<T>> abstractC7140l) {
            this.f21713f = abstractC7140l;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21714g = Notification.m22410b();
            m23481K();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21714g = Notification.m22412d(th);
            C5874c.m19755I(th);
            m23481K();
        }
    }

    /* renamed from: g */
    public static <T> C7023p1<T> m23479g() {
        return (C7023p1<T>) b.f21712a;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23480f = m23480f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23480f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23480f(AbstractC7140l<? super Notification<T>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        c cVar = new c(abstractC7140l);
        abstractC7140l.m23799l(cVar);
        abstractC7140l.setProducer(new a(cVar));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return cVar;
    }
}
