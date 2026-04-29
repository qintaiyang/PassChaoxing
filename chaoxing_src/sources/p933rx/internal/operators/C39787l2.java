package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayDeque;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.functions.InterfaceC39659o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.l2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39787l2<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final long f144790a;

    /* renamed from: b */
    public final AbstractC39672h f144791b;

    /* renamed from: c */
    public final int f144792c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.l2$a */
    public class a implements InterfaceC39671g {

        /* renamed from: a */
        public final /* synthetic */ b f144793a;

        public a(b bVar) {
            this.f144793a = bVar;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            this.f144793a.m161890K(j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.l2$b */
    public static final class b<T> extends AbstractC39923l<T> implements InterfaceC39659o<Object, T> {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144795f;

        /* renamed from: g */
        public final long f144796g;

        /* renamed from: h */
        public final AbstractC39672h f144797h;

        /* renamed from: i */
        public final int f144798i;

        /* renamed from: j */
        public final AtomicLong f144799j = new AtomicLong();

        /* renamed from: k */
        public final ArrayDeque<Object> f144800k = new ArrayDeque<>();

        /* renamed from: l */
        public final ArrayDeque<Long> f144801l = new ArrayDeque<>();

        /* renamed from: J */
        public void m161889J(long j11) {
            long j12 = j11 - this.f144796g;
            while (true) {
                Long lPeek = this.f144801l.peek();
                if (lPeek == null || lPeek.longValue() >= j12) {
                    return;
                }
                this.f144800k.poll();
                this.f144801l.poll();
            }
        }

        /* renamed from: K */
        public void m161890K(long j11) {
            C39729a.m161745h(this.f144799j, j11, this.f144800k, this.f144795f, this);
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            m161889J(this.f144797h.mo135088b());
            this.f144801l.clear();
            C39729a.m161742e(this.f144799j, this.f144800k, this.f144795f, this);
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144800k.clear();
            this.f144801l.clear();
            this.f144795f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f144798i != 0) {
                long jMo135088b = this.f144797h.mo135088b();
                if (this.f144800k.size() == this.f144798i) {
                    this.f144800k.poll();
                    this.f144801l.poll();
                }
                m161889J(jMo135088b);
                this.f144800k.offer(NotificationLite.m161596j(t11));
                this.f144801l.offer(Long.valueOf(jMo135088b));
            }
        }

        public b(AbstractC39923l<? super T> abstractC39923l, int i11, long j11, AbstractC39672h abstractC39672h) {
            this.f144795f = abstractC39923l;
            this.f144798i = i11;
            this.f144796g = j11;
            this.f144797h = abstractC39672h;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public T call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            T t11 = (T) NotificationLite.m161591e(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return t11;
        }
    }

    public C39787l2(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        this.f144790a = timeUnit.toMillis(j11);
        this.f144791b = abstractC39672h;
        this.f144792c = -1;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161888f = m161888f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161888f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161888f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC39923l, this.f144792c, this.f144790a, this.f144791b);
        abstractC39923l.m162245l(bVar);
        abstractC39923l.setProducer(new a(bVar));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }

    public C39787l2(int i11, long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        if (i11 >= 0) {
            this.f144790a = timeUnit.toMillis(j11);
            this.f144791b = abstractC39672h;
            this.f144792c = i11;
            return;
        }
        throw new IndexOutOfBoundsException("count could not be negative");
    }
}
