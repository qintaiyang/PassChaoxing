package d90;

import java.util.Iterator;
import p336rx.internal.util.InterfaceC7137m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7137m
/* renamed from: d90.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC5744f<E> extends AbstractC5746g<E> {

    /* renamed from: s */
    public static final int f17882s;

    /* renamed from: t */
    public static final int f17883t = 32;

    /* renamed from: u */
    public static final long f17884u;

    /* renamed from: v */
    public static final int f17885v;

    /* renamed from: q */
    public final long f17886q;

    /* renamed from: r */
    public final E[] f17887r;

    static {
        int iIntValue = Integer.getInteger("sparse.shift", 0).intValue();
        f17882s = iIntValue;
        int iArrayIndexScale = C5761n0.f17986a.arrayIndexScale(Object[].class);
        if (4 == iArrayIndexScale) {
            f17885v = iIntValue + 2;
        } else {
            if (8 != iArrayIndexScale) {
                throw new IllegalStateException("Unknown pointer size");
            }
            f17885v = iIntValue + 3;
        }
        f17884u = r1.arrayBaseOffset(Object[].class) + (32 << (f17885v - iIntValue));
    }

    /* renamed from: a */
    public final long m19276a(long j9) {
        return m19277c(j9, this.f17886q);
    }

    /* renamed from: c */
    public final long m19277c(long j9, long j10) {
        return f17884u + ((j9 & j10) << f17885v);
    }

    /* renamed from: d */
    public final E m19278d(long j9) {
        return m19279e(this.f17887r, j9);
    }

    /* renamed from: e */
    public final E m19279e(E[] eArr, long j9) {
        return (E) C5761n0.f17986a.getObject(eArr, j9);
    }

    /* renamed from: f */
    public final E m19280f(long j9) {
        return m19281h(this.f17887r, j9);
    }

    /* renamed from: h */
    public final E m19281h(E[] eArr, long j9) {
        return (E) C5761n0.f17986a.getObjectVolatile(eArr, j9);
    }

    /* renamed from: i */
    public final void m19282i(long j9, E e10) {
        m19283k(this.f17887r, j9, e10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: k */
    public final void m19283k(E[] eArr, long j9, E e10) {
        C5761n0.f17986a.putOrderedObject(eArr, j9, e10);
    }

    /* renamed from: l */
    public final void m19284l(long j9, E e10) {
        m19285m(this.f17887r, j9, e10);
    }

    /* renamed from: m */
    public final void m19285m(E[] eArr, long j9, E e10) {
        C5761n0.f17986a.putObject(eArr, j9, e10);
    }

    public AbstractC5744f(int i9) {
        int iM19318b = C5763p.m19318b(i9);
        this.f17886q = iM19318b - 1;
        this.f17887r = (E[]) new Object[(iM19318b << f17882s) + 64];
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }
}
