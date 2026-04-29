package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32791g;
import f90.C33015c;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39668x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.b3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39738b3<T, R> implements C39625e.a<R> {

    /* renamed from: a */
    public final C39625e<T> f144438a;

    /* renamed from: b */
    public final C39625e<?>[] f144439b;

    /* renamed from: c */
    public final Iterable<C39625e<?>> f144440c;

    /* renamed from: d */
    public final InterfaceC39668x<R> f144441d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.b3$a */
    public static final class a<T, R> extends AbstractC39923l<T> {

        /* renamed from: k */
        public static final Object f144442k = new Object();

        /* renamed from: f */
        public final AbstractC39923l<? super R> f144443f;

        /* renamed from: g */
        public final InterfaceC39668x<R> f144444g;

        /* renamed from: h */
        public final AtomicReferenceArray<Object> f144445h;

        /* renamed from: i */
        public final AtomicInteger f144446i;

        /* renamed from: j */
        public boolean f144447j;

        /* renamed from: J */
        public void m161761J(int i11) {
            if (this.f144445h.get(i11) == f144442k) {
                onCompleted();
            }
        }

        /* renamed from: Q */
        public void m161763Q(int i11, Object obj) {
            if (this.f144445h.getAndSet(i11, obj) == f144442k) {
                this.f144446i.decrementAndGet();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144447j) {
                return;
            }
            this.f144447j = true;
            unsubscribe();
            this.f144443f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144447j) {
                C33015c.m134136I(th2);
                return;
            }
            this.f144447j = true;
            unsubscribe();
            this.f144443f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f144447j) {
                return;
            }
            if (this.f144446i.get() != 0) {
                m162244E(1L);
                return;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.f144445h;
            int length = atomicReferenceArray.length();
            atomicReferenceArray.lazySet(0, t11);
            Object[] objArr = new Object[atomicReferenceArray.length()];
            for (int i11 = 0; i11 < length; i11++) {
                objArr[i11] = atomicReferenceArray.get(i11);
            }
            try {
                this.f144443f.onNext(this.f144444g.call(objArr));
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                onError(th2);
            }
        }

        public a(AbstractC39923l<? super R> abstractC39923l, InterfaceC39668x<R> interfaceC39668x, int i11) {
            this.f144443f = abstractC39923l;
            this.f144444g = interfaceC39668x;
            AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(i11 + 1);
            for (int i12 = 0; i12 <= i11; i12++) {
                atomicReferenceArray.lazySet(i12, f144442k);
            }
            this.f144445h = atomicReferenceArray;
            this.f144446i = new AtomicInteger(i11);
            m162244E(0L);
        }

        /* renamed from: K */
        public void m161762K(int i11, Throwable th2) {
            onError(th2);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            super.setProducer(interfaceC39671g);
            this.f144443f.setProducer(interfaceC39671g);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.b3$b */
    public static final class b extends AbstractC39923l<Object> {

        /* renamed from: f */
        public final a<?, ?> f144448f;

        /* renamed from: g */
        public final int f144449g;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144448f.m161761J(this.f144449g);
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144448f.m161762K(this.f144449g, th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(Object obj) {
            this.f144448f.m161763Q(this.f144449g, obj);
        }

        public b(a<?, ?> aVar, int i11) {
            this.f144448f = aVar;
            this.f144449g = i11;
        }
    }

    public C39738b3(C39625e<T> c39625e, C39625e<?>[] c39625eArr, Iterable<C39625e<?>> iterable, InterfaceC39668x<R> interfaceC39668x) {
        this.f144438a = c39625e;
        this.f144439b = c39625eArr;
        this.f144440c = iterable;
        this.f144441d = interfaceC39668x;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161760f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161760f(AbstractC39923l<? super R> abstractC39923l) {
        int length;
        NBSRunnableInstrumentation.preRunMethod(this);
        C32791g c32791g = new C32791g(abstractC39923l);
        C39625e<?>[] c39625eArr = this.f144439b;
        int i11 = 0;
        if (c39625eArr != null) {
            length = c39625eArr.length;
        } else {
            c39625eArr = new C39625e[8];
            int i12 = 0;
            for (C39625e<?> c39625e : this.f144440c) {
                if (i12 == c39625eArr.length) {
                    c39625eArr = (C39625e[]) Arrays.copyOf(c39625eArr, (i12 >> 2) + i12);
                }
                c39625eArr[i12] = c39625e;
                i12++;
            }
            length = i12;
        }
        a aVar = new a(abstractC39923l, this.f144441d, length);
        c32791g.m162245l(aVar);
        while (i11 < length) {
            if (c32791g.isUnsubscribed()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i13 = i11 + 1;
            b bVar = new b(aVar, i13);
            aVar.m162245l(bVar);
            c39625eArr[i11].m161157H6(bVar);
            i11 = i13;
        }
        this.f144438a.m161157H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
