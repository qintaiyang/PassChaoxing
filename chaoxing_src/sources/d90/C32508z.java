package d90;

import p933rx.internal.util.InterfaceC39920m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC39920m
/* renamed from: d90.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C32508z<E> extends AbstractC32478e0<E> {
    /* renamed from: n */
    private long m132343n() {
        return C32496n0.f125761a.getLongVolatile(this, AbstractC32472b0.f125576W0);
    }

    /* renamed from: o */
    private long m132344o() {
        return C32496n0.f125761a.getLongVolatile(this, AbstractC32480f0.f125663P);
    }

    @Override // java.util.Queue, d90.InterfaceC32485i
    public boolean offer(E e11) {
        if (e11 == null) {
            throw new NullPointerException("null elements not allowed");
        }
        E[] eArr = this.f125662r;
        long j11 = this.f125664N;
        long jM132294a = m132294a(j11);
        if (m132299h(eArr, jM132294a) != null) {
            return false;
        }
        m132301k(eArr, jM132294a, e11);
        m132346s(j11 + 1);
        return true;
    }

    @Override // java.util.Queue, d90.InterfaceC32485i
    public E peek() {
        return m132298f(m132294a(this.f125577V0));
    }

    @Override // java.util.Queue, d90.InterfaceC32485i
    public E poll() {
        long j11 = this.f125577V0;
        long jM132294a = m132294a(j11);
        E[] eArr = this.f125662r;
        E eM132299h = m132299h(eArr, jM132294a);
        if (eM132299h == null) {
            return null;
        }
        m132301k(eArr, jM132294a, null);
        m132345r(j11 + 1);
        return eM132299h;
    }

    /* renamed from: r */
    public final void m132345r(long j11) {
        C32496n0.f125761a.putOrderedLong(this, AbstractC32472b0.f125576W0, j11);
    }

    /* renamed from: s */
    public final void m132346s(long j11) {
        C32496n0.f125761a.putOrderedLong(this, AbstractC32480f0.f125663P, j11);
    }

    public C32508z(int i11) {
        super(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, d90.InterfaceC32485i
    public boolean isEmpty() {
        if (m132344o() == m132343n()) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, d90.InterfaceC32485i
    public int size() {
        long jM132343n = m132343n();
        while (true) {
            long jM132344o = m132344o();
            long jM132343n2 = m132343n();
            if (jM132343n == jM132343n2) {
                return (int) (jM132344o - jM132343n2);
            }
            jM132343n = jM132343n2;
        }
    }
}
