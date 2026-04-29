package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.functions.InterfaceC6876o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.k2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6999k2<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final int f21543a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.k2$a */
    public class a implements InterfaceC6888g {

        /* renamed from: a */
        public final /* synthetic */ b f21544a;

        public a(b bVar) {
            this.f21544a = bVar;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            this.f21544a.m23437J(j9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.k2$b */
    public static final class b<T> extends AbstractC7140l<T> implements InterfaceC6876o<Object, T> {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21546f;

        /* renamed from: g */
        public final AtomicLong f21547g = new AtomicLong();

        /* renamed from: h */
        public final ArrayDeque<Object> f21548h = new ArrayDeque<>();

        /* renamed from: i */
        public final int f21549i;

        /* renamed from: J */
        public void m23437J(long j9) {
            if (j9 > 0) {
                C6946a.m23299h(this.f21547g, j9, this.f21548h, this.f21546f, this);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            C6946a.m23296e(this.f21547g, this.f21548h, this.f21546f, this);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21548h.clear();
            this.f21546f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21548h.size() == this.f21549i) {
                this.f21548h.poll();
            }
            this.f21548h.offer(NotificationLite.m23150j(t9));
        }

        public b(AbstractC7140l<? super T> abstractC7140l, int i9) {
            this.f21546f = abstractC7140l;
            this.f21549i = i9;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public T call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            T t9 = (T) NotificationLite.m23145e(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return t9;
        }
    }

    public C6999k2(int i9) {
        if (i9 >= 0) {
            this.f21543a = i9;
            return;
        }
        throw new IndexOutOfBoundsException("count cannot be negative");
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23436f = m23436f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23436f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23436f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC7140l, this.f21543a);
        abstractC7140l.m23799l(bVar);
        abstractC7140l.setProducer(new a(bVar));
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
