package p336rx.internal.util;

import android.R;
import d90.C5763p;
import java.util.Arrays;
import p336rx.functions.InterfaceC6863b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.util.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7132h<T> {

    /* renamed from: f */
    public static final int f22328f = -1640531527;

    /* renamed from: a */
    public final float f22329a;

    /* renamed from: b */
    public int f22330b;

    /* renamed from: c */
    public int f22331c;

    /* renamed from: d */
    public int f22332d;

    /* renamed from: e */
    public T[] f22333e;

    public C7132h() {
        this(16, 0.75f);
    }

    /* renamed from: h */
    public void m23761h() {
        this.f22331c = 0;
        this.f22333e = (T[]) new Object[0];
    }

    public C7132h(int i9) {
        this(i9, 0.75f);
    }

    /* renamed from: a */
    public boolean m23755a(T t9) {
        T t10;
        T[] tArr = this.f22333e;
        int i9 = this.f22330b;
        int iM23754d = m23754d(t9.hashCode()) & i9;
        T t11 = tArr[iM23754d];
        if (t11 != null) {
            if (t11.equals(t9)) {
                return false;
            }
            do {
                iM23754d = (iM23754d + 1) & i9;
                t10 = tArr[iM23754d];
                if (t10 == null) {
                }
            } while (!t10.equals(t9));
            return false;
        }
        tArr[iM23754d] = t9;
        int i10 = this.f22331c + 1;
        this.f22331c = i10;
        if (i10 >= this.f22332d) {
            m23758e();
        }
        return true;
    }

    /* renamed from: b */
    public void m23756b(InterfaceC6863b<? super T> interfaceC6863b) {
        if (this.f22331c == 0) {
            return;
        }
        T[] tArr = this.f22333e;
        for (R.attr attrVar : tArr) {
            if (attrVar != null) {
                interfaceC6863b.call(attrVar);
            }
        }
        Arrays.fill(tArr, (Object) null);
        this.f22331c = 0;
    }

    /* renamed from: c */
    public boolean m23757c() {
        return this.f22331c == 0;
    }

    /* renamed from: e */
    public void m23758e() {
        T t9;
        T[] tArr = this.f22333e;
        int length = tArr.length;
        int i9 = length << 1;
        int i10 = i9 - 1;
        T[] tArr2 = (T[]) new Object[i9];
        int i11 = this.f22331c;
        while (true) {
            int i12 = i11 - 1;
            if (i11 == 0) {
                this.f22330b = i10;
                this.f22332d = (int) (i9 * this.f22329a);
                this.f22333e = tArr2;
                return;
            }
            do {
                length--;
                t9 = tArr[length];
            } while (t9 == null);
            int iM23754d = m23754d(t9.hashCode()) & i10;
            if (tArr2[iM23754d] != null) {
                do {
                    iM23754d = (iM23754d + 1) & i10;
                } while (tArr2[iM23754d] != null);
            }
            tArr2[iM23754d] = tArr[length];
            i11 = i12;
        }
    }

    /* renamed from: f */
    public boolean m23759f(T t9) {
        T t10;
        T[] tArr = this.f22333e;
        int i9 = this.f22330b;
        int iM23754d = m23754d(t9.hashCode()) & i9;
        T t11 = tArr[iM23754d];
        if (t11 == null) {
            return false;
        }
        if (t11.equals(t9)) {
            return m23760g(iM23754d, tArr, i9);
        }
        do {
            iM23754d = (iM23754d + 1) & i9;
            t10 = tArr[iM23754d];
            if (t10 == null) {
                return false;
            }
        } while (!t10.equals(t9));
        return m23760g(iM23754d, tArr, i9);
    }

    /* renamed from: g */
    public boolean m23760g(int i9, T[] tArr, int i10) {
        int i11;
        T t9;
        this.f22331c--;
        while (true) {
            int i12 = i9 + 1;
            while (true) {
                i11 = i12 & i10;
                t9 = tArr[i11];
                if (t9 == null) {
                    tArr[i9] = null;
                    return true;
                }
                int iM23754d = m23754d(t9.hashCode()) & i10;
                if (i9 <= i11) {
                    if (i9 >= iM23754d || iM23754d > i11) {
                        break;
                    }
                    i12 = i11 + 1;
                } else if (i9 < iM23754d || iM23754d <= i11) {
                    i12 = i11 + 1;
                }
            }
            tArr[i9] = t9;
            i9 = i11;
        }
    }

    /* renamed from: i */
    public T[] m23762i() {
        return this.f22333e;
    }

    public C7132h(int i9, float f10) {
        this.f22329a = f10;
        int iM19318b = C5763p.m19318b(i9);
        this.f22330b = iM19318b - 1;
        this.f22332d = (int) (f10 * iM19318b);
        this.f22333e = (T[]) new Object[iM19318b];
    }

    /* renamed from: d */
    public static int m23754d(int i9) {
        int i10 = i9 * f22328f;
        return i10 ^ (i10 >>> 16);
    }
}
