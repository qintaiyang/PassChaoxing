package p336rx.internal.util;

import androidx.camera.view.C0764k;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6876o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7129e<E> implements InterfaceC7141m {

    /* renamed from: e */
    public static final int f22313e;

    /* renamed from: a */
    public final a<E> f22314a = new a<>();

    /* renamed from: b */
    public final b f22315b = new b();

    /* renamed from: c */
    public final AtomicInteger f22316c = new AtomicInteger();

    /* renamed from: d */
    public final AtomicInteger f22317d = new AtomicInteger();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.util.e$a */
    public static final class a<E> {

        /* renamed from: a */
        public final AtomicReferenceArray<E> f22318a = new AtomicReferenceArray<>(C7129e.f22313e);

        /* renamed from: b */
        public final AtomicReference<a<E>> f22319b = new AtomicReference<>();

        /* renamed from: a */
        public a<E> m23743a() {
            if (this.f22319b.get() != null) {
                return this.f22319b.get();
            }
            a<E> aVar = new a<>();
            return C0764k.m594a(this.f22319b, null, aVar) ? aVar : this.f22319b.get();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.util.e$b */
    public static class b {

        /* renamed from: a */
        public final AtomicIntegerArray f22320a = new AtomicIntegerArray(C7129e.f22313e);

        /* renamed from: b */
        public final AtomicReference<b> f22321b = new AtomicReference<>();

        /* renamed from: a */
        public int m23744a(int i9, int i10) {
            return this.f22320a.getAndSet(i9, i10);
        }

        /* renamed from: b */
        public b m23745b() {
            if (this.f22321b.get() != null) {
                return this.f22321b.get();
            }
            b bVar = new b();
            return C0764k.m594a(this.f22321b, null, bVar) ? bVar : this.f22321b.get();
        }

        /* renamed from: c */
        public void m23746c(int i9, int i10) {
            this.f22320a.set(i9, i10);
        }
    }

    /* renamed from: b */
    public int m23734b(InterfaceC6876o<? super E, Boolean> interfaceC6876o) {
        return m23735c(interfaceC6876o, 0);
    }

    /* renamed from: f */
    public final synchronized int m23738f() {
        int andIncrement;
        try {
            int iM23739g = m23739g();
            if (iM23739g >= 0) {
                int i9 = f22313e;
                if (iM23739g < i9) {
                    andIncrement = this.f22315b.m23744a(iM23739g, -1);
                } else {
                    andIncrement = m23740h(iM23739g).m23744a(iM23739g % i9, -1);
                }
                if (andIncrement == this.f22316c.get()) {
                    this.f22316c.getAndIncrement();
                }
            } else {
                andIncrement = this.f22316c.getAndIncrement();
            }
        } catch (Throwable th) {
            throw th;
        }
        return andIncrement;
    }

    /* renamed from: g */
    public final synchronized int m23739g() {
        int i9;
        int i10;
        do {
            i9 = this.f22317d.get();
            if (i9 <= 0) {
                return -1;
            }
            i10 = i9 - 1;
        } while (!this.f22317d.compareAndSet(i9, i10));
        return i10;
    }

    @Override // p336rx.InterfaceC7141m
    public boolean isUnsubscribed() {
        return false;
    }

    /* renamed from: j */
    public final synchronized void m23741j(int i9) {
        try {
            int andIncrement = this.f22317d.getAndIncrement();
            int i10 = f22313e;
            if (andIncrement < i10) {
                this.f22315b.m23746c(andIncrement, i9);
            } else {
                m23740h(andIncrement).m23746c(andIncrement % i10, i9);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: i */
    public static <T> C7129e<T> m23731i() {
        return new C7129e<>();
    }

    /* renamed from: D */
    public E m23732D(int i9) {
        E andSet;
        int i10 = f22313e;
        if (i9 < i10) {
            andSet = this.f22314a.f22318a.getAndSet(i9, null);
        } else {
            andSet = m23737e(i9).f22318a.getAndSet(i9 % i10, null);
        }
        m23741j(i9);
        return andSet;
    }

    /* renamed from: c */
    public int m23735c(InterfaceC6876o<? super E, Boolean> interfaceC6876o, int i9) {
        int iM23736d = m23736d(interfaceC6876o, i9, this.f22316c.get());
        if (i9 > 0 && iM23736d == this.f22316c.get()) {
            return m23736d(interfaceC6876o, 0, i9);
        }
        if (iM23736d == this.f22316c.get()) {
            return 0;
        }
        return iM23736d;
    }

    /* renamed from: d */
    public final int m23736d(InterfaceC6876o<? super E, Boolean> interfaceC6876o, int i9, int i10) {
        a<E> aVar;
        int i11;
        E e10;
        int i12 = this.f22316c.get();
        a<E> aVar2 = this.f22314a;
        int i13 = f22313e;
        if (i9 >= i13) {
            a<E> aVarM23737e = m23737e(i9);
            i11 = i9;
            i9 %= i13;
            aVar = aVarM23737e;
        } else {
            aVar = aVar2;
            i11 = i9;
        }
        while (aVar != null) {
            while (i9 < f22313e) {
                if (i11 >= i12 || i11 >= i10 || !((e10 = aVar.f22318a.get(i9)) == null || interfaceC6876o.call(e10).booleanValue())) {
                    return i11;
                }
                i9++;
                i11++;
            }
            aVar = aVar.f22319b.get();
            i9 = 0;
        }
        return i11;
    }

    /* renamed from: e */
    public final a<E> m23737e(int i9) {
        int i10 = f22313e;
        if (i9 < i10) {
            return this.f22314a;
        }
        int i11 = i9 / i10;
        a<E> aVarM23743a = this.f22314a;
        for (int i12 = 0; i12 < i11; i12++) {
            aVarM23743a = aVarM23743a.m23743a();
        }
        return aVarM23743a;
    }

    /* renamed from: h */
    public final b m23740h(int i9) {
        int i10 = f22313e;
        if (i9 < i10) {
            return this.f22315b;
        }
        int i11 = i9 / i10;
        b bVarM23745b = this.f22315b;
        for (int i12 = 0; i12 < i11; i12++) {
            bVarM23745b = bVarM23745b.m23745b();
        }
        return bVarM23745b;
    }

    /* renamed from: l */
    public void m23742l() {
        int i9 = this.f22316c.get();
        int i10 = 0;
        loop0: for (a<E> aVar = this.f22314a; aVar != null; aVar = aVar.f22319b.get()) {
            int i11 = 0;
            while (i11 < f22313e) {
                if (i10 >= i9) {
                    break loop0;
                }
                aVar.f22318a.set(i11, null);
                i11++;
                i10++;
            }
        }
        this.f22316c.set(0);
        this.f22317d.set(0);
    }

    static {
        int i9;
        if (C7133i.m23764b()) {
            i9 = 8;
        } else {
            i9 = 128;
        }
        String property = System.getProperty("rx.indexed-ring-buffer.size");
        if (property != null) {
            try {
                i9 = Integer.parseInt(property);
            } catch (NumberFormatException e10) {
                System.err.println("Failed to set 'rx.indexed-ring-buffer.size' with value " + property + " => " + e10.getMessage());
            }
        }
        f22313e = i9;
    }

    /* renamed from: a */
    public int m23733a(E e10) {
        int iM23738f = m23738f();
        int i9 = f22313e;
        if (iM23738f < i9) {
            this.f22314a.f22318a.set(iM23738f, e10);
            return iM23738f;
        }
        m23737e(iM23738f).f22318a.set(iM23738f % i9, e10);
        return iM23738f;
    }

    @Override // p336rx.InterfaceC7141m
    public void unsubscribe() {
        m23742l();
    }
}
