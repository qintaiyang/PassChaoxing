package io.reactivex.internal.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: io.reactivex.internal.util.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C34815k<T> {

    /* renamed from: f */
    public static final int f132043f = -1640531527;

    /* renamed from: a */
    public final float f132044a;

    /* renamed from: b */
    public int f132045b;

    /* renamed from: c */
    public int f132046c;

    /* renamed from: d */
    public int f132047d;

    /* renamed from: e */
    public T[] f132048e;

    public C34815k() {
        this(16, 0.75f);
    }

    public C34815k(int i11) {
        this(i11, 0.75f);
    }

    /* renamed from: a */
    public boolean m138481a(T t11) {
        T t12;
        T[] tArr = this.f132048e;
        int i11 = this.f132045b;
        int iM138480c = m138480c(t11.hashCode()) & i11;
        T t13 = tArr[iM138480c];
        if (t13 != null) {
            if (t13.equals(t11)) {
                return false;
            }
            do {
                iM138480c = (iM138480c + 1) & i11;
                t12 = tArr[iM138480c];
                if (t12 == null) {
                }
            } while (!t12.equals(t11));
            return false;
        }
        tArr[iM138480c] = t11;
        int i12 = this.f132046c + 1;
        this.f132046c = i12;
        if (i12 >= this.f132047d) {
            m138483d();
        }
        return true;
    }

    /* renamed from: b */
    public Object[] m138482b() {
        return this.f132048e;
    }

    /* renamed from: d */
    public void m138483d() {
        T t11;
        T[] tArr = this.f132048e;
        int length = tArr.length;
        int i11 = length << 1;
        int i12 = i11 - 1;
        T[] tArr2 = (T[]) new Object[i11];
        int i13 = this.f132046c;
        while (true) {
            int i14 = i13 - 1;
            if (i13 == 0) {
                this.f132045b = i12;
                this.f132047d = (int) (i11 * this.f132044a);
                this.f132048e = tArr2;
                return;
            }
            do {
                length--;
                t11 = tArr[length];
            } while (t11 == null);
            int iM138480c = m138480c(t11.hashCode()) & i12;
            if (tArr2[iM138480c] != null) {
                do {
                    iM138480c = (iM138480c + 1) & i12;
                } while (tArr2[iM138480c] != null);
            }
            tArr2[iM138480c] = tArr[length];
            i13 = i14;
        }
    }

    /* renamed from: e */
    public boolean m138484e(T t11) {
        T t12;
        T[] tArr = this.f132048e;
        int i11 = this.f132045b;
        int iM138480c = m138480c(t11.hashCode()) & i11;
        T t13 = tArr[iM138480c];
        if (t13 == null) {
            return false;
        }
        if (t13.equals(t11)) {
            return m138485f(iM138480c, tArr, i11);
        }
        do {
            iM138480c = (iM138480c + 1) & i11;
            t12 = tArr[iM138480c];
            if (t12 == null) {
                return false;
            }
        } while (!t12.equals(t11));
        return m138485f(iM138480c, tArr, i11);
    }

    /* renamed from: f */
    public boolean m138485f(int i11, T[] tArr, int i12) {
        int i13;
        T t11;
        this.f132046c--;
        while (true) {
            int i14 = i11 + 1;
            while (true) {
                i13 = i14 & i12;
                t11 = tArr[i13];
                if (t11 == null) {
                    tArr[i11] = null;
                    return true;
                }
                int iM138480c = m138480c(t11.hashCode()) & i12;
                if (i11 <= i13) {
                    if (i11 >= iM138480c || iM138480c > i13) {
                        break;
                    }
                    i14 = i13 + 1;
                } else if (i11 < iM138480c || iM138480c <= i13) {
                    i14 = i13 + 1;
                }
            }
            tArr[i11] = t11;
            i11 = i13;
        }
    }

    /* renamed from: g */
    public int m138486g() {
        return this.f132046c;
    }

    public C34815k(int i11, float f11) {
        this.f132044a = f11;
        int iM138488b = C34816l.m138488b(i11);
        this.f132045b = iM138488b - 1;
        this.f132047d = (int) (f11 * iM138488b);
        this.f132048e = (T[]) new Object[iM138488b];
    }

    /* renamed from: c */
    public static int m138480c(int i11) {
        int i12 = i11 * (-1640531527);
        return i12 ^ (i12 >>> 16);
    }
}
