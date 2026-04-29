package i30;

import android.graphics.Point;
import android.util.SparseArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i30.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C33825a {

    /* renamed from: f */
    public static final int f129198f = -1;

    /* renamed from: a */
    public final int f129199a;

    /* renamed from: b */
    public int f129200b;

    /* renamed from: e */
    public boolean f129203e = false;

    /* renamed from: c */
    public SparseArray<Point> f129201c = new SparseArray<>();

    /* renamed from: d */
    public SparseArray<C33826b> f129202d = new SparseArray<>();

    /* renamed from: i */
    public void m136863i() {
        this.f129203e = false;
        this.f129202d.clear();
        m136874t();
    }

    /* renamed from: u */
    public final int m136875u() {
        int i11 = 0;
        for (int i12 = 0; i12 < this.f129202d.size(); i12++) {
            i11 += this.f129202d.get(i12).f129205a;
        }
        if (i11 >= this.f129201c.size()) {
            return -1;
        }
        return i11;
    }

    /* renamed from: x */
    public void m136878x() {
        this.f129203e = true;
    }

    /* renamed from: a */
    public final int m136855a(int i11, int i12) {
        return i11 + i12 > this.f129201c.size() ? this.f129201c.size() - i11 : i12;
    }

    /* renamed from: d */
    public final void m136858d(C33826b c33826b, Point point, int i11) {
        c33826b.f129205a++;
        c33826b.f129206b += point.x;
        int i12 = point.y;
        int i13 = c33826b.f129207c;
        if (i12 > i13) {
            i13 = i12;
        }
        c33826b.f129207c = i13;
        if (i12 == i13) {
            c33826b.f129208d = i11;
        }
    }

    /* renamed from: e */
    public void m136859e() {
        this.f129201c.clear();
        this.f129202d.clear();
    }

    /* renamed from: g */
    public int m136861g() {
        return this.f129200b;
    }

    /* renamed from: h */
    public void m136862h(int i11) {
        this.f129200b = i11;
        this.f129202d.clear();
        m136874t();
    }

    /* renamed from: p */
    public final void m136870p(int i11) {
        if (this.f129203e) {
            return;
        }
        int iM136871q = m136871q(i11);
        C33826b c33826b = this.f129202d.get(iM136871q, null);
        if (c33826b == null && this.f129202d.size() > 0) {
            this.f129202d.remove(r2.size() - 1);
        }
        while (c33826b != null) {
            this.f129202d.remove(iM136871q);
            iM136871q++;
            c33826b = this.f129202d.get(iM136871q, null);
        }
    }

    /* renamed from: r */
    public final void m136872r(int i11, int i12) {
        for (int size = this.f129201c.size() - 1; size >= i11; size--) {
            SparseArray<Point> sparseArray = this.f129201c;
            sparseArray.put(size + i12, sparseArray.get(size));
        }
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            this.f129201c.remove(i13);
        }
    }

    /* renamed from: y */
    public boolean m136879y() {
        return this.f129200b > 0;
    }

    public C33825a(int i11, int i12) {
        this.f129199a = i11;
        this.f129200b = i12;
    }

    /* renamed from: b */
    public void m136856b(int i11, int i12) {
        if (!m136879y()) {
            return;
        }
        m136870p(i11);
        m136872r(i11, i12);
        m136874t();
    }

    /* renamed from: c */
    public void m136857c(int i11, Point... pointArr) {
        if (!m136879y()) {
            return;
        }
        m136870p(i11);
        m136872r(i11, pointArr.length);
        int length = pointArr.length;
        int i12 = 0;
        while (i12 < length) {
            this.f129201c.put(i11, pointArr[i12]);
            i12++;
            i11++;
        }
        m136874t();
    }

    /* renamed from: f */
    public C33826b m136860f(int i11) {
        if (!m136879y()) {
            return null;
        }
        return m136865k(m136871q(i11));
    }

    /* renamed from: j */
    public int m136864j(int i11) {
        if (!m136879y()) {
            return -1;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 += this.f129202d.get(i13).f129205a;
        }
        return i12;
    }

    /* renamed from: k */
    public C33826b m136865k(int i11) {
        if (!m136879y()) {
            return null;
        }
        return this.f129202d.get(i11, null);
    }

    /* renamed from: l */
    public int[] m136866l() {
        if (!m136879y()) {
            return new int[0];
        }
        int[] iArr = new int[this.f129202d.size()];
        for (int i11 = 0; i11 < this.f129202d.size(); i11++) {
            iArr[i11] = this.f129202d.get(i11).f129205a;
        }
        return iArr;
    }

    /* renamed from: m */
    public boolean m136867m(int i11) {
        int iM136871q;
        if (!m136879y() || (iM136871q = m136871q(i11)) == -1) {
            return false;
        }
        C33826b c33826b = C33826b.f129204e;
        return !this.f129202d.get(iM136871q + 1, c33826b).equals(c33826b);
    }

    /* renamed from: n */
    public boolean m136868n(int i11) {
        int iM136871q;
        if (!m136879y() || (iM136871q = m136871q(i11)) == -1 || iM136871q <= 0) {
            return false;
        }
        return true;
    }

    /* renamed from: o */
    public void m136869o(int i11, int i12) {
        if (!m136879y()) {
            return;
        }
        m136870p(i11);
        int iM136855a = m136855a(i11, i12);
        for (int i13 = 0; i13 < iM136855a; i13++) {
            this.f129201c.remove(i11 + i13);
        }
        m136874t();
    }

    /* renamed from: q */
    public int m136871q(int i11) {
        if (!m136879y()) {
            return -1;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f129202d.size(); i13++) {
            i12 += this.f129202d.get(i13).f129205a;
            if (i12 >= i11 + 1) {
                return i13;
            }
        }
        return -1;
    }

    /* renamed from: s */
    public void m136873s(int i11, int i12, int i13) {
        int i14;
        boolean z11;
        if (!m136879y()) {
            return;
        }
        m136870p(Math.min(i11, i12));
        Point[] pointArr = new Point[i13];
        int i15 = i11;
        while (true) {
            i14 = i11 + i13;
            if (i15 >= i14) {
                break;
            }
            pointArr[i15 - i11] = this.f129201c.get(i15);
            i15++;
        }
        int i16 = i11 - i12;
        int i17 = 0;
        int i18 = 1;
        if (i16 > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        int iAbs = Math.abs(i16);
        if (!z11) {
            iAbs -= i13;
        }
        if (z11) {
            i14 = i11 - 1;
        }
        if (z11) {
            i18 = -1;
        }
        for (int i19 = 0; i19 < iAbs; i19++) {
            SparseArray<Point> sparseArray = this.f129201c;
            sparseArray.put(i14 - (i18 * i13), sparseArray.get(i14));
            i14 += i18;
        }
        if (!z11) {
            i12 = i11 + iAbs;
        }
        while (i17 < i13) {
            this.f129201c.put(i12, pointArr[i17]);
            i17++;
            i12++;
        }
        m136874t();
    }

    /* renamed from: t */
    public final void m136874t() {
        int i11;
        if (m136879y() && !this.f129203e) {
            int iM136875u = m136875u();
            Point point = this.f129201c.get(iM136875u, null);
            int size = this.f129202d.size();
            C33826b c33826bM136860f = m136860f(iM136875u);
            if (c33826bM136860f == null) {
                c33826bM136860f = new C33826b();
            } else {
                size = m136871q(iM136875u);
            }
            int i12 = c33826bM136860f.f129206b;
            int i13 = 0;
            while (point != null) {
                i12 += point.x;
                i13++;
                if (i12 <= this.f129200b) {
                    int i14 = this.f129199a;
                    if (i14 > 0) {
                        if (i13 > i14) {
                            this.f129202d.put(size, c33826bM136860f);
                            c33826bM136860f = new C33826b();
                            m136858d(c33826bM136860f, point, iM136875u);
                            size++;
                            i11 = point.x;
                        } else {
                            m136858d(c33826bM136860f, point, iM136875u);
                        }
                    } else {
                        m136858d(c33826bM136860f, point, iM136875u);
                    }
                    iM136875u++;
                    point = this.f129201c.get(iM136875u, null);
                } else {
                    this.f129202d.put(size, c33826bM136860f);
                    c33826bM136860f = new C33826b();
                    m136858d(c33826bM136860f, point, iM136875u);
                    size++;
                    i11 = point.x;
                }
                i12 = i11;
                i13 = 1;
                iM136875u++;
                point = this.f129201c.get(iM136875u, null);
            }
            if (c33826bM136860f.f129205a > 0) {
                this.f129202d.append(size, c33826bM136860f);
            }
        }
    }

    /* renamed from: v */
    public void m136876v(int i11, int i12) {
        if (!m136879y()) {
            return;
        }
        m136870p(i11);
        int iM136855a = m136855a(i11, i12);
        for (int i13 = 0; i13 < iM136855a; i13++) {
            this.f129201c.remove(i11 + i13);
        }
        for (int i14 = i11 + iM136855a; i14 < this.f129201c.size() + iM136855a; i14++) {
            Point point = this.f129201c.get(i14);
            this.f129201c.remove(i14);
            this.f129201c.put(i14 - iM136855a, point);
        }
        m136874t();
    }

    /* renamed from: w */
    public void m136877w(int i11, Point point) {
        if (m136879y()) {
            if (this.f129201c.get(i11, null) != null) {
                if (!this.f129201c.get(i11).equals(point)) {
                    m136870p(i11);
                    this.f129201c.put(i11, point);
                    m136874t();
                    return;
                }
                return;
            }
            m136870p(i11);
            this.f129201c.put(i11, point);
            m136874t();
        }
    }
}
