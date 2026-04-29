package p933rx.internal.util.atomic;

import d90.C32498p;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.atomic.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39908g<T> implements Queue<T> {

    /* renamed from: i */
    public static final int f145521i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: j */
    public static final Object f145522j = new Object();

    /* renamed from: a */
    public final AtomicLong f145523a;

    /* renamed from: b */
    public int f145524b;

    /* renamed from: c */
    public long f145525c;

    /* renamed from: d */
    public int f145526d;

    /* renamed from: e */
    public AtomicReferenceArray<Object> f145527e;

    /* renamed from: f */
    public int f145528f;

    /* renamed from: g */
    public AtomicReferenceArray<Object> f145529g;

    /* renamed from: h */
    public final AtomicLong f145530h;

    /* renamed from: d */
    public static int m162160d(long j11, int i11) {
        return m162159c(((int) j11) & i11);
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
    public final void m162163a(int i11) {
        this.f145524b = Math.min(i11 / 4, f145521i);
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
    public final long m162164e() {
        return this.f145530h.get();
    }

    @Override // java.util.Queue
    public T element() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: f */
    public final long m162165f() {
        return this.f145523a.get();
    }

    /* renamed from: h */
    public final long m162166h() {
        return this.f145530h.get();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: l */
    public final long m162168l() {
        return this.f145523a.get();
    }

    /* renamed from: m */
    public final T m162169m(AtomicReferenceArray<Object> atomicReferenceArray, long j11, int i11) {
        this.f145529g = atomicReferenceArray;
        return (T) m162161i(atomicReferenceArray, m162160d(j11, i11));
    }

    /* renamed from: n */
    public final T m162170n(AtomicReferenceArray<Object> atomicReferenceArray, long j11, int i11) {
        this.f145529g = atomicReferenceArray;
        int iM162160d = m162160d(j11, i11);
        T t11 = (T) m162161i(atomicReferenceArray, iM162160d);
        if (t11 == null) {
            return null;
        }
        m162172r(j11 + 1);
        m162162s(atomicReferenceArray, iM162160d, null);
        return t11;
    }

    @Override // java.util.Queue
    public T peek() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f145529g;
        long jM162164e = m162164e();
        int i11 = this.f145528f;
        T t11 = (T) m162161i(atomicReferenceArray, m162160d(jM162164e, i11));
        return t11 == f145522j ? m162169m(m162167k(atomicReferenceArray), jM162164e, i11) : t11;
    }

    @Override // java.util.Queue
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f145529g;
        long jM162164e = m162164e();
        int i11 = this.f145528f;
        int iM162160d = m162160d(jM162164e, i11);
        T t11 = (T) m162161i(atomicReferenceArray, iM162160d);
        boolean z11 = t11 == f145522j;
        if (t11 == null || z11) {
            if (z11) {
                return m162170n(m162167k(atomicReferenceArray), jM162164e, i11);
            }
            return null;
        }
        m162172r(jM162164e + 1);
        m162162s(atomicReferenceArray, iM162160d, null);
        return t11;
    }

    /* renamed from: r */
    public final void m162172r(long j11) {
        this.f145530h.lazySet(j11);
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

    @Override // java.util.Collection
    public <E> E[] toArray(E[] eArr) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: u */
    public final void m162174u(long j11) {
        this.f145523a.lazySet(j11);
    }

    /* renamed from: w */
    public final boolean m162175w(AtomicReferenceArray<Object> atomicReferenceArray, T t11, long j11, int i11) {
        m162174u(j11 + 1);
        m162162s(atomicReferenceArray, i11, t11);
        return true;
    }

    public C39908g(int i11) {
        int iM132336b = C32498p.m132336b(Math.max(8, i11));
        int i12 = iM132336b - 1;
        this.f145523a = new AtomicLong();
        this.f145530h = new AtomicLong();
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iM132336b + 1);
        this.f145527e = atomicReferenceArray;
        this.f145526d = i12;
        m162163a(iM132336b);
        this.f145529g = atomicReferenceArray;
        this.f145528f = i12;
        this.f145525c = iM132336b - 2;
        m162174u(0L);
    }

    /* renamed from: i */
    public static <E> Object m162161i(AtomicReferenceArray<Object> atomicReferenceArray, int i11) {
        return atomicReferenceArray.get(i11);
    }

    /* renamed from: s */
    public static void m162162s(AtomicReferenceArray<Object> atomicReferenceArray, int i11, Object obj) {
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
        if (m162168l() == m162166h()) {
            return true;
        }
        return false;
    }

    /* renamed from: k */
    public final AtomicReferenceArray<Object> m162167k(AtomicReferenceArray<Object> atomicReferenceArray) {
        return (AtomicReferenceArray) m162161i(atomicReferenceArray, m162159c(atomicReferenceArray.length() - 1));
    }

    /* renamed from: o */
    public final void m162171o(AtomicReferenceArray<Object> atomicReferenceArray, long j11, int i11, T t11, long j12) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f145527e = atomicReferenceArray2;
        this.f145525c = (j12 + j11) - 1;
        m162174u(j11 + 1);
        m162162s(atomicReferenceArray2, i11, t11);
        m162173t(atomicReferenceArray, atomicReferenceArray2);
        m162162s(atomicReferenceArray, i11, f145522j);
    }

    @Override // java.util.Queue
    public boolean offer(T t11) {
        t11.getClass();
        AtomicReferenceArray<Object> atomicReferenceArray = this.f145527e;
        long jM162165f = m162165f();
        int i11 = this.f145526d;
        int iM162160d = m162160d(jM162165f, i11);
        if (jM162165f < this.f145525c) {
            return m162175w(atomicReferenceArray, t11, jM162165f, iM162160d);
        }
        long j11 = this.f145524b + jM162165f;
        if (m162161i(atomicReferenceArray, m162160d(j11, i11)) == null) {
            this.f145525c = j11 - 1;
            return m162175w(atomicReferenceArray, t11, jM162165f, iM162160d);
        }
        if (m162161i(atomicReferenceArray, m162160d(jM162165f + 1, i11)) != null) {
            return m162175w(atomicReferenceArray, t11, jM162165f, iM162160d);
        }
        m162171o(atomicReferenceArray, jM162165f, iM162160d, t11, i11);
        return true;
    }

    @Override // java.util.Collection
    public int size() {
        long jM162166h = m162166h();
        while (true) {
            long jM162168l = m162168l();
            long jM162166h2 = m162166h();
            if (jM162166h == jM162166h2) {
                return (int) (jM162168l - jM162166h2);
            }
            jM162166h = jM162166h2;
        }
    }

    /* renamed from: t */
    public final void m162173t(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        m162162s(atomicReferenceArray, m162159c(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    /* renamed from: c */
    public static int m162159c(int i11) {
        return i11;
    }
}
