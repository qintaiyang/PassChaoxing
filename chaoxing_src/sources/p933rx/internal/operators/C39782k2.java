package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.functions.InterfaceC39659o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.k2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39782k2<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final int f144767a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.k2$a */
    public class a implements InterfaceC39671g {

        /* renamed from: a */
        public final /* synthetic */ b f144768a;

        public a(b bVar) {
            this.f144768a = bVar;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            this.f144768a.m161883J(j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.k2$b */
    public static final class b<T> extends AbstractC39923l<T> implements InterfaceC39659o<Object, T> {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144770f;

        /* renamed from: g */
        public final AtomicLong f144771g = new AtomicLong();

        /* renamed from: h */
        public final ArrayDeque<Object> f144772h = new ArrayDeque<>();

        /* renamed from: i */
        public final int f144773i;

        /* renamed from: J */
        public void m161883J(long j11) {
            if (j11 > 0) {
                C39729a.m161745h(this.f144771g, j11, this.f144772h, this.f144770f, this);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            C39729a.m161742e(this.f144771g, this.f144772h, this.f144770f, this);
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144772h.clear();
            this.f144770f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f144772h.size() == this.f144773i) {
                this.f144772h.poll();
            }
            this.f144772h.offer(NotificationLite.m161596j(t11));
        }

        public b(AbstractC39923l<? super T> abstractC39923l, int i11) {
            this.f144770f = abstractC39923l;
            this.f144773i = i11;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public T call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            T t11 = (T) NotificationLite.m161591e(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return t11;
        }
    }

    public C39782k2(int i11) {
        if (i11 >= 0) {
            this.f144767a = i11;
            return;
        }
        throw new IndexOutOfBoundsException("count cannot be negative");
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161882f = m161882f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161882f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161882f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC39923l, this.f144767a);
        abstractC39923l.m162245l(bVar);
        abstractC39923l.setProducer(new a(bVar));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
