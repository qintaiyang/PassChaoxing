package io.reactivex.internal.queue;

import io.reactivex.internal.util.C34816l;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p40.InterfaceC38910f;
import t40.InterfaceC40190n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.queue.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34772a<T> implements InterfaceC40190n<T> {

    /* renamed from: i */
    public static final int f131902i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: j */
    public static final Object f131903j = new Object();

    /* renamed from: b */
    public int f131905b;

    /* renamed from: c */
    public long f131906c;

    /* renamed from: d */
    public final int f131907d;

    /* renamed from: e */
    public AtomicReferenceArray<Object> f131908e;

    /* renamed from: f */
    public final int f131909f;

    /* renamed from: g */
    public AtomicReferenceArray<Object> f131910g;

    /* renamed from: a */
    public final AtomicLong f131904a = new AtomicLong();

    /* renamed from: h */
    public final AtomicLong f131911h = new AtomicLong();

    /* renamed from: c */
    public static int m138392c(long j11, int i11) {
        return m138391b(((int) j11) & i11);
    }

    @Override // t40.InterfaceC40191o
    public boolean offer(T t11) {
        if (t11 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.f131908e;
        long jM138399e = m138399e();
        int i11 = this.f131907d;
        int iM138392c = m138392c(jM138399e, i11);
        if (jM138399e < this.f131906c) {
            return m138408r(atomicReferenceArray, t11, jM138399e, iM138392c);
        }
        long j11 = this.f131905b + jM138399e;
        if (m138393g(atomicReferenceArray, m138392c(j11, i11)) == null) {
            this.f131906c = j11 - 1;
            return m138408r(atomicReferenceArray, t11, jM138399e, iM138392c);
        }
        if (m138393g(atomicReferenceArray, m138392c(jM138399e + 1, i11)) == null) {
            return m138408r(atomicReferenceArray, t11, jM138399e, iM138392c);
        }
        m138405l(atomicReferenceArray, jM138399e, iM138392c, t11, i11);
        return true;
    }

    /* renamed from: n */
    private void m138394n(long j11) {
        this.f131911h.lazySet(j11);
    }

    /* renamed from: q */
    private void m138396q(long j11) {
        this.f131904a.lazySet(j11);
    }

    /* renamed from: a */
    public final void m138397a(int i11) {
        this.f131905b = Math.min(i11 / 4, f131902i);
    }

    /* renamed from: d */
    public final long m138398d() {
        return this.f131911h.get();
    }

    /* renamed from: e */
    public final long m138399e() {
        return this.f131904a.get();
    }

    /* renamed from: f */
    public final long m138400f() {
        return this.f131911h.get();
    }

    /* renamed from: i */
    public final long m138402i() {
        return this.f131904a.get();
    }

    /* renamed from: j */
    public final T m138403j(AtomicReferenceArray<Object> atomicReferenceArray, long j11, int i11) {
        this.f131910g = atomicReferenceArray;
        return (T) m138393g(atomicReferenceArray, m138392c(j11, i11));
    }

    /* renamed from: k */
    public final T m138404k(AtomicReferenceArray<Object> atomicReferenceArray, long j11, int i11) {
        this.f131910g = atomicReferenceArray;
        int iM138392c = m138392c(j11, i11);
        T t11 = (T) m138393g(atomicReferenceArray, iM138392c);
        if (t11 != null) {
            m138395o(atomicReferenceArray, iM138392c, null);
            m138394n(j11 + 1);
        }
        return t11;
    }

    public T peek() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f131910g;
        long jM138398d = m138398d();
        int i11 = this.f131909f;
        T t11 = (T) m138393g(atomicReferenceArray, m138392c(jM138398d, i11));
        return t11 == f131903j ? m138403j(m138401h(atomicReferenceArray, i11 + 1), jM138398d, i11) : t11;
    }

    @Override // t40.InterfaceC40190n, t40.InterfaceC40191o
    @InterfaceC38910f
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f131910g;
        long jM138398d = m138398d();
        int i11 = this.f131909f;
        int iM138392c = m138392c(jM138398d, i11);
        T t11 = (T) m138393g(atomicReferenceArray, iM138392c);
        boolean z11 = t11 == f131903j;
        if (t11 == null || z11) {
            if (z11) {
                return m138404k(m138401h(atomicReferenceArray, i11 + 1), jM138398d, i11);
            }
            return null;
        }
        m138395o(atomicReferenceArray, iM138392c, null);
        m138394n(jM138398d + 1);
        return t11;
    }

    public C34772a(int i11) {
        int iM138488b = C34816l.m138488b(Math.max(8, i11));
        int i12 = iM138488b - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iM138488b + 1);
        this.f131908e = atomicReferenceArray;
        this.f131907d = i12;
        m138397a(iM138488b);
        this.f131910g = atomicReferenceArray;
        this.f131909f = i12;
        this.f131906c = iM138488b - 2;
        m138396q(0L);
    }

    /* renamed from: g */
    public static <E> Object m138393g(AtomicReferenceArray<Object> atomicReferenceArray, int i11) {
        return atomicReferenceArray.get(i11);
    }

    /* renamed from: o */
    public static void m138395o(AtomicReferenceArray<Object> atomicReferenceArray, int i11, Object obj) {
        atomicReferenceArray.lazySet(i11, obj);
    }

    @Override // t40.InterfaceC40191o
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    /* renamed from: h */
    public final AtomicReferenceArray<Object> m138401h(AtomicReferenceArray<Object> atomicReferenceArray, int i11) {
        int iM138391b = m138391b(i11);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) m138393g(atomicReferenceArray, iM138391b);
        m138395o(atomicReferenceArray, iM138391b, null);
        return atomicReferenceArray2;
    }

    @Override // t40.InterfaceC40191o
    public boolean isEmpty() {
        if (m138402i() == m138400f()) {
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public final void m138405l(AtomicReferenceArray<Object> atomicReferenceArray, long j11, int i11, T t11, long j12) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f131908e = atomicReferenceArray2;
        this.f131906c = (j12 + j11) - 1;
        m138395o(atomicReferenceArray2, i11, t11);
        m138407p(atomicReferenceArray, atomicReferenceArray2);
        m138395o(atomicReferenceArray, i11, f131903j);
        m138396q(j11 + 1);
    }

    /* renamed from: m */
    public int m138406m() {
        long jM138400f = m138400f();
        while (true) {
            long jM138402i = m138402i();
            long jM138400f2 = m138400f();
            if (jM138400f == jM138400f2) {
                return (int) (jM138402i - jM138400f2);
            }
            jM138400f = jM138400f2;
        }
    }

    /* renamed from: p */
    public final void m138407p(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        m138395o(atomicReferenceArray, m138391b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    /* renamed from: r */
    public final boolean m138408r(AtomicReferenceArray<Object> atomicReferenceArray, T t11, long j11, int i11) {
        m138395o(atomicReferenceArray, i11, t11);
        m138396q(j11 + 1);
        return true;
    }

    @Override // t40.InterfaceC40191o
    public boolean offer(T t11, T t12) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.f131908e;
        long jM138402i = m138402i();
        int i11 = this.f131907d;
        long j11 = 2 + jM138402i;
        if (m138393g(atomicReferenceArray, m138392c(j11, i11)) == null) {
            int iM138392c = m138392c(jM138402i, i11);
            m138395o(atomicReferenceArray, iM138392c + 1, t12);
            m138395o(atomicReferenceArray, iM138392c, t11);
            m138396q(j11);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f131908e = atomicReferenceArray2;
        int iM138392c2 = m138392c(jM138402i, i11);
        m138395o(atomicReferenceArray2, iM138392c2 + 1, t12);
        m138395o(atomicReferenceArray2, iM138392c2, t11);
        m138407p(atomicReferenceArray, atomicReferenceArray2);
        m138395o(atomicReferenceArray, iM138392c2, f131903j);
        m138396q(j11);
        return true;
    }

    /* renamed from: b */
    public static int m138391b(int i11) {
        return i11;
    }
}
