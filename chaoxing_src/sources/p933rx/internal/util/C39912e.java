package p933rx.internal.util;

import androidx.camera.view.C0959k;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39659o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39912e<E> implements InterfaceC39924m {

    /* renamed from: e */
    public static final int f145537e;

    /* renamed from: a */
    public final a<E> f145538a = new a<>();

    /* renamed from: b */
    public final b f145539b = new b();

    /* renamed from: c */
    public final AtomicInteger f145540c = new AtomicInteger();

    /* renamed from: d */
    public final AtomicInteger f145541d = new AtomicInteger();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.util.e$a */
    public static final class a<E> {

        /* renamed from: a */
        public final AtomicReferenceArray<E> f145542a = new AtomicReferenceArray<>(C39912e.f145537e);

        /* renamed from: b */
        public final AtomicReference<a<E>> f145543b = new AtomicReference<>();

        /* renamed from: a */
        public a<E> m162189a() {
            if (this.f145543b.get() != null) {
                return this.f145543b.get();
            }
            a<E> aVar = new a<>();
            return C0959k.m1530a(this.f145543b, null, aVar) ? aVar : this.f145543b.get();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.util.e$b */
    public static class b {

        /* renamed from: a */
        public final AtomicIntegerArray f145544a = new AtomicIntegerArray(C39912e.f145537e);

        /* renamed from: b */
        public final AtomicReference<b> f145545b = new AtomicReference<>();

        /* renamed from: a */
        public int m162190a(int i11, int i12) {
            return this.f145544a.getAndSet(i11, i12);
        }

        /* renamed from: b */
        public b m162191b() {
            if (this.f145545b.get() != null) {
                return this.f145545b.get();
            }
            b bVar = new b();
            return C0959k.m1530a(this.f145545b, null, bVar) ? bVar : this.f145545b.get();
        }

        /* renamed from: c */
        public void m162192c(int i11, int i12) {
            this.f145544a.set(i11, i12);
        }
    }

    /* renamed from: b */
    public int m162180b(InterfaceC39659o<? super E, Boolean> interfaceC39659o) {
        return m162181c(interfaceC39659o, 0);
    }

    /* renamed from: f */
    public final synchronized int m162184f() {
        int andIncrement;
        try {
            int iM162185g = m162185g();
            if (iM162185g >= 0) {
                int i11 = f145537e;
                if (iM162185g < i11) {
                    andIncrement = this.f145539b.m162190a(iM162185g, -1);
                } else {
                    andIncrement = m162186h(iM162185g).m162190a(iM162185g % i11, -1);
                }
                if (andIncrement == this.f145540c.get()) {
                    this.f145540c.getAndIncrement();
                }
            } else {
                andIncrement = this.f145540c.getAndIncrement();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return andIncrement;
    }

    /* renamed from: g */
    public final synchronized int m162185g() {
        int i11;
        int i12;
        do {
            i11 = this.f145541d.get();
            if (i11 <= 0) {
                return -1;
            }
            i12 = i11 - 1;
        } while (!this.f145541d.compareAndSet(i11, i12));
        return i12;
    }

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        return false;
    }

    /* renamed from: j */
    public final synchronized void m162187j(int i11) {
        try {
            int andIncrement = this.f145541d.getAndIncrement();
            int i12 = f145537e;
            if (andIncrement < i12) {
                this.f145539b.m162192c(andIncrement, i11);
            } else {
                m162186h(andIncrement).m162192c(andIncrement % i12, i11);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: i */
    public static <T> C39912e<T> m162177i() {
        return new C39912e<>();
    }

    /* renamed from: D */
    public E m162178D(int i11) {
        E andSet;
        int i12 = f145537e;
        if (i11 < i12) {
            andSet = this.f145538a.f145542a.getAndSet(i11, null);
        } else {
            andSet = m162183e(i11).f145542a.getAndSet(i11 % i12, null);
        }
        m162187j(i11);
        return andSet;
    }

    /* renamed from: c */
    public int m162181c(InterfaceC39659o<? super E, Boolean> interfaceC39659o, int i11) {
        int iM162182d = m162182d(interfaceC39659o, i11, this.f145540c.get());
        if (i11 > 0 && iM162182d == this.f145540c.get()) {
            return m162182d(interfaceC39659o, 0, i11);
        }
        if (iM162182d == this.f145540c.get()) {
            return 0;
        }
        return iM162182d;
    }

    /* renamed from: d */
    public final int m162182d(InterfaceC39659o<? super E, Boolean> interfaceC39659o, int i11, int i12) {
        a<E> aVar;
        int i13;
        E e11;
        int i14 = this.f145540c.get();
        a<E> aVar2 = this.f145538a;
        int i15 = f145537e;
        if (i11 >= i15) {
            a<E> aVarM162183e = m162183e(i11);
            i13 = i11;
            i11 %= i15;
            aVar = aVarM162183e;
        } else {
            aVar = aVar2;
            i13 = i11;
        }
        while (aVar != null) {
            while (i11 < f145537e) {
                if (i13 >= i14 || i13 >= i12 || !((e11 = aVar.f145542a.get(i11)) == null || interfaceC39659o.call(e11).booleanValue())) {
                    return i13;
                }
                i11++;
                i13++;
            }
            aVar = aVar.f145543b.get();
            i11 = 0;
        }
        return i13;
    }

    /* renamed from: e */
    public final a<E> m162183e(int i11) {
        int i12 = f145537e;
        if (i11 < i12) {
            return this.f145538a;
        }
        int i13 = i11 / i12;
        a<E> aVarM162189a = this.f145538a;
        for (int i14 = 0; i14 < i13; i14++) {
            aVarM162189a = aVarM162189a.m162189a();
        }
        return aVarM162189a;
    }

    /* renamed from: h */
    public final b m162186h(int i11) {
        int i12 = f145537e;
        if (i11 < i12) {
            return this.f145539b;
        }
        int i13 = i11 / i12;
        b bVarM162191b = this.f145539b;
        for (int i14 = 0; i14 < i13; i14++) {
            bVarM162191b = bVarM162191b.m162191b();
        }
        return bVarM162191b;
    }

    /* renamed from: l */
    public void m162188l() {
        int i11 = this.f145540c.get();
        int i12 = 0;
        loop0: for (a<E> aVar = this.f145538a; aVar != null; aVar = aVar.f145543b.get()) {
            int i13 = 0;
            while (i13 < f145537e) {
                if (i12 >= i11) {
                    break loop0;
                }
                aVar.f145542a.set(i13, null);
                i13++;
                i12++;
            }
        }
        this.f145540c.set(0);
        this.f145541d.set(0);
    }

    static {
        int i11;
        if (C39916i.m162210b()) {
            i11 = 8;
        } else {
            i11 = 128;
        }
        String property = System.getProperty("rx.indexed-ring-buffer.size");
        if (property != null) {
            try {
                i11 = Integer.parseInt(property);
            } catch (NumberFormatException e11) {
                System.err.println("Failed to set 'rx.indexed-ring-buffer.size' with value " + property + " => " + e11.getMessage());
            }
        }
        f145537e = i11;
    }

    /* renamed from: a */
    public int m162179a(E e11) {
        int iM162184f = m162184f();
        int i11 = f145537e;
        if (iM162184f < i11) {
            this.f145538a.f145542a.set(iM162184f, e11);
            return iM162184f;
        }
        m162183e(iM162184f).f145542a.set(iM162184f % i11, e11);
        return iM162184f;
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        m162188l();
    }
}
