package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5820g;
import f90.C5874c;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6885x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.b3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6955b3<T, R> implements C6842e.a<R> {

    /* renamed from: a */
    public final C6842e<T> f21214a;

    /* renamed from: b */
    public final C6842e<?>[] f21215b;

    /* renamed from: c */
    public final Iterable<C6842e<?>> f21216c;

    /* renamed from: d */
    public final InterfaceC6885x<R> f21217d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.b3$a */
    public static final class a<T, R> extends AbstractC7140l<T> {

        /* renamed from: k */
        public static final Object f21218k = new Object();

        /* renamed from: f */
        public final AbstractC7140l<? super R> f21219f;

        /* renamed from: g */
        public final InterfaceC6885x<R> f21220g;

        /* renamed from: h */
        public final AtomicReferenceArray<Object> f21221h;

        /* renamed from: i */
        public final AtomicInteger f21222i;

        /* renamed from: j */
        public boolean f21223j;

        /* renamed from: J */
        public void m23315J(int i9) {
            if (this.f21221h.get(i9) == f21218k) {
                onCompleted();
            }
        }

        /* renamed from: Q */
        public void m23317Q(int i9, Object obj) {
            if (this.f21221h.getAndSet(i9, obj) == f21218k) {
                this.f21222i.decrementAndGet();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21223j) {
                return;
            }
            this.f21223j = true;
            unsubscribe();
            this.f21219f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21223j) {
                C5874c.m19755I(th);
                return;
            }
            this.f21223j = true;
            unsubscribe();
            this.f21219f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21223j) {
                return;
            }
            if (this.f21222i.get() != 0) {
                m23798E(1L);
                return;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.f21221h;
            int length = atomicReferenceArray.length();
            atomicReferenceArray.lazySet(0, t9);
            Object[] objArr = new Object[atomicReferenceArray.length()];
            for (int i9 = 0; i9 < length; i9++) {
                objArr[i9] = atomicReferenceArray.get(i9);
            }
            try {
                this.f21219f.onNext(this.f21220g.call(objArr));
            } catch (Throwable th) {
                C6847a.m22956e(th);
                onError(th);
            }
        }

        public a(AbstractC7140l<? super R> abstractC7140l, InterfaceC6885x<R> interfaceC6885x, int i9) {
            this.f21219f = abstractC7140l;
            this.f21220g = interfaceC6885x;
            AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(i9 + 1);
            for (int i10 = 0; i10 <= i9; i10++) {
                atomicReferenceArray.lazySet(i10, f21218k);
            }
            this.f21221h = atomicReferenceArray;
            this.f21222i = new AtomicInteger(i9);
            m23798E(0L);
        }

        /* renamed from: K */
        public void m23316K(int i9, Throwable th) {
            onError(th);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            super.setProducer(interfaceC6888g);
            this.f21219f.setProducer(interfaceC6888g);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.b3$b */
    public static final class b extends AbstractC7140l<Object> {

        /* renamed from: f */
        public final a<?, ?> f21224f;

        /* renamed from: g */
        public final int f21225g;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21224f.m23315J(this.f21225g);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21224f.m23316K(this.f21225g, th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(Object obj) {
            this.f21224f.m23317Q(this.f21225g, obj);
        }

        public b(a<?, ?> aVar, int i9) {
            this.f21224f = aVar;
            this.f21225g = i9;
        }
    }

    public C6955b3(C6842e<T> c6842e, C6842e<?>[] c6842eArr, Iterable<C6842e<?>> iterable, InterfaceC6885x<R> interfaceC6885x) {
        this.f21214a = c6842e;
        this.f21215b = c6842eArr;
        this.f21216c = iterable;
        this.f21217d = interfaceC6885x;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23314f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23314f(AbstractC7140l<? super R> abstractC7140l) {
        int length;
        NBSRunnableInstrumentation.preRunMethod(this);
        C5820g c5820g = new C5820g(abstractC7140l);
        C6842e<?>[] c6842eArr = this.f21215b;
        int i9 = 0;
        if (c6842eArr != null) {
            length = c6842eArr.length;
        } else {
            c6842eArr = new C6842e[8];
            int i10 = 0;
            for (C6842e<?> c6842e : this.f21216c) {
                if (i10 == c6842eArr.length) {
                    c6842eArr = (C6842e[]) Arrays.copyOf(c6842eArr, (i10 >> 2) + i10);
                }
                c6842eArr[i10] = c6842e;
                i10++;
            }
            length = i10;
        }
        a aVar = new a(abstractC7140l, this.f21217d, length);
        c5820g.m23799l(aVar);
        while (i9 < length) {
            if (c5820g.isUnsubscribed()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = i9 + 1;
            b bVar = new b(aVar, i11);
            aVar.m23799l(bVar);
            c6842eArr[i9].m22711H6(bVar);
            i9 = i11;
        }
        this.f21214a.m22711H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
