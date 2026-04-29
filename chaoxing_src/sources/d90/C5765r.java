package d90;

import p336rx.internal.util.InterfaceC7137m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7137m
/* renamed from: d90.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C5765r<E> extends AbstractC5769v<E> {
    @Override // java.util.Queue, d90.InterfaceC5750i
    public boolean offer(E e10) {
        if (e10 == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        E[] eArr = this.f17887r;
        long j9 = this.f17886q;
        long jM19321n = m19321n();
        long jM19276a = m19276a(jM19321n);
        if (m19281h(eArr, jM19276a) != null) {
            if (jM19321n - m19320s() > j9) {
                return false;
            }
            while (m19281h(eArr, jM19276a) != null) {
            }
        }
        m19285m(eArr, jM19276a, e10);
        m19322o(jM19321n + 1);
        return true;
    }

    public C5765r(int i9) {
        super(i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, d90.InterfaceC5750i
    public boolean isEmpty() {
        if (m19320s() == m19321n()) {
            return true;
        }
        return false;
    }

    @Override // java.util.Queue, d90.InterfaceC5750i
    public E peek() {
        E eM19280f;
        long jM19323t = m19323t();
        do {
            long jM19320s = m19320s();
            if (jM19320s >= jM19323t) {
                long jM19321n = m19321n();
                if (jM19320s >= jM19321n) {
                    return null;
                }
                m19324u(jM19321n);
            }
            eM19280f = m19280f(m19276a(jM19320s));
        } while (eM19280f == null);
        return eM19280f;
    }

    @Override // java.util.Queue, d90.InterfaceC5750i
    public E poll() {
        long jM19320s;
        long jM19323t = m19323t();
        do {
            jM19320s = m19320s();
            if (jM19320s >= jM19323t) {
                long jM19321n = m19321n();
                if (jM19320s >= jM19321n) {
                    return null;
                }
                m19324u(jM19321n);
            }
        } while (!m19319r(jM19320s, 1 + jM19320s));
        long jM19276a = m19276a(jM19320s);
        E[] eArr = this.f17887r;
        E eM19279e = m19279e(eArr, jM19276a);
        m19283k(eArr, jM19276a, null);
        return eM19279e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, d90.InterfaceC5750i
    public int size() {
        long jM19320s = m19320s();
        while (true) {
            long jM19321n = m19321n();
            long jM19320s2 = m19320s();
            if (jM19320s == jM19320s2) {
                return (int) (jM19321n - jM19320s2);
            }
            jM19320s = jM19320s2;
        }
    }
}
