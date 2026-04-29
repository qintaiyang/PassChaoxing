package p336rx.internal.util.atomic;

import d90.C5763p;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.atomic.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7123e<T> implements Queue<T> {

    /* renamed from: i */
    public static final int f22287i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: j */
    public static final Object f22288j = new Object();

    /* renamed from: a */
    public final AtomicLong f22289a;

    /* renamed from: b */
    public int f22290b;

    /* renamed from: c */
    public long f22291c;

    /* renamed from: d */
    public int f22292d;

    /* renamed from: e */
    public AtomicReferenceArray<Object> f22293e;

    /* renamed from: f */
    public int f22294f;

    /* renamed from: g */
    public AtomicReferenceArray<Object> f22295g;

    /* renamed from: h */
    public final AtomicLong f22296h;

    /* renamed from: d */
    public static int m23696d(long j9, int i9) {
        return m23695c(((int) j9) & i9);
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
    public final void m23699a(int i9) {
        this.f22290b = Math.min(i9 / 4, f22287i);
    }

    @Override // java.util.Queue, java.util.Collection
    public boolean add(T t9) {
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
    public final long m23700e() {
        return this.f22296h.get();
    }

    @Override // java.util.Queue
    public T element() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: f */
    public final long m23701f() {
        return this.f22289a.get();
    }

    /* renamed from: h */
    public final long m23702h() {
        return this.f22296h.get();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: l */
    public final long m23704l() {
        return this.f22289a.get();
    }

    /* renamed from: m */
    public final T m23705m(AtomicReferenceArray<Object> atomicReferenceArray, long j9, int i9) {
        this.f22295g = atomicReferenceArray;
        return (T) m23697i(atomicReferenceArray, m23696d(j9, i9));
    }

    /* renamed from: n */
    public final T m23706n(AtomicReferenceArray<Object> atomicReferenceArray, long j9, int i9) {
        this.f22295g = atomicReferenceArray;
        int iM23696d = m23696d(j9, i9);
        T t9 = (T) m23697i(atomicReferenceArray, iM23696d);
        if (t9 == null) {
            return null;
        }
        m23698t(atomicReferenceArray, iM23696d, null);
        m23709s(j9 + 1);
        return t9;
    }

    /* renamed from: o */
    public boolean m23707o(T t9, T t10) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f22293e;
        long jM23704l = m23704l();
        int i9 = this.f22292d;
        long j9 = 2 + jM23704l;
        if (m23697i(atomicReferenceArray, m23696d(j9, i9)) == null) {
            int iM23696d = m23696d(jM23704l, i9);
            m23698t(atomicReferenceArray, iM23696d + 1, t10);
            m23698t(atomicReferenceArray, iM23696d, t9);
            m23711w(j9);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f22293e = atomicReferenceArray2;
        int iM23696d2 = m23696d(jM23704l, i9);
        m23698t(atomicReferenceArray2, iM23696d2 + 1, t10);
        m23698t(atomicReferenceArray2, iM23696d2, t9);
        m23710u(atomicReferenceArray, atomicReferenceArray2);
        m23698t(atomicReferenceArray, iM23696d2, f22288j);
        m23711w(j9);
        return true;
    }

    @Override // java.util.Queue
    public boolean offer(T t9) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f22293e;
        long jM23701f = m23701f();
        int i9 = this.f22292d;
        int iM23696d = m23696d(jM23701f, i9);
        if (jM23701f < this.f22291c) {
            return m23712x(atomicReferenceArray, t9, jM23701f, iM23696d);
        }
        long j9 = this.f22290b + jM23701f;
        if (m23697i(atomicReferenceArray, m23696d(j9, i9)) == null) {
            this.f22291c = j9 - 1;
            return m23712x(atomicReferenceArray, t9, jM23701f, iM23696d);
        }
        if (m23697i(atomicReferenceArray, m23696d(jM23701f + 1, i9)) == null) {
            return m23712x(atomicReferenceArray, t9, jM23701f, iM23696d);
        }
        m23708r(atomicReferenceArray, jM23701f, iM23696d, t9, i9);
        return true;
    }

    @Override // java.util.Queue
    public T peek() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f22295g;
        long jM23700e = m23700e();
        int i9 = this.f22294f;
        T t9 = (T) m23697i(atomicReferenceArray, m23696d(jM23700e, i9));
        return t9 == f22288j ? m23705m(m23703k(atomicReferenceArray), jM23700e, i9) : t9;
    }

    @Override // java.util.Queue
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f22295g;
        long jM23700e = m23700e();
        int i9 = this.f22294f;
        int iM23696d = m23696d(jM23700e, i9);
        T t9 = (T) m23697i(atomicReferenceArray, iM23696d);
        boolean z9 = t9 == f22288j;
        if (t9 == null || z9) {
            if (z9) {
                return m23706n(m23703k(atomicReferenceArray), jM23700e, i9);
            }
            return null;
        }
        m23698t(atomicReferenceArray, iM23696d, null);
        m23709s(jM23700e + 1);
        return t9;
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
    public final void m23709s(long j9) {
        this.f22296h.lazySet(j9);
    }

    @Override // java.util.Collection
    public <E> E[] toArray(E[] eArr) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: w */
    public final void m23711w(long j9) {
        this.f22289a.lazySet(j9);
    }

    public C7123e(int i9) {
        int iM19318b = C5763p.m19318b(i9);
        int i10 = iM19318b - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iM19318b + 1);
        this.f22293e = atomicReferenceArray;
        this.f22292d = i10;
        m23699a(iM19318b);
        this.f22295g = atomicReferenceArray;
        this.f22294f = i10;
        this.f22291c = iM19318b - 2;
        this.f22289a = new AtomicLong();
        this.f22296h = new AtomicLong();
    }

    /* renamed from: i */
    public static <E> Object m23697i(AtomicReferenceArray<Object> atomicReferenceArray, int i9) {
        return atomicReferenceArray.get(i9);
    }

    /* renamed from: t */
    public static void m23698t(AtomicReferenceArray<Object> atomicReferenceArray, int i9, Object obj) {
        atomicReferenceArray.lazySet(i9, obj);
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
        if (m23704l() == m23702h()) {
            return true;
        }
        return false;
    }

    /* renamed from: k */
    public final AtomicReferenceArray<Object> m23703k(AtomicReferenceArray<Object> atomicReferenceArray) {
        return (AtomicReferenceArray) m23697i(atomicReferenceArray, m23695c(atomicReferenceArray.length() - 1));
    }

    /* renamed from: r */
    public final void m23708r(AtomicReferenceArray<Object> atomicReferenceArray, long j9, int i9, T t9, long j10) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f22293e = atomicReferenceArray2;
        this.f22291c = (j10 + j9) - 1;
        m23698t(atomicReferenceArray2, i9, t9);
        m23710u(atomicReferenceArray, atomicReferenceArray2);
        m23698t(atomicReferenceArray, i9, f22288j);
        m23711w(j9 + 1);
    }

    @Override // java.util.Collection
    public int size() {
        long jM23702h = m23702h();
        while (true) {
            long jM23704l = m23704l();
            long jM23702h2 = m23702h();
            if (jM23702h == jM23702h2) {
                return (int) (jM23704l - jM23702h2);
            }
            jM23702h = jM23702h2;
        }
    }

    /* renamed from: u */
    public final void m23710u(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        m23698t(atomicReferenceArray, m23695c(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    /* renamed from: x */
    public final boolean m23712x(AtomicReferenceArray<Object> atomicReferenceArray, T t9, long j9, int i9) {
        m23698t(atomicReferenceArray, i9, t9);
        m23711w(j9 + 1);
        return true;
    }

    /* renamed from: c */
    public static int m23695c(int i9) {
        return i9;
    }
}
