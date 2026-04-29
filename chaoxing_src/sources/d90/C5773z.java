package d90;

import p336rx.internal.util.InterfaceC7137m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7137m
/* renamed from: d90.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C5773z<E> extends AbstractC5743e0<E> {
    /* renamed from: n */
    private long m19325n() {
        return C5761n0.f17986a.getLongVolatile(this, AbstractC5737b0.f17801W0);
    }

    /* renamed from: o */
    private long m19326o() {
        return C5761n0.f17986a.getLongVolatile(this, AbstractC5745f0.f17888P);
    }

    @Override // java.util.Queue, d90.InterfaceC5750i
    public boolean offer(E e10) {
        if (e10 == null) {
            throw new NullPointerException("null elements not allowed");
        }
        E[] eArr = this.f17887r;
        long j9 = this.f17889N;
        long jM19276a = m19276a(j9);
        if (m19281h(eArr, jM19276a) != null) {
            return false;
        }
        m19283k(eArr, jM19276a, e10);
        m19328s(j9 + 1);
        return true;
    }

    @Override // java.util.Queue, d90.InterfaceC5750i
    public E peek() {
        return m19280f(m19276a(this.f17802V0));
    }

    @Override // java.util.Queue, d90.InterfaceC5750i
    public E poll() {
        long j9 = this.f17802V0;
        long jM19276a = m19276a(j9);
        E[] eArr = this.f17887r;
        E eM19281h = m19281h(eArr, jM19276a);
        if (eM19281h == null) {
            return null;
        }
        m19283k(eArr, jM19276a, null);
        m19327r(j9 + 1);
        return eM19281h;
    }

    /* renamed from: r */
    public final void m19327r(long j9) {
        C5761n0.f17986a.putOrderedLong(this, AbstractC5737b0.f17801W0, j9);
    }

    /* renamed from: s */
    public final void m19328s(long j9) {
        C5761n0.f17986a.putOrderedLong(this, AbstractC5745f0.f17888P, j9);
    }

    public C5773z(int i9) {
        super(i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, d90.InterfaceC5750i
    public boolean isEmpty() {
        if (m19326o() == m19325n()) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, d90.InterfaceC5750i
    public int size() {
        long jM19325n = m19325n();
        while (true) {
            long jM19326o = m19326o();
            long jM19325n2 = m19325n();
            if (jM19325n == jM19325n2) {
                return (int) (jM19326o - jM19325n2);
            }
            jM19325n = jM19325n2;
        }
    }
}
