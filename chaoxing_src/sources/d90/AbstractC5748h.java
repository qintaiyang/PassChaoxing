package d90;

import p336rx.internal.util.InterfaceC7137m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC7137m
/* renamed from: d90.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC5748h<E> extends AbstractC5744f<E> {

    /* renamed from: x */
    public static final long f17907x;

    /* renamed from: y */
    public static final int f17908y;

    /* renamed from: w */
    public final long[] f17909w;

    static {
        if (8 != C5761n0.f17986a.arrayIndexScale(long[].class)) {
            throw new IllegalStateException("Unexpected long[] element size");
        }
        f17908y = AbstractC5744f.f17882s + 3;
        f17907x = r0.arrayBaseOffset(long[].class) + (32 << (r3 - r2));
    }

    /* renamed from: n */
    public final long m19286n(long j9) {
        return f17907x + ((j9 & this.f17886q) << f17908y);
    }

    /* renamed from: o */
    public final long m19287o(long[] jArr, long j9) {
        return C5761n0.f17986a.getLongVolatile(jArr, j9);
    }

    /* renamed from: r */
    public final void m19288r(long[] jArr, long j9, long j10) {
        C5761n0.f17986a.putOrderedLong(jArr, j9, j10);
    }

    public AbstractC5748h(int i9) {
        super(i9);
        int i10 = (int) (this.f17886q + 1);
        this.f17909w = new long[(i10 << AbstractC5744f.f17882s) + 64];
        for (long j9 = 0; j9 < i10; j9++) {
            m19288r(this.f17909w, m19286n(j9), j9);
        }
    }
}
