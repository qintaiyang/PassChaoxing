package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.j2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39777j2<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final int f144738a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.j2$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public int f144739f;

        /* renamed from: g */
        public boolean f144740g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC39923l f144741h;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.j2$a$a, reason: collision with other inner class name */
        public class C42300a implements InterfaceC39671g {

            /* renamed from: a */
            public final AtomicLong f144743a = new AtomicLong(0);

            /* renamed from: b */
            public final /* synthetic */ InterfaceC39671g f144744b;

            public C42300a(InterfaceC39671g interfaceC39671g) {
                this.f144744b = interfaceC39671g;
            }

            @Override // p933rx.InterfaceC39671g
            public void request(long j11) {
                long j12;
                long jMin;
                if (j11 <= 0 || a.this.f144740g) {
                    return;
                }
                do {
                    j12 = this.f144743a.get();
                    jMin = Math.min(j11, C39777j2.this.f144738a - j12);
                    if (jMin == 0) {
                        return;
                    }
                } while (!this.f144743a.compareAndSet(j12, j12 + jMin));
                this.f144744b.request(jMin);
            }
        }

        public a(AbstractC39923l abstractC39923l) {
            this.f144741h = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144740g) {
                return;
            }
            this.f144740g = true;
            this.f144741h.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144740g) {
                C33015c.m134136I(th2);
                return;
            }
            this.f144740g = true;
            try {
                this.f144741h.onError(th2);
            } finally {
                unsubscribe();
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144741h.setProducer(new C42300a(interfaceC39671g));
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            boolean z11;
            if (!isUnsubscribed()) {
                int i11 = this.f144739f;
                int i12 = i11 + 1;
                this.f144739f = i12;
                int i13 = C39777j2.this.f144738a;
                if (i11 < i13) {
                    if (i12 == i13) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    this.f144741h.onNext(t11);
                    if (z11 && !this.f144740g) {
                        this.f144740g = true;
                        try {
                            this.f144741h.onCompleted();
                        } finally {
                            unsubscribe();
                        }
                    }
                }
            }
        }
    }

    public C39777j2(int i11) {
        if (i11 >= 0) {
            this.f144738a = i11;
            return;
        }
        throw new IllegalArgumentException("limit >= 0 required but it was " + i11);
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161875f = m161875f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161875f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161875f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l);
        if (this.f144738a == 0) {
            abstractC39923l.onCompleted();
            aVar.unsubscribe();
        }
        abstractC39923l.m162245l(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
