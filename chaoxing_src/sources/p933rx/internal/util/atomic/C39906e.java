package p933rx.internal.util.atomic;

import d90.C32498p;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.atomic.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39906e<T> implements Queue<T> {

    /* renamed from: i */
    public static final int f145511i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: j */
    public static final Object f145512j = new Object();

    /* renamed from: a */
    public final AtomicLong f145513a;

    /* renamed from: b */
    public int f145514b;

    /* renamed from: c */
    public long f145515c;

    /* renamed from: d */
    public int f145516d;

    /* renamed from: e */
    public AtomicReferenceArray<Object> f145517e;

    /* renamed from: f */
    public int f145518f;

    /* renamed from: g */
    public AtomicReferenceArray<Object> f145519g;

    /* renamed from: h */
    public final AtomicLong f145520h;

    /* renamed from: d */
    public static int m162142d(long j11, int i11) {
        return m162141c(((int) j11) & i11);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public final void m162145a(int i11) {
        this.f145514b = Math.min(i11 / 4, f145511i);
    }

    @Override // java.util.Queue, java.util.Collection
    public boolean add(T t11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: e */
    public final long m162146e() {
        return this.f145520h.get();
    }

    @Override // java.util.Queue
    public T element() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: f */
    public final long m162147f() {
        return this.f145513a.get();
    }

    /* renamed from: h */
    public final long m162148h() {
        return this.f145520h.get();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: l */
    public final long m162150l() {
        return this.f145513a.get();
    }

    /* renamed from: m */
    public final T m162151m(AtomicReferenceArray<Object> atomicReferenceArray, long j11, int i11) {
        this.f145519g = atomicReferenceArray;
        return (T) m162143i(atomicReferenceArray, m162142d(j11, i11));
    }

    /* renamed from: n */
    public final T m162152n(AtomicReferenceArray<Object> atomicReferenceArray, long j11, int i11) {
        this.f145519g = atomicReferenceArray;
        int iM162142d = m162142d(j11, i11);
        T t11 = (T) m162143i(atomicReferenceArray, iM162142d);
        if (t11 == null) {
            return null;
        }
        m162144t(atomicReferenceArray, iM162142d, null);
        m162155s(j11 + 1);
        return t11;
    }

    /* renamed from: o */
    public boolean m162153o(T t11, T t12) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f145517e;
        long jM162150l = m162150l();
        int i11 = this.f145516d;
        long j11 = 2 + jM162150l;
        if (m162143i(atomicReferenceArray, m162142d(j11, i11)) == null) {
            int iM162142d = m162142d(jM162150l, i11);
            m162144t(atomicReferenceArray, iM162142d + 1, t12);
            m162144t(atomicReferenceArray, iM162142d, t11);
            m162157w(j11);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f145517e = atomicReferenceArray2;
        int iM162142d2 = m162142d(jM162150l, i11);
        m162144t(atomicReferenceArray2, iM162142d2 + 1, t12);
        m162144t(atomicReferenceArray2, iM162142d2, t11);
        m162156u(atomicReferenceArray, atomicReferenceArray2);
        m162144t(atomicReferenceArray, iM162142d2, f145512j);
        m162157w(j11);
        return true;
    }

    @Override // java.util.Queue
    public boolean offer(T t11) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f145517e;
        long jM162147f = m162147f();
        int i11 = this.f145516d;
        int iM162142d = m162142d(jM162147f, i11);
        if (jM162147f < this.f145515c) {
            return m162158x(atomicReferenceArray, t11, jM162147f, iM162142d);
        }
        long j11 = this.f145514b + jM162147f;
        if (m162143i(atomicReferenceArray, m162142d(j11, i11)) == null) {
            this.f145515c = j11 - 1;
            return m162158x(atomicReferenceArray, t11, jM162147f, iM162142d);
        }
        if (m162143i(atomicReferenceArray, m162142d(jM162147f + 1, i11)) == null) {
            return m162158x(atomicReferenceArray, t11, jM162147f, iM162142d);
        }
        m162154r(atomicReferenceArray, jM162147f, iM162142d, t11, i11);
        return true;
    }

    @Override // java.util.Queue
    public T peek() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f145519g;
        long jM162146e = m162146e();
        int i11 = this.f145518f;
        T t11 = (T) m162143i(atomicReferenceArray, m162142d(jM162146e, i11));
        return t11 == f145512j ? m162151m(m162149k(atomicReferenceArray), jM162146e, i11) : t11;
    }

    @Override // java.util.Queue
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f145519g;
        long jM162146e = m162146e();
        int i11 = this.f145518f;
        int iM162142d = m162142d(jM162146e, i11);
        T t11 = (T) m162143i(atomicReferenceArray, iM162142d);
        boolean z11 = t11 == f145512j;
        if (t11 == null || z11) {
            if (z11) {
                return m162152n(m162149k(atomicReferenceArray), jM162146e, i11);
            }
            return null;
        }
        m162144t(atomicReferenceArray, iM162142d, null);
        m162155s(jM162146e + 1);
        return t11;
    }

    @Override // java.util.Queue
    public T remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: s */
    public final void m162155s(long j11) {
        this.f145520h.lazySet(j11);
    }

    @Override // java.util.Collection
    public <E> E[] toArray(E[] eArr) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: w */
    public final void m162157w(long j11) {
        this.f145513a.lazySet(j11);
    }

    public C39906e(int i11) {
        int iM132336b = C32498p.m132336b(i11);
        int i12 = iM132336b - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iM132336b + 1);
        this.f145517e = atomicReferenceArray;
        this.f145516d = i12;
        m162145a(iM132336b);
        this.f145519g = atomicReferenceArray;
        this.f145518f = i12;
        this.f145515c = iM132336b - 2;
        this.f145513a = new AtomicLong();
        this.f145520h = new AtomicLong();
    }

    /* renamed from: i */
    public static <E> Object m162143i(AtomicReferenceArray<Object> atomicReferenceArray, int i11) {
        return atomicReferenceArray.get(i11);
    }

    /* renamed from: t */
    public static void m162144t(AtomicReferenceArray<Object> atomicReferenceArray, int i11, Object obj) {
        atomicReferenceArray.lazySet(i11, obj);
    }

    @Override // java.util.Collection
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        if (m162150l() == m162148h()) {
            return true;
        }
        return false;
    }

    /* renamed from: k */
    public final AtomicReferenceArray<Object> m162149k(AtomicReferenceArray<Object> atomicReferenceArray) {
        return (AtomicReferenceArray) m162143i(atomicReferenceArray, m162141c(atomicReferenceArray.length() - 1));
    }

    /* renamed from: r */
    public final void m162154r(AtomicReferenceArray<Object> atomicReferenceArray, long j11, int i11, T t11, long j12) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f145517e = atomicReferenceArray2;
        this.f145515c = (j12 + j11) - 1;
        m162144t(atomicReferenceArray2, i11, t11);
        m162156u(atomicReferenceArray, atomicReferenceArray2);
        m162144t(atomicReferenceArray, i11, f145512j);
        m162157w(j11 + 1);
    }

    @Override // java.util.Collection
    public int size() {
        long jM162148h = m162148h();
        while (true) {
            long jM162150l = m162150l();
            long jM162148h2 = m162148h();
            if (jM162148h == jM162148h2) {
                return (int) (jM162150l - jM162148h2);
            }
            jM162148h = jM162148h2;
        }
    }

    /* renamed from: u */
    public final void m162156u(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        m162144t(atomicReferenceArray, m162141c(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    /* renamed from: x */
    public final boolean m162158x(AtomicReferenceArray<Object> atomicReferenceArray, T t11, long j11, int i11) {
        m162144t(atomicReferenceArray, i11, t11);
        m162157w(j11 + 1);
        return true;
    }

    /* renamed from: c */
    public static int m162141c(int i11) {
        return i11;
    }
}
