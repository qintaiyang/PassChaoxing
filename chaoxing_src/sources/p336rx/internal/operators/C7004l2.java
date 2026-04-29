package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayDeque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.functions.InterfaceC6876o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.l2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7004l2<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final long f21566a;

    /* renamed from: b */
    public final AbstractC6889h f21567b;

    /* renamed from: c */
    public final int f21568c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.l2$a */
    public class a implements InterfaceC6888g {

        /* renamed from: a */
        public final /* synthetic */ b f21569a;

        public a(b bVar) {
            this.f21569a = bVar;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            this.f21569a.m23444K(j9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.l2$b */
    public static final class b<T> extends AbstractC7140l<T> implements InterfaceC6876o<Object, T> {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21571f;

        /* renamed from: g */
        public final long f21572g;

        /* renamed from: h */
        public final AbstractC6889h f21573h;

        /* renamed from: i */
        public final int f21574i;

        /* renamed from: j */
        public final AtomicLong f21575j = new AtomicLong();

        /* renamed from: k */
        public final ArrayDeque<Object> f21576k = new ArrayDeque<>();

        /* renamed from: l */
        public final ArrayDeque<Long> f21577l = new ArrayDeque<>();

        /* renamed from: J */
        public void m23443J(long j9) {
            long j10 = j9 - this.f21572g;
            while (true) {
                Long lPeek = this.f21577l.peek();
                if (lPeek == null || lPeek.longValue() >= j10) {
                    return;
                }
                this.f21576k.poll();
                this.f21577l.poll();
            }
        }

        /* renamed from: K */
        public void m23444K(long j9) {
            C6946a.m23299h(this.f21575j, j9, this.f21576k, this.f21571f, this);
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            m23443J(this.f21573h.mo19993b());
            this.f21577l.clear();
            C6946a.m23296e(this.f21575j, this.f21576k, this.f21571f, this);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21576k.clear();
            this.f21577l.clear();
            this.f21571f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21574i != 0) {
                long jMo19993b = this.f21573h.mo19993b();
                if (this.f21576k.size() == this.f21574i) {
                    this.f21576k.poll();
                    this.f21577l.poll();
                }
                m23443J(jMo19993b);
                this.f21576k.offer(NotificationLite.m23150j(t9));
                this.f21577l.offer(Long.valueOf(jMo19993b));
            }
        }

        public b(AbstractC7140l<? super T> abstractC7140l, int i9, long j9, AbstractC6889h abstractC6889h) {
            this.f21571f = abstractC7140l;
            this.f21574i = i9;
            this.f21572g = j9;
            this.f21573h = abstractC6889h;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public T call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            T t9 = (T) NotificationLite.m23145e(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return t9;
        }
    }

    public C7004l2(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        this.f21566a = timeUnit.toMillis(j9);
        this.f21567b = abstractC6889h;
        this.f21568c = -1;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23442f = m23442f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23442f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23442f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC7140l, this.f21568c, this.f21566a, this.f21567b);
        abstractC7140l.m23799l(bVar);
        abstractC7140l.setProducer(new a(bVar));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }

    public C7004l2(int i9, long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        if (i9 >= 0) {
            this.f21566a = timeUnit.toMillis(j9);
            this.f21567b = abstractC6889h;
            this.f21568c = i9;
            return;
        }
        throw new IndexOutOfBoundsException("count could not be negative");
    }
}
