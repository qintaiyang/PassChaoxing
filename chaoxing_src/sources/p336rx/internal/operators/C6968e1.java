package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5820g;
import e90.C5821h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.subjects.PublishSubject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.e1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6968e1<T, V> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final C6842e<? extends T> f21348a;

    /* renamed from: b */
    public final InterfaceC6876o<? super T, ? extends C6842e<V>> f21349b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.e1$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ PublishSubject f21350f;

        /* renamed from: g */
        public final /* synthetic */ C5820g f21351g;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.e1$a$a, reason: collision with other inner class name */
        public class C8008a implements InterfaceC6876o<V, T> {

            /* renamed from: a */
            public final /* synthetic */ Object f21353a;

            public C8008a(Object obj) {
                this.f21353a = obj;
            }

            @Override // p336rx.functions.InterfaceC6876o
            public T call(V v9) {
                NBSRunnableInstrumentation.preRunMethod(this);
                T t9 = (T) this.f21353a;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return t9;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, PublishSubject publishSubject, C5820g c5820g) {
            super(abstractC7140l);
            this.f21350f = publishSubject;
            this.f21351g = c5820g;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21350f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21351g.onError(th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            try {
                this.f21350f.onNext(C6968e1.this.f21349b.call(t9).m22679B5(1).m22895o1(null).m22821a3(new C8008a(t9)));
            } catch (Throwable th) {
                C6847a.m22957f(th, this);
            }
        }
    }

    public C6968e1(C6842e<? extends T> c6842e, InterfaceC6876o<? super T, ? extends C6842e<V>> interfaceC6876o) {
        this.f21348a = c6842e;
        this.f21349b = interfaceC6876o;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23360f = m23360f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23360f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23360f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C5820g c5820g = new C5820g(abstractC7140l);
        PublishSubject publishSubjectM23879w7 = PublishSubject.m23879w7();
        abstractC7140l.m23799l(C6842e.m22600f3(publishSubjectM23879w7).m22711H6(C5821h.m19603e(c5820g)));
        a aVar = new a(abstractC7140l, publishSubjectM23879w7, c5820g);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
