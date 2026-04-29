package p933rx.internal.util;

import d90.C32498p;
import java.util.Arrays;
import p001a0.AbstractC0000a;
import p933rx.functions.InterfaceC39646b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39915h<T> {

    /* renamed from: f */
    public static final int f145552f = -1640531527;

    /* renamed from: a */
    public final float f145553a;

    /* renamed from: b */
    public int f145554b;

    /* renamed from: c */
    public int f145555c;

    /* renamed from: d */
    public int f145556d;

    /* renamed from: e */
    public T[] f145557e;

    public C39915h() {
        this(16, 0.75f);
    }

    /* renamed from: h */
    public void m162207h() {
        this.f145555c = 0;
        this.f145557e = (T[]) new Object[0];
    }

    public C39915h(int i11) {
        this(i11, 0.75f);
    }

    /* renamed from: a */
    public boolean m162201a(T t11) {
        T t12;
        T[] tArr = this.f145557e;
        int i11 = this.f145554b;
        int iM162200d = m162200d(t11.hashCode()) & i11;
        T t13 = tArr[iM162200d];
        if (t13 != null) {
            if (t13.equals(t11)) {
                return false;
            }
            do {
                iM162200d = (iM162200d + 1) & i11;
                t12 = tArr[iM162200d];
                if (t12 == null) {
                }
            } while (!t12.equals(t11));
            return false;
        }
        tArr[iM162200d] = t11;
        int i12 = this.f145555c + 1;
        this.f145555c = i12;
        if (i12 >= this.f145556d) {
            m162204e();
        }
        return true;
    }

    /* renamed from: b */
    public void m162202b(InterfaceC39646b<? super T> interfaceC39646b) {
        if (this.f145555c == 0) {
            return;
        }
        T[] tArr = this.f145557e;
        for (AbstractC0000a.a aVar : tArr) {
            if (aVar != null) {
                interfaceC39646b.call(aVar);
            }
        }
        Arrays.fill(tArr, (Object) null);
        this.f145555c = 0;
    }

    /* renamed from: c */
    public boolean m162203c() {
        return this.f145555c == 0;
    }

    /* renamed from: e */
    public void m162204e() {
        T t11;
        T[] tArr = this.f145557e;
        int length = tArr.length;
        int i11 = length << 1;
        int i12 = i11 - 1;
        T[] tArr2 = (T[]) new Object[i11];
        int i13 = this.f145555c;
        while (true) {
            int i14 = i13 - 1;
            if (i13 == 0) {
                this.f145554b = i12;
                this.f145556d = (int) (i11 * this.f145553a);
                this.f145557e = tArr2;
                return;
            }
            do {
                length--;
                t11 = tArr[length];
            } while (t11 == null);
            int iM162200d = m162200d(t11.hashCode()) & i12;
            if (tArr2[iM162200d] != null) {
                do {
                    iM162200d = (iM162200d + 1) & i12;
                } while (tArr2[iM162200d] != null);
            }
            tArr2[iM162200d] = tArr[length];
            i13 = i14;
        }
    }

    /* renamed from: f */
    public boolean m162205f(T t11) {
        T t12;
        T[] tArr = this.f145557e;
        int i11 = this.f145554b;
        int iM162200d = m162200d(t11.hashCode()) & i11;
        T t13 = tArr[iM162200d];
        if (t13 == null) {
            return false;
        }
        if (t13.equals(t11)) {
            return m162206g(iM162200d, tArr, i11);
        }
        do {
            iM162200d = (iM162200d + 1) & i11;
            t12 = tArr[iM162200d];
            if (t12 == null) {
                return false;
            }
        } while (!t12.equals(t11));
        return m162206g(iM162200d, tArr, i11);
    }

    /* renamed from: g */
    public boolean m162206g(int i11, T[] tArr, int i12) {
        int i13;
        T t11;
        this.f145555c--;
        while (true) {
            int i14 = i11 + 1;
            while (true) {
                i13 = i14 & i12;
                t11 = tArr[i13];
                if (t11 == null) {
                    tArr[i11] = null;
                    return true;
                }
                int iM162200d = m162200d(t11.hashCode()) & i12;
                if (i11 <= i13) {
                    if (i11 >= iM162200d || iM162200d > i13) {
                        break;
                    }
                    i14 = i13 + 1;
                } else if (i11 < iM162200d || iM162200d <= i13) {
                    i14 = i13 + 1;
                }
            }
            tArr[i11] = t11;
            i11 = i13;
        }
    }

    /* renamed from: i */
    public T[] m162208i() {
        return this.f145557e;
    }

    public C39915h(int i11, float f11) {
        this.f145553a = f11;
        int iM132336b = C32498p.m132336b(i11);
        this.f145554b = iM132336b - 1;
        this.f145556d = (int) (f11 * iM132336b);
        this.f145557e = (T[]) new Object[iM132336b];
    }

    /* renamed from: d */
    public static int m162200d(int i11) {
        int i12 = i11 * (-1640531527);
        return i12 ^ (i12 >>> 16);
    }
}
