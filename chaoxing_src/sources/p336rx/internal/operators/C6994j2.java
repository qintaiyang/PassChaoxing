package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.j2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6994j2<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final int f21514a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.j2$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public int f21515f;

        /* renamed from: g */
        public boolean f21516g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC7140l f21517h;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.j2$a$a, reason: collision with other inner class name */
        public class C8012a implements InterfaceC6888g {

            /* renamed from: a */
            public final AtomicLong f21519a = new AtomicLong(0);

            /* renamed from: b */
            public final /* synthetic */ InterfaceC6888g f21520b;

            public C8012a(InterfaceC6888g interfaceC6888g) {
                this.f21520b = interfaceC6888g;
            }

            @Override // p336rx.InterfaceC6888g
            public void request(long j9) {
                long j10;
                long jMin;
                if (j9 <= 0 || a.this.f21516g) {
                    return;
                }
                do {
                    j10 = this.f21519a.get();
                    jMin = Math.min(j9, C6994j2.this.f21514a - j10);
                    if (jMin == 0) {
                        return;
                    }
                } while (!this.f21519a.compareAndSet(j10, j10 + jMin));
                this.f21520b.request(jMin);
            }
        }

        public a(AbstractC7140l abstractC7140l) {
            this.f21517h = abstractC7140l;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21516g) {
                return;
            }
            this.f21516g = true;
            this.f21517h.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21516g) {
                C5874c.m19755I(th);
                return;
            }
            this.f21516g = true;
            try {
                this.f21517h.onError(th);
            } finally {
                unsubscribe();
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21517h.setProducer(new C8012a(interfaceC6888g));
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            boolean z9;
            if (!isUnsubscribed()) {
                int i9 = this.f21515f;
                int i10 = i9 + 1;
                this.f21515f = i10;
                int i11 = C6994j2.this.f21514a;
                if (i9 < i11) {
                    if (i10 == i11) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    this.f21517h.onNext(t9);
                    if (z9 && !this.f21516g) {
                        this.f21516g = true;
                        try {
                            this.f21517h.onCompleted();
                        } finally {
                            unsubscribe();
                        }
                    }
                }
            }
        }
    }

    public C6994j2(int i9) {
        if (i9 >= 0) {
            this.f21514a = i9;
            return;
        }
        throw new IllegalArgumentException("limit >= 0 required but it was " + i9);
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23429f = m23429f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23429f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23429f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC7140l);
        if (this.f21514a == 0) {
            abstractC7140l.onCompleted();
            aVar.unsubscribe();
        }
        abstractC7140l.m23799l(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
